package a.a.a

import com.besome.sketch.beans.ProjectLibraryBean

interface AdMobStepView {
    fun a(projectLibraryBean: ProjectLibraryBean)

    fun getDocUrl(): String

    fun isValid(): Boolean

    fun setData(projectLibraryBean: ProjectLibraryBean)
}
