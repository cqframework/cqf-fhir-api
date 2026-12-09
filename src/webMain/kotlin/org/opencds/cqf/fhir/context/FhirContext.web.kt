package org.opencds.cqf.fhir.context

actual interface IFhirVersion {
    actual fun getVersion(): FhirVersionEnum
}

actual open class FhirContext {
    actual open fun getVersion(): IFhirVersion = TODO()
}

actual open class RuntimeSearchParam {
    actual open fun getName(): String = TODO()
}
