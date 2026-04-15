// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;

public final class DeserializedClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements DeserializedCallableMemberDescriptor
{
    @NotNull
    private CoroutinesCompatibilityMode coroutinesExperimentalCompatibilityMode;
    @NotNull
    private final ProtoBuf.Constructor proto;
    @NotNull
    private final NameResolver nameResolver;
    @NotNull
    private final TypeTable typeTable;
    @NotNull
    private final VersionRequirementTable versionRequirementTable;
    @Nullable
    private final DeserializedContainerSource containerSource;
    
    @NotNull
    public CoroutinesCompatibilityMode getCoroutinesExperimentalCompatibilityMode() {
        return this.coroutinesExperimentalCompatibilityMode;
    }
    
    public void setCoroutinesExperimentalCompatibilityMode$deserialization(@NotNull final CoroutinesCompatibilityMode <set-?>) {
        Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
        this.coroutinesExperimentalCompatibilityMode = <set-?>;
    }
    
    @NotNull
    @Override
    protected DeserializedClassConstructorDescriptor createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        Intrinsics.checkParameterIsNotNull(newOwner, "newOwner");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(source, "source");
        final DeserializedClassConstructorDescriptor it = new DeserializedClassConstructorDescriptor((ClassDescriptor)newOwner, (ConstructorDescriptor)original, annotations, this.isPrimary, kind, this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource(), source);
        final int n = 0;
        it.setCoroutinesExperimentalCompatibilityMode$deserialization(this.getCoroutinesExperimentalCompatibilityMode());
        return it;
    }
    
    @Override
    public boolean isExternal() {
        return false;
    }
    
    @Override
    public boolean isInline() {
        return false;
    }
    
    @Override
    public boolean isTailrec() {
        return false;
    }
    
    @Override
    public boolean isSuspend() {
        return false;
    }
    
    @NotNull
    @Override
    public ProtoBuf.Constructor getProto() {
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
    
    public DeserializedClassConstructorDescriptor(@NotNull final ClassDescriptor containingDeclaration, @Nullable final ConstructorDescriptor original, @NotNull final Annotations annotations, final boolean isPrimary, @NotNull final Kind kind, @NotNull final ProtoBuf.Constructor proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @NotNull final VersionRequirementTable versionRequirementTable, @Nullable final DeserializedContainerSource containerSource, @Nullable final SourceElement source) {
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        Intrinsics.checkParameterIsNotNull(versionRequirementTable, "versionRequirementTable");
        SourceElement no_SOURCE = source;
        if (source == null) {
            no_SOURCE = SourceElement.NO_SOURCE;
        }
        super(containingDeclaration, original, annotations, isPrimary, kind, no_SOURCE);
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
