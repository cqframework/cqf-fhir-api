package org.opencds.cqf.fhir.repository

import org.opencds.cqf.fhir.context.FhirContext
import org.opencds.cqf.fhir.instance.model.api.IBaseResource
import org.opencds.cqf.fhir.model.api.IQueryParameterType

actual interface IRepository {
    actual fun fhirContext(): FhirContext

    /**
     * Searches for resources of [resourceType].
     *
     * Each [searchParameters] entry maps a parameter name to a list of ANDed conditions; each
     * condition is a list of ORed values.
     */
    fun searchResources(
        resourceType: String,
        searchParameters: Map<String, List<List<IQueryParameterType?>>>,
        headers: Map<String?, String?>?,
    ): Iterable<IBaseResource>
}
