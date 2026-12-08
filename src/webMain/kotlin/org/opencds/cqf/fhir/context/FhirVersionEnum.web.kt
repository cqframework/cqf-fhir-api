package org.opencds.cqf.fhir.context

actual enum class FhirVersionEnum {
    DSTU2,
    DSTU2_HL7ORG,
    DSTU2_1,
    DSTU3,
    R4,
    R4B,
    R5;

    actual fun isOlderThan(other: FhirVersionEnum): Boolean = ordinal < other.ordinal
}
