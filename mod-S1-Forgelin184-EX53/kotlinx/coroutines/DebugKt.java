// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlinx.coroutines.internal.SystemPropsKt;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function0;
import java.util.concurrent.atomic.AtomicLong;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0081\b\u001a\b\u0010\u0016\u001a\u00020\u0013H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0014\u0010\b\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0003\"\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u0014\u0010\u000f\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0003\"\u000e\u0010\u0011\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0017" }, d2 = { "ASSERTIONS_ENABLED", "", "getASSERTIONS_ENABLED", "()Z", "COROUTINE_ID", "Ljava/util/concurrent/atomic/AtomicLong;", "getCOROUTINE_ID", "()Ljava/util/concurrent/atomic/AtomicLong;", "DEBUG", "getDEBUG", "DEBUG_PROPERTY_NAME", "", "DEBUG_PROPERTY_VALUE_AUTO", "DEBUG_PROPERTY_VALUE_OFF", "DEBUG_PROPERTY_VALUE_ON", "RECOVER_STACK_TRACES", "getRECOVER_STACK_TRACES", "STACKTRACE_RECOVERY_PROPERTY_NAME", "assert", "", "value", "Lkotlin/Function0;", "resetCoroutineId", "kotlinx-coroutines-core" })
public final class DebugKt
{
    @NotNull
    public static final String DEBUG_PROPERTY_NAME = "kotlinx.coroutines.debug";
    @NotNull
    public static final String STACKTRACE_RECOVERY_PROPERTY_NAME = "kotlinx.coroutines.stacktrace.recovery";
    @NotNull
    public static final String DEBUG_PROPERTY_VALUE_AUTO = "auto";
    @NotNull
    public static final String DEBUG_PROPERTY_VALUE_ON = "on";
    @NotNull
    public static final String DEBUG_PROPERTY_VALUE_OFF = "off";
    private static final boolean ASSERTIONS_ENABLED;
    private static final boolean DEBUG;
    private static final boolean RECOVER_STACK_TRACES;
    @NotNull
    private static final AtomicLong COROUTINE_ID;
    
    public static final boolean getASSERTIONS_ENABLED() {
        return DebugKt.ASSERTIONS_ENABLED;
    }
    
    public static final boolean getDEBUG() {
        return DebugKt.DEBUG;
    }
    
    public static final boolean getRECOVER_STACK_TRACES() {
        return DebugKt.RECOVER_STACK_TRACES;
    }
    
    @NotNull
    public static final AtomicLong getCOROUTINE_ID() {
        return DebugKt.COROUTINE_ID;
    }
    
    public static final void resetCoroutineId() {
        DebugKt.COROUTINE_ID.set(0L);
    }
    
    @InlineOnly
    private static final void assert(final Function0<Boolean> value) {
        final int $i$f$assert = 0;
        if (getASSERTIONS_ENABLED() && !value.invoke()) {
            throw new AssertionError();
        }
    }
    
    static {
        ASSERTIONS_ENABLED = CoroutineId.class.desiredAssertionStatus();
        final String value = SystemPropsKt.systemProp("kotlinx.coroutines.debug");
        final int n = 0;
        final String s = value;
        boolean assertions_ENABLED = false;
        Label_0191: {
            Label_0132: {
                if (s != null) {
                    final String s2 = s;
                    switch (s2.hashCode()) {
                        case 0: {
                            if (s2.equals("")) {
                                break;
                            }
                            throw new IllegalStateException(("System property 'kotlinx.coroutines.debug' has unrecognized value '" + value + '\'').toString());
                        }
                        case 3005871: {
                            if (s2.equals("auto")) {
                                break Label_0132;
                            }
                            throw new IllegalStateException(("System property 'kotlinx.coroutines.debug' has unrecognized value '" + value + '\'').toString());
                        }
                        case 109935: {
                            if (s2.equals("off")) {
                                assertions_ENABLED = false;
                                break Label_0191;
                            }
                            throw new IllegalStateException(("System property 'kotlinx.coroutines.debug' has unrecognized value '" + value + '\'').toString());
                        }
                        case 3551: {
                            if (s2.equals("on")) {
                                break;
                            }
                            throw new IllegalStateException(("System property 'kotlinx.coroutines.debug' has unrecognized value '" + value + '\'').toString());
                        }
                    }
                    assertions_ENABLED = true;
                    break Label_0191;
                }
            }
            assertions_ENABLED = DebugKt.ASSERTIONS_ENABLED;
        }
        DEBUG = assertions_ENABLED;
        RECOVER_STACK_TRACES = (DebugKt.DEBUG && SystemPropsKt.systemProp("kotlinx.coroutines.stacktrace.recovery", true));
        COROUTINE_ID = new AtomicLong(0L);
    }
}
