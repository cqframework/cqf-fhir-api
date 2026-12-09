package org.opencds.cqf.fhir.model.primitive

expect open class IdDt {
    constructor(value: String)

    fun withResourceType(resourceType: String): IdDt

    fun getValue(): String?
}
