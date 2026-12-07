package a.a.a

import java.util.ArrayList

class CollectionException(str: String?) : Exception(str) {
    @JvmField
    var a: ArrayList<String>? = null

    fun a(): ArrayList<String>? = a

    fun a(list: ArrayList<String>?) {
        a = list
    }
}
