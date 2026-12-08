package org.opencds.cqf.fhir.repository

import org.opencds.cqf.fhir.context.FhirContext

actual interface IRepository {
    actual fun fhirContext(): FhirContext
}
