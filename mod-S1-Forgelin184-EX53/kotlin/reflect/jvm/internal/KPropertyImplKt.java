// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin._Assertions;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import java.lang.reflect.Modifier;
import kotlin.reflect.jvm.internal.calls.InternalUnderlyingValOfInlineClass;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.calls.ThrowingCaller;
import kotlin.reflect.jvm.internal.calls.Caller;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\t\u001a\u00020\b*\u00020\nH\u0002\"\"\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u000b" }, d2 = { "boundReceiver", "", "Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;", "getBoundReceiver", "(Lkotlin/reflect/jvm/internal/KPropertyImpl$Accessor;)Ljava/lang/Object;", "computeCallerForAccessor", "Lkotlin/reflect/jvm/internal/calls/Caller;", "isGetter", "", "isJvmFieldPropertyInCompanionObject", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "kotlin-reflection" })
public final class KPropertyImplKt
{
    @Nullable
    public static final Object getBoundReceiver(@NotNull final KPropertyImpl.Accessor<?, ?> $this$boundReceiver) {
        Intrinsics.checkParameterIsNotNull($this$boundReceiver, "$this$boundReceiver");
        return $this$boundReceiver.getProperty().getBoundReceiver();
    }
    
    private static final Caller<?> computeCallerForAccessor(@NotNull final KPropertyImpl.Accessor<?, ?> $this$computeCallerForAccessor, final boolean isGetter) {
        if (KDeclarationContainerImpl.Companion.getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection().matches($this$computeCallerForAccessor.getProperty().getSignature())) {
            return ThrowingCaller.INSTANCE;
        }
        final KPropertyImplKt$computeCallerForAccessor.KPropertyImplKt$computeCallerForAccessor$1 $fun$isJvmStaticProperty$1 = new KPropertyImplKt$computeCallerForAccessor.KPropertyImplKt$computeCallerForAccessor$1((KPropertyImpl.Accessor)$this$computeCallerForAccessor);
        final KPropertyImplKt$computeCallerForAccessor.KPropertyImplKt$computeCallerForAccessor$2 $fun$isNotNullProperty$2 = new KPropertyImplKt$computeCallerForAccessor.KPropertyImplKt$computeCallerForAccessor$2((KPropertyImpl.Accessor)$this$computeCallerForAccessor);
        final KPropertyImplKt$computeCallerForAccessor.KPropertyImplKt$computeCallerForAccessor$3 $fun$computeFieldCaller$3 = new KPropertyImplKt$computeCallerForAccessor.KPropertyImplKt$computeCallerForAccessor$3((KPropertyImpl.Accessor)$this$computeCallerForAccessor, isGetter, $fun$isNotNullProperty$2, $fun$isJvmStaticProperty$1);
        final JvmPropertySignature mapPropertySignature;
        final JvmPropertySignature jvmSignature = mapPropertySignature = RuntimeTypeMapper.INSTANCE.mapPropertySignature($this$computeCallerForAccessor.getProperty().getDescriptor());
        Caller caller;
        if (mapPropertySignature instanceof JvmPropertySignature.KotlinProperty) {
            final JvmProtoBuf.JvmPropertySignature $this$run = ((JvmPropertySignature.KotlinProperty)jvmSignature).getSignature();
            final int n = 0;
            final JvmProtoBuf.JvmMethodSignature jvmMethodSignature;
            final JvmProtoBuf.JvmMethodSignature accessorSignature = jvmMethodSignature = (isGetter ? ($this$run.hasGetter() ? $this$run.getGetter() : null) : ($this$run.hasSetter() ? $this$run.getSetter() : null));
            Method methodBySignature;
            if (jvmMethodSignature != null) {
                final JvmProtoBuf.JvmMethodSignature signature = jvmMethodSignature;
                final int n2 = 0;
                methodBySignature = $this$computeCallerForAccessor.getProperty().getContainer().findMethodBySignature(((JvmPropertySignature.KotlinProperty)jvmSignature).getNameResolver().getString(signature.getName()), ((JvmPropertySignature.KotlinProperty)jvmSignature).getNameResolver().getString(signature.getDesc()));
            }
            else {
                methodBySignature = null;
            }
            final Method accessor = methodBySignature;
            if (accessor == null) {
                if (InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass($this$computeCallerForAccessor.getProperty().getDescriptor()) && Intrinsics.areEqual($this$computeCallerForAccessor.getProperty().getDescriptor().getVisibility(), Visibilities.INTERNAL)) {
                    final Class<?> inlineClass = InlineClassAwareCallerKt.toInlineClass($this$computeCallerForAccessor.getProperty().getDescriptor().getContainingDeclaration());
                    if (inlineClass != null) {
                        final Method unboxMethod2 = InlineClassAwareCallerKt.getUnboxMethod(inlineClass, $this$computeCallerForAccessor.getProperty().getDescriptor());
                        if (unboxMethod2 != null) {
                            final Method unboxMethod = unboxMethod2;
                            caller = ($this$computeCallerForAccessor.isBound() ? new InternalUnderlyingValOfInlineClass.Bound(unboxMethod, getBoundReceiver($this$computeCallerForAccessor)) : ((InternalUnderlyingValOfInlineClass)new InternalUnderlyingValOfInlineClass.Unbound(unboxMethod)));
                            return InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded$default(caller, $this$computeCallerForAccessor.getDescriptor(), false, 2, null);
                        }
                    }
                    throw new KotlinReflectionInternalError("Underlying property of inline class " + $this$computeCallerForAccessor.getProperty() + " should have a field");
                }
                final Field javaField2 = $this$computeCallerForAccessor.getProperty().getJavaField();
                if (javaField2 == null) {
                    throw new KotlinReflectionInternalError("No accessors or field is found for property " + $this$computeCallerForAccessor.getProperty());
                }
                final Field javaField = javaField2;
                caller = $fun$computeFieldCaller$3.invoke(javaField);
            }
            else {
                caller = (Modifier.isStatic(accessor.getModifiers()) ? ($fun$isJvmStaticProperty$1.invoke() ? ($this$computeCallerForAccessor.isBound() ? new CallerImpl.Method.BoundJvmStaticInObject(accessor) : ((CallerImpl.Method)new CallerImpl.Method.JvmStaticInObject(accessor))) : ((Caller)($this$computeCallerForAccessor.isBound() ? new CallerImpl.Method.BoundStatic(accessor, getBoundReceiver($this$computeCallerForAccessor)) : ((CallerImpl.Method)new CallerImpl.Method.Static(accessor))))) : ($this$computeCallerForAccessor.isBound() ? new CallerImpl.Method.BoundInstance(accessor, getBoundReceiver($this$computeCallerForAccessor)) : ((CallerImpl.Method)new CallerImpl.Method.Instance(accessor))));
            }
        }
        else if (mapPropertySignature instanceof JvmPropertySignature.JavaField) {
            caller = $fun$computeFieldCaller$3.invoke(((JvmPropertySignature.JavaField)jvmSignature).getField());
        }
        else if (mapPropertySignature instanceof JvmPropertySignature.JavaMethodProperty) {
            Method method2;
            if (isGetter) {
                method2 = ((JvmPropertySignature.JavaMethodProperty)jvmSignature).getGetterMethod();
            }
            else if ((method2 = ((JvmPropertySignature.JavaMethodProperty)jvmSignature).getSetterMethod()) == null) {
                throw new KotlinReflectionInternalError("No source found for setter of Java method property: " + ((JvmPropertySignature.JavaMethodProperty)jvmSignature).getGetterMethod());
            }
            final Method method = method2;
            caller = ($this$computeCallerForAccessor.isBound() ? new CallerImpl.Method.BoundInstance(method, getBoundReceiver($this$computeCallerForAccessor)) : ((CallerImpl.Method)new CallerImpl.Method.Instance(method)));
        }
        else {
            if (!(mapPropertySignature instanceof JvmPropertySignature.MappedKotlinProperty)) {
                throw new NoWhenBranchMatchedException();
            }
            JvmFunctionSignature.KotlinFunction kotlinFunction;
            if (isGetter) {
                kotlinFunction = ((JvmPropertySignature.MappedKotlinProperty)jvmSignature).getGetterSignature();
            }
            else if ((kotlinFunction = ((JvmPropertySignature.MappedKotlinProperty)jvmSignature).getSetterSignature()) == null) {
                throw new KotlinReflectionInternalError("No setter found for property " + $this$computeCallerForAccessor.getProperty());
            }
            final JvmFunctionSignature.KotlinFunction signature2 = kotlinFunction;
            final Method methodBySignature2 = $this$computeCallerForAccessor.getProperty().getContainer().findMethodBySignature(signature2.getMethodName(), signature2.getMethodDesc());
            if (methodBySignature2 == null) {
                throw new KotlinReflectionInternalError("No accessor found for property " + $this$computeCallerForAccessor.getProperty());
            }
            final Method accessor = methodBySignature2;
            final boolean b = !Modifier.isStatic(accessor.getModifiers());
            if (_Assertions.ENABLED && !b) {
                final int n3 = 0;
                throw new AssertionError((Object)("Mapped property cannot have a static accessor: " + $this$computeCallerForAccessor.getProperty()));
            }
            return $this$computeCallerForAccessor.isBound() ? new CallerImpl.Method.BoundInstance(accessor, getBoundReceiver($this$computeCallerForAccessor)) : ((Caller)new CallerImpl.Method.Instance(accessor));
        }
        return InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded$default(caller, $this$computeCallerForAccessor.getDescriptor(), false, 2, null);
    }
    
    private static final boolean isJvmFieldPropertyInCompanionObject(@NotNull final PropertyDescriptor $this$isJvmFieldPropertyInCompanionObject) {
        final DeclarationDescriptor containingDeclaration = $this$isJvmFieldPropertyInCompanionObject.getContainingDeclaration();
        Intrinsics.checkExpressionValueIsNotNull(containingDeclaration, "containingDeclaration");
        final DeclarationDescriptor container = containingDeclaration;
        if (!DescriptorUtils.isCompanionObject(container)) {
            return false;
        }
        final DeclarationDescriptor outerClass = container.getContainingDeclaration();
        return (!DescriptorUtils.isInterface(outerClass) && !DescriptorUtils.isAnnotationClass(outerClass)) || ($this$isJvmFieldPropertyInCompanionObject instanceof DeserializedPropertyDescriptor && JvmProtoBufUtil.isMovedFromInterfaceCompanion(((DeserializedPropertyDescriptor)$this$isJvmFieldPropertyInCompanionObject).getProto()));
    }
}
