// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.channels;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u001f*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u001e\u001fB\u0016\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u00f8\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\u000f\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00028\u00008F¢\u0006\f\u0012\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u0005R\u0019\u0010\u0013\u001a\u0004\u0018\u00018\u00008F¢\u0006\f\u0012\u0004\b\u0014\u0010\t\u001a\u0004\b\u0015\u0010\u0005\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 " }, d2 = { "Lkotlinx/coroutines/channels/ValueOrClosed;", "T", "", "holder", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "closeCause", "", "closeCause$annotations", "()V", "getCloseCause-impl", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "isClosed", "", "isClosed-impl", "(Ljava/lang/Object;)Z", "value", "value$annotations", "getValue-impl", "valueOrNull", "valueOrNull$annotations", "getValueOrNull-impl", "equals", "other", "hashCode", "", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "Closed", "Companion", "kotlinx-coroutines-core" })
@InternalCoroutinesApi
public final class ValueOrClosed<T>
{
    private final Object holder = holder;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public String toString() {
        return toString-impl(this.holder);
    }
    
    public static final boolean isClosed-impl(final Object $this) {
        return $this instanceof Closed;
    }
    
    public static final T getValue-impl(final Object $this) {
        if ($this instanceof Closed) {
            throw new IllegalStateException("Channel was closed".toString());
        }
        return (T)$this;
    }
    
    @Nullable
    public static final T getValueOrNull-impl(final Object $this) {
        return ($this instanceof Closed) ? null : $this;
    }
    
    @Nullable
    public static final Throwable getCloseCause-impl(final Object $this) {
        if ($this instanceof Closed) {
            return ((Closed)$this).cause;
        }
        throw new IllegalStateException("Channel was not closed".toString());
    }
    
    @NotNull
    public static String toString-impl(final Object $this) {
        return ($this instanceof Closed) ? $this.toString() : ("Value(" + $this + ')');
    }
    
    @NotNull
    public static Object constructor-impl(@Nullable final Object holder) {
        return holder;
    }
    
    public static int hashCode-impl(final Object o) {
        return (o != null) ? o.hashCode() : 0;
    }
    
    public static boolean equals-impl(final Object first, @Nullable final Object o) {
        return o instanceof ValueOrClosed && Intrinsics.areEqual(first, ((ValueOrClosed)o).unbox-impl());
    }
    
    public static final boolean equals-impl0(@Nullable final Object p1, @Nullable final Object p2) {
        throw null;
    }
    
    @Nullable
    public final /* synthetic */ Object unbox-impl() {
        return this.holder;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Override
    public int hashCode() {
        return hashCode-impl(this.holder);
    }
    
    @Override
    public boolean equals(final Object o) {
        return equals-impl(this.holder, o);
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lkotlinx/coroutines/channels/ValueOrClosed$Closed;", "", "cause", "", "(Ljava/lang/Throwable;)V", "equals", "", "other", "hashCode", "", "toString", "", "kotlinx-coroutines-core" })
    public static final class Closed
    {
        @JvmField
        @Nullable
        public final Throwable cause;
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return other instanceof Closed && Intrinsics.areEqual(this.cause, ((Closed)other).cause);
        }
        
        @Override
        public int hashCode() {
            final Throwable cause = this.cause;
            return (cause != null) ? cause.hashCode() : 0;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Closed(" + this.cause + ')';
        }
        
        public Closed(@Nullable final Throwable cause) {
            this.cause = cause;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0080\b\u00f8\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ'\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\n\u001a\u0002H\u0005H\u0080\b\u00f8\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r" }, d2 = { "Lkotlinx/coroutines/channels/ValueOrClosed$Companion;", "", "()V", "closed", "Lkotlinx/coroutines/channels/ValueOrClosed;", "E", "cause", "", "closed$kotlinx_coroutines_core", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "value", "value$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
    public static final class Companion
    {
        @NotNull
        public final <E> Object value$kotlinx_coroutines_core(final E value) {
            final int $i$f$value$kotlinx_coroutines_core = 0;
            return ValueOrClosed.constructor-impl(value);
        }
        
        @NotNull
        public final <E> Object closed$kotlinx_coroutines_core(@Nullable final Throwable cause) {
            final int $i$f$closed$kotlinx_coroutines_core = 0;
            return ValueOrClosed.constructor-impl(new Closed(cause));
        }
        
        private Companion() {
        }
    }
}
