// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;

public final class DeserializedPropertyDescriptor extends PropertyDescriptorImpl implements DeserializedCallableMemberDescriptor
{
    @NotNull
    private CoroutinesCompatibilityMode coroutinesExperimentalCompatibilityMode;
    @NotNull
    private final ProtoBuf.Property proto;
    @NotNull
    private final NameResolver nameResolver;
    @NotNull
    private final TypeTable typeTable;
    @NotNull
    private final VersionRequirementTable versionRequirementTable;
    @Nullable
    private final DeserializedContainerSource containerSource;
    
    public final void initialize(@Nullable final PropertyGetterDescriptorImpl getter, @Nullable final PropertySetterDescriptor setter, @Nullable final FieldDescriptor backingField, @Nullable final FieldDescriptor delegateField, @NotNull final CoroutinesCompatibilityMode isExperimentalCoroutineInReleaseEnvironment) {
        Intrinsics.checkParameterIsNotNull(isExperimentalCoroutineInReleaseEnvironment, "isExperimentalCoroutineInReleaseEnvironment");
        super.initialize(getter, setter, backingField, delegateField);
        final Unit it = Unit.INSTANCE;
        final int n = 0;
        this.coroutinesExperimentalCompatibilityMode = isExperimentalCoroutineInReleaseEnvironment;
    }
    
    @NotNull
    @Override
    protected PropertyDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @NotNull final Modality newModality, @NotNull final Visibility newVisibility, @Nullable final PropertyDescriptor original, @NotNull final Kind kind, @NotNull final Name newName) {
        Intrinsics.checkParameterIsNotNull(newOwner, "newOwner");
        Intrinsics.checkParameterIsNotNull(newModality, "newModality");
        Intrinsics.checkParameterIsNotNull(newVisibility, "newVisibility");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(newName, "newName");
        return new DeserializedPropertyDescriptor(newOwner, original, this.getAnnotations(), newModality, newVisibility, this.isVar(), newName, kind, this.isLateInit(), this.isConst(), this.isExternal(), this.isDelegated(), this.isExpect(), this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource());
    }
    
    @Override
    public boolean isExternal() {
        final Boolean value = Flags.IS_EXTERNAL_PROPERTY.get(this.getProto().getFlags());
        Intrinsics.checkExpressionValueIsNotNull(value, "Flags.IS_EXTERNAL_PROPERTY.get(proto.flags)");
        return value;
    }
    
    @NotNull
    @Override
    public ProtoBuf.Property getProto() {
        return this.proto;
    }
    
    @NotNull
    @Override
    public NameResolver getNameResolver() {
        return this.nameResolver;
    }
    
    @NotNull
    @Override
    public TypeTable getTypeTable() {
        return this.typeTable;
    }
    
    @NotNull
    @Override
    public VersionRequirementTable getVersionRequirementTable() {
        return this.versionRequirementTable;
    }
    
    @Nullable
    public DeserializedContainerSource getContainerSource() {
        return this.containerSource;
    }
    
    public DeserializedPropertyDescriptor(@NotNull final DeclarationDescriptor containingDeclaration, @Nullable final PropertyDescriptor original, @NotNull final Annotations annotations, @NotNull final Modality modality, @NotNull final Visibility visibility, final boolean isVar, @NotNull final Name name, @NotNull final Kind kind, final boolean isLateInit, final boolean isConst, final boolean isExternal, final boolean isDelegated, final boolean isExpect, @NotNull final ProtoBuf.Property proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @NotNull final VersionRequirementTable versionRequirementTable, @Nullable final DeserializedContainerSource containerSource) {
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(modality, "modality");
        Intrinsics.checkParameterIsNotNull(visibility, "visibility");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        Intrinsics.checkParameterIsNotNull(versionRequirementTable, "versionRequirementTable");
        super(containingDeclaration, original, annotations, modality, visibility, isVar, name, kind, SourceElement.NO_SOURCE, isLateInit, isConst, isExpect, false, isExternal, isDelegated);
        this.proto = proto;
        this.nameResolver = nameResolver;
        this.typeTable = typeTable;
        this.versionRequirementTable = versionRequirementTable;
        this.containerSource = containerSource;
        this.coroutinesExperimentalCompatibilityMode = CoroutinesCompatibilityMode.COMPATIBLE;
    }
    
    @NotNull
    @Override
    public List<VersionRequirement> getVersionRequirements() {
        return DefaultImpls.getVersionRequirements(this);
    }
}
