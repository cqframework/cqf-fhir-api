package org.opencds.cqf.fhir.rest.server.exceptions

actual open class InternalErrorException actual constructor(message: String?) :
    RuntimeException(message)
