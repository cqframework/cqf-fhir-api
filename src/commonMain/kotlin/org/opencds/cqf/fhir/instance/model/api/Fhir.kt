package org.opencds.cqf.fhir.instance.model.api

/*
 * Multiplatform FHIR structures.
 */

expect interface IBase {
    open fun fhirType(): String
}

expect interface IBaseDatatype : IBase

expect interface ICompositeType : IBaseDatatype

expect interface IPrimitiveType<T> : IBaseDatatype {
    fun getValue(): T?

    fun getValueAsString(): String?

    fun hasValue(): Boolean
}

expect interface IIdType : IPrimitiveType<String> {
    fun getIdPart(): String?
}

expect interface IBaseCoding : IBase

expect interface IBaseBackboneElement : IBase

expect interface IBaseOperationOutcome : IBase

expect interface IBaseReference : ICompositeType {
    fun getReferenceElement(): IIdType
}

expect interface IBaseMetaType : ICompositeType {
    fun getProfile(): List<IPrimitiveType<String>>
}

expect interface IBaseResource : IBase {
    fun getMeta(): IBaseMetaType
}

expect interface IBaseBundle : IBaseResource

expect interface IBaseExtension<T, U> : ICompositeType {
    fun getValue(): IBaseDatatype?

    fun getUrl(): String?
}

expect interface IBaseParameters : IBaseResource
