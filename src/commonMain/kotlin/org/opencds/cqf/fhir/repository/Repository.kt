package org.opencds.cqf.fhir.repository

import org.opencds.cqf.fhir.context.FhirContext

/** Scopes a repository request to a FHIR compartment, e.g. `Patient/123`. */
const val FHIR_COMPARTMENT_HEADER: String = "X-FHIR-Compartment"

expect interface IRepository {
    fun fhirContext(): FhirContext
}
