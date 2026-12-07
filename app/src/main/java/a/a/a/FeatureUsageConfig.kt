package a.a.a

import android.content.Context

class FeatureUsageConfig(context: Context) {
    @JvmField
    var a: SharedPrefsStore = SharedPrefsStore(context, "U1")

    @JvmField
    var b: Int = a.d("U1I0")

    @JvmField
    var c: Int = (if (b > 3) 3 else b) * 20
}
