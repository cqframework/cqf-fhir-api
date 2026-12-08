package org.opencds.cqf.fhir.util

import org.opencds.cqf.fhir.instance.model.api.IBase
import org.opencds.cqf.fhir.instance.model.api.IBaseExtension

actual object ExtensionUtil {
    actual fun getExtensionByUrl(base: IBase, url: String): IBaseExtension<*, *>? =
        ca.uhn.fhir.util.ExtensionUtil.getExtensionByUrl(base, url)
}
