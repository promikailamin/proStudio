package a.a.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;

import pro.sketchware.R;

@SuppressLint("StaticFieldLeak")
public abstract class BaseAsyncTask extends AsyncTask<Void, String, String> {

    public Context a;

    public BaseAsyncTask(Context var1) {
        a = var1;
    }

    @Override
    protected String doInBackground(Void... params) {
        try {
            if (isCancelled()) {
                return "";
            }
            b();
            return "";
        } catch (Exception e) {
            Log.e("BaseAsyncTask", e.getMessage(), e);
            // the bytecode's lying
            if (e instanceof CompileException) {
                return e.getMessage();
            }
            return a.getString(R.string.common_error_an_error_occurred) + "[" + e.getMessage() + "]";
        }
    }

    public abstract void a();

    public abstract void a(String var1);

    public abstract void b() throws CompileException;

    @Override
    protected void onPostExecute(String result) {
        super.onPostExecute(result);
        if (result.isEmpty()) {
            a();
        } else {
            a(result);
            ToastUtil.b(a, result, 1).show();
        }
    }
}
