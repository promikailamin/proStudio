package pro.studio.project.sync;

import com.besome.sketch.beans.HistoryViewBean;
import com.besome.sketch.beans.ProjectFileBean;
import com.besome.sketch.beans.ViewBean;

import java.io.File;
import java.util.ArrayList;

import a.a.a.DataManagerProvider;
import a.a.a.LayoutXmlGenerator;
import a.a.a.ProjectFilePaths;
import a.a.a.ViewHistoryManager;
import a.a.a.eC;
import a.a.a.hC;
import pro.studio.tools.ViewBeanParser;
import pro.studio.utility.FileUtil;

public class SourceFileSync {

    private final String scId;
    private final String javaDir;
    private final String layoutDir;
    private final String stateDir;

    public SourceFileSync(String scId) {
        this.scId = scId;
        String base = FileUtil.getExternalStorageDir() + "/.prostudio/data/" + scId + "/files/";
        this.javaDir = base + "java/";
        this.layoutDir = base + "resource/layout/";
        this.stateDir = base + ".sync/";
    }

    public String getJavaDir() {
        return javaDir;
    }

    public String getLayoutDir() {
        return layoutDir;
    }

    public File getJavaFile(ProjectFileBean activity) {
        return new File(javaDir + activity.getJavaName());
    }

    public File getLayoutFile(String xmlName) {
        return new File(layoutDir + xmlName);
    }

    public void exportJava(ProjectFilePaths filePaths, ProjectFileBean activity, eC dataManager) {
        try {
            File out = getJavaFile(activity);
            String key = "java_" + safeKey(activity.getJavaName());
            if (out.exists()) {
                if (readState(key).isEmpty()) {
                    writeState(key, String.valueOf(out.lastModified()));
                }
                return;
            }
            FileUtil.makeDir(javaDir);
            String source = new a.a.a.ActivityCodeGenerator(filePaths.N, activity, dataManager)
                    .generateCode(false, scId);
            FileUtil.writeFile(out.getAbsolutePath(), source);
            writeState(key, String.valueOf(out.lastModified()));
        } catch (Exception ignored) {
        }
    }

    public void exportLayout(ProjectFilePaths filePaths, ProjectFileBean layout, eC dataManager) {
        try {
            File out = getLayoutFile(layout.getXmlName());
            String key = "layout_" + safeKey(layout.getXmlName());
            FileUtil.makeDir(layoutDir);
            LayoutXmlGenerator ox = new LayoutXmlGenerator(filePaths.N, layout);
            ox.a(eC.a(dataManager.d(layout.getXmlName())), dataManager.h(layout.getXmlName()));
            String xml = ox.b();
            if (out.exists()) {
                String last = readState(key);
                String now = String.valueOf(out.lastModified());
                if (last.isEmpty()) {
                    // First time seeing this file: don't overwrite unknown external content.
                    writeState(key, now);
                    return;
                }
                if (!now.equals(last)) {
                    // Externally modified; don't overwrite (will be imported on resume).
                    return;
                }
                // Not externally modified; refresh exported content from internal state.
                String existing = FileUtil.readFile(out.getAbsolutePath());
                if (xml.equals(existing)) return;
            }
            FileUtil.writeFile(out.getAbsolutePath(), xml);
            writeState(key, String.valueOf(out.lastModified()));
        } catch (Exception ignored) {
        }
    }

    public void exportAll(ProjectFilePaths filePaths, hC fileManager, eC dataManager) {
        try {
            for (ProjectFileBean activity : fileManager.b()) {
                exportJava(filePaths, activity, dataManager);
                exportLayout(filePaths, activity, dataManager);
            }
            for (ProjectFileBean custom : fileManager.c()) {
                exportLayout(filePaths, custom, dataManager);
            }
        } catch (Exception ignored) {
        }
    }

    public boolean syncLayoutIfChanged(String xmlName) {
        try {
            File file = getLayoutFile(xmlName);
            if (!file.exists()) return false;
            String key = "layout_" + safeKey(xmlName);
            String last = readState(key);
            String now = String.valueOf(file.lastModified());
            if (now.equals(last)) return false;

            String content = FileUtil.readFile(file.getAbsolutePath());
            if (content == null || content.trim().isEmpty()) return false;

            ViewBeanParser parser = new ViewBeanParser(content);
            parser.setSkipRoot(true);
            ArrayList<ViewBean> parsed = parser.parse();
            if (parsed.isEmpty() && !looksLikeEmptyLayout(content)) {
                return false;
            }
            eC dataManager = DataManagerProvider.a(scId);
            ArrayList<ViewBean> old = dataManager.d(xmlName);
            HistoryViewBean bean = new HistoryViewBean();
            bean.actionOverride(parsed, old);
            ViewHistoryManager cc = ViewHistoryManager.c(scId);
            if (cc.c == null || !cc.c.containsKey(xmlName)) {
                cc.e(xmlName);
            }
            cc.a(xmlName);
            cc.a(xmlName, bean);
            dataManager.c.put(xmlName, parsed);
            DataManagerProvider.b(scId); // ensure loaded
            // persist view data
            dataManager.k();
            writeState(key, now);
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    public boolean hasJavaChanged(ProjectFileBean activity) {
        try {
            File file = getJavaFile(activity);
            if (!file.exists()) return false;
            String key = "java_" + safeKey(activity.getJavaName());
            String last = readState(key);
            return !String.valueOf(file.lastModified()).equals(last);
        } catch (Exception e) {
            return false;
        }
    }

    public void markJavaSynced(ProjectFileBean activity) {
        File file = getJavaFile(activity);
        if (file.exists()) {
            writeState("java_" + safeKey(activity.getJavaName()), String.valueOf(file.lastModified()));
        }
    }

    public boolean syncJavaIfChanged(ProjectFileBean activity) {
        if (!hasJavaChanged(activity)) return false;
        markJavaSynced(activity);
        return true;
    }

    public void markLayoutSynced(String xmlName) {
        File file = getLayoutFile(xmlName);
        if (file.exists()) {
            writeState("layout_" + safeKey(xmlName), String.valueOf(file.lastModified()));
        }
    }

    private boolean looksLikeEmptyLayout(String content) {
        String s = content.replaceAll("\\s+", "");
        return !s.contains("android:id=") && s.contains("</");
    }

    private String safeKey(String name) {
        return name.replace(File.separatorChar, '_').replace('/', '_').replace('\\', '_');
    }

    private void writeState(String key, String value) {
        try {
            FileUtil.makeDir(stateDir);
            FileUtil.writeFile(stateDir + key + ".txt", value == null ? "" : value);
        } catch (Exception ignored) {
        }
    }

    private String readState(String key) {
        try {
            File f = new File(stateDir + key + ".txt");
            if (!f.exists()) return "";
            String v = FileUtil.readFile(f.getAbsolutePath());
            return v == null ? "" : v.trim();
        } catch (Exception e) {
            return "";
        }
    }
}
