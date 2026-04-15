// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0018B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\t\u001a\u00020\u0005H\u00c6\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0016J\b\u0010\u0016\u001a\u00020\u0002H\u0016J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019" }, d2 = { "Lkotlinx/coroutines/CoroutineId;", "Lkotlinx/coroutines/ThreadContextElement;", "", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "id", "", "(J)V", "getId", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "restoreThreadContext", "", "context", "Lkotlin/coroutines/CoroutineContext;", "oldState", "toString", "updateThreadContext", "Key", "kotlinx-coroutines-core" })
public final class CoroutineId extends AbstractCoroutineContextElement implements ThreadContextElement<String>
{
    private final long id;
    public static final Key Key;
    
    @NotNull
    @Override
    public String toString() {
        return "CoroutineId(" + this.id + ')';
    }
    
    @NotNull
    @Override
    public String updateThreadContext(@NotNull final CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        final CoroutineName coroutineName2 = (CoroutineName)context.get((CoroutineContext.Key<CoroutineContext.Element>)CoroutineName.Key);
        String name;
        if (coroutineName2 == null || (name = coroutineName2.getName()) == null) {
            name = "coroutine";
        }
        final String coroutineName = name;
        final Thread currentThread2;
        final Thread currentThread = currentThread2 = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(currentThread2, "currentThread");
        final String name2;
        final String oldName = name2 = currentThread2.getName();
        Intrinsics.checkExpressionValueIsNotNull(name2, "oldName");
        int lastIndex = StringsKt__StringsKt.lastIndexOf$default(name2, " @", 0, false, 6, null);
        if (lastIndex < 0) {
            lastIndex = oldName.length();
        }
        final Thread thread = currentThread;
        final int n = lastIndex + coroutineName.length() + 10;
        final Thread thread2 = thread;
        final StringBuilder $this$buildString;
        final StringBuilder sb = $this$buildString = new StringBuilder(n);
        final int n2 = 0;
        final StringBuilder sb2 = $this$buildString;
        final String s = oldName;
        final int n3 = 0;
        final int n4 = lastIndex;
        final StringBuilder sb3 = sb2;
        final String substring = s.substring(n3, n4);
        Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)");
        sb3.append(substring);
        $this$buildString.append(" @");
        $this$buildString.append(coroutineName);
        $this$buildString.append('#');
        $this$buildString.append(this.id);
        final String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder(capacity).\u2026builderAction).toString()");
        thread2.setName(string);
        return oldName;
    }
    
    @Override
    public void restoreThreadContext(@NotNull final CoroutineContext context, @NotNull final String oldState) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(oldState, "oldState");
        final Thread currentThread = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(currentThread, "Thread.currentThread()");
        currentThread.setName(oldState);
    }
    
    public final long getId() {
        return this.id;
    }
    
    public CoroutineId(final long id) {
        super(CoroutineId.Key);
        this.id = id;
    }
    
    static {
        Key = new Key(null);
    }
    
    @Override
    public <R> R fold(final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
        Intrinsics.checkParameterIsNotNull(operation, "operation");
        return ThreadContextElement.DefaultImpls.fold((ThreadContextElement<Object>)this, initial, operation);
    }
    
    @Nullable
    @Override
    public <E extends Element> E get(@NotNull final CoroutineContext.Key<E> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return ThreadContextElement.DefaultImpls.get((ThreadContextElement<Object>)this, key);
    }
    
    @NotNull
    @Override
    public CoroutineContext minusKey(@NotNull final CoroutineContext.Key<?> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return ThreadContextElement.DefaultImpls.minusKey((ThreadContextElement<Object>)this, key);
    }
    
    @NotNull
    @Override
    public CoroutineContext plus(@NotNull final CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return ThreadContextElement.DefaultImpls.plus((ThreadContextElement<Object>)this, context);
    }
    
    public final long component1() {
        return this.id;
    }
    
    @NotNull
    public final CoroutineId copy(final long id) {
        return new CoroutineId(id);
    }
    
    @Override
    public int hashCode() {
        final long id = this.id;
        return (int)(id ^ id >>> 32);
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        return this == o || (o instanceof CoroutineId && this.id == ((CoroutineId)o).id);
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lkotlinx/coroutines/CoroutineId$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/CoroutineId;", "()V", "kotlinx-coroutines-core" })
    public static final class Key implements CoroutineContext.Key<CoroutineId>
    {
        private Key() {
        }
    }
}
