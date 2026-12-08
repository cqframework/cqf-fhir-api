package org.opencds.cqf.fhir.fhirpath

import org.opencds.cqf.fhir.instance.model.api.IBase

/** Implement this interface to provide a FHIRPath engine on web platforms. */
actual interface IFhirPath {
    fun evaluateBases(input: IBase?, path: String): List<IBase>
}

actual fun IFhirPath.evaluateFirst(input: IBase?, path: String): IBase? =
    evaluateBases(input, path).firstOrNull()

actual fun IFhirPath.evaluate(input: IBase?, path: String): List<IBase> = evaluateBases(input, path)
