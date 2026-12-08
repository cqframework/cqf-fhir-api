package org.opencds.cqf.fhir.util

import org.opencds.cqf.fhir.instance.model.api.IBase
import org.opencds.cqf.fhir.instance.model.api.IBaseExtension

/** Corresponds to HAPI's `ExtensionUtil`. */
expect object ExtensionUtil {
    fun getExtensionByUrl(base: IBase, url: String): IBaseExtension<*, *>?
}
