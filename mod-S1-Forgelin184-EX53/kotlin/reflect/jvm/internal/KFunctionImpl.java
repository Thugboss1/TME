// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.calls.CallerKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.InlineClassManglingRulesKt;
import java.lang.reflect.Constructor;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import java.lang.reflect.Method;
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KProperty;
import kotlin.Metadata;
import kotlin.reflect.KFunction;
import kotlin.jvm.internal.FunctionBase;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u00020\u0005B)\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\fB\u0017\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fB5\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0012J&\u00102\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u000304032\n\u00105\u001a\u0006\u0012\u0002\b\u0003042\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u00106\u001a\u0002072\u0006\u00105\u001a\u000208H\u0002J\u0010\u00109\u001a\u0002072\u0006\u00105\u001a\u000208H\u0002J\u0010\u0010:\u001a\u0002072\u0006\u00105\u001a\u000208H\u0002J\u0013\u0010;\u001a\u00020)2\b\u0010<\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010=\u001a\u00020\u0014H\u0016J\b\u0010>\u001a\u00020\tH\u0016R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R!\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b\"\u0010\u001cR\u001b\u0010\r\u001a\u00020\u000e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010*R\u0014\u0010+\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010*R\u0014\u0010,\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0014\u0010-\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010*R\u0014\u0010.\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010*R\u0014\u0010/\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010*R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006?" }, d2 = { "Lkotlin/reflect/jvm/internal/KFunctionImpl;", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "", "Lkotlin/reflect/KFunction;", "Lkotlin/jvm/internal/FunctionBase;", "Lkotlin/reflect/jvm/internal/FunctionWithAllInvokes;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "name", "", "signature", "boundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;)V", "descriptorInitialValue", "rawBoundReceiver", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;Ljava/lang/String;Ljava/lang/String;Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;Ljava/lang/Object;)V", "arity", "", "getArity", "()I", "getBoundReceiver", "()Ljava/lang/Object;", "caller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "defaultCaller", "getDefaultCaller", "defaultCaller$delegate", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", "descriptor$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "isBound", "", "()Z", "isExternal", "isInfix", "isInline", "isOperator", "isSuspend", "getName", "()Ljava/lang/String;", "createConstructorCaller", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Constructor;", "member", "createInstanceMethodCaller", "Lkotlin/reflect/jvm/internal/calls/CallerImpl$Method;", "Ljava/lang/reflect/Method;", "createJvmStaticInObjectCaller", "createStaticMethodCaller", "equals", "other", "hashCode", "toString", "kotlin-reflection" })
public final class KFunctionImpl extends KCallableImpl<Object> implements FunctionBase<Object>, KFunction<Object>, FunctionWithAllInvokes
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    @NotNull
    private final ReflectProperties.LazySoftVal descriptor$delegate;
    @NotNull
    private final ReflectProperties.LazyVal caller$delegate;
    @Nullable
    private final ReflectProperties.LazyVal defaultCaller$delegate;
    @NotNull
    private final KDeclarationContainerImpl container;
    private final String signature;
    private final Object rawBoundReceiver;
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KFunctionImpl.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KFunctionImpl.class), "caller", "getCaller()Lkotlin/reflect/jvm/internal/calls/Caller;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(KFunctionImpl.class), "defaultCaller", "getDefaultCaller()Lkotlin/reflect/jvm/internal/calls/Caller;")) };
    }
    
    @Override
    public boolean isBound() {
        return Intrinsics.areEqual(this.rawBoundReceiver, CallableReference.NO_RECEIVER) ^ true;
    }
    
    @NotNull
    @Override
    public FunctionDescriptor getDescriptor() {
        return (FunctionDescriptor)this.descriptor$delegate.getValue(this, KFunctionImpl.$$delegatedProperties[0]);
    }
    
    @NotNull
    @Override
    public String getName() {
        final String string = this.getDescriptor().getName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "descriptor.name.asString()");
        return string;
    }
    
    @NotNull
    @Override
    public Caller<?> getCaller() {
        return (Caller)this.caller$delegate.getValue(this, KFunctionImpl.$$delegatedProperties[1]);
    }
    
    @Nullable
    @Override
    public Caller<?> getDefaultCaller() {
        return (Caller)this.defaultCaller$delegate.getValue(this, KFunctionImpl.$$delegatedProperties[2]);
    }
    
    private final Object getBoundReceiver() {
        return InlineClassAwareCallerKt.coerceToExpectedReceiverType(this.rawBoundReceiver, this.getDescriptor());
    }
    
    private final CallerImpl.Method createStaticMethodCaller(final Method member) {
        return this.isBound() ? new CallerImpl.Method.BoundStatic(member, this.getBoundReceiver()) : ((CallerImpl.Method)new CallerImpl.Method.Static(member));
    }
    
    private final CallerImpl.Method createJvmStaticInObjectCaller(final Method member) {
        return this.isBound() ? new CallerImpl.Method.BoundJvmStaticInObject(member) : ((CallerImpl.Method)new CallerImpl.Method.JvmStaticInObject(member));
    }
    
    private final CallerImpl.Method createInstanceMethodCaller(final Method member) {
        return this.isBound() ? new CallerImpl.Method.BoundInstance(member, this.getBoundReceiver()) : ((CallerImpl.Method)new CallerImpl.Method.Instance(member));
    }
    
    private final CallerImpl<Constructor<?>> createConstructorCaller(final Constructor<?> member, final FunctionDescriptor descriptor) {
        return InlineClassManglingRulesKt.shouldHideConstructorDueToInlineClassTypeValueParameters(descriptor) ? (this.isBound() ? new CallerImpl.AccessorForHiddenBoundConstructor(member, this.getBoundReceiver()) : ((CallerImpl)new CallerImpl.AccessorForHiddenConstructor(member))) : (this.isBound() ? new CallerImpl.BoundConstructor(member, this.getBoundReceiver()) : ((CallerImpl)new CallerImpl.Constructor(member)));
    }
    
    @Override
    public int getArity() {
        return CallerKt.getArity(this.getCaller());
    }
    
    @Override
    public boolean isInline() {
        return this.getDescriptor().isInline();
    }
    
    @Override
    public boolean isExternal() {
        return this.getDescriptor().isExternal();
    }
    
    @Override
    public boolean isOperator() {
        return this.getDescriptor().isOperator();
    }
    
    @Override
    public boolean isInfix() {
        return this.getDescriptor().isInfix();
    }
    
    @Override
    public boolean isSuspend() {
        return this.getDescriptor().isSuspend();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final KFunctionImpl kFunctionImpl = UtilKt.asKFunctionImpl(other);
        if (kFunctionImpl != null) {
            final KFunctionImpl that = kFunctionImpl;
            return Intrinsics.areEqual(this.getContainer(), that.getContainer()) && Intrinsics.areEqual(this.getName(), that.getName()) && Intrinsics.areEqual(this.signature, that.signature) && Intrinsics.areEqual(this.rawBoundReceiver, that.rawBoundReceiver);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.getContainer().hashCode() * 31 + this.getName().hashCode()) * 31 + this.signature.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return ReflectionObjectRenderer.INSTANCE.renderFunction(this.getDescriptor());
    }
    
    @NotNull
    @Override
    public KDeclarationContainerImpl getContainer() {
        return this.container;
    }
    
    private KFunctionImpl(final KDeclarationContainerImpl container, final String name, final String signature, final FunctionDescriptor descriptorInitialValue, final Object rawBoundReceiver) {
        this.container = container;
        this.signature = signature;
        this.rawBoundReceiver = rawBoundReceiver;
        this.descriptor$delegate = (ReflectProperties.LazySoftVal)ReflectProperties.lazySoft(descriptorInitialValue, (Function0<FunctionDescriptor>)new KFunctionImpl$descriptor.KFunctionImpl$descriptor$2(this, name));
        this.caller$delegate = (ReflectProperties.LazyVal)ReflectProperties.lazy((Function0<Object>)new KFunctionImpl$caller.KFunctionImpl$caller$2(this));
        this.defaultCaller$delegate = (ReflectProperties.LazyVal)ReflectProperties.lazy((Function0<Object>)new KFunctionImpl$defaultCaller.KFunctionImpl$defaultCaller$2(this));
    }
    
    public KFunctionImpl(@NotNull final KDeclarationContainerImpl container, @NotNull final String name, @NotNull final String signature, @Nullable final Object boundReceiver) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(name, "name");
        Intrinsics.checkParameterIsNotNull(signature, "signature");
        this(container, name, signature, null, boundReceiver);
    }
    
    public KFunctionImpl(@NotNull final KDeclarationContainerImpl container, @NotNull final FunctionDescriptor descriptor) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(descriptor, "descriptor");
        final String string = descriptor.getName().asString();
        Intrinsics.checkExpressionValueIsNotNull(string, "descriptor.name.asString()");
        this(container, string, RuntimeTypeMapper.INSTANCE.mapSignature(descriptor).asString(), descriptor, null, 16, null);
    }
    
    @Nullable
    @Override
    public Object invoke() {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17, @Nullable final Object p18) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17, @Nullable final Object p18, @Nullable final Object p19) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17, @Nullable final Object p18, @Nullable final Object p19, @Nullable final Object p20) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17, @Nullable final Object p18, @Nullable final Object p19, @Nullable final Object p20, @Nullable final Object p21) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, p21);
    }
    
    @Nullable
    @Override
    public Object invoke(@Nullable final Object p1, @Nullable final Object p2, @Nullable final Object p3, @Nullable final Object p4, @Nullable final Object p5, @Nullable final Object p6, @Nullable final Object p7, @Nullable final Object p8, @Nullable final Object p9, @Nullable final Object p10, @Nullable final Object p11, @Nullable final Object p12, @Nullable final Object p13, @Nullable final Object p14, @Nullable final Object p15, @Nullable final Object p16, @Nullable final Object p17, @Nullable final Object p18, @Nullable final Object p19, @Nullable final Object p20, @Nullable final Object p21, @Nullable final Object p22) {
        return FunctionWithAllInvokes.DefaultImpls.invoke(this, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
    }
}
