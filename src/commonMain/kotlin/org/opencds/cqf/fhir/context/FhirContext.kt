package org.opencds.cqf.fhir.context

expect interface IFhirVersion {
    fun getVersion(): FhirVersionEnum
}

expect open class FhirContext {
    open fun getVersion(): IFhirVersion
}

expect open class RuntimeSearchParam {
    open fun getName(): String
}
