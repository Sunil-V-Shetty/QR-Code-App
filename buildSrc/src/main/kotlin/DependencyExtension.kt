import org.gradle.api.artifacts.dsl.DependencyHandler
import org.gradle.api.artifacts.ExternalModuleDependency

object DependencyExtension {
    @JvmStatic
    fun androidX(target: DependencyHandler) {
        target.add("implementation", Dependencies.appcompat)
        target.add("implementation", Dependencies.constraintLayout)
        target.add("implementation", Dependencies.navigationFragment)
        target.add("implementation", Dependencies.navigationUi)
        target.add("implementation", Dependencies.legacySupportV4)
        target.add("implementation", Dependencies.annotation)
        target.add("implementation", Dependencies.preference)
        target.add("implementation", Dependencies.coordinatorLayout)
        target.add("implementation", Dependencies.material)
    }

    @JvmStatic
    fun cameraX(target: DependencyHandler) {
        target.add("implementation", Dependencies.camera2)
        target.add("implementation", Dependencies.cameraLifecycle)
        target.add("implementation", Dependencies.cameraView)
    }

    @JvmStatic
    fun qrAndStorage(target: DependencyHandler) {
        target.add("implementation", Dependencies.mlKitBarcodeScanning)
        target.add("implementation", Dependencies.roomRuntime)
        target.add("annotationProcessor", Dependencies.roomCompiler)
        target.add("implementation", Dependencies.moshi)
        target.add("implementation", Dependencies.zxingCore)
        target.add("implementation", Dependencies.colorPickerView)
        val ezVCard = target.add("implementation", Dependencies.ezVCard) as ExternalModuleDependency
        // The app writes plain-text vCards; FreeMarker only backs ez-vcard's optional HTML writer.
        ezVCard.exclude(mapOf("group" to "org.freemarker", "module" to "freemarker"))
        target.add("implementation", Dependencies.materialIntro)
    }

    @JvmStatic
    fun debugTools(target: DependencyHandler) {
        target.add("debugImplementation", Dependencies.leakCanary)
    }
}
