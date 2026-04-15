// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.internal.Symbol;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u0012H\u0000\u001a\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u0012H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0005\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\b\"\u0016\u0010\t\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\b\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\r\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000f\u0010\b\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "COMPLETING_ALREADY_COMPLETING", "", "COMPLETING_COMPLETED", "COMPLETING_RETRY", "COMPLETING_WAITING_CHILDREN", "EMPTY_ACTIVE", "Lkotlinx/coroutines/Empty;", "EMPTY_ACTIVE$annotations", "()V", "EMPTY_NEW", "EMPTY_NEW$annotations", "FALSE", "RETRY", "SEALED", "Lkotlinx/coroutines/internal/Symbol;", "SEALED$annotations", "TRUE", "boxIncomplete", "", "unboxState", "kotlinx-coroutines-core" })
public final class JobSupportKt
{
    private static final int COMPLETING_ALREADY_COMPLETING = 0;
    private static final int COMPLETING_COMPLETED = 1;
    private static final int COMPLETING_WAITING_CHILDREN = 2;
    private static final int COMPLETING_RETRY = 3;
    private static final int RETRY = -1;
    private static final int FALSE = 0;
    private static final int TRUE = 1;
    private static final Symbol SEALED;
    private static final Empty EMPTY_NEW;
    private static final Empty EMPTY_ACTIVE;
    
    @Nullable
    public static final Object boxIncomplete(@Nullable final Object $this$boxIncomplete) {
        return ($this$boxIncomplete instanceof Incomplete) ? new IncompleteStateBox((Incomplete)$this$boxIncomplete) : $this$boxIncomplete;
    }
    
    @Nullable
    public static final Object unboxState(@Nullable final Object $this$unboxState) {
        Object o = $this$unboxState;
        if (!($this$unboxState instanceof IncompleteStateBox)) {
            o = null;
        }
        final IncompleteStateBox incompleteStateBox = (IncompleteStateBox)o;
        Object state;
        if (incompleteStateBox == null || (state = incompleteStateBox.state) == null) {
            state = $this$unboxState;
        }
        return state;
    }
    
    static {
        SEALED = new Symbol("SEALED");
        EMPTY_NEW = new Empty(false);
        EMPTY_ACTIVE = new Empty(true);
    }
}
