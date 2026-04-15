// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

public final class StarProjectionImpl extends TypeProjectionBase
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Lazy _type$delegate;
    private final TypeParameterDescriptor typeParameter;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(StarProjectionImpl.class), "_type", "get_type()Lorg/jetbrains/kotlin/types/KotlinType;")) };
    }
    
    @Override
    public boolean isStarProjection() {
        return true;
    }
    
    @NotNull
    @Override
    public Variance getProjectionKind() {
        return Variance.OUT_VARIANCE;
    }
    
    private final KotlinType get_type() {
        final Lazy type$delegate = this._type$delegate;
        final KProperty kProperty = StarProjectionImpl.$$delegatedProperties[0];
        return (KotlinType)type$delegate.getValue();
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        return this.get_type();
    }
    
    public StarProjectionImpl(@NotNull final TypeParameterDescriptor typeParameter) {
        Intrinsics.checkParameterIsNotNull(typeParameter, "typeParameter");
        this.typeParameter = typeParameter;
        this._type$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new StarProjectionImpl$_type.StarProjectionImpl$_type$2(this));
    }
}
