// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import java.util.Map;

public final class LazyJavaTypeParameterResolver implements TypeParameterResolver
{
    private final Map<JavaTypeParameter, Integer> typeParameters;
    private final MemoizedFunctionToNullable<JavaTypeParameter, LazyJavaTypeParameterDescriptor> resolve;
    private final LazyJavaResolverContext c;
    private final DeclarationDescriptor containingDeclaration;
    private final int typeParametersIndexOffset;
    
    @Nullable
    @Override
    public TypeParameterDescriptor resolveTypeParameter(@NotNull final JavaTypeParameter javaTypeParameter) {
        Intrinsics.checkParameterIsNotNull(javaTypeParameter, "javaTypeParameter");
        final LazyJavaTypeParameterDescriptor lazyJavaTypeParameterDescriptor = this.resolve.invoke(javaTypeParameter);
        return (lazyJavaTypeParameterDescriptor != null) ? lazyJavaTypeParameterDescriptor : this.c.getTypeParameterResolver().resolveTypeParameter(javaTypeParameter);
    }
    
    public LazyJavaTypeParameterResolver(@NotNull final LazyJavaResolverContext c, @NotNull final DeclarationDescriptor containingDeclaration, @NotNull final JavaTypeParameterListOwner typeParameterOwner, final int typeParametersIndexOffset) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        Intrinsics.checkParameterIsNotNull(containingDeclaration, "containingDeclaration");
        Intrinsics.checkParameterIsNotNull(typeParameterOwner, "typeParameterOwner");
        this.c = c;
        this.containingDeclaration = containingDeclaration;
        this.typeParametersIndexOffset = typeParametersIndexOffset;
        this.typeParameters = CollectionsKt.mapToIndex((Iterable<? extends JavaTypeParameter>)typeParameterOwner.getTypeParameters());
        this.resolve = this.c.getStorageManager().createMemoizedFunctionWithNullableValues((Function1<? super JavaTypeParameter, ? extends LazyJavaTypeParameterDescriptor>)new LazyJavaTypeParameterResolver$resolve.LazyJavaTypeParameterResolver$resolve$1(this));
    }
}
