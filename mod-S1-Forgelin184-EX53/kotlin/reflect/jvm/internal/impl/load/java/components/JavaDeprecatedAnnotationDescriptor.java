// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.KProperty;

public final class JavaDeprecatedAnnotationDescriptor extends JavaAnnotationDescriptor
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final NotNullLazyValue allValueArguments$delegate;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(JavaDeprecatedAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;")) };
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return StorageKt.getValue((NotNullLazyValue<? extends Map<Name, ConstantValue<?>>>)this.allValueArguments$delegate, (Object)this, (KProperty<?>)JavaDeprecatedAnnotationDescriptor.$$delegatedProperties[0]);
    }
    
    public JavaDeprecatedAnnotationDescriptor(@Nullable final JavaAnnotation annotation, @NotNull final LazyJavaResolverContext c) {
        Intrinsics.checkParameterIsNotNull(c, "c");
        final FqName deprecated = KotlinBuiltIns.FQ_NAMES.deprecated;
        Intrinsics.checkExpressionValueIsNotNull(deprecated, "KotlinBuiltIns.FQ_NAMES.deprecated");
        super(c, annotation, deprecated);
        this.allValueArguments$delegate = c.getStorageManager().createLazyValue((Function0<?>)JavaDeprecatedAnnotationDescriptor$allValueArguments.JavaDeprecatedAnnotationDescriptor$allValueArguments$2.INSTANCE);
    }
}
