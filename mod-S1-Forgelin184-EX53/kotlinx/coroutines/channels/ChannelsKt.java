// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.channels;

import java.util.Set;
import kotlinx.coroutines.selects.SelectClause1;
import java.util.Comparator;
import java.util.List;
import java.util.Collection;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function2;
import kotlin.coroutines.CoroutineContext;
import kotlin.collections.IndexedValue;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import kotlin.PublishedApi;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.Continuation;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 4, d1 = { "kotlinx/coroutines/channels/ChannelsKt__ChannelsKt", "kotlinx/coroutines/channels/ChannelsKt__Channels_commonKt" })
public final class ChannelsKt
{
    @NotNull
    public static final String DEFAULT_CLOSE_MESSAGE = "Channel was closed";
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final Function1<Throwable, Unit> consumesAll(@NotNull final ReceiveChannel<?>... channels) {
        return ChannelsKt__Channels_commonKt.consumesAll(channels);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object all(@NotNull final ReceiveChannel<? extends E> $this$all, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super Boolean> $completion) {
        return ChannelsKt__Channels_commonKt.all((ReceiveChannel<?>)$this$all, (Function1<? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object all$$forInline(@NotNull final ReceiveChannel $this$all, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.all((ReceiveChannel<?>)$this$all, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Boolean>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object any(@NotNull final ReceiveChannel<? extends E> $this$any, @NotNull final Continuation<? super Boolean> $completion) {
        return ChannelsKt__Channels_commonKt.any((ReceiveChannel<?>)$this$any, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object any(@NotNull final ReceiveChannel<? extends E> $this$any, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super Boolean> $completion) {
        return ChannelsKt__Channels_commonKt.any((ReceiveChannel<?>)$this$any, (Function1<? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object any$$forInline(@NotNull final ReceiveChannel $this$any, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.any((ReceiveChannel<?>)$this$any, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Boolean>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, K, V> Object associate(@NotNull final ReceiveChannel<? extends E> $this$associate, @NotNull final Function1<? super E, ? extends Pair<? extends K, ? extends V>> transform, @NotNull final Continuation<? super Map<K, ? extends V>> $completion) {
        return ChannelsKt__Channels_commonKt.associate((ReceiveChannel<?>)$this$associate, (Function1<? super Object, ? extends Pair<?, ?>>)transform, (Continuation<? super Map<Object, ?>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object associate$$forInline(@NotNull final ReceiveChannel $this$associate, @NotNull final Function1 transform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.associate((ReceiveChannel<?>)$this$associate, (Function1<? super Object, ? extends Pair<?, ?>>)transform, (Continuation<? super Map<Object, ?>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, K> Object associateBy(@NotNull final ReceiveChannel<? extends E> $this$associateBy, @NotNull final Function1<? super E, ? extends K> keySelector, @NotNull final Continuation<? super Map<K, ? extends E>> $completion) {
        return ChannelsKt__Channels_commonKt.associateBy((ReceiveChannel<?>)$this$associateBy, (Function1<? super Object, ?>)keySelector, (Continuation<? super Map<Object, ?>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object associateBy$$forInline(@NotNull final ReceiveChannel $this$associateBy, @NotNull final Function1 keySelector, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.associateBy((ReceiveChannel<?>)$this$associateBy, (Function1<? super Object, ?>)keySelector, (Continuation<? super Map<Object, ?>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, K, V> Object associateBy(@NotNull final ReceiveChannel<? extends E> $this$associateBy, @NotNull final Function1<? super E, ? extends K> keySelector, @NotNull final Function1<? super E, ? extends V> valueTransform, @NotNull final Continuation<? super Map<K, ? extends V>> $completion) {
        return ChannelsKt__Channels_commonKt.associateBy((ReceiveChannel<?>)$this$associateBy, (Function1<? super Object, ?>)keySelector, (Function1<? super Object, ?>)valueTransform, (Continuation<? super Map<Object, ?>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object associateBy$$forInline(@NotNull final ReceiveChannel $this$associateBy, @NotNull final Function1 keySelector, @NotNull final Function1 valueTransform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.associateBy((ReceiveChannel<?>)$this$associateBy, (Function1<? super Object, ?>)keySelector, (Function1<? super Object, ?>)valueTransform, (Continuation<? super Map<Object, ?>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, K, M extends Map<? super K, ? super E>> Object associateByTo(@NotNull final ReceiveChannel<? extends E> $this$associateByTo, @NotNull final M destination, @NotNull final Function1<? super E, ? extends K> keySelector, @NotNull final Continuation<? super M> $completion) {
        return ChannelsKt__Channels_commonKt.associateByTo((ReceiveChannel<?>)$this$associateByTo, destination, (Function1<? super Object, ?>)keySelector, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object associateByTo$$forInline(@NotNull final ReceiveChannel $this$associateByTo, @NotNull final Map destination, @NotNull final Function1 keySelector, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.associateByTo((ReceiveChannel<?>)$this$associateByTo, destination, (Function1<? super Object, ?>)keySelector, (Continuation<? super Map>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, K, V, M extends Map<? super K, ? super V>> Object associateByTo(@NotNull final ReceiveChannel<? extends E> $this$associateByTo, @NotNull final M destination, @NotNull final Function1<? super E, ? extends K> keySelector, @NotNull final Function1<? super E, ? extends V> valueTransform, @NotNull final Continuation<? super M> $completion) {
        return ChannelsKt__Channels_commonKt.associateByTo((ReceiveChannel<?>)$this$associateByTo, destination, (Function1<? super Object, ?>)keySelector, (Function1<? super Object, ?>)valueTransform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object associateByTo$$forInline(@NotNull final ReceiveChannel $this$associateByTo, @NotNull final Map destination, @NotNull final Function1 keySelector, @NotNull final Function1 valueTransform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.associateByTo((ReceiveChannel<?>)$this$associateByTo, destination, (Function1<? super Object, ?>)keySelector, (Function1<? super Object, ?>)valueTransform, (Continuation<? super Map>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, K, V, M extends Map<? super K, ? super V>> Object associateTo(@NotNull final ReceiveChannel<? extends E> $this$associateTo, @NotNull final M destination, @NotNull final Function1<? super E, ? extends Pair<? extends K, ? extends V>> transform, @NotNull final Continuation<? super M> $completion) {
        return ChannelsKt__Channels_commonKt.associateTo((ReceiveChannel<?>)$this$associateTo, destination, (Function1<? super Object, ? extends Pair<?, ?>>)transform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object associateTo$$forInline(@NotNull final ReceiveChannel $this$associateTo, @NotNull final Map destination, @NotNull final Function1 transform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.associateTo((ReceiveChannel<?>)$this$associateTo, destination, (Function1<? super Object, ? extends Pair<?, ?>>)transform, (Continuation<? super Map>)$completion);
    }
    
    @PublishedApi
    public static final void cancelConsumed(@NotNull final ReceiveChannel<?> $this$cancelConsumed, @Nullable final Throwable cause) {
        ChannelsKt__Channels_commonKt.cancelConsumed($this$cancelConsumed, cause);
    }
    
    @ObsoleteCoroutinesApi
    public static final <E, R> R consume(@NotNull final BroadcastChannel<E> $this$consume, @NotNull final Function1<? super ReceiveChannel<? extends E>, ? extends R> block) {
        return ChannelsKt__Channels_commonKt.consume($this$consume, block);
    }
    
    @ExperimentalCoroutinesApi
    public static final <E, R> R consume(@NotNull final ReceiveChannel<? extends E> $this$consume, @NotNull final Function1<? super ReceiveChannel<? extends E>, ? extends R> block) {
        return ChannelsKt__Channels_commonKt.consume((ReceiveChannel<?>)$this$consume, (Function1<? super ReceiveChannel<?>, ? extends R>)block);
    }
    
    @ObsoleteCoroutinesApi
    @Nullable
    public static final <E> Object consumeEach(@NotNull final BroadcastChannel<E> $this$consumeEach, @NotNull final Function1<? super E, Unit> action, @NotNull final Continuation<? super Unit> $completion) {
        return ChannelsKt__Channels_commonKt.consumeEach($this$consumeEach, action, $completion);
    }
    
    @ObsoleteCoroutinesApi
    @Nullable
    private static final Object consumeEach$$forInline(@NotNull final BroadcastChannel $this$consumeEach, @NotNull final Function1 action, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.consumeEach((BroadcastChannel<Object>)$this$consumeEach, action, $completion);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <E> Object consumeEach(@NotNull final ReceiveChannel<? extends E> $this$consumeEach, @NotNull final Function1<? super E, Unit> action, @NotNull final Continuation<? super Unit> $completion) {
        return ChannelsKt__Channels_commonKt.consumeEach((ReceiveChannel<?>)$this$consumeEach, (Function1<? super Object, Unit>)action, $completion);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    private static final Object consumeEach$$forInline(@NotNull final ReceiveChannel $this$consumeEach, @NotNull final Function1 action, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.consumeEach((ReceiveChannel<?>)$this$consumeEach, (Function1<? super Object, Unit>)action, (Continuation<? super Unit>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object consumeEachIndexed(@NotNull final ReceiveChannel<? extends E> $this$consumeEachIndexed, @NotNull final Function1<? super IndexedValue<? extends E>, Unit> action, @NotNull final Continuation<? super Unit> $completion) {
        return ChannelsKt__Channels_commonKt.consumeEachIndexed((ReceiveChannel<?>)$this$consumeEachIndexed, (Function1<? super IndexedValue<?>, Unit>)action, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object consumeEachIndexed$$forInline(@NotNull final ReceiveChannel $this$consumeEachIndexed, @NotNull final Function1 action, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.consumeEachIndexed((ReceiveChannel<?>)$this$consumeEachIndexed, (Function1<? super IndexedValue<?>, Unit>)action, (Continuation<? super Unit>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final Function1<Throwable, Unit> consumes(@NotNull final ReceiveChannel<?> $this$consumes) {
        return ChannelsKt__Channels_commonKt.consumes($this$consumes);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object count(@NotNull final ReceiveChannel<? extends E> $this$count, @NotNull final Continuation<? super Integer> $completion) {
        return ChannelsKt__Channels_commonKt.count((ReceiveChannel<?>)$this$count, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object count(@NotNull final ReceiveChannel<? extends E> $this$count, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super Integer> $completion) {
        return ChannelsKt__Channels_commonKt.count((ReceiveChannel<?>)$this$count, (Function1<? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object count$$forInline(@NotNull final ReceiveChannel $this$count, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.count((ReceiveChannel<?>)$this$count, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Integer>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<E> distinct(@NotNull final ReceiveChannel<? extends E> $this$distinct) {
        return ChannelsKt__Channels_commonKt.distinct($this$distinct);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E, K> ReceiveChannel<E> distinctBy(@NotNull final ReceiveChannel<? extends E> $this$distinctBy, @NotNull final CoroutineContext context, @NotNull final Function2<? super E, ? super Continuation<? super K>, ?> selector) {
        return ChannelsKt__Channels_commonKt.distinctBy($this$distinctBy, context, (Function2<? super E, ? super Continuation<? super Object>, ?>)selector);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<E> drop(@NotNull final ReceiveChannel<? extends E> $this$drop, final int n, @NotNull final CoroutineContext context) {
        return ChannelsKt__Channels_commonKt.drop($this$drop, n, context);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<E> dropWhile(@NotNull final ReceiveChannel<? extends E> $this$dropWhile, @NotNull final CoroutineContext context, @NotNull final Function2<? super E, ? super Continuation<? super Boolean>, ?> predicate) {
        return ChannelsKt__Channels_commonKt.dropWhile($this$dropWhile, context, predicate);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object elementAt(@NotNull final ReceiveChannel<? extends E> $this$elementAt, final int index, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.elementAt((ReceiveChannel<?>)$this$elementAt, index, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object elementAtOrElse(@NotNull final ReceiveChannel<? extends E> $this$elementAtOrElse, final int index, @NotNull final Function1<? super Integer, ? extends E> defaultValue, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.elementAtOrElse((ReceiveChannel<?>)$this$elementAtOrElse, index, (Function1<? super Integer, ?>)defaultValue, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object elementAtOrElse$$forInline(@NotNull final ReceiveChannel $this$elementAtOrElse, final int index, @NotNull final Function1 defaultValue, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.elementAtOrElse((ReceiveChannel<?>)$this$elementAtOrElse, index, (Function1<? super Integer, ?>)defaultValue, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object elementAtOrNull(@NotNull final ReceiveChannel<? extends E> $this$elementAtOrNull, final int index, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.elementAtOrNull((ReceiveChannel<?>)$this$elementAtOrNull, index, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<E> filter(@NotNull final ReceiveChannel<? extends E> $this$filter, @NotNull final CoroutineContext context, @NotNull final Function2<? super E, ? super Continuation<? super Boolean>, ?> predicate) {
        return ChannelsKt__Channels_commonKt.filter($this$filter, context, predicate);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<E> filterIndexed(@NotNull final ReceiveChannel<? extends E> $this$filterIndexed, @NotNull final CoroutineContext context, @NotNull final Function3<? super Integer, ? super E, ? super Continuation<? super Boolean>, ?> predicate) {
        return ChannelsKt__Channels_commonKt.filterIndexed($this$filterIndexed, context, predicate);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, C extends Collection<? super E>> Object filterIndexedTo(@NotNull final ReceiveChannel<? extends E> $this$filterIndexedTo, @NotNull final C destination, @NotNull final Function2<? super Integer, ? super E, Boolean> predicate, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.filterIndexedTo((ReceiveChannel<?>)$this$filterIndexedTo, destination, (Function2<? super Integer, ? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object filterIndexedTo$$forInline(@NotNull final ReceiveChannel $this$filterIndexedTo, @NotNull final Collection destination, @NotNull final Function2 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.filterIndexedTo((ReceiveChannel<?>)$this$filterIndexedTo, destination, (Function2<? super Integer, ? super Object, Boolean>)predicate, (Continuation<? super Collection>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, C extends SendChannel<? super E>> Object filterIndexedTo(@NotNull final ReceiveChannel<? extends E> $this$filterIndexedTo, @NotNull final C destination, @NotNull final Function2<? super Integer, ? super E, Boolean> predicate, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.filterIndexedTo((ReceiveChannel<?>)$this$filterIndexedTo, destination, (Function2<? super Integer, ? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object filterIndexedTo$$forInline(@NotNull final ReceiveChannel $this$filterIndexedTo, @NotNull final SendChannel destination, @NotNull final Function2 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.filterIndexedTo((ReceiveChannel<?>)$this$filterIndexedTo, destination, (Function2<? super Integer, ? super Object, Boolean>)predicate, (Continuation<? super SendChannel>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<E> filterNot(@NotNull final ReceiveChannel<? extends E> $this$filterNot, @NotNull final CoroutineContext context, @NotNull final Function2<? super E, ? super Continuation<? super Boolean>, ?> predicate) {
        return ChannelsKt__Channels_commonKt.filterNot($this$filterNot, context, predicate);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<E> filterNotNull(@NotNull final ReceiveChannel<? extends E> $this$filterNotNull) {
        return ChannelsKt__Channels_commonKt.filterNotNull($this$filterNotNull);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, C extends Collection<? super E>> Object filterNotNullTo(@NotNull final ReceiveChannel<? extends E> $this$filterNotNullTo, @NotNull final C destination, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.filterNotNullTo((ReceiveChannel<?>)$this$filterNotNullTo, destination, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, C extends SendChannel<? super E>> Object filterNotNullTo(@NotNull final ReceiveChannel<? extends E> $this$filterNotNullTo, @NotNull final C destination, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.filterNotNullTo((ReceiveChannel<?>)$this$filterNotNullTo, destination, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, C extends Collection<? super E>> Object filterNotTo(@NotNull final ReceiveChannel<? extends E> $this$filterNotTo, @NotNull final C destination, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.filterNotTo((ReceiveChannel<?>)$this$filterNotTo, destination, (Function1<? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object filterNotTo$$forInline(@NotNull final ReceiveChannel $this$filterNotTo, @NotNull final Collection destination, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.filterNotTo((ReceiveChannel<?>)$this$filterNotTo, destination, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Collection>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, C extends SendChannel<? super E>> Object filterNotTo(@NotNull final ReceiveChannel<? extends E> $this$filterNotTo, @NotNull final C destination, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.filterNotTo((ReceiveChannel<?>)$this$filterNotTo, destination, (Function1<? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object filterNotTo$$forInline(@NotNull final ReceiveChannel $this$filterNotTo, @NotNull final SendChannel destination, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.filterNotTo((ReceiveChannel<?>)$this$filterNotTo, destination, (Function1<? super Object, Boolean>)predicate, (Continuation<? super SendChannel>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, C extends Collection<? super E>> Object filterTo(@NotNull final ReceiveChannel<? extends E> $this$filterTo, @NotNull final C destination, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.filterTo((ReceiveChannel<?>)$this$filterTo, destination, (Function1<? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object filterTo$$forInline(@NotNull final ReceiveChannel $this$filterTo, @NotNull final Collection destination, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.filterTo((ReceiveChannel<?>)$this$filterTo, destination, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Collection>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, C extends SendChannel<? super E>> Object filterTo(@NotNull final ReceiveChannel<? extends E> $this$filterTo, @NotNull final C destination, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.filterTo((ReceiveChannel<?>)$this$filterTo, destination, (Function1<? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object filterTo$$forInline(@NotNull final ReceiveChannel $this$filterTo, @NotNull final SendChannel destination, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.filterTo((ReceiveChannel<?>)$this$filterTo, destination, (Function1<? super Object, Boolean>)predicate, (Continuation<? super SendChannel>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object find(@NotNull final ReceiveChannel<? extends E> $this$find, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.find((ReceiveChannel<?>)$this$find, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object find$$forInline(@NotNull final ReceiveChannel $this$find, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.find((ReceiveChannel<?>)$this$find, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object findLast(@NotNull final ReceiveChannel<? extends E> $this$findLast, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.findLast((ReceiveChannel<?>)$this$findLast, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object findLast$$forInline(@NotNull final ReceiveChannel $this$findLast, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.findLast((ReceiveChannel<?>)$this$findLast, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object first(@NotNull final ReceiveChannel<? extends E> $this$first, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.first((ReceiveChannel<?>)$this$first, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object first(@NotNull final ReceiveChannel<? extends E> $this$first, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.first((ReceiveChannel<?>)$this$first, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object first$$forInline(@NotNull final ReceiveChannel $this$first, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.first((ReceiveChannel<?>)$this$first, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object firstOrNull(@NotNull final ReceiveChannel<? extends E> $this$firstOrNull, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.firstOrNull((ReceiveChannel<?>)$this$firstOrNull, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object firstOrNull(@NotNull final ReceiveChannel<? extends E> $this$firstOrNull, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.firstOrNull((ReceiveChannel<?>)$this$firstOrNull, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object firstOrNull$$forInline(@NotNull final ReceiveChannel $this$firstOrNull, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.firstOrNull((ReceiveChannel<?>)$this$firstOrNull, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E, R> ReceiveChannel<R> flatMap(@NotNull final ReceiveChannel<? extends E> $this$flatMap, @NotNull final CoroutineContext context, @NotNull final Function2<? super E, ? super Continuation<? super ReceiveChannel<? extends R>>, ?> transform) {
        return ChannelsKt__Channels_commonKt.flatMap((ReceiveChannel<?>)$this$flatMap, context, (Function2<? super Object, ? super Continuation<? super ReceiveChannel<? extends R>>, ?>)transform);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R> Object fold(@NotNull final ReceiveChannel<? extends E> $this$fold, final R initial, @NotNull final Function2<? super R, ? super E, ? extends R> operation, @NotNull final Continuation<? super R> $completion) {
        return ChannelsKt__Channels_commonKt.fold((ReceiveChannel<?>)$this$fold, initial, (Function2<? super R, ? super Object, ? extends R>)operation, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object fold$$forInline(@NotNull final ReceiveChannel $this$fold, final Object initial, @NotNull final Function2 operation, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.fold((ReceiveChannel<?>)$this$fold, initial, (Function2<? super Object, ? super Object, ?>)operation, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R> Object foldIndexed(@NotNull final ReceiveChannel<? extends E> $this$foldIndexed, final R initial, @NotNull final Function3<? super Integer, ? super R, ? super E, ? extends R> operation, @NotNull final Continuation<? super R> $completion) {
        return ChannelsKt__Channels_commonKt.foldIndexed((ReceiveChannel<?>)$this$foldIndexed, initial, (Function3<? super Integer, ? super R, ? super Object, ? extends R>)operation, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object foldIndexed$$forInline(@NotNull final ReceiveChannel $this$foldIndexed, final Object initial, @NotNull final Function3 operation, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.foldIndexed((ReceiveChannel<?>)$this$foldIndexed, initial, (Function3<? super Integer, ? super Object, ? super Object, ?>)operation, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, K> Object groupBy(@NotNull final ReceiveChannel<? extends E> $this$groupBy, @NotNull final Function1<? super E, ? extends K> keySelector, @NotNull final Continuation<? super Map<K, ? extends List<? extends E>>> $completion) {
        return ChannelsKt__Channels_commonKt.groupBy((ReceiveChannel<?>)$this$groupBy, (Function1<? super Object, ?>)keySelector, (Continuation<? super Map<Object, ? extends List<?>>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object groupBy$$forInline(@NotNull final ReceiveChannel $this$groupBy, @NotNull final Function1 keySelector, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.groupBy((ReceiveChannel<?>)$this$groupBy, (Function1<? super Object, ?>)keySelector, (Continuation<? super Map<Object, ? extends List<?>>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, K, V> Object groupBy(@NotNull final ReceiveChannel<? extends E> $this$groupBy, @NotNull final Function1<? super E, ? extends K> keySelector, @NotNull final Function1<? super E, ? extends V> valueTransform, @NotNull final Continuation<? super Map<K, ? extends List<? extends V>>> $completion) {
        return ChannelsKt__Channels_commonKt.groupBy((ReceiveChannel<?>)$this$groupBy, (Function1<? super Object, ?>)keySelector, (Function1<? super Object, ?>)valueTransform, (Continuation<? super Map<Object, ? extends List<?>>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object groupBy$$forInline(@NotNull final ReceiveChannel $this$groupBy, @NotNull final Function1 keySelector, @NotNull final Function1 valueTransform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.groupBy((ReceiveChannel<?>)$this$groupBy, (Function1<? super Object, ?>)keySelector, (Function1<? super Object, ?>)valueTransform, (Continuation<? super Map<Object, ? extends List<?>>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, K, M extends Map<? super K, List<E>>> Object groupByTo(@NotNull final ReceiveChannel<? extends E> $this$groupByTo, @NotNull final M destination, @NotNull final Function1<? super E, ? extends K> keySelector, @NotNull final Continuation<? super M> $completion) {
        return ChannelsKt__Channels_commonKt.groupByTo((ReceiveChannel<?>)$this$groupByTo, destination, (Function1<? super Object, ?>)keySelector, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object groupByTo$$forInline(@NotNull final ReceiveChannel $this$groupByTo, @NotNull final Map destination, @NotNull final Function1 keySelector, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.groupByTo((ReceiveChannel<?>)$this$groupByTo, destination, (Function1<? super Object, ?>)keySelector, (Continuation<? super Map>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, K, V, M extends Map<? super K, List<V>>> Object groupByTo(@NotNull final ReceiveChannel<? extends E> $this$groupByTo, @NotNull final M destination, @NotNull final Function1<? super E, ? extends K> keySelector, @NotNull final Function1<? super E, ? extends V> valueTransform, @NotNull final Continuation<? super M> $completion) {
        return ChannelsKt__Channels_commonKt.groupByTo((ReceiveChannel<?>)$this$groupByTo, destination, (Function1<? super Object, ?>)keySelector, (Function1<? super Object, ?>)valueTransform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object groupByTo$$forInline(@NotNull final ReceiveChannel $this$groupByTo, @NotNull final Map destination, @NotNull final Function1 keySelector, @NotNull final Function1 valueTransform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.groupByTo((ReceiveChannel<?>)$this$groupByTo, destination, (Function1<? super Object, ?>)keySelector, (Function1<? super Object, ?>)valueTransform, (Continuation<? super Map>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object indexOf(@NotNull final ReceiveChannel<? extends E> $this$indexOf, final E element, @NotNull final Continuation<? super Integer> $completion) {
        return ChannelsKt__Channels_commonKt.indexOf($this$indexOf, element, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object indexOfFirst(@NotNull final ReceiveChannel<? extends E> $this$indexOfFirst, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super Integer> $completion) {
        return ChannelsKt__Channels_commonKt.indexOfFirst((ReceiveChannel<?>)$this$indexOfFirst, (Function1<? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object indexOfFirst$$forInline(@NotNull final ReceiveChannel $this$indexOfFirst, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.indexOfFirst((ReceiveChannel<?>)$this$indexOfFirst, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Integer>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object indexOfLast(@NotNull final ReceiveChannel<? extends E> $this$indexOfLast, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super Integer> $completion) {
        return ChannelsKt__Channels_commonKt.indexOfLast((ReceiveChannel<?>)$this$indexOfLast, (Function1<? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object indexOfLast$$forInline(@NotNull final ReceiveChannel $this$indexOfLast, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.indexOfLast((ReceiveChannel<?>)$this$indexOfLast, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Integer>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object last(@NotNull final ReceiveChannel<? extends E> $this$last, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.last((ReceiveChannel<?>)$this$last, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object last(@NotNull final ReceiveChannel<? extends E> $this$last, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.last((ReceiveChannel<?>)$this$last, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object last$$forInline(@NotNull final ReceiveChannel $this$last, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.last((ReceiveChannel<?>)$this$last, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object lastIndexOf(@NotNull final ReceiveChannel<? extends E> $this$lastIndexOf, final E element, @NotNull final Continuation<? super Integer> $completion) {
        return ChannelsKt__Channels_commonKt.lastIndexOf($this$lastIndexOf, element, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object lastOrNull(@NotNull final ReceiveChannel<? extends E> $this$lastOrNull, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.lastOrNull((ReceiveChannel<?>)$this$lastOrNull, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object lastOrNull(@NotNull final ReceiveChannel<? extends E> $this$lastOrNull, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.lastOrNull((ReceiveChannel<?>)$this$lastOrNull, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object lastOrNull$$forInline(@NotNull final ReceiveChannel $this$lastOrNull, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.lastOrNull((ReceiveChannel<?>)$this$lastOrNull, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E, R> ReceiveChannel<R> map(@NotNull final ReceiveChannel<? extends E> $this$map, @NotNull final CoroutineContext context, @NotNull final Function2<? super E, ? super Continuation<? super R>, ?> transform) {
        return ChannelsKt__Channels_commonKt.map((ReceiveChannel<?>)$this$map, context, (Function2<? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E, R> ReceiveChannel<R> mapIndexed(@NotNull final ReceiveChannel<? extends E> $this$mapIndexed, @NotNull final CoroutineContext context, @NotNull final Function3<? super Integer, ? super E, ? super Continuation<? super R>, ?> transform) {
        return ChannelsKt__Channels_commonKt.mapIndexed((ReceiveChannel<?>)$this$mapIndexed, context, (Function3<? super Integer, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E, R> ReceiveChannel<R> mapIndexedNotNull(@NotNull final ReceiveChannel<? extends E> $this$mapIndexedNotNull, @NotNull final CoroutineContext context, @NotNull final Function3<? super Integer, ? super E, ? super Continuation<? super R>, ?> transform) {
        return ChannelsKt__Channels_commonKt.mapIndexedNotNull((ReceiveChannel<?>)$this$mapIndexedNotNull, context, (Function3<? super Integer, ? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R, C extends Collection<? super R>> Object mapIndexedNotNullTo(@NotNull final ReceiveChannel<? extends E> $this$mapIndexedNotNullTo, @NotNull final C destination, @NotNull final Function2<? super Integer, ? super E, ? extends R> transform, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.mapIndexedNotNullTo((ReceiveChannel<?>)$this$mapIndexedNotNullTo, destination, (Function2<? super Integer, ? super Object, ?>)transform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object mapIndexedNotNullTo$$forInline(@NotNull final ReceiveChannel $this$mapIndexedNotNullTo, @NotNull final Collection destination, @NotNull final Function2 transform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.mapIndexedNotNullTo((ReceiveChannel<?>)$this$mapIndexedNotNullTo, destination, (Function2<? super Integer, ? super Object, ?>)transform, (Continuation<? super Collection>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R, C extends SendChannel<? super R>> Object mapIndexedNotNullTo(@NotNull final ReceiveChannel<? extends E> $this$mapIndexedNotNullTo, @NotNull final C destination, @NotNull final Function2<? super Integer, ? super E, ? extends R> transform, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.mapIndexedNotNullTo((ReceiveChannel<?>)$this$mapIndexedNotNullTo, destination, (Function2<? super Integer, ? super Object, ?>)transform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object mapIndexedNotNullTo$$forInline(@NotNull final ReceiveChannel $this$mapIndexedNotNullTo, @NotNull final SendChannel destination, @NotNull final Function2 transform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.mapIndexedNotNullTo((ReceiveChannel<?>)$this$mapIndexedNotNullTo, destination, (Function2<? super Integer, ? super Object, ?>)transform, (Continuation<? super SendChannel>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R, C extends Collection<? super R>> Object mapIndexedTo(@NotNull final ReceiveChannel<? extends E> $this$mapIndexedTo, @NotNull final C destination, @NotNull final Function2<? super Integer, ? super E, ? extends R> transform, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.mapIndexedTo((ReceiveChannel<?>)$this$mapIndexedTo, destination, (Function2<? super Integer, ? super Object, ?>)transform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object mapIndexedTo$$forInline(@NotNull final ReceiveChannel $this$mapIndexedTo, @NotNull final Collection destination, @NotNull final Function2 transform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.mapIndexedTo((ReceiveChannel<?>)$this$mapIndexedTo, destination, (Function2<? super Integer, ? super Object, ?>)transform, (Continuation<? super Collection>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R, C extends SendChannel<? super R>> Object mapIndexedTo(@NotNull final ReceiveChannel<? extends E> $this$mapIndexedTo, @NotNull final C destination, @NotNull final Function2<? super Integer, ? super E, ? extends R> transform, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.mapIndexedTo((ReceiveChannel<?>)$this$mapIndexedTo, destination, (Function2<? super Integer, ? super Object, ?>)transform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object mapIndexedTo$$forInline(@NotNull final ReceiveChannel $this$mapIndexedTo, @NotNull final SendChannel destination, @NotNull final Function2 transform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.mapIndexedTo((ReceiveChannel<?>)$this$mapIndexedTo, destination, (Function2<? super Integer, ? super Object, ?>)transform, (Continuation<? super SendChannel>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E, R> ReceiveChannel<R> mapNotNull(@NotNull final ReceiveChannel<? extends E> $this$mapNotNull, @NotNull final CoroutineContext context, @NotNull final Function2<? super E, ? super Continuation<? super R>, ?> transform) {
        return ChannelsKt__Channels_commonKt.mapNotNull((ReceiveChannel<?>)$this$mapNotNull, context, (Function2<? super Object, ? super Continuation<? super R>, ?>)transform);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R, C extends Collection<? super R>> Object mapNotNullTo(@NotNull final ReceiveChannel<? extends E> $this$mapNotNullTo, @NotNull final C destination, @NotNull final Function1<? super E, ? extends R> transform, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.mapNotNullTo((ReceiveChannel<?>)$this$mapNotNullTo, destination, (Function1<? super Object, ?>)transform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object mapNotNullTo$$forInline(@NotNull final ReceiveChannel $this$mapNotNullTo, @NotNull final Collection destination, @NotNull final Function1 transform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.mapNotNullTo((ReceiveChannel<?>)$this$mapNotNullTo, destination, (Function1<? super Object, ?>)transform, (Continuation<? super Collection>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R, C extends SendChannel<? super R>> Object mapNotNullTo(@NotNull final ReceiveChannel<? extends E> $this$mapNotNullTo, @NotNull final C destination, @NotNull final Function1<? super E, ? extends R> transform, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.mapNotNullTo((ReceiveChannel<?>)$this$mapNotNullTo, destination, (Function1<? super Object, ?>)transform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object mapNotNullTo$$forInline(@NotNull final ReceiveChannel $this$mapNotNullTo, @NotNull final SendChannel destination, @NotNull final Function1 transform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.mapNotNullTo((ReceiveChannel<?>)$this$mapNotNullTo, destination, (Function1<? super Object, ?>)transform, (Continuation<? super SendChannel>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R, C extends Collection<? super R>> Object mapTo(@NotNull final ReceiveChannel<? extends E> $this$mapTo, @NotNull final C destination, @NotNull final Function1<? super E, ? extends R> transform, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.mapTo((ReceiveChannel<?>)$this$mapTo, destination, (Function1<? super Object, ?>)transform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object mapTo$$forInline(@NotNull final ReceiveChannel $this$mapTo, @NotNull final Collection destination, @NotNull final Function1 transform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.mapTo((ReceiveChannel<?>)$this$mapTo, destination, (Function1<? super Object, ?>)transform, (Continuation<? super Collection>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R, C extends SendChannel<? super R>> Object mapTo(@NotNull final ReceiveChannel<? extends E> $this$mapTo, @NotNull final C destination, @NotNull final Function1<? super E, ? extends R> transform, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.mapTo((ReceiveChannel<?>)$this$mapTo, destination, (Function1<? super Object, ?>)transform, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object mapTo$$forInline(@NotNull final ReceiveChannel $this$mapTo, @NotNull final SendChannel destination, @NotNull final Function1 transform, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.mapTo((ReceiveChannel<?>)$this$mapTo, destination, (Function1<? super Object, ?>)transform, (Continuation<? super SendChannel>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R extends Comparable<? super R>> Object maxBy(@NotNull final ReceiveChannel<? extends E> $this$maxBy, @NotNull final Function1<? super E, ? extends R> selector, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.maxBy((ReceiveChannel<?>)$this$maxBy, (Function1<? super Object, ? extends Comparable>)selector, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object maxBy$$forInline(@NotNull final ReceiveChannel $this$maxBy, @NotNull final Function1 selector, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.maxBy((ReceiveChannel<?>)$this$maxBy, (Function1<? super Object, ? extends Comparable>)selector, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object maxWith(@NotNull final ReceiveChannel<? extends E> $this$maxWith, @NotNull final Comparator<? super E> comparator, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.maxWith((ReceiveChannel<?>)$this$maxWith, (Comparator<? super Object>)comparator, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, R extends Comparable<? super R>> Object minBy(@NotNull final ReceiveChannel<? extends E> $this$minBy, @NotNull final Function1<? super E, ? extends R> selector, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.minBy((ReceiveChannel<?>)$this$minBy, (Function1<? super Object, ? extends Comparable>)selector, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object minBy$$forInline(@NotNull final ReceiveChannel $this$minBy, @NotNull final Function1 selector, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.minBy((ReceiveChannel<?>)$this$minBy, (Function1<? super Object, ? extends Comparable>)selector, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object minWith(@NotNull final ReceiveChannel<? extends E> $this$minWith, @NotNull final Comparator<? super E> comparator, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.minWith((ReceiveChannel<?>)$this$minWith, (Comparator<? super Object>)comparator, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object none(@NotNull final ReceiveChannel<? extends E> $this$none, @NotNull final Continuation<? super Boolean> $completion) {
        return ChannelsKt__Channels_commonKt.none((ReceiveChannel<?>)$this$none, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object none(@NotNull final ReceiveChannel<? extends E> $this$none, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super Boolean> $completion) {
        return ChannelsKt__Channels_commonKt.none((ReceiveChannel<?>)$this$none, (Function1<? super Object, Boolean>)predicate, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object none$$forInline(@NotNull final ReceiveChannel $this$none, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.none((ReceiveChannel<?>)$this$none, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Boolean>)$completion);
    }
    
    @ExperimentalCoroutinesApi
    @NotNull
    public static final <E> SelectClause1<E> onReceiveOrNull(@NotNull final ReceiveChannel<? extends E> $this$onReceiveOrNull) {
        return ChannelsKt__Channels_commonKt.onReceiveOrNull($this$onReceiveOrNull);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object partition(@NotNull final ReceiveChannel<? extends E> $this$partition, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super Pair<? extends List<? extends E>, ? extends List<? extends E>>> $completion) {
        return ChannelsKt__Channels_commonKt.partition((ReceiveChannel<?>)$this$partition, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Pair<? extends List<?>, ? extends List<?>>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object partition$$forInline(@NotNull final ReceiveChannel $this$partition, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.partition((ReceiveChannel<?>)$this$partition, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Pair<? extends List<?>, ? extends List<?>>>)$completion);
    }
    
    @ExperimentalCoroutinesApi
    @Nullable
    public static final <E> Object receiveOrNull(@NotNull final ReceiveChannel<? extends E> $this$receiveOrNull, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.receiveOrNull((ReceiveChannel<?>)$this$receiveOrNull, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <S, E extends S> Object reduce(@NotNull final ReceiveChannel<? extends E> $this$reduce, @NotNull final Function2<? super S, ? super E, ? extends S> operation, @NotNull final Continuation<? super S> $completion) {
        return ChannelsKt__Channels_commonKt.reduce((ReceiveChannel<?>)$this$reduce, (Function2<? super Object, ? super Object, ?>)operation, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object reduce$$forInline(@NotNull final ReceiveChannel $this$reduce, @NotNull final Function2 operation, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.reduce((ReceiveChannel<?>)$this$reduce, (Function2<? super Object, ? super Object, ?>)operation, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <S, E extends S> Object reduceIndexed(@NotNull final ReceiveChannel<? extends E> $this$reduceIndexed, @NotNull final Function3<? super Integer, ? super S, ? super E, ? extends S> operation, @NotNull final Continuation<? super S> $completion) {
        return ChannelsKt__Channels_commonKt.reduceIndexed((ReceiveChannel<?>)$this$reduceIndexed, (Function3<? super Integer, ? super Object, ? super Object, ?>)operation, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object reduceIndexed$$forInline(@NotNull final ReceiveChannel $this$reduceIndexed, @NotNull final Function3 operation, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.reduceIndexed((ReceiveChannel<?>)$this$reduceIndexed, (Function3<? super Integer, ? super Object, ? super Object, ?>)operation, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<E> requireNoNulls(@NotNull final ReceiveChannel<? extends E> $this$requireNoNulls) {
        return ChannelsKt__Channels_commonKt.requireNoNulls($this$requireNoNulls);
    }
    
    public static final <E> void sendBlocking(@NotNull final SendChannel<? super E> $this$sendBlocking, final E element) {
        ChannelsKt__ChannelsKt.sendBlocking($this$sendBlocking, element);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object single(@NotNull final ReceiveChannel<? extends E> $this$single, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.single((ReceiveChannel<?>)$this$single, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object single(@NotNull final ReceiveChannel<? extends E> $this$single, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.single((ReceiveChannel<?>)$this$single, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object single$$forInline(@NotNull final ReceiveChannel $this$single, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.single((ReceiveChannel<?>)$this$single, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object singleOrNull(@NotNull final ReceiveChannel<? extends E> $this$singleOrNull, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.singleOrNull((ReceiveChannel<?>)$this$singleOrNull, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object singleOrNull(@NotNull final ReceiveChannel<? extends E> $this$singleOrNull, @NotNull final Function1<? super E, Boolean> predicate, @NotNull final Continuation<? super E> $completion) {
        return ChannelsKt__Channels_commonKt.singleOrNull((ReceiveChannel<?>)$this$singleOrNull, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object singleOrNull$$forInline(@NotNull final ReceiveChannel $this$singleOrNull, @NotNull final Function1 predicate, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.singleOrNull((ReceiveChannel<?>)$this$singleOrNull, (Function1<? super Object, Boolean>)predicate, (Continuation<? super Object>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object sumBy(@NotNull final ReceiveChannel<? extends E> $this$sumBy, @NotNull final Function1<? super E, Integer> selector, @NotNull final Continuation<? super Integer> $completion) {
        return ChannelsKt__Channels_commonKt.sumBy((ReceiveChannel<?>)$this$sumBy, (Function1<? super Object, Integer>)selector, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object sumBy$$forInline(@NotNull final ReceiveChannel $this$sumBy, @NotNull final Function1 selector, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.sumBy((ReceiveChannel<?>)$this$sumBy, (Function1<? super Object, Integer>)selector, (Continuation<? super Integer>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object sumByDouble(@NotNull final ReceiveChannel<? extends E> $this$sumByDouble, @NotNull final Function1<? super E, Double> selector, @NotNull final Continuation<? super Double> $completion) {
        return ChannelsKt__Channels_commonKt.sumByDouble((ReceiveChannel<?>)$this$sumByDouble, (Function1<? super Object, Double>)selector, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    private static final Object sumByDouble$$forInline(@NotNull final ReceiveChannel $this$sumByDouble, @NotNull final Function1 selector, @NotNull final Continuation $completion) {
        return ChannelsKt__Channels_commonKt.sumByDouble((ReceiveChannel<?>)$this$sumByDouble, (Function1<? super Object, Double>)selector, (Continuation<? super Double>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<E> take(@NotNull final ReceiveChannel<? extends E> $this$take, final int n, @NotNull final CoroutineContext context) {
        return ChannelsKt__Channels_commonKt.take($this$take, n, context);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<E> takeWhile(@NotNull final ReceiveChannel<? extends E> $this$takeWhile, @NotNull final CoroutineContext context, @NotNull final Function2<? super E, ? super Continuation<? super Boolean>, ?> predicate) {
        return ChannelsKt__Channels_commonKt.takeWhile($this$takeWhile, context, predicate);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, C extends SendChannel<? super E>> Object toChannel(@NotNull final ReceiveChannel<? extends E> $this$toChannel, @NotNull final C destination, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.toChannel((ReceiveChannel<?>)$this$toChannel, destination, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E, C extends Collection<? super E>> Object toCollection(@NotNull final ReceiveChannel<? extends E> $this$toCollection, @NotNull final C destination, @NotNull final Continuation<? super C> $completion) {
        return ChannelsKt__Channels_commonKt.toCollection((ReceiveChannel<?>)$this$toCollection, destination, $completion);
    }
    
    @Nullable
    public static final <E> Object toList(@NotNull final ReceiveChannel<? extends E> $this$toList, @NotNull final Continuation<? super List<? extends E>> $completion) {
        return ChannelsKt__Channels_commonKt.toList((ReceiveChannel<?>)$this$toList, (Continuation<? super List<?>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <K, V> Object toMap(@NotNull final ReceiveChannel<? extends Pair<? extends K, ? extends V>> $this$toMap, @NotNull final Continuation<? super Map<K, ? extends V>> $completion) {
        return ChannelsKt__Channels_commonKt.toMap((ReceiveChannel<? extends Pair<?, ?>>)$this$toMap, (Continuation<? super Map<Object, ?>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <K, V, M extends Map<? super K, ? super V>> Object toMap(@NotNull final ReceiveChannel<? extends Pair<? extends K, ? extends V>> $this$toMap, @NotNull final M destination, @NotNull final Continuation<? super M> $completion) {
        return ChannelsKt__Channels_commonKt.toMap((ReceiveChannel<? extends Pair<?, ?>>)$this$toMap, destination, $completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object toMutableList(@NotNull final ReceiveChannel<? extends E> $this$toMutableList, @NotNull final Continuation<? super List<E>> $completion) {
        return ChannelsKt__Channels_commonKt.toMutableList((ReceiveChannel<?>)$this$toMutableList, (Continuation<? super List<Object>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object toMutableSet(@NotNull final ReceiveChannel<? extends E> $this$toMutableSet, @NotNull final Continuation<? super Set<E>> $completion) {
        return ChannelsKt__Channels_commonKt.toMutableSet((ReceiveChannel<?>)$this$toMutableSet, (Continuation<? super Set<Object>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @Nullable
    @java.lang.Deprecated
    public static final <E> Object toSet(@NotNull final ReceiveChannel<? extends E> $this$toSet, @NotNull final Continuation<? super Set<? extends E>> $completion) {
        return ChannelsKt__Channels_commonKt.toSet((ReceiveChannel<?>)$this$toSet, (Continuation<? super Set<?>>)$completion);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E> ReceiveChannel<IndexedValue<E>> withIndex(@NotNull final ReceiveChannel<? extends E> $this$withIndex, @NotNull final CoroutineContext context) {
        return ChannelsKt__Channels_commonKt.withIndex($this$withIndex, context);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E, R> ReceiveChannel<Pair<E, R>> zip(@NotNull final ReceiveChannel<? extends E> $this$zip, @NotNull final ReceiveChannel<? extends R> other) {
        return ChannelsKt__Channels_commonKt.zip($this$zip, other);
    }
    
    @Deprecated(message = "Channel operators are deprecated in favour of Flow and will be removed in 1.4", level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public static final <E, R, V> ReceiveChannel<V> zip(@NotNull final ReceiveChannel<? extends E> $this$zip, @NotNull final ReceiveChannel<? extends R> other, @NotNull final CoroutineContext context, @NotNull final Function2<? super E, ? super R, ? extends V> transform) {
        return ChannelsKt__Channels_commonKt.zip((ReceiveChannel<?>)$this$zip, (ReceiveChannel<?>)other, context, (Function2<? super Object, ? super Object, ? extends V>)transform);
    }
}
