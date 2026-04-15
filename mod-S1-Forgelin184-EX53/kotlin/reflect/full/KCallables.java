// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.full;

import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.reflect.jvm.internal.UtilKt;
import java.util.Map;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.KFunction;
import java.util.Arrays;
import kotlin.coroutines.Continuation;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KParameter;
import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.reflect.KCallable;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u001a9\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\u00022\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130\u0012\"\u0004\u0018\u00010\u0013H\u0087@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a7\u0010\u0015\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00100\u00022\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0016H\u0087@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0017\u001a\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0019\u001a\u00020\u001aH\u0007\"$\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"$\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006\"(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b" }, d2 = { "extensionReceiverParameter", "Lkotlin/reflect/KParameter;", "Lkotlin/reflect/KCallable;", "extensionReceiverParameter$annotations", "(Lkotlin/reflect/KCallable;)V", "getExtensionReceiverParameter", "(Lkotlin/reflect/KCallable;)Lkotlin/reflect/KParameter;", "instanceParameter", "instanceParameter$annotations", "getInstanceParameter", "valueParameters", "", "valueParameters$annotations", "getValueParameters", "(Lkotlin/reflect/KCallable;)Ljava/util/List;", "callSuspend", "R", "args", "", "", "(Lkotlin/reflect/KCallable;[Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callSuspendBy", "", "(Lkotlin/reflect/KCallable;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findParameterByName", "name", "", "kotlin-reflection" })
@JvmName(name = "KCallables")
public final class KCallables
{
    @Nullable
    public static final KParameter getInstanceParameter(@NotNull final KCallable<?> $this$instanceParameter) {
        Intrinsics.checkParameterIsNotNull($this$instanceParameter, "$this$instanceParameter");
        final Iterable $this$singleOrNull$iv = $this$instanceParameter.getParameters();
        final int $i$f$singleOrNull = 0;
        Object single$iv = null;
        boolean found$iv = false;
        for (final Object element$iv : $this$singleOrNull$iv) {
            final KParameter it = (KParameter)element$iv;
            final int n = 0;
            if (it.getKind() == KParameter.Kind.INSTANCE) {
                if (found$iv) {
                    final Object o = null;
                    return (KParameter)o;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        final Object o = found$iv ? single$iv : null;
        return (KParameter)o;
    }
    
    @Nullable
    public static final KParameter getExtensionReceiverParameter(@NotNull final KCallable<?> $this$extensionReceiverParameter) {
        Intrinsics.checkParameterIsNotNull($this$extensionReceiverParameter, "$this$extensionReceiverParameter");
        final Iterable $this$singleOrNull$iv = $this$extensionReceiverParameter.getParameters();
        final int $i$f$singleOrNull = 0;
        Object single$iv = null;
        boolean found$iv = false;
        for (final Object element$iv : $this$singleOrNull$iv) {
            final KParameter it = (KParameter)element$iv;
            final int n = 0;
            if (it.getKind() == KParameter.Kind.EXTENSION_RECEIVER) {
                if (found$iv) {
                    final Object o = null;
                    return (KParameter)o;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        final Object o = found$iv ? single$iv : null;
        return (KParameter)o;
    }
    
    @NotNull
    public static final List<KParameter> getValueParameters(@NotNull final KCallable<?> $this$valueParameters) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$valueParameters"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$valueParameters */
        //     7: invokeinterface kotlin/reflect/KCallable.getParameters:()Ljava/util/List;
        //    12: checkcast       Ljava/lang/Iterable;
        //    15: astore_1        /* $this$filter$iv */
        //    16: iconst_0       
        //    17: istore_2        /* $i$f$filter */
        //    18: aload_1         /* $this$filter$iv */
        //    19: astore_3       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$filterTo
        //    35: aload_3         /* $this$filterTo$iv$iv */
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          6
        //    43: aload           6
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            106
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          element$iv$iv
        //    62: aload           element$iv$iv
        //    64: checkcast       Lkotlin/reflect/KParameter;
        //    67: astore          it
        //    69: iconst_0       
        //    70: istore          $i$a$-filter-KCallables$valueParameters$1
        //    72: aload           it
        //    74: invokeinterface kotlin/reflect/KParameter.getKind:()Lkotlin/reflect/KParameter$Kind;
        //    79: getstatic       kotlin/reflect/KParameter$Kind.VALUE:Lkotlin/reflect/KParameter$Kind;
        //    82: if_acmpne       89
        //    85: iconst_1       
        //    86: goto            90
        //    89: iconst_0       
        //    90: ifeq            43
        //    93: aload           destination$iv$iv
        //    95: aload           element$iv$iv
        //    97: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   102: pop            
        //   103: goto            43
        //   106: aload           destination$iv$iv
        //   108: checkcast       Ljava/util/List;
        //   111: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KCallable<*>;)Ljava/util/List<Lkotlin/reflect/KParameter;>;
        //    StackMapTable: 00 04 FF 00 2B 00 07 00 00 00 00 07 00 75 00 07 00 46 00 00 FC 00 2D 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @SinceKotlin(version = "1.1")
    @Nullable
    public static final KParameter findParameterByName(@NotNull final KCallable<?> $this$findParameterByName, @NotNull final String name) {
        Intrinsics.checkParameterIsNotNull($this$findParameterByName, "$this$findParameterByName");
        Intrinsics.checkParameterIsNotNull(name, "name");
        final Iterable $this$singleOrNull$iv = $this$findParameterByName.getParameters();
        final int $i$f$singleOrNull = 0;
        Object single$iv = null;
        boolean found$iv = false;
        for (final Object element$iv : $this$singleOrNull$iv) {
            final KParameter it = (KParameter)element$iv;
            final int n = 0;
            if (Intrinsics.areEqual(it.getName(), name)) {
                if (found$iv) {
                    final Object o = null;
                    return (KParameter)o;
                }
                single$iv = element$iv;
                found$iv = true;
            }
        }
        final Object o = found$iv ? single$iv : null;
        return (KParameter)o;
    }
    
    @SinceKotlin(version = "1.3")
    @Nullable
    public static final <R> Object callSuspend(@NotNull final KCallable<? extends R> $this$callSuspend, @NotNull final Object[] args, @NotNull final Continuation<? super R> $completion) {
        if (!$this$callSuspend.isSuspend()) {
            return $this$callSuspend.call(Arrays.copyOf(args, args.length));
        }
        if (!($this$callSuspend instanceof KFunction)) {
            throw new IllegalArgumentException("Cannot callSuspend on a property " + $this$callSuspend + ": suspend properties are not supported yet");
        }
        final Continuation it = $completion;
        final int n = 0;
        final SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.addSpread(args);
        spreadBuilder.add(it);
        final Object call = $this$callSuspend.call(spreadBuilder.toArray(new Object[spreadBuilder.size()]));
        if (call == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return call;
    }
    
    @SinceKotlin(version = "1.3")
    @Nullable
    public static final <R> Object callSuspendBy(@NotNull final KCallable<? extends R> $this$callSuspendBy, @NotNull final Map<KParameter, ?> args, @NotNull final Continuation<? super R> $completion) {
        if (!$this$callSuspendBy.isSuspend()) {
            return $this$callSuspendBy.callBy(args);
        }
        if (!($this$callSuspendBy instanceof KFunction)) {
            throw new IllegalArgumentException("Cannot callSuspendBy on a property " + $this$callSuspendBy + ": suspend properties are not supported yet");
        }
        final KCallableImpl<?> kCallableImpl = UtilKt.asKCallableImpl($this$callSuspendBy);
        if (kCallableImpl != null) {
            final KCallableImpl kCallable = kCallableImpl;
            final Continuation it = $completion;
            final int n = 0;
            final Object callDefaultMethod$kotlin_reflection = kCallable.callDefaultMethod$kotlin_reflection(args, it);
            if (callDefaultMethod$kotlin_reflection == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended($completion);
            }
            return callDefaultMethod$kotlin_reflection;
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + $this$callSuspendBy);
    }
}
