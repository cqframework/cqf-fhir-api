package org.opencds.cqf.fhir.util

import org.opencds.cqf.fhir.instance.model.api.IBase
import org.opencds.cqf.fhir.instance.model.api.IBaseExtension
import org.opencds.cqf.fhir.instance.model.api.IBaseHasExtensions

actual object ExtensionUtil {
    actual fun getExtensionByUrl(base: IBase, url: String): IBaseExtension<*, *>? =
        (base as? IBaseHasExtensions)?.getExtension()?.firstOrNull { it.getUrl() == url }
}
