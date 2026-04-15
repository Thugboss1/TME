// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010\u0018\u001a\u00020\u0019*\u00060\u001aj\u0002`\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u0019*\u00060\u001aj\u0002`\u001b2\u0006\u0010\u001f\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 " }, d2 = { "Lkotlin/reflect/jvm/internal/ReflectionObjectRenderer;", "", "()V", "renderer", "Lkotlin/reflect/jvm/internal/impl/renderer/DescriptorRenderer;", "renderCallable", "", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "renderFunction", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "renderLambda", "invoke", "renderParameter", "parameter", "Lkotlin/reflect/jvm/internal/KParameterImpl;", "renderProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "renderType", "type", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "renderTypeParameter", "typeParameter", "Lkotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;", "appendReceiverType", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "receiver", "Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "appendReceivers", "callable", "kotlin-reflection" })
public final class ReflectionObjectRenderer
{
    private static final DescriptorRenderer renderer;
    public static final ReflectionObjectRenderer INSTANCE;
    
    private final void appendReceiverType(@NotNull final StringBuilder $this$appendReceiverType, final ReceiverParameterDescriptor receiver) {
        if (receiver != null) {
            final KotlinType type = receiver.getType();
            Intrinsics.checkExpressionValueIsNotNull(type, "receiver.type");
            $this$appendReceiverType.append(this.renderType(type));
            $this$appendReceiverType.append(".");
        }
    }
    
    private final void appendReceivers(@NotNull final StringBuilder $this$appendReceivers, final CallableDescriptor callable) {
        final ReceiverParameterDescriptor dispatchReceiver = UtilKt.getInstanceReceiverParameter(callable);
        final ReceiverParameterDescriptor extensionReceiver = callable.getExtensionReceiverParameter();
        this.appendReceiverType($this$appendReceivers, dispatchReceiver);
        final boolean addParentheses = dispatchReceiver != null && extensionReceiver != null;
        if (addParentheses) {
            $this$appendReceivers.append("(");
        }
        this.appendReceiverType($this$appendReceivers, extensionReceiver);
        if (addParentheses) {
            $this$appendReceivers.append(")");
        }
    }
    
    private final String renderCallable(final CallableDescriptor descriptor) {
        String s;
        if (descriptor instanceof PropertyDescriptor) {
            s = this.renderProperty((PropertyDescriptor)descriptor);
        }
        else {
            if (!(descriptor instanceof FunctionDescriptor)) {
                throw new IllegalStateException(("Illegal callable: " + descriptor).toString());
            }
            s = this.renderFunction((FunctionDescriptor)descriptor);
        }
        return s;
    }
    
    @NotNull
    public final String renderProperty(@NotNull final PropertyDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        $this$buildString.append(descriptor.isVar() ? "var " : "val ");
        ReflectionObjectRenderer.INSTANCE.appendReceivers($this$buildString, descriptor);
        final StringBuilder sb2 = $this$buildString;
        final DescriptorRenderer renderer = ReflectionObjectRenderer.renderer;
        final Name name = descriptor.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "descriptor.name");
        sb2.append(renderer.renderName(name, true));
        $this$buildString.append(": ");
        final StringBuilder sb3 = $this$buildString;
        final ReflectionObjectRenderer instance = ReflectionObjectRenderer.INSTANCE;
        final KotlinType type = descriptor.getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "descriptor.type");
        sb3.append(instance.renderType(type));
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    @NotNull
    public final String renderFunction(@NotNull final FunctionDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        $this$buildString.append("fun ");
        ReflectionObjectRenderer.INSTANCE.appendReceivers($this$buildString, descriptor);
        final StringBuilder sb2 = $this$buildString;
        final DescriptorRenderer renderer = ReflectionObjectRenderer.renderer;
        final Name name = descriptor.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "descriptor.name");
        sb2.append(renderer.renderName(name, true));
        final List<ValueParameterDescriptor> valueParameters = descriptor.getValueParameters();
        Intrinsics.checkExpressionValueIsNotNull(valueParameters, "descriptor.valueParameters");
        CollectionsKt___CollectionsKt.joinTo$default(valueParameters, $this$buildString, ", ", "(", ")", 0, null, (Function1)ReflectionObjectRenderer$renderFunction$1.ReflectionObjectRenderer$renderFunction$1$1.INSTANCE, 48, null);
        $this$buildString.append(": ");
        final StringBuilder sb3 = $this$buildString;
        final ReflectionObjectRenderer instance = ReflectionObjectRenderer.INSTANCE;
        final KotlinType returnType = descriptor.getReturnType();
        if (returnType == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(returnType, "descriptor.returnType!!");
        sb3.append(instance.renderType(returnType));
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    @NotNull
    public final String renderLambda(@NotNull final FunctionDescriptor invoke) {
        Intrinsics.checkParameterIsNotNull(invoke, "invoke");
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        ReflectionObjectRenderer.INSTANCE.appendReceivers($this$buildString, invoke);
        final List<ValueParameterDescriptor> valueParameters = invoke.getValueParameters();
        Intrinsics.checkExpressionValueIsNotNull(valueParameters, "invoke.valueParameters");
        CollectionsKt___CollectionsKt.joinTo$default(valueParameters, $this$buildString, ", ", "(", ")", 0, null, (Function1)ReflectionObjectRenderer$renderLambda$1.ReflectionObjectRenderer$renderLambda$1$1.INSTANCE, 48, null);
        $this$buildString.append(" -> ");
        final StringBuilder sb2 = $this$buildString;
        final ReflectionObjectRenderer instance = ReflectionObjectRenderer.INSTANCE;
        final KotlinType returnType = invoke.getReturnType();
        if (returnType == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(returnType, "invoke.returnType!!");
        sb2.append(instance.renderType(returnType));
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    @NotNull
    public final String renderParameter(@NotNull final KParameterImpl parameter) {
        Intrinsics.checkParameterIsNotNull(parameter, "parameter");
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        switch (ReflectionObjectRenderer$WhenMappings.$EnumSwitchMapping$0[parameter.getKind().ordinal()]) {
            case 1: {
                $this$buildString.append("extension receiver");
                break;
            }
            case 2: {
                $this$buildString.append("instance");
                break;
            }
            case 3: {
                $this$buildString.append("parameter #" + parameter.getIndex() + ' ' + parameter.getName());
                break;
            }
        }
        $this$buildString.append(" of ");
        $this$buildString.append(ReflectionObjectRenderer.INSTANCE.renderCallable(parameter.getCallable().getDescriptor()));
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    @NotNull
    public final String renderTypeParameter(@NotNull final TypeParameterDescriptor typeParameter) {
        Intrinsics.checkParameterIsNotNull(typeParameter, "typeParameter");
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder();
        final int n = 0;
        switch (ReflectionObjectRenderer$WhenMappings.$EnumSwitchMapping$1[typeParameter.getVariance().ordinal()]) {
            case 2: {
                $this$buildString.append("in ");
                break;
            }
            case 3: {
                $this$buildString.append("out ");
                break;
            }
        }
        $this$buildString.append(typeParameter.getName());
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
    
    @NotNull
    public final String renderType(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return ReflectionObjectRenderer.renderer.renderType(type);
    }
    
    private ReflectionObjectRenderer() {
    }
    
    static {
        INSTANCE = new ReflectionObjectRenderer();
        renderer = DescriptorRenderer.FQ_NAMES_IN_TYPES;
    }
}
