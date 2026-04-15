// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;

public final class DeserializedTypeAliasDescriptor extends AbstractTypeAliasDescriptor implements DeserializedMemberDescriptor
{
    @NotNull
    private Collection<? extends TypeAliasConstructorDescriptor> constructors;
    @NotNull
    private SimpleType underlyingType;
    @NotNull
    private SimpleType expandedType;
    private List<? extends TypeParameterDescriptor> typeConstructorParameters;
    private SimpleType defaultTypeImpl;
    @NotNull
    private CoroutinesCompatibilityMode coroutinesExperimentalCompatibilityMode;
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final ProtoBuf.TypeAlias proto;
    @NotNull
    private final NameResolver nameResolver;
    @NotNull
    private final TypeTable typeTable;
    @NotNull
    private final VersionRequirementTable versionRequirementTable;
    @Nullable
    private final DeserializedContainerSource containerSource;
    
    @NotNull
    @Override
    public SimpleType getUnderlyingType() {
        final SimpleType underlyingType = this.underlyingType;
        if (underlyingType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("underlyingType");
        }
        return underlyingType;
    }
    
    @NotNull
    @Override
    public SimpleType getExpandedType() {
        final SimpleType expandedType = this.expandedType;
        if (expandedType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandedType");
        }
        return expandedType;
    }
    
    @NotNull
    public CoroutinesCompatibilityMode getCoroutinesExperimentalCompatibilityMode() {
        return this.coroutinesExperimentalCompatibilityMode;
    }
    
    public final void initialize(@NotNull final List<? extends TypeParameterDescriptor> declaredTypeParameters, @NotNull final SimpleType underlyingType, @NotNull final SimpleType expandedType, @NotNull final CoroutinesCompatibilityMode isExperimentalCoroutineInReleaseEnvironment) {
        Intrinsics.checkParameterIsNotNull(declaredTypeParameters, "declaredTypeParameters");
        Intrinsics.checkParameterIsNotNull(underlyingType, "underlyingType");
        Intrinsics.checkParameterIsNotNull(expandedType, "expandedType");
        Intrinsics.checkParameterIsNotNull(isExperimentalCoroutineInReleaseEnvironment, "isExperimentalCoroutineInReleaseEnvironment");
        this.initialize(declaredTypeParameters);
        this.underlyingType = underlyingType;
        this.expandedType = expandedType;
        this.typeConstructorParameters = TypeParameterUtilsKt.computeConstructorTypeParameters(this);
        this.defaultTypeImpl = this.computeDefaultType();
        this.constructors = this.getTypeAliasConstructors();
        this.coroutinesExperimentalCompatibilityMode = isExperimentalCoroutineInReleaseEnvironment;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getClassDescriptor() {
        ClassDescriptor classDescriptor;
        if (KotlinTypeKt.isError(this.getExpandedType())) {
            classDescriptor = null;
        }
        else {
            ClassifierDescriptor declarationDescriptor;
            if (!((declarationDescriptor = this.getExpandedType().getConstructor().getDeclarationDescriptor()) instanceof ClassDescriptor)) {
                declarationDescriptor = null;
            }
            classDescriptor = (ClassDescriptor)declarationDescriptor;
        }
        return classDescriptor;
    }
    
    @NotNull
    @Override
    public SimpleType getDefaultType() {
        final SimpleType defaultTypeImpl = this.defaultTypeImpl;
        if (defaultTypeImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("defaultTypeImpl");
        }
        return defaultTypeImpl;
    }
    
    @NotNull
    @Override
    public TypeAliasDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        Intrinsics.checkParameterIsNotNull(substitutor, "substitutor");
        if (substitutor.isEmpty()) {
            return this;
        }
        final StorageManager storageManager = this.getStorageManager();
        final DeclarationDescriptor containingDeclaration = this.getContainingDeclaration();
        Intrinsics.checkExpressionValueIsNotNull(containingDeclaration, "containingDeclaration");
        final Annotations annotations = this.getAnnotations();
        Intrinsics.checkExpressionValueIsNotNull(annotations, "annotations");
        final Name name = this.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "name");
        final DeserializedTypeAliasDescriptor deserializedTypeAliasDescriptor;
        final DeserializedTypeAliasDescriptor substituted = deserializedTypeAliasDescriptor = new DeserializedTypeAliasDescriptor(storageManager, containingDeclaration, annotations, name, this.getVisibility(), this.getProto(), this.getNameResolver(), this.getTypeTable(), this.getVersionRequirementTable(), this.getContainerSource());
        final List<TypeParameterDescriptor> declaredTypeParameters = this.getDeclaredTypeParameters();
        final KotlinType safeSubstitute = substitutor.safeSubstitute(this.getUnderlyingType(), Variance.INVARIANT);
        Intrinsics.checkExpressionValueIsNotNull(safeSubstitute, "substitutor.safeSubstitu\u2026Type, Variance.INVARIANT)");
        final SimpleType simpleType = TypeSubstitutionKt.asSimpleType(safeSubstitute);
        final KotlinType safeSubstitute2 = substitutor.safeSubstitute(this.getExpandedType(), Variance.INVARIANT);
        Intrinsics.checkExpressionValueIsNotNull(safeSubstitute2, "substitutor.safeSubstitu\u2026Type, Variance.INVARIANT)");
        deserializedTypeAliasDescriptor.initialize(declaredTypeParameters, simpleType, TypeSubstitutionKt.asSimpleType(safeSubstitute2), this.getCoroutinesExperimentalCompatibilityMode());
        return substituted;
    }
    
    @NotNull
    @Override
    protected List<TypeParameterDescriptor> getTypeConstructorTypeParameters() {
        final List<? extends TypeParameterDescriptor> typeConstructorParameters = this.typeConstructorParameters;
        if (typeConstructorParameters == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeConstructorParameters");
        }
        return (List<TypeParameterDescriptor>)typeConstructorParameters;
    }
    
    @NotNull
    @Override
    protected StorageManager getStorageManager() {
        return this.storageManager;
    }
    
    @NotNull
    @Override
    public ProtoBuf.TypeAlias getProto() {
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
    
    public DeserializedTypeAliasDescriptor(@NotNull final StorageManager storageManager, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final Visibility visibility, @NotNull final ProtoBuf.TypeAlias proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, @NotNull final VersionRequirementTable versionRequirementTable, @Nullable final DeserializedContainerSource containerSource) {
        Intrinsics.checkParameterIsNotNull(storageManager, "storageManager");
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(visibility, "visibility");
        Intrinsics.checkParameterIsNotNull(proto, "proto");
        Intrinsics.checkParameterIsNotNull(nameResolver, "nameResolver");
        Intrinsics.checkParameterIsNotNull(typeTable, "typeTable");
        Intrinsics.checkParameterIsNotNull(versionRequirementTable, "versionRequirementTable");
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        Intrinsics.checkExpressionValueIsNotNull(no_SOURCE, "SourceElement.NO_SOURCE");
        super(containingDeclaration, annotations, name, no_SOURCE, visibility);
        this.storageManager = storageManager;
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
