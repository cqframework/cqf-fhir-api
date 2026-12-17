package org.opencds.cqf.fhir.instance.model.api

actual interface IBase {
    actual open fun fhirType(): String = TODO()
}

actual interface IBaseDatatype : IBase

actual interface ICompositeType : IBaseDatatype

actual interface IPrimitiveType<T> : IBaseDatatype {
    actual fun getValue(): T?

    actual fun getValueAsString(): String?

    actual fun hasValue(): Boolean
}

actual interface IIdType : IPrimitiveType<String> {
    actual fun getIdPart(): String?
}

actual interface IBaseCoding : IBase

actual interface IBaseBackboneElement : IBase

actual interface IBaseOperationOutcome : IBase

actual interface IBaseReference : ICompositeType {
    actual fun getReferenceElement(): IIdType
}

actual interface IBaseMetaType : ICompositeType {
    actual fun getProfile(): List<IPrimitiveType<String>>
}

actual interface IBaseResource : IBase {
    actual fun getMeta(): IBaseMetaType
}

actual interface IBaseBundle : IBaseResource

actual interface IBaseExtension<T, U> : ICompositeType {
    actual fun getValue(): IBaseDatatype?

    actual fun getUrl(): String?
}

actual interface IBaseParameters : IBaseResource

interface IBaseHasExtensions {
    fun getExtension(): List<IBaseExtension<*, *>>
}
