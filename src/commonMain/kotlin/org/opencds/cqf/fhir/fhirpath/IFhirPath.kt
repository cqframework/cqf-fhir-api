package org.opencds.cqf.fhir.fhirpath

import org.opencds.cqf.fhir.instance.model.api.IBase

expect interface IFhirPath

/** Evaluates [path] against [input] and returns the first result, or null if there is none. */
expect fun IFhirPath.evaluateFirst(input: IBase?, path: String): IBase?

/** Evaluates [path] against [input] and returns all results. */
expect fun IFhirPath.evaluate(input: IBase?, path: String): List<IBase>
