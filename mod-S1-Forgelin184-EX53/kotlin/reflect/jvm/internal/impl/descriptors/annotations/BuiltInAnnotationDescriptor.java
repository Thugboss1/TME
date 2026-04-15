// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.functions.Function0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.NotNull;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

public final class BuiltInAnnotationDescriptor implements AnnotationDescriptor
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final Lazy type$delegate;
    private final KotlinBuiltIns builtIns;
    @NotNull
    private final FqName fqName;
    @NotNull
    private final Map<Name, ConstantValue<?>> allValueArguments;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BuiltInAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/KotlinType;")) };
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final Lazy type$delegate = this.type$delegate;
        final KProperty kProperty = BuiltInAnnotationDescriptor.$$delegatedProperties[0];
        return (KotlinType)type$delegate.getValue();
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        Intrinsics.checkExpressionValueIsNotNull(no_SOURCE, "SourceElement.NO_SOURCE");
        return no_SOURCE;
    }
    
    @NotNull
    @Override
    public FqName getFqName() {
        return this.fqName;
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        return this.allValueArguments;
    }
    
    public BuiltInAnnotationDescriptor(@NotNull final KotlinBuiltIns builtIns, @NotNull final FqName fqName, @NotNull final Map<Name, ? extends ConstantValue<?>> allValueArguments) {
        Intrinsics.checkParameterIsNotNull(builtIns, "builtIns");
        Intrinsics.checkParameterIsNotNull(fqName, "fqName");
        Intrinsics.checkParameterIsNotNull(allValueArguments, "allValueArguments");
        this.builtIns = builtIns;
        this.fqName = fqName;
        this.allValueArguments = (Map<Name, ConstantValue<?>>)allValueArguments;
        this.type$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new BuiltInAnnotationDescriptor$type.BuiltInAnnotationDescriptor$type$2(this));
    }
}
