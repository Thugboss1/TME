// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.selects.SelectBuilder;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineScope;
import kotlin.jvm.functions.Function2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.internal.Symbol;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001an\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006\"\u0004\b\u0002\u0010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00032(\u0010\t\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u001a\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000f*\u00020\u00102\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001a\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000f*\u00020\u00102\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002\u001a\u008e\u0001\u0010\u0012\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0014*\b\u0012\u0004\u0012\u0002H\u00040\u00152\u0014\u0010\u0016\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00140\u00030\u00172\u0014\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00140\u00170\u001929\u0010\t\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00140\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0002\b\u001aH\u0081@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001b\u001a¢\u0001\u0010\u001c\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00032\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00032W\u0010\t\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0015\u0012\u0013\u0012\u0011H\u0005¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0013\u0012\u0011H\u0006¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f¢\u0006\u0002\b\u001aH\u0080@\u00f8\u0001\u0000¢\u0006\u0002\u0010$\u001av\u0010%\u001a\u00020\u0013*\b\u0012\u0004\u0012\u00020\u00130&2\u0006\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000f2\u000e\b\u0004\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u001923\b\b\u0010%\u001a-\b\u0001\u0012\u0013\u0012\u00110\f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(,\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0+H\u0082\b\u00f8\u0001\u0000¢\u0006\u0002\u0010-\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006." }, d2 = { "getNull", "Lkotlinx/coroutines/internal/Symbol;", "zipImpl", "Lkotlinx/coroutines/flow/Flow;", "R", "T1", "T2", "flow", "flow2", "transform", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "asChannel", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/CoroutineScope;", "asFairChannel", "combineInternal", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "flows", "", "arrayFactory", "Lkotlin/Function0;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/FlowCollector;[Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "combineTransformInternal", "first", "second", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "a", "b", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onReceive", "Lkotlinx/coroutines/selects/SelectBuilder;", "isClosed", "", "channel", "onClosed", "Lkotlin/Function2;", "value", "(Lkotlinx/coroutines/selects/SelectBuilder;ZLkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core" })
public final class CombineKt
{
    @NotNull
    public static final Symbol getNull() {
        return NullSurrogateKt.NULL;
    }
    
    @Nullable
    public static final <T1, T2, R> Object combineTransformInternal(@NotNull final FlowCollector<? super R> $this$combineTransformInternal, @NotNull final Flow<? extends T1> first, @NotNull final Flow<? extends T2> second, @NotNull final Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ?> transform, @NotNull final Continuation<? super Unit> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)new CombineKt$combineTransformInternal.CombineKt$combineTransformInternal$2((FlowCollector)$this$combineTransformInternal, (Flow)first, (Flow)second, (Function4)transform, (Continuation)null), (Continuation<? super Object>)$completion);
    }
    
    @PublishedApi
    @Nullable
    public static final <R, T> Object combineInternal(@NotNull final FlowCollector<? super R> $this$combineInternal, @NotNull final Flow<? extends T>[] flows, @NotNull final Function0<T[]> arrayFactory, @NotNull final Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ?> transform, @NotNull final Continuation<? super Unit> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)new CombineKt$combineInternal.CombineKt$combineInternal$2((FlowCollector)$this$combineInternal, (Flow[])flows, (Function0)arrayFactory, (Function3)transform, (Continuation)null), (Continuation<? super Object>)$completion);
    }
    
    private static final void onReceive(@NotNull final SelectBuilder<? super Unit> $this$onReceive, final boolean isClosed, final ReceiveChannel<?> channel, final Function0<Unit> onClosed, final Function2<Object, ? super Continuation<? super Unit>, ?> onReceive) {
        final int $i$f$onReceive = 0;
        if (isClosed) {
            return;
        }
        $this$onReceive.invoke(channel.getOnReceiveOrNull(), (Function2<? super Object, ? super Continuation<? super Unit>, ?>)new CombineKt$onReceive.CombineKt$onReceive$1((Function0)onClosed, (Function2)onReceive, (Continuation)null));
    }
    
    private static final ReceiveChannel<Object> asFairChannel(@NotNull final CoroutineScope $this$asFairChannel, final Flow<?> flow) {
        return ProduceKt.produce$default($this$asFairChannel, null, 0, (Function2)new CombineKt$asFairChannel.CombineKt$asFairChannel$1((Flow)flow, (Continuation)null), 3, null);
    }
    
    @NotNull
    public static final <T1, T2, R> Flow<R> zipImpl(@NotNull final Flow<? extends T1> flow, @NotNull final Flow<? extends T2> flow2, @NotNull final Function3<? super T1, ? super T2, ? super Continuation<? super R>, ?> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        final int $i$f$unsafeFlow = 0;
        return new Flow<R>(flow, flow2, transform) {
            @Nullable
            @Override
            public Object collect(@NotNull final FlowCollector collector, @NotNull final Continuation $completion) {
                final FlowCollector $receiver = collector;
                final int n = 0;
                return CoroutineScopeKt.coroutineScope((Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($receiver, null, this) {
                    private CoroutineScope p$;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    Object L$8;
                    Object L$9;
                    Object L$10;
                    Object L$11;
                    Object L$12;
                    int label;
                    
                    @Nullable
                    public final Object invokeSuspend(@NotNull final Object $result) {
                        // 
                        // This method could not be decompiled.
                        // 
                        // Original Bytecode:
                        // 
                        //     3: astore_2       
                        //     4: aload_0         /* this */
                        //     5: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.label:I
                        //     8: tableswitch {
                        //                0: 44
                        //                1: 250
                        //                2: 465
                        //                3: 767
                        //                4: 982
                        //          default: 1229
                        //        }
                        //    44: aload_1         /* $result */
                        //    45: invokestatic    kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
                        //    48: aload_0         /* this */
                        //    49: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.p$:Lkotlinx/coroutines/CoroutineScope;
                        //    52: astore_3        /* $this$coroutineScope */
                        //    53: aload_3         /* $this$coroutineScope */
                        //    54: aload_0         /* this */
                        //    55: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.this$0:Lkotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1;
                        //    58: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1.$flow$inlined:Lkotlinx/coroutines/flow/Flow;
                        //    61: invokestatic    kotlinx/coroutines/flow/internal/CombineKt.access$asChannel:(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/Flow;)Lkotlinx/coroutines/channels/ReceiveChannel;
                        //    64: astore          first
                        //    66: aload_3         /* $this$coroutineScope */
                        //    67: aload_0         /* this */
                        //    68: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.this$0:Lkotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1;
                        //    71: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1.$flow2$inlined:Lkotlinx/coroutines/flow/Flow;
                        //    74: invokestatic    kotlinx/coroutines/flow/internal/CombineKt.access$asChannel:(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/Flow;)Lkotlinx/coroutines/channels/ReceiveChannel;
                        //    77: astore          second
                        //    79: aload           second
                        //    81: dup            
                        //    82: ifnonnull       95
                        //    85: new             Lkotlin/TypeCastException;
                        //    88: dup            
                        //    89: ldc             "null cannot be cast to non-null type kotlinx.coroutines.channels.SendChannel<*>"
                        //    91: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
                        //    94: athrow         
                        //    95: checkcast       Lkotlinx/coroutines/channels/SendChannel;
                        //    98: new             Lkotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1$1;
                        //   101: dup            
                        //   102: aload           first
                        //   104: invokespecial   kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1$1.<init>:(Lkotlinx/coroutines/channels/ReceiveChannel;)V
                        //   107: checkcast       Lkotlin/jvm/functions/Function1;
                        //   110: invokeinterface kotlinx/coroutines/channels/SendChannel.invokeOnClose:(Lkotlin/jvm/functions/Function1;)V
                        //   115: aload           second
                        //   117: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.iterator:()Lkotlinx/coroutines/channels/ChannelIterator;
                        //   122: astore          otherIterator
                        //   124: nop            
                        //   125: aload           first
                        //   127: astore          7
                        //   129: aload_0         /* this */
                        //   130: astore          8
                        //   132: iconst_0       
                        //   133: istore          $i$f$consumeEach
                        //   135: aload           $this$consumeEach$iv
                        //   137: astore          $this$consume$iv$iv
                        //   139: iconst_0       
                        //   140: istore          $i$f$consume
                        //   142: aconst_null    
                        //   143: checkcast       Ljava/lang/Throwable;
                        //   146: astore          cause$iv$iv
                        //   148: nop            
                        //   149: aload           $this$consume$iv$iv
                        //   151: astore          $this$consume$iv
                        //   153: iconst_0       
                        //   154: istore          $i$a$-consume-ChannelsKt__Channels_commonKt$consumeEach$4$iv
                        //   156: aload           $this$consume$iv
                        //   158: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.iterator:()Lkotlinx/coroutines/channels/ChannelIterator;
                        //   163: astore          15
                        //   165: aload           15
                        //   167: aload           8
                        //   169: aload_0         /* this */
                        //   170: aload_3         /* $this$coroutineScope */
                        //   171: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$0:Ljava/lang/Object;
                        //   174: aload_0         /* this */
                        //   175: aload           first
                        //   177: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$1:Ljava/lang/Object;
                        //   180: aload_0         /* this */
                        //   181: aload           second
                        //   183: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$2:Ljava/lang/Object;
                        //   186: aload_0         /* this */
                        //   187: aload           otherIterator
                        //   189: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$3:Ljava/lang/Object;
                        //   192: aload_0         /* this */
                        //   193: aload           $this$consumeEach$iv
                        //   195: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$4:Ljava/lang/Object;
                        //   198: aload_0         /* this */
                        //   199: aload           8
                        //   201: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$5:Ljava/lang/Object;
                        //   204: aload_0         /* this */
                        //   205: aload           $this$consume$iv$iv
                        //   207: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$6:Ljava/lang/Object;
                        //   210: aload_0         /* this */
                        //   211: aload           cause$iv$iv
                        //   213: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$7:Ljava/lang/Object;
                        //   216: aload_0         /* this */
                        //   217: aload           $this$consume$iv
                        //   219: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$8:Ljava/lang/Object;
                        //   222: aload_0         /* this */
                        //   223: aload           15
                        //   225: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$9:Ljava/lang/Object;
                        //   228: aload_0         /* this */
                        //   229: iconst_1       
                        //   230: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.label:I
                        //   233: invokeinterface kotlinx/coroutines/channels/ChannelIterator.hasNext:(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
                        //   238: dup            
                        //   239: aload_2        
                        //   240: if_acmpne       344
                        //   243: aload_2        
                        //   244: astore          16
                        //   246: pop            
                        //   247: aload           16
                        //   249: areturn        
                        //   250: aload_0         /* this */
                        //   251: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$9:Ljava/lang/Object;
                        //   254: checkcast       Lkotlinx/coroutines/channels/ChannelIterator;
                        //   257: astore          15
                        //   259: aload_0         /* this */
                        //   260: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$8:Ljava/lang/Object;
                        //   263: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   266: astore          $this$consume$iv
                        //   268: aload_0         /* this */
                        //   269: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$7:Ljava/lang/Object;
                        //   272: checkcast       Ljava/lang/Throwable;
                        //   275: astore          cause$iv$iv
                        //   277: aload_0         /* this */
                        //   278: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$6:Ljava/lang/Object;
                        //   281: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   284: astore          $this$consume$iv$iv
                        //   286: aload_0         /* this */
                        //   287: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$5:Ljava/lang/Object;
                        //   290: checkcast       Lkotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                        //   293: astore          8
                        //   295: aload_0         /* this */
                        //   296: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$4:Ljava/lang/Object;
                        //   299: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   302: astore          $this$consumeEach$iv
                        //   304: aload_0         /* this */
                        //   305: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$3:Ljava/lang/Object;
                        //   308: checkcast       Lkotlinx/coroutines/channels/ChannelIterator;
                        //   311: astore          otherIterator
                        //   313: aload_0         /* this */
                        //   314: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$2:Ljava/lang/Object;
                        //   317: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   320: astore          second
                        //   322: aload_0         /* this */
                        //   323: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$1:Ljava/lang/Object;
                        //   326: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   329: astore          first
                        //   331: aload_0         /* this */
                        //   332: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$0:Ljava/lang/Object;
                        //   335: checkcast       Lkotlinx/coroutines/CoroutineScope;
                        //   338: astore_3        /* $this$coroutineScope */
                        //   339: aload_1         /* $result */
                        //   340: invokestatic    kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
                        //   343: aload_1         /* $result */
                        //   344: checkcast       Ljava/lang/Boolean;
                        //   347: invokevirtual   java/lang/Boolean.booleanValue:()Z
                        //   350: ifeq            1093
                        //   353: aload           15
                        //   355: invokeinterface kotlinx/coroutines/channels/ChannelIterator.next:()Ljava/lang/Object;
                        //   360: astore          e$iv
                        //   362: aload           e$iv
                        //   364: astore          value
                        //   366: iconst_0       
                        //   367: istore          $i$a$-consumeEach-CombineKt$zipImpl$1$1$2
                        //   369: aload           otherIterator
                        //   371: aload_0         /* this */
                        //   372: aload_0         /* this */
                        //   373: aload_3         /* $this$coroutineScope */
                        //   374: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$0:Ljava/lang/Object;
                        //   377: aload_0         /* this */
                        //   378: aload           first
                        //   380: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$1:Ljava/lang/Object;
                        //   383: aload_0         /* this */
                        //   384: aload           second
                        //   386: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$2:Ljava/lang/Object;
                        //   389: aload_0         /* this */
                        //   390: aload           otherIterator
                        //   392: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$3:Ljava/lang/Object;
                        //   395: aload_0         /* this */
                        //   396: aload           $this$consumeEach$iv
                        //   398: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$4:Ljava/lang/Object;
                        //   401: aload_0         /* this */
                        //   402: aload           8
                        //   404: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$5:Ljava/lang/Object;
                        //   407: aload_0         /* this */
                        //   408: aload           $this$consume$iv$iv
                        //   410: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$6:Ljava/lang/Object;
                        //   413: aload_0         /* this */
                        //   414: aload           cause$iv$iv
                        //   416: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$7:Ljava/lang/Object;
                        //   419: aload_0         /* this */
                        //   420: aload           $this$consume$iv
                        //   422: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$8:Ljava/lang/Object;
                        //   425: aload_0         /* this */
                        //   426: aload           15
                        //   428: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$9:Ljava/lang/Object;
                        //   431: aload_0         /* this */
                        //   432: aload           e$iv
                        //   434: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$10:Ljava/lang/Object;
                        //   437: aload_0         /* this */
                        //   438: aload           value
                        //   440: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$11:Ljava/lang/Object;
                        //   443: aload_0         /* this */
                        //   444: iconst_2       
                        //   445: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.label:I
                        //   448: invokeinterface kotlinx/coroutines/channels/ChannelIterator.hasNext:(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
                        //   453: dup            
                        //   454: aload_2        
                        //   455: if_acmpne       571
                        //   458: aload_2        
                        //   459: astore          16
                        //   461: pop            
                        //   462: aload           16
                        //   464: areturn        
                        //   465: aload_0         /* this */
                        //   466: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$11:Ljava/lang/Object;
                        //   469: astore          value
                        //   471: aload_0         /* this */
                        //   472: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$10:Ljava/lang/Object;
                        //   475: astore          e$iv
                        //   477: aload_0         /* this */
                        //   478: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$9:Ljava/lang/Object;
                        //   481: checkcast       Lkotlinx/coroutines/channels/ChannelIterator;
                        //   484: astore          15
                        //   486: aload_0         /* this */
                        //   487: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$8:Ljava/lang/Object;
                        //   490: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   493: astore          $this$consume$iv
                        //   495: aload_0         /* this */
                        //   496: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$7:Ljava/lang/Object;
                        //   499: checkcast       Ljava/lang/Throwable;
                        //   502: astore          cause$iv$iv
                        //   504: aload_0         /* this */
                        //   505: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$6:Ljava/lang/Object;
                        //   508: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   511: astore          $this$consume$iv$iv
                        //   513: aload_0         /* this */
                        //   514: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$5:Ljava/lang/Object;
                        //   517: checkcast       Lkotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                        //   520: astore          8
                        //   522: aload_0         /* this */
                        //   523: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$4:Ljava/lang/Object;
                        //   526: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   529: astore          $this$consumeEach$iv
                        //   531: aload_0         /* this */
                        //   532: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$3:Ljava/lang/Object;
                        //   535: checkcast       Lkotlinx/coroutines/channels/ChannelIterator;
                        //   538: astore          otherIterator
                        //   540: aload_0         /* this */
                        //   541: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$2:Ljava/lang/Object;
                        //   544: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   547: astore          second
                        //   549: aload_0         /* this */
                        //   550: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$1:Ljava/lang/Object;
                        //   553: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   556: astore          first
                        //   558: aload_0         /* this */
                        //   559: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$0:Ljava/lang/Object;
                        //   562: checkcast       Lkotlinx/coroutines/CoroutineScope;
                        //   565: astore_3        /* $this$coroutineScope */
                        //   566: aload_1         /* $result */
                        //   567: invokestatic    kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
                        //   570: aload_1         /* $result */
                        //   571: checkcast       Ljava/lang/Boolean;
                        //   574: invokevirtual   java/lang/Boolean.booleanValue:()Z
                        //   577: ifne            583
                        //   580: goto            1089
                        //   583: aload_0         /* this */
                        //   584: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.$this_unsafeFlow:Lkotlinx/coroutines/flow/FlowCollector;
                        //   587: astore          20
                        //   589: aload_0         /* this */
                        //   590: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.this$0:Lkotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1;
                        //   593: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1.$transform$inlined:Lkotlin/jvm/functions/Function3;
                        //   596: getstatic       kotlinx/coroutines/flow/internal/NullSurrogateKt.NULL:Lkotlinx/coroutines/internal/Symbol;
                        //   599: astore          21
                        //   601: astore          22
                        //   603: iconst_0       
                        //   604: istore          $i$f$unbox
                        //   606: aload           value
                        //   608: aload           this_$iv
                        //   610: if_acmpne       617
                        //   613: aconst_null    
                        //   614: goto            619
                        //   617: aload           value
                        //   619: astore          24
                        //   621: aload           22
                        //   623: aload           24
                        //   625: getstatic       kotlinx/coroutines/flow/internal/NullSurrogateKt.NULL:Lkotlinx/coroutines/internal/Symbol;
                        //   628: astore          21
                        //   630: aload           otherIterator
                        //   632: invokeinterface kotlinx/coroutines/channels/ChannelIterator.next:()Ljava/lang/Object;
                        //   637: astore          23
                        //   639: astore          24
                        //   641: astore          22
                        //   643: iconst_0       
                        //   644: istore          $i$f$unbox
                        //   646: aload           value$iv
                        //   648: aload           this_$iv
                        //   650: if_acmpne       657
                        //   653: aconst_null    
                        //   654: goto            659
                        //   657: aload           value$iv
                        //   659: astore          26
                        //   661: aload           22
                        //   663: aload           24
                        //   665: aload           26
                        //   667: aload_0         /* this */
                        //   668: aload_0         /* this */
                        //   669: aload_3         /* $this$coroutineScope */
                        //   670: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$0:Ljava/lang/Object;
                        //   673: aload_0         /* this */
                        //   674: aload           first
                        //   676: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$1:Ljava/lang/Object;
                        //   679: aload_0         /* this */
                        //   680: aload           second
                        //   682: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$2:Ljava/lang/Object;
                        //   685: aload_0         /* this */
                        //   686: aload           otherIterator
                        //   688: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$3:Ljava/lang/Object;
                        //   691: aload_0         /* this */
                        //   692: aload           $this$consumeEach$iv
                        //   694: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$4:Ljava/lang/Object;
                        //   697: aload_0         /* this */
                        //   698: aload           8
                        //   700: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$5:Ljava/lang/Object;
                        //   703: aload_0         /* this */
                        //   704: aload           $this$consume$iv$iv
                        //   706: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$6:Ljava/lang/Object;
                        //   709: aload_0         /* this */
                        //   710: aload           cause$iv$iv
                        //   712: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$7:Ljava/lang/Object;
                        //   715: aload_0         /* this */
                        //   716: aload           $this$consume$iv
                        //   718: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$8:Ljava/lang/Object;
                        //   721: aload_0         /* this */
                        //   722: aload           15
                        //   724: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$9:Ljava/lang/Object;
                        //   727: aload_0         /* this */
                        //   728: aload           e$iv
                        //   730: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$10:Ljava/lang/Object;
                        //   733: aload_0         /* this */
                        //   734: aload           value
                        //   736: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$11:Ljava/lang/Object;
                        //   739: aload_0         /* this */
                        //   740: aload           20
                        //   742: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$12:Ljava/lang/Object;
                        //   745: aload_0         /* this */
                        //   746: iconst_3       
                        //   747: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.label:I
                        //   750: invokeinterface kotlin/jvm/functions/Function3.invoke:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
                        //   755: dup            
                        //   756: aload_2        
                        //   757: if_acmpne       882
                        //   760: aload_2        
                        //   761: astore          16
                        //   763: pop            
                        //   764: aload           16
                        //   766: areturn        
                        //   767: aload_0         /* this */
                        //   768: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$12:Ljava/lang/Object;
                        //   771: checkcast       Lkotlinx/coroutines/flow/FlowCollector;
                        //   774: astore          20
                        //   776: aload_0         /* this */
                        //   777: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$11:Ljava/lang/Object;
                        //   780: astore          value
                        //   782: aload_0         /* this */
                        //   783: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$10:Ljava/lang/Object;
                        //   786: astore          e$iv
                        //   788: aload_0         /* this */
                        //   789: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$9:Ljava/lang/Object;
                        //   792: checkcast       Lkotlinx/coroutines/channels/ChannelIterator;
                        //   795: astore          15
                        //   797: aload_0         /* this */
                        //   798: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$8:Ljava/lang/Object;
                        //   801: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   804: astore          $this$consume$iv
                        //   806: aload_0         /* this */
                        //   807: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$7:Ljava/lang/Object;
                        //   810: checkcast       Ljava/lang/Throwable;
                        //   813: astore          cause$iv$iv
                        //   815: aload_0         /* this */
                        //   816: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$6:Ljava/lang/Object;
                        //   819: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   822: astore          $this$consume$iv$iv
                        //   824: aload_0         /* this */
                        //   825: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$5:Ljava/lang/Object;
                        //   828: checkcast       Lkotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                        //   831: astore          8
                        //   833: aload_0         /* this */
                        //   834: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$4:Ljava/lang/Object;
                        //   837: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   840: astore          $this$consumeEach$iv
                        //   842: aload_0         /* this */
                        //   843: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$3:Ljava/lang/Object;
                        //   846: checkcast       Lkotlinx/coroutines/channels/ChannelIterator;
                        //   849: astore          otherIterator
                        //   851: aload_0         /* this */
                        //   852: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$2:Ljava/lang/Object;
                        //   855: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   858: astore          second
                        //   860: aload_0         /* this */
                        //   861: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$1:Ljava/lang/Object;
                        //   864: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //   867: astore          first
                        //   869: aload_0         /* this */
                        //   870: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$0:Ljava/lang/Object;
                        //   873: checkcast       Lkotlinx/coroutines/CoroutineScope;
                        //   876: astore_3        /* $this$coroutineScope */
                        //   877: aload_1         /* $result */
                        //   878: invokestatic    kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
                        //   881: aload_1         /* $result */
                        //   882: astore          22
                        //   884: aload           20
                        //   886: aload           22
                        //   888: aload_0         /* this */
                        //   889: aload_0         /* this */
                        //   890: aload_3         /* $this$coroutineScope */
                        //   891: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$0:Ljava/lang/Object;
                        //   894: aload_0         /* this */
                        //   895: aload           first
                        //   897: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$1:Ljava/lang/Object;
                        //   900: aload_0         /* this */
                        //   901: aload           second
                        //   903: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$2:Ljava/lang/Object;
                        //   906: aload_0         /* this */
                        //   907: aload           otherIterator
                        //   909: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$3:Ljava/lang/Object;
                        //   912: aload_0         /* this */
                        //   913: aload           $this$consumeEach$iv
                        //   915: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$4:Ljava/lang/Object;
                        //   918: aload_0         /* this */
                        //   919: aload           8
                        //   921: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$5:Ljava/lang/Object;
                        //   924: aload_0         /* this */
                        //   925: aload           $this$consume$iv$iv
                        //   927: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$6:Ljava/lang/Object;
                        //   930: aload_0         /* this */
                        //   931: aload           cause$iv$iv
                        //   933: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$7:Ljava/lang/Object;
                        //   936: aload_0         /* this */
                        //   937: aload           $this$consume$iv
                        //   939: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$8:Ljava/lang/Object;
                        //   942: aload_0         /* this */
                        //   943: aload           15
                        //   945: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$9:Ljava/lang/Object;
                        //   948: aload_0         /* this */
                        //   949: aload           e$iv
                        //   951: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$10:Ljava/lang/Object;
                        //   954: aload_0         /* this */
                        //   955: aload           value
                        //   957: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$11:Ljava/lang/Object;
                        //   960: aload_0         /* this */
                        //   961: iconst_4       
                        //   962: putfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.label:I
                        //   965: invokeinterface kotlinx/coroutines/flow/FlowCollector.emit:(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
                        //   970: dup            
                        //   971: aload_2        
                        //   972: if_acmpne       1088
                        //   975: aload_2        
                        //   976: astore          16
                        //   978: pop            
                        //   979: aload           16
                        //   981: areturn        
                        //   982: aload_0         /* this */
                        //   983: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$11:Ljava/lang/Object;
                        //   986: astore          value
                        //   988: aload_0         /* this */
                        //   989: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$10:Ljava/lang/Object;
                        //   992: astore          e$iv
                        //   994: aload_0         /* this */
                        //   995: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$9:Ljava/lang/Object;
                        //   998: checkcast       Lkotlinx/coroutines/channels/ChannelIterator;
                        //  1001: astore          15
                        //  1003: aload_0         /* this */
                        //  1004: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$8:Ljava/lang/Object;
                        //  1007: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //  1010: astore          $this$consume$iv
                        //  1012: aload_0         /* this */
                        //  1013: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$7:Ljava/lang/Object;
                        //  1016: checkcast       Ljava/lang/Throwable;
                        //  1019: astore          cause$iv$iv
                        //  1021: aload_0         /* this */
                        //  1022: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$6:Ljava/lang/Object;
                        //  1025: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //  1028: astore          $this$consume$iv$iv
                        //  1030: aload_0         /* this */
                        //  1031: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$5:Ljava/lang/Object;
                        //  1034: checkcast       Lkotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                        //  1037: astore          8
                        //  1039: aload_0         /* this */
                        //  1040: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$4:Ljava/lang/Object;
                        //  1043: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //  1046: astore          $this$consumeEach$iv
                        //  1048: aload_0         /* this */
                        //  1049: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$3:Ljava/lang/Object;
                        //  1052: checkcast       Lkotlinx/coroutines/channels/ChannelIterator;
                        //  1055: astore          otherIterator
                        //  1057: aload_0         /* this */
                        //  1058: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$2:Ljava/lang/Object;
                        //  1061: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //  1064: astore          second
                        //  1066: aload_0         /* this */
                        //  1067: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$1:Ljava/lang/Object;
                        //  1070: checkcast       Lkotlinx/coroutines/channels/ReceiveChannel;
                        //  1073: astore          first
                        //  1075: aload_0         /* this */
                        //  1076: getfield        kotlinx/coroutines/flow/internal/CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.L$0:Ljava/lang/Object;
                        //  1079: checkcast       Lkotlinx/coroutines/CoroutineScope;
                        //  1082: astore_3        /* $this$coroutineScope */
                        //  1083: aload_1         /* $result */
                        //  1084: invokestatic    kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
                        //  1087: aload_1         /* $result */
                        //  1088: pop            
                        //  1089: nop            
                        //  1090: goto            165
                        //  1093: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
                        //  1096: astore          18
                        //  1098: aload           $this$consume$iv$iv
                        //  1100: aload           cause$iv$iv
                        //  1102: invokestatic    kotlinx/coroutines/channels/ChannelsKt.cancelConsumed:(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
                        //  1105: goto            1129
                        //  1108: astore          e$iv$iv
                        //  1110: aload           e$iv$iv
                        //  1112: astore          cause$iv$iv
                        //  1114: aload           e$iv$iv
                        //  1116: athrow         
                        //  1117: astore          null
                        //  1119: aload           $this$consume$iv$iv
                        //  1121: aload           cause$iv$iv
                        //  1123: invokestatic    kotlinx/coroutines/channels/ChannelsKt.cancelConsumed:(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
                        //  1126: aload           18
                        //  1128: athrow         
                        //  1129: nop            
                        //  1130: nop            
                        //  1131: aload           second
                        //  1133: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.isClosedForReceive:()Z
                        //  1138: ifne            1158
                        //  1141: aload           second
                        //  1143: new             Lkotlinx/coroutines/flow/internal/AbortFlowException;
                        //  1146: dup            
                        //  1147: invokespecial   kotlinx/coroutines/flow/internal/AbortFlowException.<init>:()V
                        //  1150: checkcast       Ljava/util/concurrent/CancellationException;
                        //  1153: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.cancel:(Ljava/util/concurrent/CancellationException;)V
                        //  1158: goto            1225
                        //  1161: astore          7
                        //  1163: aload           second
                        //  1165: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.isClosedForReceive:()Z
                        //  1170: ifne            1190
                        //  1173: aload           second
                        //  1175: new             Lkotlinx/coroutines/flow/internal/AbortFlowException;
                        //  1178: dup            
                        //  1179: invokespecial   kotlinx/coroutines/flow/internal/AbortFlowException.<init>:()V
                        //  1182: checkcast       Ljava/util/concurrent/CancellationException;
                        //  1185: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.cancel:(Ljava/util/concurrent/CancellationException;)V
                        //  1190: goto            1225
                        //  1193: astore          7
                        //  1195: aload           second
                        //  1197: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.isClosedForReceive:()Z
                        //  1202: ifne            1222
                        //  1205: aload           second
                        //  1207: new             Lkotlinx/coroutines/flow/internal/AbortFlowException;
                        //  1210: dup            
                        //  1211: invokespecial   kotlinx/coroutines/flow/internal/AbortFlowException.<init>:()V
                        //  1214: checkcast       Ljava/util/concurrent/CancellationException;
                        //  1217: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.cancel:(Ljava/util/concurrent/CancellationException;)V
                        //  1222: aload           7
                        //  1224: athrow         
                        //  1225: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
                        //  1228: areturn        
                        //  1229: new             Ljava/lang/IllegalStateException;
                        //  1232: dup            
                        //  1233: ldc             "call to 'resume' before 'invoke' with coroutine"
                        //  1235: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
                        //  1238: athrow         
                        //    StackMapTable: 00 1C FC 00 2C 07 00 53 FF 00 32 00 06 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 00 01 07 00 73 FF 00 45 00 10 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 07 00 73 07 00 02 00 07 00 73 00 07 00 47 07 00 73 00 07 00 84 00 00 FF 00 54 00 03 07 00 02 07 00 53 07 00 53 00 00 FF 00 5D 00 10 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 07 00 73 07 00 02 00 07 00 73 00 07 00 47 07 00 73 00 07 00 84 00 01 07 00 53 FF 00 78 00 03 07 00 02 07 00 53 07 00 53 00 00 FF 00 69 00 13 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 07 00 73 07 00 02 00 07 00 73 00 07 00 47 07 00 73 00 07 00 84 00 07 00 53 07 00 53 00 01 07 00 53 0B FF 00 21 00 18 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 07 00 73 07 00 02 00 07 00 73 00 07 00 47 07 00 73 00 07 00 84 00 07 00 53 07 00 53 00 07 00 B5 07 00 B7 07 00 B9 01 00 00 41 07 00 53 FF 00 25 00 1A 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 07 00 73 07 00 02 00 07 00 73 00 07 00 47 07 00 73 00 07 00 84 00 07 00 53 07 00 53 00 07 00 B5 07 00 B7 07 00 B9 07 00 53 07 00 53 01 00 00 41 07 00 53 FF 00 6B 00 03 07 00 02 07 00 53 07 00 53 00 00 FF 00 72 00 15 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 07 00 73 07 00 02 00 07 00 73 00 07 00 47 07 00 73 00 07 00 84 00 07 00 53 07 00 53 00 07 00 B5 00 01 07 00 53 FF 00 63 00 03 07 00 02 07 00 53 07 00 53 00 00 FF 00 69 00 13 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 07 00 73 07 00 02 00 07 00 73 00 07 00 47 07 00 73 00 07 00 84 00 07 00 53 07 00 53 00 01 07 00 53 00 F8 00 03 FF 00 0E 00 0D 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 07 00 73 07 00 02 00 07 00 73 00 07 00 47 00 01 07 00 47 48 07 00 47 FF 00 0B 00 13 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 07 00 73 07 00 02 00 07 00 73 00 07 00 47 07 00 73 00 07 00 84 00 00 07 00 C4 00 00 1C FF 00 02 00 07 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 00 01 07 00 49 FC 00 1C 07 00 49 FF 00 02 00 07 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 00 01 07 00 47 FC 00 1C 07 00 47 FF 00 02 00 08 07 00 02 07 00 53 07 00 53 07 00 71 07 00 73 07 00 73 07 00 84 07 00 53 00 00 FF 00 03 00 03 07 00 02 07 00 53 07 00 53 00 00
                        //    Exceptions:
                        //  Try           Handler
                        //  Start  End    Start  End    Type                                                 
                        //  -----  -----  -----  -----  -----------------------------------------------------
                        //  148    238    1108   1117   Ljava/lang/Throwable;
                        //  339    453    1108   1117   Ljava/lang/Throwable;
                        //  566    755    1108   1117   Ljava/lang/Throwable;
                        //  877    970    1108   1117   Ljava/lang/Throwable;
                        //  1083   1098   1108   1117   Ljava/lang/Throwable;
                        //  148    238    1117   1129   Any
                        //  339    453    1117   1129   Any
                        //  566    755    1117   1129   Any
                        //  877    970    1117   1129   Any
                        //  1083   1098   1117   1129   Any
                        //  1108   1117   1117   1129   Any
                        //  1117   1119   1117   1129   Any
                        //  124    238    1161   1193   Lkotlinx/coroutines/flow/internal/AbortFlowException;
                        //  339    453    1161   1193   Lkotlinx/coroutines/flow/internal/AbortFlowException;
                        //  566    755    1161   1193   Lkotlinx/coroutines/flow/internal/AbortFlowException;
                        //  877    970    1161   1193   Lkotlinx/coroutines/flow/internal/AbortFlowException;
                        //  1083   1131   1161   1193   Lkotlinx/coroutines/flow/internal/AbortFlowException;
                        //  124    238    1193   1225   Any
                        //  339    453    1193   1225   Any
                        //  566    755    1193   1225   Any
                        //  877    970    1193   1225   Any
                        //  1083   1131   1193   1225   Any
                        //  1161   1163   1193   1225   Any
                        //  1193   1195   1193   1225   Any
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
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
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
                    
                    @NotNull
                    @Override
                    public final Continuation<Unit> create(@Nullable final Object value, @NotNull final Continuation<?> completion) {
                        Intrinsics.checkParameterIsNotNull(completion, "completion");
                        final CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 = new CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1(this.$this_unsafeFlow, (Continuation)completion, this.this$0);
                        final CoroutineScope coroutineScope = (CoroutineScope)value;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.p$ = (CoroutineScope)value;
                        return (Continuation<Unit>)combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                    }
                    
                    @Override
                    public final Object invoke(final Object o, final Object o2) {
                        return ((CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1)this.create(o, (Continuation)o2)).invokeSuspend((Object)Unit.INSTANCE);
                    }
                }, (Continuation<? super Object>)$completion);
            }
        };
    }
    
    private static final ReceiveChannel<Object> asChannel(@NotNull final CoroutineScope $this$asChannel, final Flow<?> flow) {
        return ProduceKt.produce$default($this$asChannel, null, 0, (Function2)new CombineKt$asChannel.CombineKt$asChannel$1((Flow)flow, (Continuation)null), 3, null);
    }
}
