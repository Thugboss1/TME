// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import org.jetbrains.annotations.Nullable;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

public final class LazyJavaResolverContext
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @Nullable
    private final Lazy defaultTypeQualifiers$delegate;
    @NotNull
    private final JavaTypeResolver typeResolver;
    @NotNull
    private final JavaResolverComponents components;
    @NotNull
    private final TypeParameterResolver typeParameterResolver;
    @NotNull
    private final Lazy<JavaTypeQualifiersByElementType> delegateForDefaultTypeQualifiers;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LazyJavaResolverContext.class), "defaultTypeQualifiers", "getDefaultTypeQualifiers()Lorg/jetbrains/kotlin/load/java/lazy/JavaTypeQualifiersByElementType;")) };
    }
    
    @Nullable
    public final JavaTypeQualifiersByElementType getDefaultTypeQualifiers() {
        final Lazy defaultTypeQualifiers$delegate = this.defaultTypeQualifiers$delegate;
        final KProperty kProperty = LazyJavaResolverContext.$$delegatedProperties[0];
        return (JavaTypeQualifiersByElementType)defaultTypeQualifiers$delegate.getValue();
    }
    
    @NotNull
    public final JavaTypeResolver getTypeResolver() {
        return this.typeResolver;
    }
    
    @NotNull
    public final StorageManager getStorageManager() {
        return this.components.getStorageManager();
    }
    
    @NotNull
    public final ModuleDescriptor getModule() {
        return this.components.getModule();
    }
    
    @NotNull
    public final JavaResolverComponents getComponents() {
        return this.components;
    }
    
    @NotNull
    public final TypeParameterResolver getTypeParameterResolver() {
        return this.typeParameterResolver;
    }
    
    @NotNull
    public final Lazy<JavaTypeQualifiersByElementType> getDelegateForDefaultTypeQualifiers$descriptors_jvm() {
        return this.delegateForDefaultTypeQualifiers;
    }
    
    public LazyJavaResolverContext(@NotNull final JavaResolverComponents components, @NotNull final TypeParameterResolver typeParameterResolver, @NotNull final Lazy<JavaTypeQualifiersByElementType> delegateForDefaultTypeQualifiers) {
        Intrinsics.checkParameterIsNotNull(components, "components");
        Intrinsics.checkParameterIsNotNull(typeParameterResolver, "typeParameterResolver");
        Intrinsics.checkParameterIsNotNull(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.components = components;
        this.typeParameterResolver = typeParameterResolver;
        this.delegateForDefaultTypeQualifiers = delegateForDefaultTypeQualifiers;
        this.defaultTypeQualifiers$delegate = this.delegateForDefaultTypeQualifiers;
        this.typeResolver = new JavaTypeResolver(this, this.typeParameterResolver);
    }
}
