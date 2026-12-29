package org.opencds.cqf.fhir.rest.param

import org.opencds.cqf.fhir.model.api.IQueryParameterType

/*
 * HAPI search parameter classes.
 */

expect enum class ParamPrefixEnum {
    GREATERTHAN_OR_EQUALS,
    LESSTHAN_OR_EQUALS,
}

expect enum class TokenParamModifier {
    IN
}

expect open class UriParam : IQueryParameterType {
    constructor(value: String)
}

expect open class StringParam : IQueryParameterType {
    constructor(value: String)
}

expect open class ReferenceParam : IQueryParameterType {
    constructor(value: String)
}

expect open class TokenParam : IQueryParameterType {
    constructor()

    constructor(value: String)

    constructor(system: String?, value: String?)

    fun setModifier(modifier: TokenParamModifier): TokenParam

    fun setValue(value: String?): TokenParam

    fun getValue(): String?
}

expect open class DateParam : IQueryParameterType {
    constructor(prefix: ParamPrefixEnum, value: String)
}

expect open class CompositeParam<A : IQueryParameterType, B : IQueryParameterType> :
    IQueryParameterType {
    constructor(left: A, right: B)
}
