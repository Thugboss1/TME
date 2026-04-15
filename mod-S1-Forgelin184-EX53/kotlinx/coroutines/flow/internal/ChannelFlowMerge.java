// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.sync.SemaphoreKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.ProducerScope;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.CoroutineScope;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B5\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u001f\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0094@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0014J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u000f\u001a\u00020\u0015H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016" }, d2 = { "Lkotlinx/coroutines/flow/internal/ChannelFlowMerge;", "T", "Lkotlinx/coroutines/flow/internal/ChannelFlow;", "flow", "Lkotlinx/coroutines/flow/Flow;", "concurrency", "", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "(Lkotlinx/coroutines/flow/Flow;ILkotlin/coroutines/CoroutineContext;I)V", "additionalToStringProps", "", "collectTo", "", "scope", "Lkotlinx/coroutines/channels/ProducerScope;", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "produceImpl", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/CoroutineScope;", "kotlinx-coroutines-core" })
public final class ChannelFlowMerge<T> extends ChannelFlow<T>
{
    private final Flow<Flow<T>> flow;
    private final int concurrency;
    
    @NotNull
    @Override
    protected ChannelFlow<T> create(@NotNull final CoroutineContext context, final int capacity) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new ChannelFlowMerge(this.flow, this.concurrency, context, capacity);
    }
    
    @NotNull
    @Override
    public ReceiveChannel<T> produceImpl(@NotNull final CoroutineScope scope) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return FlowCoroutineKt.flowProduce(scope, this.context, this.capacity, (Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ?>)this.getCollectToFun$kotlinx_coroutines_core());
    }
    
    @Nullable
    @Override
    protected Object collectTo(@NotNull final ProducerScope<? super T> scope, @NotNull final Continuation<? super Unit> $completion) {
        final Semaphore semaphore = SemaphoreKt.Semaphore$default(this.concurrency, 0, 2, null);
        final SendingCollector collector = new SendingCollector((SendChannel<? super T>)scope);
        final Job job = $completion.getContext().get((CoroutineContext.Key<Job>)Job.Key);
        final Flow $this$collect$iv = this.flow;
        final int $i$f$collect = 0;
        return $this$collect$iv.collect(new FlowCollector<Flow<? extends T>>(job, semaphore, scope, collector) {
            @Nullable
            @Override
            public Object emit(final Object value, @NotNull final Continuation $completion) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: instanceof      Lkotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1;
                //     4: ifeq            36
                //     7: aload_2         /* $completion */
                //     8: checkcast       Lkotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1;
                //    11: astore_3       
                //    12: aload_3        
                //    13: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.label:I
                //    16: ldc             -2147483648
                //    18: iand           
                //    19: ifeq            36
                //    22: aload_3        
                //    23: dup            
                //    24: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.label:I
                //    27: ldc             -2147483648
                //    29: isub           
                //    30: putfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.label:I
                //    33: goto            46
                //    36: new             Lkotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1;
                //    39: dup            
                //    40: aload_0         /* this */
                //    41: aload_2         /* $completion */
                //    42: invokespecial   kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.<init>:(Lkotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1;Lkotlin/coroutines/Continuation;)V
                //    45: astore_3        /* $continuation */
                //    46: aload_3         /* $continuation */
                //    47: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.result:Ljava/lang/Object;
                //    50: astore          $result
                //    52: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
                //    55: astore          5
                //    57: aload_3         /* $continuation */
                //    58: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.label:I
                //    61: tableswitch {
                //                0: 84
                //                1: 165
                //          default: 237
                //        }
                //    84: aload           $result
                //    86: invokestatic    kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
                //    89: aload_1         /* value */
                //    90: aload_3         /* $continuation */
                //    91: checkcast       Lkotlin/coroutines/Continuation;
                //    94: astore          6
                //    96: checkcast       Lkotlinx/coroutines/flow/Flow;
                //    99: astore          inner
                //   101: iconst_0       
                //   102: istore          $i$a$-collect-ChannelFlowMerge$collectTo$2
                //   104: aload_0         /* this */
                //   105: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1.$job$inlined:Lkotlinx/coroutines/Job;
                //   108: dup            
                //   109: ifnull          118
                //   112: invokestatic    kotlinx/coroutines/JobKt.ensureActive:(Lkotlinx/coroutines/Job;)V
                //   115: goto            119
                //   118: pop            
                //   119: aload_0         /* this */
                //   120: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1.$semaphore$inlined:Lkotlinx/coroutines/sync/Semaphore;
                //   123: aload_3         /* $continuation */
                //   124: aload_3         /* $continuation */
                //   125: aload_0         /* this */
                //   126: putfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$0:Ljava/lang/Object;
                //   129: aload_3         /* $continuation */
                //   130: aload_1         /* value */
                //   131: putfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$1:Ljava/lang/Object;
                //   134: aload_3         /* $continuation */
                //   135: aload           continuation
                //   137: putfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$2:Ljava/lang/Object;
                //   140: aload_3         /* $continuation */
                //   141: aload           inner
                //   143: putfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$3:Ljava/lang/Object;
                //   146: aload_3         /* $continuation */
                //   147: iconst_1       
                //   148: putfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.label:I
                //   151: invokeinterface kotlinx/coroutines/sync/Semaphore.acquire:(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
                //   156: dup            
                //   157: aload           5
                //   159: if_acmpne       203
                //   162: aload           5
                //   164: areturn        
                //   165: aload_3         /* $continuation */
                //   166: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$3:Ljava/lang/Object;
                //   169: checkcast       Lkotlinx/coroutines/flow/Flow;
                //   172: astore          inner
                //   174: aload_3         /* $continuation */
                //   175: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$2:Ljava/lang/Object;
                //   178: checkcast       Lkotlin/coroutines/Continuation;
                //   181: astore          continuation
                //   183: aload_3         /* $continuation */
                //   184: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$1:Ljava/lang/Object;
                //   187: astore_1        /* value */
                //   188: aload_3         /* $continuation */
                //   189: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$1.L$0:Ljava/lang/Object;
                //   192: checkcast       Lkotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1;
                //   195: astore_0        /* this */
                //   196: aload           $result
                //   198: invokestatic    kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
                //   201: aload           $result
                //   203: pop            
                //   204: aload_0         /* this */
                //   205: getfield        kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1.$scope$inlined:Lkotlinx/coroutines/channels/ProducerScope;
                //   208: checkcast       Lkotlinx/coroutines/CoroutineScope;
                //   211: aconst_null    
                //   212: aconst_null    
                //   213: new             Lkotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$lambda$1;
                //   216: dup            
                //   217: aload           inner
                //   219: aconst_null    
                //   220: aload_0         /* this */
                //   221: invokespecial   kotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1$lambda$1.<init>:(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/flow/internal/ChannelFlowMerge$collectTo$$inlined$collect$1;)V
                //   224: checkcast       Lkotlin/jvm/functions/Function2;
                //   227: iconst_3       
                //   228: aconst_null    
                //   229: invokestatic    kotlinx/coroutines/BuildersKt.launch$default:(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;
                //   232: pop            
                //   233: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
                //   236: areturn        
                //   237: new             Ljava/lang/IllegalStateException;
                //   240: dup            
                //   241: ldc             "call to 'resume' before 'invoke' with coroutine"
                //   243: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
                //   246: athrow         
                //    StackMapTable: 00 08 24 FC 00 09 07 00 21 FD 00 25 07 00 05 07 00 05 FF 00 21 00 09 07 00 02 07 00 05 07 00 54 07 00 21 07 00 05 07 00 05 07 00 54 07 00 56 01 00 01 07 00 5E 00 F8 00 2D FF 00 25 00 08 07 00 02 07 00 05 07 00 54 07 00 21 07 00 05 07 00 05 07 00 54 07 00 56 00 01 07 00 05 F9 00 21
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
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
                //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
                //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
                //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
                //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
                //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
                // 
                throw new IllegalStateException("An error occurred while decompiling this method.");
            }
        }, $completion);
    }
    
    @NotNull
    @Override
    public String additionalToStringProps() {
        return "concurrency=" + this.concurrency + ", ";
    }
    
    public ChannelFlowMerge(@NotNull final Flow<? extends Flow<? extends T>> flow, final int concurrency, @NotNull final CoroutineContext context, final int capacity) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(context, "context");
        super(context, capacity);
        this.flow = (Flow<Flow<T>>)flow;
        this.concurrency = concurrency;
    }
}
