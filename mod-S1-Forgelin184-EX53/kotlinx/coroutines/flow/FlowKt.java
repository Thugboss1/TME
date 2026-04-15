// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.flow;

import kotlin.collections.IndexedValue;
import kotlin.PublishedApi;
import java.util.Set;
import java.util.List;
import java.util.Collection;
import kotlinx.coroutines.Job;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.CoroutineStart;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlin.sequences.Sequence;
import kotlin.ranges.LongRange;
import kotlin.ranges.IntRange;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.CoroutineScope;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlin.BuilderInference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.ProducerScope;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.FlowPreview;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 4, d1 = { "kotlinx/coroutines/flow/FlowKt__BuildersKt", "kotlinx/coroutines/flow/FlowKt__ChannelsKt", "kotlinx/coroutines/flow/FlowKt__CollectKt", "kotlinx/coroutines/flow/FlowKt__CollectionKt", "kotlinx/coroutines/flow/FlowKt__ContextKt", "kotlinx/coroutines/flow/FlowKt__CountKt", "kotlinx/coroutines/flow/FlowKt__DelayKt", "kotlinx/coroutines/flow/FlowKt__DistinctKt", "kotlinx/coroutines/flow/FlowKt__EmittersKt", "kotlinx/coroutines/flow/FlowKt__ErrorsKt", "kotlinx/coroutines/flow/FlowKt__LimitKt", "kotlinx/coroutines/flow/FlowKt__MergeKt", "kotlinx/coroutines/flow/FlowKt__MigrationKt", "kotlinx/coroutines/flow/FlowKt__ReduceKt", "kotlinx/coroutines/flow/FlowKt__TransformKt", "kotlinx/coroutines/flow/FlowKt__ZipKt" })
public final class FlowKt
{
    @NotNull
    public static final String DEFAULT_CONCURRENCY_PROPERTY_NAME = "kotlinx.coroutines.flow.defaultConcurrency";
    
    public static final int getDEFAULT_CONCURRENCY() {
        return FlowKt__MergeKt.getDEFAULT_CONCURRENCY();
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> callbackFlow(@BuilderInference @NotNull final Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ?> block) {
        return FlowKt__BuildersKt.callbackFlow(block);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> channelFlow(@BuilderInference @NotNull final Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ?> block) {
        return FlowKt__BuildersKt.channelFlow(block);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, T4, T5, R> Flow<R> combine(@NotNull final Flow<? extends T1> flow, @NotNull final Flow<? extends T2> flow2, @NotNull final Flow<? extends T3> flow3, @NotNull final Flow<? extends T4> flow4, @NotNull final Flow<? extends T5> flow5, @NotNull final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__ZipKt.combine((Flow<?>)flow, (Flow<?>)flow2, (Flow<?>)flow3, (Flow<?>)flow4, (Flow<?>)flow5, (Function6<? super Object, ? super Object, ? super Object, ? super Object, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, T4, R> Flow<R> combine(@NotNull final Flow<? extends T1> flow, @NotNull final Flow<? extends T2> flow2, @NotNull final Flow<? extends T3> flow3, @NotNull final Flow<? extends T4> flow4, @NotNull final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__ZipKt.combine((Flow<?>)flow, (Flow<?>)flow2, (Flow<?>)flow3, (Flow<?>)flow4, (Function5<? super Object, ? super Object, ? super Object, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, R> Flow<R> combine(@NotNull final Flow<? extends T1> flow, @NotNull final Flow<? extends T2> flow2, @NotNull final Flow<? extends T3> flow3, @BuilderInference @NotNull final Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__ZipKt.combine((Flow<?>)flow, (Flow<?>)flow2, (Flow<?>)flow3, (Function4<? super Object, ? super Object, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, R> Flow<R> combine(@NotNull final Flow<? extends T1> flow, @NotNull final Flow<? extends T2> flow2, @NotNull final Function3<? super T1, ? super T2, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__ZipKt.combine((Flow<?>)flow, (Flow<?>)flow2, (Function3<? super Object, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, T4, T5, R> Flow<R> combineTransform(@NotNull final Flow<? extends T1> flow, @NotNull final Flow<? extends T2> flow2, @NotNull final Flow<? extends T3> flow3, @NotNull final Flow<? extends T4> flow4, @NotNull final Flow<? extends T5> flow5, @BuilderInference @NotNull final Function7<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super Unit>, ?> transform) {
        return FlowKt__ZipKt.combineTransform((Flow<?>)flow, (Flow<?>)flow2, (Flow<?>)flow3, (Flow<?>)flow4, (Flow<?>)flow5, (Function7<? super FlowCollector<? super R>, ? super Object, ? super Object, ? super Object, ? super Object, ? super Object, ? super Continuation<? super Unit>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, T4, R> Flow<R> combineTransform(@NotNull final Flow<? extends T1> flow, @NotNull final Flow<? extends T2> flow2, @NotNull final Flow<? extends T3> flow3, @NotNull final Flow<? extends T4> flow4, @BuilderInference @NotNull final Function6<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super Unit>, ?> transform) {
        return FlowKt__ZipKt.combineTransform((Flow<?>)flow, (Flow<?>)flow2, (Flow<?>)flow3, (Flow<?>)flow4, (Function6<? super FlowCollector<? super R>, ? super Object, ? super Object, ? super Object, ? super Object, ? super Continuation<? super Unit>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, T3, R> Flow<R> combineTransform(@NotNull final Flow<? extends T1> flow, @NotNull final Flow<? extends T2> flow2, @NotNull final Flow<? extends T3> flow3, @BuilderInference @NotNull final Function5<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super Continuation<? super Unit>, ?> transform) {
        return FlowKt__ZipKt.combineTransform((Flow<?>)flow, (Flow<?>)flow2, (Flow<?>)flow3, (Function5<? super FlowCollector<? super R>, ? super Object, ? super Object, ? super Object, ? super Continuation<? super Unit>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, R> Flow<R> combineTransform(@NotNull final Flow<? extends T1> flow, @NotNull final Flow<? extends T2> flow2, @BuilderInference @NotNull final Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ?> transform) {
        return FlowKt__ZipKt.combineTransform((Flow<?>)flow, (Flow<?>)flow2, (Function4<? super FlowCollector<? super R>, ? super Object, ? super Object, ? super Continuation<? super Unit>, ?>)transform);
    }
    
    @NotNull
    public static final <T> Flow<T> emptyFlow() {
        return FlowKt__BuildersKt.emptyFlow();
    }
    
    @NotNull
    public static final <T> Flow<T> flow(@BuilderInference @NotNull final Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ?> block) {
        return FlowKt__BuildersKt.flow(block);
    }
    
    @NotNull
    public static final <T> Flow<T> flowOf(final T value) {
        return FlowKt__BuildersKt.flowOf(value);
    }
    
    @NotNull
    public static final <T> Flow<T> flowOf(@NotNull final T... elements) {
        return FlowKt__BuildersKt.flowOf(elements);
    }
    
    @Deprecated(message = "Use channelFlow with awaitClose { } instead of flowViaChannel and invokeOnClose { }.", level = DeprecationLevel.WARNING)
    @FlowPreview
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> flowViaChannel(final int bufferSize, @BuilderInference @NotNull final Function2<? super CoroutineScope, ? super SendChannel<? super T>, Unit> block) {
        return FlowKt__BuildersKt.flowViaChannel(bufferSize, block);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull final Function0<? extends T> $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }
    
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull final T[] $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }
    
    @NotNull
    public static final Flow<Integer> asFlow(@NotNull final int[] $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }
    
    @NotNull
    public static final Flow<Long> asFlow(@NotNull final long[] $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }
    
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull final Iterable<? extends T> $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }
    
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull final Iterator<? extends T> $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }
    
    @NotNull
    public static final Flow<Integer> asFlow(@NotNull final IntRange $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }
    
    @NotNull
    public static final Flow<Long> asFlow(@NotNull final LongRange $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }
    
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull final Sequence<? extends T> $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull final BroadcastChannel<T> $this$asFlow) {
        return FlowKt__ChannelsKt.asFlow($this$asFlow);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull final Function1<? super Continuation<? super T>, ?> $this$asFlow) {
        return FlowKt__BuildersKt.asFlow($this$asFlow);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> BroadcastChannel<T> broadcastIn(@NotNull final Flow<? extends T> $this$broadcastIn, @NotNull final CoroutineScope scope, @NotNull final CoroutineStart start) {
        return FlowKt__ChannelsKt.broadcastIn($this$broadcastIn, scope, start);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> buffer(@NotNull final Flow<? extends T> $this$buffer, final int capacity) {
        return FlowKt__ContextKt.buffer($this$buffer, capacity);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> catch(@NotNull final Flow<? extends T> $this$catch, @NotNull final Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ?> action) {
        return FlowKt__ErrorsKt.catch($this$catch, action);
    }
    
    @Nullable
    public static final <T> Object catchImpl(@NotNull final Flow<? extends T> $this$catchImpl, @NotNull final FlowCollector<? super T> collector, @NotNull final Continuation<? super Throwable> $completion) {
        return FlowKt__ErrorsKt.catchImpl((Flow<?>)$this$catchImpl, (FlowCollector<? super Object>)collector, $completion);
    }
    
    @Nullable
    public static final Object collect(@NotNull final Flow<?> $this$collect, @NotNull final Continuation<? super Unit> $completion) {
        return FlowKt__CollectKt.collect($this$collect, $completion);
    }
    
    @Nullable
    public static final <T> Object collect(@NotNull final Flow<? extends T> $this$collect, @NotNull final Function2<? super T, ? super Continuation<? super Unit>, ?> action, @NotNull final Continuation<? super Unit> $completion) {
        return FlowKt__CollectKt.collect((Flow<?>)$this$collect, (Function2<? super Object, ? super Continuation<? super Unit>, ?>)action, $completion);
    }
    
    @Nullable
    private static final Object collect$$forInline(@NotNull final Flow $this$collect, @NotNull final Function2 action, @NotNull final Continuation $completion) {
        return FlowKt__CollectKt.collect((Flow<?>)$this$collect, (Function2<? super Object, ? super Continuation<? super Unit>, ?>)action, (Continuation<? super Unit>)$completion);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object collectIndexed(@NotNull final Flow<? extends T> $this$collectIndexed, @NotNull final Function3<? super Integer, ? super T, ? super Continuation<? super Unit>, ?> action, @NotNull final Continuation<? super Unit> $completion) {
        return FlowKt__CollectKt.collectIndexed((Flow<?>)$this$collectIndexed, (Function3<? super Integer, ? super Object, ? super Continuation<? super Unit>, ?>)action, $completion);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    private static final Object collectIndexed$$forInline(@NotNull final Flow $this$collectIndexed, @NotNull final Function3 action, @NotNull final Continuation $completion) {
        return FlowKt__CollectKt.collectIndexed((Flow<?>)$this$collectIndexed, (Function3<? super Integer, ? super Object, ? super Continuation<? super Unit>, ?>)action, (Continuation<? super Unit>)$completion);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object collectLatest(@NotNull final Flow<? extends T> $this$collectLatest, @NotNull final Function2<? super T, ? super Continuation<? super Unit>, ?> action, @NotNull final Continuation<? super Unit> $completion) {
        return FlowKt__CollectKt.collectLatest((Flow<?>)$this$collectLatest, (Function2<? super Object, ? super Continuation<? super Unit>, ?>)action, $completion);
    }
    
    @JvmName(name = "flowCombine")
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, R> Flow<R> flowCombine(@NotNull final Flow<? extends T1> $this$combine, @NotNull final Flow<? extends T2> flow, @NotNull final Function3<? super T1, ? super T2, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__ZipKt.flowCombine((Flow<?>)$this$combine, (Flow<?>)flow, (Function3<? super Object, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(imports = {}, expression = "combine(this, other, other2, other3, transform)"))
    @NotNull
    @java.lang.Deprecated
    public static final <T1, T2, T3, T4, T5, R> Flow<R> combineLatest(@NotNull final Flow<? extends T1> $this$combineLatest, @NotNull final Flow<? extends T2> other, @NotNull final Flow<? extends T3> other2, @NotNull final Flow<? extends T4> other3, @NotNull final Flow<? extends T5> other4, @NotNull final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__MigrationKt.combineLatest((Flow<?>)$this$combineLatest, (Flow<?>)other, (Flow<?>)other2, (Flow<?>)other3, (Flow<?>)other4, (Function6<? super Object, ? super Object, ? super Object, ? super Object, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(imports = {}, expression = "combine(this, other, other2, other3, transform)"))
    @NotNull
    @java.lang.Deprecated
    public static final <T1, T2, T3, T4, R> Flow<R> combineLatest(@NotNull final Flow<? extends T1> $this$combineLatest, @NotNull final Flow<? extends T2> other, @NotNull final Flow<? extends T3> other2, @NotNull final Flow<? extends T4> other3, @NotNull final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__MigrationKt.combineLatest((Flow<?>)$this$combineLatest, (Flow<?>)other, (Flow<?>)other2, (Flow<?>)other3, (Function5<? super Object, ? super Object, ? super Object, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(imports = {}, expression = "combine(this, other, other2, transform)"))
    @NotNull
    @java.lang.Deprecated
    public static final <T1, T2, T3, R> Flow<R> combineLatest(@NotNull final Flow<? extends T1> $this$combineLatest, @NotNull final Flow<? extends T2> other, @NotNull final Flow<? extends T3> other2, @NotNull final Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__MigrationKt.combineLatest((Flow<?>)$this$combineLatest, (Flow<?>)other, (Flow<?>)other2, (Function4<? super Object, ? super Object, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'combineLatest' is 'combine'", replaceWith = @ReplaceWith(imports = {}, expression = "this.combine(other, transform)"))
    @NotNull
    @java.lang.Deprecated
    public static final <T1, T2, R> Flow<R> combineLatest(@NotNull final Flow<? extends T1> $this$combineLatest, @NotNull final Flow<? extends T2> other, @NotNull final Function3<? super T1, ? super T2, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__MigrationKt.combineLatest((Flow<?>)$this$combineLatest, (Flow<?>)other, (Function3<? super Object, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @JvmName(name = "flowCombineTransform")
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, R> Flow<R> flowCombineTransform(@NotNull final Flow<? extends T1> $this$combineTransform, @NotNull final Flow<? extends T2> flow, @BuilderInference @NotNull final Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ?> transform) {
        return FlowKt__ZipKt.flowCombineTransform((Flow<?>)$this$combineTransform, (Flow<?>)flow, (Function4<? super FlowCollector<? super R>, ? super Object, ? super Object, ? super Continuation<? super Unit>, ?>)transform);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'compose' is 'let'", replaceWith = @ReplaceWith(imports = {}, expression = "let(transformer)"))
    @NotNull
    @java.lang.Deprecated
    public static final <T, R> Flow<R> compose(@NotNull final Flow<? extends T> $this$compose, @NotNull final Function1<? super Flow<? extends T>, ? extends Flow<? extends R>> transformer) {
        return FlowKt__MigrationKt.compose((Flow<?>)$this$compose, (Function1<? super Flow<?>, ? extends Flow<? extends R>>)transformer);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatMap' is 'flatMapConcat'", replaceWith = @ReplaceWith(imports = {}, expression = "flatMapConcat(mapper)"))
    @NotNull
    @java.lang.Deprecated
    public static final <T, R> Flow<R> concatMap(@NotNull final Flow<? extends T> $this$concatMap, @NotNull final Function1<? super T, ? extends Flow<? extends R>> mapper) {
        return FlowKt__MigrationKt.concatMap((Flow<?>)$this$concatMap, (Function1<? super Object, ? extends Flow<? extends R>>)mapper);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emit(value) }'", replaceWith = @ReplaceWith(imports = {}, expression = "onCompletion { emit(value) }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> concatWith(@NotNull final Flow<? extends T> $this$concatWith, final T value) {
        return FlowKt__MigrationKt.concatWith($this$concatWith, value);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'concatWith' is 'onCompletion'. Use 'onCompletion { emitAll(other) }'", replaceWith = @ReplaceWith(imports = {}, expression = "onCompletion { emitAll(other) }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> concatWith(@NotNull final Flow<? extends T> $this$concatWith, @NotNull final Flow<? extends T> other) {
        return FlowKt__MigrationKt.concatWith($this$concatWith, other);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> conflate(@NotNull final Flow<? extends T> $this$conflate) {
        return FlowKt__ContextKt.conflate($this$conflate);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> consumeAsFlow(@NotNull final ReceiveChannel<? extends T> $this$consumeAsFlow) {
        return FlowKt__ChannelsKt.consumeAsFlow($this$consumeAsFlow);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object count(@NotNull final Flow<? extends T> $this$count, @NotNull final Continuation<? super Integer> $completion) {
        return FlowKt__CountKt.count((Flow<?>)$this$count, $completion);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object count(@NotNull final Flow<? extends T> $this$count, @NotNull final Function2<? super T, ? super Continuation<? super Boolean>, ?> predicate, @NotNull final Continuation<? super Integer> $completion) {
        return FlowKt__CountKt.count((Flow<?>)$this$count, (Function2<? super Object, ? super Continuation<? super Boolean>, ?>)predicate, $completion);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> debounce(@NotNull final Flow<? extends T> $this$debounce, final long timeoutMillis) {
        return FlowKt__DelayKt.debounce($this$debounce, timeoutMillis);
    }
    
    @Deprecated(level = DeprecationLevel.WARNING, message = "Use 'onEach { delay(timeMillis) }'", replaceWith = @ReplaceWith(imports = {}, expression = "onEach { delay(timeMillis) }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> delayEach(@NotNull final Flow<? extends T> $this$delayEach, final long timeMillis) {
        return FlowKt__MigrationKt.delayEach($this$delayEach, timeMillis);
    }
    
    @Deprecated(level = DeprecationLevel.WARNING, message = "Use 'onStart { delay(timeMillis) }'", replaceWith = @ReplaceWith(imports = {}, expression = "onStart { delay(timeMillis) }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> delayFlow(@NotNull final Flow<? extends T> $this$delayFlow, final long timeMillis) {
        return FlowKt__MigrationKt.delayFlow($this$delayFlow, timeMillis);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> distinctUntilChanged(@NotNull final Flow<? extends T> $this$distinctUntilChanged) {
        return FlowKt__DistinctKt.distinctUntilChanged($this$distinctUntilChanged);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> distinctUntilChanged(@NotNull final Flow<? extends T> $this$distinctUntilChanged, @NotNull final Function2<? super T, ? super T, Boolean> areEquivalent) {
        return FlowKt__DistinctKt.distinctUntilChanged($this$distinctUntilChanged, areEquivalent);
    }
    
    @FlowPreview
    @NotNull
    public static final <T, K> Flow<T> distinctUntilChangedBy(@NotNull final Flow<? extends T> $this$distinctUntilChangedBy, @NotNull final Function1<? super T, ? extends K> keySelector) {
        return FlowKt__DistinctKt.distinctUntilChangedBy($this$distinctUntilChangedBy, (Function1<? super T, ?>)keySelector);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> drop(@NotNull final Flow<? extends T> $this$drop, final int count) {
        return FlowKt__LimitKt.drop($this$drop, count);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> dropWhile(@NotNull final Flow<? extends T> $this$dropWhile, @NotNull final Function2<? super T, ? super Continuation<? super Boolean>, ?> predicate) {
        return FlowKt__LimitKt.dropWhile($this$dropWhile, predicate);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object emitAll(@NotNull final FlowCollector<? super T> $this$emitAll, @NotNull final ReceiveChannel<? extends T> channel, @NotNull final Continuation<? super Unit> $completion) {
        return FlowKt__ChannelsKt.emitAll((FlowCollector<? super Object>)$this$emitAll, (ReceiveChannel<?>)channel, $completion);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object emitAll(@NotNull final FlowCollector<? super T> $this$emitAll, @NotNull final Flow<? extends T> flow, @NotNull final Continuation<? super Unit> $completion) {
        return FlowKt__CollectKt.emitAll((FlowCollector<? super Object>)$this$emitAll, (Flow<?>)flow, $completion);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    private static final Object emitAll$$forInline(@NotNull final FlowCollector $this$emitAll, @NotNull final Flow flow, @NotNull final Continuation $completion) {
        return FlowKt__CollectKt.emitAll((FlowCollector<? super Object>)$this$emitAll, (Flow<?>)flow, (Continuation<? super Unit>)$completion);
    }
    
    @NotNull
    public static final <T> Flow<T> filter(@NotNull final Flow<? extends T> $this$filter, @NotNull final Function2<? super T, ? super Continuation<? super Boolean>, ?> predicate) {
        return FlowKt__TransformKt.filter($this$filter, predicate);
    }
    
    @NotNull
    public static final <T> Flow<T> filterNot(@NotNull final Flow<? extends T> $this$filterNot, @NotNull final Function2<? super T, ? super Continuation<? super Boolean>, ?> predicate) {
        return FlowKt__TransformKt.filterNot($this$filterNot, predicate);
    }
    
    @NotNull
    public static final <T> Flow<T> filterNotNull(@NotNull final Flow<? extends T> $this$filterNotNull) {
        return FlowKt__TransformKt.filterNotNull($this$filterNotNull);
    }
    
    @Nullable
    public static final <T> Object first(@NotNull final Flow<? extends T> $this$first, @NotNull final Continuation<? super T> $completion) {
        return FlowKt__ReduceKt.first((Flow<?>)$this$first, (Continuation<? super Object>)$completion);
    }
    
    @Nullable
    public static final <T> Object first(@NotNull final Flow<? extends T> $this$first, @NotNull final Function2<? super T, ? super Continuation<? super Boolean>, ?> predicate, @NotNull final Continuation<? super T> $completion) {
        return FlowKt__ReduceKt.first((Flow<?>)$this$first, (Function2<? super Object, ? super Continuation<? super Boolean>, ?>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @NotNull
    public static final ReceiveChannel<Unit> fixedPeriodTicker(@NotNull final CoroutineScope $this$fixedPeriodTicker, final long delayMillis, final long initialDelayMillis) {
        return FlowKt__DelayKt.fixedPeriodTicker($this$fixedPeriodTicker, delayMillis, initialDelayMillis);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue is named flatMapConcat", replaceWith = @ReplaceWith(imports = {}, expression = "flatMapConcat(mapper)"))
    @NotNull
    @java.lang.Deprecated
    public static final <T, R> Flow<R> flatMap(@NotNull final Flow<? extends T> $this$flatMap, @NotNull final Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ?> mapper) {
        return FlowKt__MigrationKt.flatMap((Flow<?>)$this$flatMap, (Function2<? super Object, ? super Continuation<? super Flow<? extends R>>, ?>)mapper);
    }
    
    @FlowPreview
    @NotNull
    public static final <T, R> Flow<R> flatMapConcat(@NotNull final Flow<? extends T> $this$flatMapConcat, @NotNull final Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ?> transform) {
        return FlowKt__MergeKt.flatMapConcat((Flow<?>)$this$flatMapConcat, (Function2<? super Object, ? super Continuation<? super Flow<? extends R>>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> Flow<R> flatMapLatest(@NotNull final Flow<? extends T> $this$flatMapLatest, @BuilderInference @NotNull final Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ?> transform) {
        return FlowKt__MergeKt.flatMapLatest((Flow<?>)$this$flatMapLatest, (Function2<? super Object, ? super Continuation<? super Flow<? extends R>>, ?>)transform);
    }
    
    @FlowPreview
    @NotNull
    public static final <T, R> Flow<R> flatMapMerge(@NotNull final Flow<? extends T> $this$flatMapMerge, final int concurrency, @NotNull final Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ?> transform) {
        return FlowKt__MergeKt.flatMapMerge((Flow<?>)$this$flatMapMerge, concurrency, (Function2<? super Object, ? super Continuation<? super Flow<? extends R>>, ?>)transform);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'flatten' is 'flattenConcat'", replaceWith = @ReplaceWith(imports = {}, expression = "flattenConcat()"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> flatten(@NotNull final Flow<? extends Flow<? extends T>> $this$flatten) {
        return FlowKt__MigrationKt.flatten($this$flatten);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> flattenConcat(@NotNull final Flow<? extends Flow<? extends T>> $this$flattenConcat) {
        return FlowKt__MergeKt.flattenConcat($this$flattenConcat);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> flattenMerge(@NotNull final Flow<? extends Flow<? extends T>> $this$flattenMerge, final int concurrency) {
        return FlowKt__MergeKt.flattenMerge($this$flattenMerge, concurrency);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> flowOn(@NotNull final Flow<? extends T> $this$flowOn, @NotNull final CoroutineContext context) {
        return FlowKt__ContextKt.flowOn($this$flowOn, context);
    }
    
    @Deprecated(message = "flowWith is deprecated without replacement, please refer to its KDoc for an explanation", level = DeprecationLevel.ERROR)
    @FlowPreview
    @NotNull
    @java.lang.Deprecated
    public static final <T, R> Flow<R> flowWith(@NotNull final Flow<? extends T> $this$flowWith, @NotNull final CoroutineContext flowContext, final int bufferSize, @NotNull final Function1<? super Flow<? extends T>, ? extends Flow<? extends R>> builder) {
        return FlowKt__ContextKt.flowWith((Flow<?>)$this$flowWith, flowContext, bufferSize, (Function1<? super Flow<?>, ? extends Flow<? extends R>>)builder);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T, R> Object fold(@NotNull final Flow<? extends T> $this$fold, final R initial, @NotNull final Function3<? super R, ? super T, ? super Continuation<? super R>, ?> operation, @NotNull final Continuation<? super R> $completion) {
        return FlowKt__ReduceKt.fold((Flow<?>)$this$fold, initial, (Function3<? super R, ? super Object, ? super Continuation<? super R>, ?>)operation, $completion);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    private static final Object fold$$forInline(@NotNull final Flow $this$fold, final Object initial, @NotNull final Function3 operation, @NotNull final Continuation $completion) {
        return FlowKt__ReduceKt.fold((Flow<?>)$this$fold, initial, (Function3<? super Object, ? super Object, ? super Continuation<? super Object>, ?>)operation, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'forEach' is 'collect'", replaceWith = @ReplaceWith(imports = {}, expression = "collect(block)"))
    @java.lang.Deprecated
    public static final <T> void forEach(@NotNull final Flow<? extends T> $this$forEach, @NotNull final Function2<? super T, ? super Continuation<? super Unit>, ?> action) {
        FlowKt__MigrationKt.forEach((Flow<?>)$this$forEach, (Function2<? super Object, ? super Continuation<? super Unit>, ?>)action);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Job launchIn(@NotNull final Flow<? extends T> $this$launchIn, @NotNull final CoroutineScope scope) {
        return FlowKt__CollectKt.launchIn((Flow<?>)$this$launchIn, scope);
    }
    
    @NotNull
    public static final <T, R> Flow<R> map(@NotNull final Flow<? extends T> $this$map, @NotNull final Function2<? super T, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__TransformKt.map((Flow<?>)$this$map, (Function2<? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> Flow<R> mapLatest(@NotNull final Flow<? extends T> $this$mapLatest, @BuilderInference @NotNull final Function2<? super T, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__MergeKt.mapLatest((Flow<?>)$this$mapLatest, (Function2<? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @NotNull
    public static final <T, R> Flow<R> mapNotNull(@NotNull final Flow<? extends T> $this$mapNotNull, @NotNull final Function2<? super T, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__TransformKt.mapNotNull((Flow<?>)$this$mapNotNull, (Function2<? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'merge' is 'flattenConcat'", replaceWith = @ReplaceWith(imports = {}, expression = "flattenConcat()"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> merge(@NotNull final Flow<? extends Flow<? extends T>> $this$merge) {
        return FlowKt__MigrationKt.merge($this$merge);
    }
    
    @Deprecated(message = "Collect flow in the desired context instead", level = DeprecationLevel.ERROR)
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> observeOn(@NotNull final Flow<? extends T> $this$observeOn, @NotNull final CoroutineContext context) {
        return FlowKt__MigrationKt.observeOn($this$observeOn, context);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> onCompletion(@NotNull final Flow<? extends T> $this$onCompletion, @NotNull final Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ?> action) {
        return FlowKt__EmittersKt.onCompletion($this$onCompletion, action);
    }
    
    @NotNull
    public static final <T> Flow<T> onEach(@NotNull final Flow<? extends T> $this$onEach, @NotNull final Function2<? super T, ? super Continuation<? super Unit>, ?> action) {
        return FlowKt__TransformKt.onEach($this$onEach, action);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Use catch { e -> if (predicate(e)) emitAll(fallback) else throw e }", replaceWith = @ReplaceWith(imports = {}, expression = "catch { e -> if (predicate(e)) emitAll(fallback) else throw e }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> onErrorCollect(@NotNull final Flow<? extends T> $this$onErrorCollect, @NotNull final Flow<? extends T> fallback, @NotNull final Function1<? super Throwable, Boolean> predicate) {
        return FlowKt__ErrorsKt.onErrorCollect($this$onErrorCollect, fallback, predicate);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @ReplaceWith(imports = {}, expression = "catch { emitAll(fallback) }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> onErrorResume(@NotNull final Flow<? extends T> $this$onErrorResume, @NotNull final Flow<? extends T> fallback) {
        return FlowKt__MigrationKt.onErrorResume($this$onErrorResume, fallback);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emitAll(fallback) }'", replaceWith = @ReplaceWith(imports = {}, expression = "catch { emitAll(fallback) }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> onErrorResumeNext(@NotNull final Flow<? extends T> $this$onErrorResumeNext, @NotNull final Flow<? extends T> fallback) {
        return FlowKt__MigrationKt.onErrorResumeNext($this$onErrorResumeNext, fallback);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { emit(fallback) }'", replaceWith = @ReplaceWith(imports = {}, expression = "catch { emit(fallback) }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> onErrorReturn(@NotNull final Flow<? extends T> $this$onErrorReturn, final T fallback) {
        return FlowKt__MigrationKt.onErrorReturn($this$onErrorReturn, fallback);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'onErrorXxx' is 'catch'. Use 'catch { e -> if (predicate(e)) emit(fallback) else throw e }'", replaceWith = @ReplaceWith(imports = {}, expression = "catch { e -> if (predicate(e)) emit(fallback) else throw e }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> onErrorReturn(@NotNull final Flow<? extends T> $this$onErrorReturn, final T fallback, @NotNull final Function1<? super Throwable, Boolean> predicate) {
        return FlowKt__MigrationKt.onErrorReturn($this$onErrorReturn, fallback, predicate);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> onStart(@NotNull final Flow<? extends T> $this$onStart, @NotNull final Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ?> action) {
        return FlowKt__EmittersKt.onStart($this$onStart, action);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> ReceiveChannel<T> produceIn(@NotNull final Flow<? extends T> $this$produceIn, @NotNull final CoroutineScope scope) {
        return FlowKt__ChannelsKt.produceIn($this$produceIn, scope);
    }
    
    @Deprecated(message = "Collect flow in the desired context instead", level = DeprecationLevel.ERROR)
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> publishOn(@NotNull final Flow<? extends T> $this$publishOn, @NotNull final CoroutineContext context) {
        return FlowKt__MigrationKt.publishOn($this$publishOn, context);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <S, T extends S> Object reduce(@NotNull final Flow<? extends T> $this$reduce, @NotNull final Function3<? super S, ? super T, ? super Continuation<? super S>, ?> operation, @NotNull final Continuation<? super S> $completion) {
        return FlowKt__ReduceKt.reduce((Flow<?>)$this$reduce, (Function3<? super Object, ? super Object, ? super Continuation<? super Object>, ?>)operation, (Continuation<? super Object>)$completion);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> retry(@NotNull final Flow<? extends T> $this$retry, final long retries, @NotNull final Function2<? super Throwable, ? super Continuation<? super Boolean>, ?> predicate) {
        return FlowKt__ErrorsKt.retry($this$retry, retries, predicate);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> retryWhen(@NotNull final Flow<? extends T> $this$retryWhen, @NotNull final Function4<? super FlowCollector<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ?> predicate) {
        return FlowKt__ErrorsKt.retryWhen($this$retryWhen, predicate);
    }
    
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> sample(@NotNull final Flow<? extends T> $this$sample, final long periodMillis) {
        return FlowKt__DelayKt.sample($this$sample, periodMillis);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> Flow<R> scan(@NotNull final Flow<? extends T> $this$scan, final R initial, @BuilderInference @NotNull final Function3<? super R, ? super T, ? super Continuation<? super R>, ?> operation) {
        return FlowKt__TransformKt.scan((Flow<?>)$this$scan, initial, (Function3<? super R, ? super Object, ? super Continuation<? super R>, ?>)operation);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow has less verbose 'scan' shortcut", replaceWith = @ReplaceWith(imports = {}, expression = "scan(initial, operation)"))
    @NotNull
    @java.lang.Deprecated
    public static final <T, R> Flow<R> scanFold(@NotNull final Flow<? extends T> $this$scanFold, final R initial, @BuilderInference @NotNull final Function3<? super R, ? super T, ? super Continuation<? super R>, ?> operation) {
        return FlowKt__MigrationKt.scanFold((Flow<?>)$this$scanFold, initial, (Function3<? super R, ? super Object, ? super Continuation<? super R>, ?>)operation);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> scanReduce(@NotNull final Flow<? extends T> $this$scanReduce, @NotNull final Function3<? super T, ? super T, ? super Continuation<? super T>, ?> operation) {
        return FlowKt__TransformKt.scanReduce($this$scanReduce, operation);
    }
    
    @Nullable
    public static final <T> Object single(@NotNull final Flow<? extends T> $this$single, @NotNull final Continuation<? super T> $completion) {
        return FlowKt__ReduceKt.single((Flow<?>)$this$single, (Continuation<? super Object>)$completion);
    }
    
    @Nullable
    public static final <T> Object singleOrNull(@NotNull final Flow<? extends T> $this$singleOrNull, @NotNull final Continuation<? super T> $completion) {
        return FlowKt__ReduceKt.singleOrNull((Flow<?>)$this$singleOrNull, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'skip' is 'drop'", replaceWith = @ReplaceWith(imports = {}, expression = "drop(count)"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> skip(@NotNull final Flow<? extends T> $this$skip, final int count) {
        return FlowKt__MigrationKt.skip($this$skip, count);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emit(value) }'", replaceWith = @ReplaceWith(imports = {}, expression = "onStart { emit(value) }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> startWith(@NotNull final Flow<? extends T> $this$startWith, final T value) {
        return FlowKt__MigrationKt.startWith($this$startWith, value);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogue of 'startWith' is 'onStart'. Use 'onStart { emitAll(other) }'", replaceWith = @ReplaceWith(imports = {}, expression = "onStart { emitAll(other) }"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> startWith(@NotNull final Flow<? extends T> $this$startWith, @NotNull final Flow<? extends T> other) {
        return FlowKt__MigrationKt.startWith($this$startWith, other);
    }
    
    @Deprecated(message = "Use launchIn with onEach, onCompletion and catch operators instead", level = DeprecationLevel.ERROR)
    @java.lang.Deprecated
    public static final <T> void subscribe(@NotNull final Flow<? extends T> $this$subscribe) {
        FlowKt__MigrationKt.subscribe((Flow<?>)$this$subscribe);
    }
    
    @Deprecated(message = "Use launchIn with onEach, onCompletion and catch operators instead", level = DeprecationLevel.ERROR)
    @java.lang.Deprecated
    public static final <T> void subscribe(@NotNull final Flow<? extends T> $this$subscribe, @NotNull final Function2<? super T, ? super Continuation<? super Unit>, ?> onEach) {
        FlowKt__MigrationKt.subscribe((Flow<?>)$this$subscribe, (Function2<? super Object, ? super Continuation<? super Unit>, ?>)onEach);
    }
    
    @Deprecated(message = "Use launchIn with onEach, onCompletion and catch operators instead", level = DeprecationLevel.ERROR)
    @java.lang.Deprecated
    public static final <T> void subscribe(@NotNull final Flow<? extends T> $this$subscribe, @NotNull final Function2<? super T, ? super Continuation<? super Unit>, ?> onEach, @NotNull final Function2<? super Throwable, ? super Continuation<? super Unit>, ?> onError) {
        FlowKt__MigrationKt.subscribe((Flow<?>)$this$subscribe, (Function2<? super Object, ? super Continuation<? super Unit>, ?>)onEach, onError);
    }
    
    @Deprecated(message = "Use flowOn instead", level = DeprecationLevel.ERROR)
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> subscribeOn(@NotNull final Flow<? extends T> $this$subscribeOn, @NotNull final CoroutineContext context) {
        return FlowKt__MigrationKt.subscribeOn($this$subscribeOn, context);
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Flow analogues of 'switchMap' are 'transformLatest', 'flatMapLatest' and 'mapLatest'", replaceWith = @ReplaceWith(imports = {}, expression = "this.flatMapLatest(transform)"))
    @NotNull
    @java.lang.Deprecated
    public static final <T, R> Flow<R> switchMap(@NotNull final Flow<? extends T> $this$switchMap, @NotNull final Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ?> transform) {
        return FlowKt__MigrationKt.switchMap((Flow<?>)$this$switchMap, (Function2<? super Object, ? super Continuation<? super Flow<? extends R>>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> take(@NotNull final Flow<? extends T> $this$take, final int count) {
        return FlowKt__LimitKt.take($this$take, count);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> takeWhile(@NotNull final Flow<? extends T> $this$takeWhile, @NotNull final Function2<? super T, ? super Continuation<? super Boolean>, ?> predicate) {
        return FlowKt__LimitKt.takeWhile($this$takeWhile, predicate);
    }
    
    @Nullable
    public static final <T, C extends Collection<? super T>> Object toCollection(@NotNull final Flow<? extends T> $this$toCollection, @NotNull final C destination, @NotNull final Continuation<? super C> $completion) {
        return FlowKt__CollectionKt.toCollection((Flow<?>)$this$toCollection, destination, $completion);
    }
    
    @Nullable
    public static final <T> Object toList(@NotNull final Flow<? extends T> $this$toList, @NotNull final List<T> destination, @NotNull final Continuation<? super List<? extends T>> $completion) {
        return FlowKt__CollectionKt.toList($this$toList, destination, $completion);
    }
    
    @Nullable
    public static final <T> Object toSet(@NotNull final Flow<? extends T> $this$toSet, @NotNull final Set<T> destination, @NotNull final Continuation<? super Set<? extends T>> $completion) {
        return FlowKt__CollectionKt.toSet($this$toSet, destination, $completion);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> Flow<R> transform(@NotNull final Flow<? extends T> $this$transform, @BuilderInference @NotNull final Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ?> transform) {
        return FlowKt__EmittersKt.transform((Flow<?>)$this$transform, (Function3<? super FlowCollector<? super R>, ? super Object, ? super Continuation<? super Unit>, ?>)transform);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> Flow<R> transformLatest(@NotNull final Flow<? extends T> $this$transformLatest, @BuilderInference @NotNull final Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ?> transform) {
        return FlowKt__MergeKt.transformLatest((Flow<?>)$this$transformLatest, (Function3<? super FlowCollector<? super R>, ? super Object, ? super Continuation<? super Unit>, ?>)transform);
    }
    
    @PublishedApi
    @NotNull
    public static final <T, R> Flow<R> unsafeTransform(@NotNull final Flow<? extends T> $this$unsafeTransform, @BuilderInference @NotNull final Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ?> transform) {
        return FlowKt__EmittersKt.unsafeTransform((Flow<?>)$this$unsafeTransform, (Function3<? super FlowCollector<? super R>, ? super Object, ? super Continuation<? super Unit>, ?>)transform);
    }
    
    @Deprecated(message = "withContext in flow body is deprecated, use flowOn instead", level = DeprecationLevel.ERROR)
    @java.lang.Deprecated
    public static final <T, R> void withContext(@NotNull final FlowCollector<? super T> $this$withContext, @NotNull final CoroutineContext context, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        FlowKt__MigrationKt.withContext((FlowCollector<? super Object>)$this$withContext, context, (Function1<? super Continuation<? super Object>, ?>)block);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<IndexedValue<T>> withIndex(@NotNull final Flow<? extends T> $this$withIndex) {
        return FlowKt__TransformKt.withIndex($this$withIndex);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T1, T2, R> Flow<R> zip(@NotNull final Flow<? extends T1> $this$zip, @NotNull final Flow<? extends T2> other, @NotNull final Function3<? super T1, ? super T2, ? super Continuation<? super R>, ?> transform) {
        return FlowKt__ZipKt.zip((Flow<?>)$this$zip, (Flow<?>)other, (Function3<? super Object, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
}
