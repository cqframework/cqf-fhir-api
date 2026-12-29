package org.opencds.cqf.fhir.rest.param

import org.opencds.cqf.fhir.model.api.IQueryParameterType

actual enum class ParamPrefixEnum {
    GREATERTHAN_OR_EQUALS,
    LESSTHAN_OR_EQUALS,
}

actual enum class TokenParamModifier {
    IN
}

actual open class UriParam actual constructor(val value: String) : IQueryParameterType

actual open class StringParam actual constructor(val value: String) : IQueryParameterType

actual open class ReferenceParam actual constructor(val value: String) : IQueryParameterType

actual open class TokenParam : IQueryParameterType {
    var system: String? = null
        private set

    private var value: String? = null

    var modifier: TokenParamModifier? = null
        private set

    actual constructor()

    actual constructor(value: String) {
        this.value = value
    }

    actual constructor(system: String?, value: String?) {
        this.system = system
        this.value = value
    }

    actual fun setModifier(modifier: TokenParamModifier): TokenParam {
        this.modifier = modifier
        return this
    }

    actual fun getValue(): String? = value

    actual fun setValue(value: String?): TokenParam {
        this.value = value
        return this
    }
}

actual open class DateParam actual constructor(val prefix: ParamPrefixEnum, val value: String) :
    IQueryParameterType

actual open class CompositeParam<A : IQueryParameterType, B : IQueryParameterType>
actual constructor(val left: A, val right: B) : IQueryParameterType
