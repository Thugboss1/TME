// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KType;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty;
import kotlin.Metadata;
import kotlin.reflect.KParameter;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B/\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\u0013\u0010)\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010+H\u0096\u0002J\b\u0010,\u001a\u00020\u0005H\u0016J\b\u0010-\u001a\u00020\"H\u0016R!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u0004\u0018\u00010\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006." }, d2 = { "Lkotlin/reflect/jvm/internal/KParameterImpl;", "Lkotlin/reflect/KParameter;", "callable", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "index", "", "kind", "Lkotlin/reflect/KParameter$Kind;", "computeDescriptor", "Lkotlin/Function0;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ParameterDescriptor;", "(Lkotlin/reflect/jvm/internal/KCallableImpl;ILkotlin/reflect/KParameter$Kind;Lkotlin/jvm/functions/Function0;)V", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "annotations$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getCallable", "()Lkotlin/reflect/jvm/internal/KCallableImpl;", "descriptor", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", "descriptor$delegate", "getIndex", "()I", "isOptional", "", "()Z", "isVararg", "getKind", "()Lkotlin/reflect/KParameter$Kind;", "name", "", "getName", "()Ljava/lang/String;", "type", "Lkotlin/reflect/KType;", "getType", "()Lkotlin/reflect/KType;", "equals", "other", "", "hashCode", "toString", "kotlin-reflection" })
public final class KParameterImpl implements KParameter
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final ReflectProperties.LazySoftVal descriptor$delegate;
    @NotNull
    private final ReflectProperties.LazySoftVal annotations$delegate;
    @NotNull
    private final KCallableImpl<?> callable;
    private final int index;
    @NotNull
    private final Kind kind;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KParameterImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KParameterImpl.class), "annotations", "getAnnotations()Ljava/util/List;")) };
    }
    
    private final ParameterDescriptor getDescriptor() {
        return (ParameterDescriptor)this.descriptor$delegate.getValue(this, KParameterImpl.$$delegatedProperties[0]);
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return (List)this.annotations$delegate.getValue(this, KParameterImpl.$$delegatedProperties[1]);
    }
    
    @Nullable
    @Override
    public String getName() {
        ParameterDescriptor descriptor;
        if (!((descriptor = this.getDescriptor()) instanceof ValueParameterDescriptor)) {
            descriptor = null;
        }
        final ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor)descriptor;
        if (valueParameterDescriptor == null) {
            return null;
        }
        final ValueParameterDescriptor valueParameter = valueParameterDescriptor;
        if (valueParameter.getContainingDeclaration().hasSynthesizedParameterNames()) {
            return null;
        }
        final Name name2 = valueParameter.getName();
        Intrinsics.checkExpressionValueIsNotNull(name2, "valueParameter.name");
        final Name name = name2;
        return name.isSpecial() ? null : name.asString();
    }
    
    @NotNull
    @Override
    public KType getType() {
        final KotlinType type = this.getDescriptor().getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "descriptor.type");
        return new KTypeImpl(type, (Function0<? extends Type>)new KParameterImpl$type.KParameterImpl$type$1(this));
    }
    
    @Override
    public boolean isOptional() {
        ParameterDescriptor descriptor;
        if (!((descriptor = this.getDescriptor()) instanceof ValueParameterDescriptor)) {
            descriptor = null;
        }
        final ValueParameterDescriptor $this$declaresOrInheritsDefaultValue = (ValueParameterDescriptor)descriptor;
        return $this$declaresOrInheritsDefaultValue != null && DescriptorUtilsKt.declaresOrInheritsDefaultValue($this$declaresOrInheritsDefaultValue);
    }
    
    @Override
    public boolean isVararg() {
        final ParameterDescriptor it = this.getDescriptor();
        final int n = 0;
        return it instanceof ValueParameterDescriptor && ((ValueParameterDescriptor)it).getVarargElementType() != null;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof KParameterImpl && Intrinsics.areEqual(this.callable, ((KParameterImpl)other).callable) && Intrinsics.areEqual(this.getDescriptor(), ((KParameterImpl)other).getDescriptor());
    }
    
    @Override
    public int hashCode() {
        return this.callable.hashCode() * 31 + this.getDescriptor().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return ReflectionObjectRenderer.INSTANCE.renderParameter(this);
    }
    
    @NotNull
    public final KCallableImpl<?> getCallable() {
        return this.callable;
    }
    
    @Override
    public int getIndex() {
        return this.index;
    }
    
    @NotNull
    @Override
    public Kind getKind() {
        return this.kind;
    }
    
    public KParameterImpl(@NotNull final KCallableImpl<?> callable, final int index, @NotNull final Kind kind, @NotNull final Function0<? extends ParameterDescriptor> computeDescriptor) {
        Intrinsics.checkParameterIsNotNull(callable, "callable");
        Intrinsics.checkParameterIsNotNull(kind, "kind");
        Intrinsics.checkParameterIsNotNull(computeDescriptor, "computeDescriptor");
        this.callable = callable;
        this.index = index;
        this.kind = kind;
        this.descriptor$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)computeDescriptor);
        this.annotations$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft((Function0<Object>)new KParameterImpl$annotations.KParameterImpl$annotations$2(this));
    }
}
