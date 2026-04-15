// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.selects;

import kotlin.jvm.functions.Function2;
import java.util.Collection;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import kotlin.PublishedApi;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0001J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0001J6\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u001c\u0010\u0019\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001aH\u0016\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001bJ3\u0010\u001c\u001a\u00020\t*\u00020\u001d2\u001c\u0010\u0019\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001aH\u0096\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001eJE\u0010\u001c\u001a\u00020\t\"\u0004\b\u0001\u0010\u001f*\b\u0012\u0004\u0012\u0002H\u001f0 2\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150!H\u0096\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010\"JY\u0010\u001c\u001a\u00020\t\"\u0004\b\u0001\u0010#\"\u0004\b\u0002\u0010\u001f*\u000e\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u0002H\u001f0$2\u0006\u0010%\u001a\u0002H#2\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00150!H\u0096\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010&R-\u0010\u0006\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'" }, d2 = { "Lkotlinx/coroutines/selects/UnbiasedSelectBuilderImpl;", "R", "Lkotlinx/coroutines/selects/SelectBuilder;", "uCont", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/Continuation;)V", "clauses", "Ljava/util/ArrayList;", "Lkotlin/Function0;", "", "Lkotlin/collections/ArrayList;", "getClauses", "()Ljava/util/ArrayList;", "instance", "Lkotlinx/coroutines/selects/SelectBuilderImpl;", "getInstance", "()Lkotlinx/coroutines/selects/SelectBuilderImpl;", "handleBuilderException", "e", "", "initSelectResult", "", "onTimeout", "timeMillis", "", "block", "Lkotlin/Function1;", "(JLkotlin/jvm/functions/Function1;)V", "invoke", "Lkotlinx/coroutines/selects/SelectClause0;", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", "P", "Lkotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core" })
@PublishedApi
public final class UnbiasedSelectBuilderImpl<R> implements SelectBuilder<R>
{
    @NotNull
    private final SelectBuilderImpl<R> instance;
    @NotNull
    private final ArrayList<Function0<Unit>> clauses;
    
    @NotNull
    public final SelectBuilderImpl<R> getInstance() {
        return this.instance;
    }
    
    @NotNull
    public final ArrayList<Function0<Unit>> getClauses() {
        return this.clauses;
    }
    
    @PublishedApi
    public final void handleBuilderException(@NotNull final Throwable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        this.instance.handleBuilderException(e);
    }
    
    @PublishedApi
    @Nullable
    public final Object initSelectResult() {
        if (!this.instance.isSelected()) {
            try {
                Collections.shuffle(this.clauses);
                final Iterable $this$forEach$iv = this.clauses;
                final int $i$f$forEach = 0;
                for (final Object element$iv : $this$forEach$iv) {
                    final Function0 it = (Function0)element$iv;
                    final int n = 0;
                    it.invoke();
                }
            }
            catch (final Throwable e) {
                this.instance.handleBuilderException(e);
            }
        }
        return this.instance.getResult();
    }
    
    @Override
    public void invoke(@NotNull final SelectClause0 $this$invoke, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.clauses.add(new UnbiasedSelectBuilderImpl$invoke.UnbiasedSelectBuilderImpl$invoke$1(this, $this$invoke, (Function1)block));
    }
    
    @Override
    public <Q> void invoke(@NotNull final SelectClause1<? extends Q> $this$invoke, @NotNull final Function2<? super Q, ? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.clauses.add(new UnbiasedSelectBuilderImpl$invoke.UnbiasedSelectBuilderImpl$invoke$2(this, (SelectClause1)$this$invoke, (Function2)block));
    }
    
    @Override
    public <P, Q> void invoke(@NotNull final SelectClause2<? super P, ? extends Q> $this$invoke, final P param, @NotNull final Function2<? super Q, ? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.clauses.add(new UnbiasedSelectBuilderImpl$invoke.UnbiasedSelectBuilderImpl$invoke$3(this, (SelectClause2)$this$invoke, (Object)param, (Function2)block));
    }
    
    @Override
    public void onTimeout(final long timeMillis, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.clauses.add(new UnbiasedSelectBuilderImpl$onTimeout.UnbiasedSelectBuilderImpl$onTimeout$1(this, timeMillis, (Function1)block));
    }
    
    public UnbiasedSelectBuilderImpl(@NotNull final Continuation<? super R> uCont) {
        Intrinsics.checkParameterIsNotNull(uCont, "uCont");
        this.instance = new SelectBuilderImpl<R>(uCont);
        this.clauses = new ArrayList<Function0<Unit>>();
    }
    
    @Override
    public <P, Q> void invoke(@NotNull final SelectClause2<? super P, ? extends Q> $this$invoke, @NotNull final Function2<? super Q, ? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        DefaultImpls.invoke((SelectBuilder<? super Object>)this, (SelectClause2<? super Object, ?>)$this$invoke, (Function2<? super Object, ? super Continuation<? super Object>, ?>)block);
    }
}
