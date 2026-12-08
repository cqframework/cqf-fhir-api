package org.opencds.cqf.fhir.rest.server.exceptions

expect open class InternalErrorException : RuntimeException {
    constructor(message: String?)
}
