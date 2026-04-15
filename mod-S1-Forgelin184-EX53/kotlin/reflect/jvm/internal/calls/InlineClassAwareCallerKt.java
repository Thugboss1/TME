// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.calls;

import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Member;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a6\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\n\b\u0000\u0010\n*\u0004\u0018\u00010\u000b*\b\u0012\u0004\u0012\u0002H\n0\t2\u0006\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\rH\u0000\u001a\u0018\u0010\u000e\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a\u0018\u0010\u0011\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0007\u001a\u00020\u0002H\u0000\u001a\f\u0010\u0012\u001a\u00020\r*\u00020\u0002H\u0002\u001a\u0014\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010*\u0004\u0018\u00010\u0014H\u0000\u001a\u0012\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010*\u00020\u0001H\u0000\"\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0015" }, d2 = { "expectedReceiverType", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getExpectedReceiverType", "(Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;)Lorg/jetbrains/kotlin/types/KotlinType;", "coerceToExpectedReceiverType", "", "descriptor", "createInlineClassAwareCallerIfNeeded", "Lkotlin/reflect/jvm/internal/calls/Caller;", "M", "Ljava/lang/reflect/Member;", "isDefault", "", "getBoxMethod", "Ljava/lang/reflect/Method;", "Ljava/lang/Class;", "getUnboxMethod", "hasInlineClassReceiver", "toInlineClass", "Lkotlin/reflect/jvm/internal/impl/descriptors/DeclarationDescriptor;", "kotlin-reflection" })
public final class InlineClassAwareCallerKt
{
    @NotNull
    public static final <M extends Member> Caller<M> createInlineClassAwareCallerIfNeeded(@NotNull final Caller<? extends M> $this$createInlineClassAwareCallerIfNeeded, @NotNull final CallableMemberDescriptor descriptor, final boolean isDefault) {
        Intrinsics.checkParameterIsNotNull($this$createInlineClassAwareCallerIfNeeded, "$this$createInlineClassAwareCallerIfNeeded");
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        boolean b2 = false;
        Label_0178: {
            Label_0173: {
                if (!InlineClassesUtilsKt.isGetterOfUnderlyingPropertyOfInlineClass(descriptor)) {
                    final List<ValueParameterDescriptor> valueParameters = descriptor.getValueParameters();
                    Intrinsics.checkExpressionValueIsNotNull(valueParameters, "descriptor.valueParameters");
                    final Iterable $this$any$iv = valueParameters;
                    final int $i$f$any = 0;
                    boolean b = false;
                    Label_0135: {
                        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                            b = false;
                        }
                        else {
                            for (final Object element$iv : $this$any$iv) {
                                final ValueParameterDescriptor it = (ValueParameterDescriptor)element$iv;
                                final int n = 0;
                                final ValueParameterDescriptor value = it;
                                Intrinsics.checkExpressionValueIsNotNull(value, "it");
                                final KotlinType type = value.getType();
                                Intrinsics.checkExpressionValueIsNotNull(type, "it.type");
                                if (InlineClassesUtilsKt.isInlineClassType(type)) {
                                    b = true;
                                    break Label_0135;
                                }
                            }
                            b = false;
                        }
                    }
                    if (!b) {
                        final KotlinType returnType = descriptor.getReturnType();
                        if (returnType != null) {
                            if (InlineClassesUtilsKt.isInlineClassType(returnType)) {
                                break Label_0173;
                            }
                        }
                        if ($this$createInlineClassAwareCallerIfNeeded instanceof BoundCaller || !hasInlineClassReceiver(descriptor)) {
                            b2 = false;
                            break Label_0178;
                        }
                    }
                }
            }
            b2 = true;
        }
        final boolean needsInlineAwareCaller = b2;
        return (Caller<M>)(needsInlineAwareCaller ? ((Caller<M>)new InlineClassAwareCaller<M>(descriptor, $this$createInlineClassAwareCallerIfNeeded, isDefault)) : $this$createInlineClassAwareCallerIfNeeded);
    }
    
    private static final boolean hasInlineClassReceiver(@NotNull final CallableMemberDescriptor $this$hasInlineClassReceiver) {
        final KotlinType expectedReceiverType = getExpectedReceiverType($this$hasInlineClassReceiver);
        if (expectedReceiverType != null) {
            if (InlineClassesUtilsKt.isInlineClassType(expectedReceiverType)) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    public static final Method getUnboxMethod(@NotNull final Class<?> $this$getUnboxMethod, @NotNull final CallableMemberDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull($this$getUnboxMethod, "$this$getUnboxMethod");
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        Method method;
        try {
            final Method declaredMethod = $this$getUnboxMethod.getDeclaredMethod("unbox-impl", (Class[])new Class[0]);
            Intrinsics.checkExpressionValueIsNotNull(declaredMethod, "getDeclaredMethod(\"unbox\u2026FOR_INLINE_CLASS_MEMBERS)");
            method = declaredMethod;
        }
        catch (final NoSuchMethodException e) {
            throw new KotlinReflectionInternalError("No unbox method found in inline class: " + $this$getUnboxMethod + " (calling " + descriptor + ')');
        }
        return method;
    }
    
    @NotNull
    public static final Method getBoxMethod(@NotNull final Class<?> $this$getBoxMethod, @NotNull final CallableMemberDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull($this$getBoxMethod, "$this$getBoxMethod");
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        Method method;
        try {
            final Method declaredMethod = $this$getBoxMethod.getDeclaredMethod("box-impl", getUnboxMethod($this$getBoxMethod, descriptor).getReturnType());
            Intrinsics.checkExpressionValueIsNotNull(declaredMethod, "getDeclaredMethod(\"box\" \u2026d(descriptor).returnType)");
            method = declaredMethod;
        }
        catch (final NoSuchMethodException e) {
            throw new KotlinReflectionInternalError("No box method found in inline class: " + $this$getBoxMethod + " (calling " + descriptor + ')');
        }
        return method;
    }
    
    @Nullable
    public static final Class<?> toInlineClass(@NotNull final KotlinType $this$toInlineClass) {
        Intrinsics.checkParameterIsNotNull($this$toInlineClass, "$this$toInlineClass");
        return toInlineClass($this$toInlineClass.getConstructor().getDeclarationDescriptor());
    }
    
    @Nullable
    public static final Class<?> toInlineClass(@Nullable final DeclarationDescriptor $this$toInlineClass) {
        Class<?> javaClass;
        if ($this$toInlineClass instanceof ClassDescriptor && ((ClassDescriptor)$this$toInlineClass).isInline()) {
            if ((javaClass = UtilKt.toJavaClass((ClassDescriptor)$this$toInlineClass)) == null) {
                throw new KotlinReflectionInternalError("Class object for the class " + $this$toInlineClass.getName() + " cannot be found (classId=" + DescriptorUtilsKt.getClassId((ClassifierDescriptor)$this$toInlineClass) + ')');
            }
        }
        else {
            javaClass = null;
        }
        return javaClass;
    }
    
    private static final KotlinType getExpectedReceiverType(@NotNull final CallableMemberDescriptor $this$expectedReceiverType) {
        final ReceiverParameterDescriptor extensionReceiver = $this$expectedReceiverType.getExtensionReceiverParameter();
        final ReceiverParameterDescriptor dispatchReceiver = $this$expectedReceiverType.getDispatchReceiverParameter();
        KotlinType kotlinType;
        if (extensionReceiver != null) {
            kotlinType = extensionReceiver.getType();
        }
        else if (dispatchReceiver == null) {
            kotlinType = null;
        }
        else if ($this$expectedReceiverType instanceof ConstructorDescriptor) {
            kotlinType = dispatchReceiver.getType();
        }
        else {
            DeclarationDescriptor containingDeclaration;
            if (!((containingDeclaration = $this$expectedReceiverType.getContainingDeclaration()) instanceof ClassDescriptor)) {
                containingDeclaration = null;
            }
            final ClassDescriptor classDescriptor = (ClassDescriptor)containingDeclaration;
            kotlinType = ((classDescriptor != null) ? classDescriptor.getDefaultType() : null);
        }
        return kotlinType;
    }
    
    @Nullable
    public static final Object coerceToExpectedReceiverType(@Nullable final Object $this$coerceToExpectedReceiverType, @NotNull final CallableMemberDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        if (descriptor instanceof PropertyDescriptor && InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass((VariableDescriptor)descriptor)) {
            return $this$coerceToExpectedReceiverType;
        }
        final KotlinType expectedReceiverType2;
        final KotlinType expectedReceiverType = expectedReceiverType2 = getExpectedReceiverType(descriptor);
        if (expectedReceiverType2 != null) {
            final Class<?> inlineClass = toInlineClass(expectedReceiverType2);
            if (inlineClass != null) {
                final Method unboxMethod2 = getUnboxMethod(inlineClass, descriptor);
                if (unboxMethod2 != null) {
                    final Method unboxMethod = unboxMethod2;
                    return unboxMethod.invoke($this$coerceToExpectedReceiverType, new Object[0]);
                }
            }
        }
        return $this$coerceToExpectedReceiverType;
    }
}
