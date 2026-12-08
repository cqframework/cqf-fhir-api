package org.opencds.cqf.fhir.fhirpath

import org.opencds.cqf.fhir.instance.model.api.IBase

actual typealias IFhirPath = ca.uhn.fhir.fhirpath.IFhirPath

actual fun IFhirPath.evaluateFirst(input: IBase?, path: String): IBase? =
    evaluateFirst(input, path, IBase::class.java).orElse(null)

actual fun IFhirPath.evaluate(input: IBase?, path: String): List<IBase> =
    evaluate(input, path, IBase::class.java)
