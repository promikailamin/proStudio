package pro.sketchware.utility;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

import java.util.HashMap;

import a.a.a.SharedPrefsStore;
import a.a.a.ToastUtil;
import a.a.a.ProjectListManager;
import a.a.a.FileHelper;
import a.a.a.wq;
import a.a.a.MapUtils;
import com.besome.sketch.help.StorageConstants;
import mod.hey.studios.util.Helper;
import mod.jbk.build.BuiltInLibraries;
import pro.sketchware.R;
import pro.sketchware.activities.main.activities.MainActivity;

public class DataResetter {
    public static void a(Context context, boolean resetOnlySettings) {
        new SharedPrefsStore(context, "P2").a();
        new SharedPrefsStore(context, "P3").a();
        new SharedPrefsStore(context, "P1").a();
        new SharedPrefsStore(context, "P12").a();
        new SharedPrefsStore(context, StorageConstants.NAME).a();
        new SharedPrefsStore(context, "P99").a();
        new SharedPrefsStore(context, "P25").a();
        new SharedPrefsStore(context, "P26").a();
        new SharedPrefsStore(context, "P16").a("P16I0");

        FileHelper oBVar = new FileHelper();
        oBVar.b(wq.r());
        oBVar.b(BuiltInLibraries.EXTRACTED_COMPILE_ASSETS_PATH.getAbsolutePath());

        if (!resetOnlySettings) {
            oBVar.b(wq.q());
            oBVar.b(wq.s());

            for (HashMap<String, Object> project : ProjectListManager.a()) {
                String sc_id = MapUtils.c(project, "sc_id");
                new SharedPrefsStore(context, "D01_" + sc_id).a();
                new SharedPrefsStore(context, "D02_" + sc_id).a();
                new SharedPrefsStore(context, "D03_" + sc_id).a();
                new SharedPrefsStore(context, "D04_" + sc_id).a();
                new SharedPrefsStore(context, "D05_" + sc_id).a();
            }
            new SharedPrefsStore(context, "P15").a();
        }

        ToastUtil.a(context, Helper.getResString(R.string.program_information_reset_system_complete_initialize), ToastUtil.TOAST_NORMAL).show();
        ProjectListManager.a(context, true);

        Intent intent = new Intent(context, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        Activity activity = (Activity) context;
        activity.startActivity(intent);
        activity.finishAffinity();
    }
}
