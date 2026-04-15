// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import java.util.ArrayList;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.InlineMarker;
import kotlin.sequences.SequenceScope;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.selects.SelectInstance;
import kotlin.coroutines.Continuation;
import kotlin.TypeCastException;
import kotlinx.coroutines.internal.LockFreeLinkedListKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.ConcurrentKt;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.OpDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import kotlinx.coroutines.selects.SelectClause0;

@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u00da\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0006\u00d0\u0001\u00d1\u0001\u00d2\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u0004\u0018\u00010\tH\u0080@\u00f8\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u0004\u0018\u00010\tH\u0082@\u00f8\u0001\u0000¢\u0006\u0004\b$\u0010\"J\u0019\u0010&\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b&\u0010'J\u001f\u0010&\u001a\u00020\u00152\u000e\u0010%\u001a\n\u0018\u00010(j\u0004\u0018\u0001`)H\u0016¢\u0006\u0004\b&\u0010*J\u0017\u0010+\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b+\u0010'J\u0019\u0010.\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b/\u0010'J\u0019\u00100\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b0\u0010-J\u0017\u00101\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u0010'J\u0017\u00102\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b2\u0010'J)\u00105\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b5\u00106J)\u0010;\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u0002072\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u0004\u0018\u0001082\u0006\u0010\u0018\u001a\u000203H\u0002¢\u0006\u0004\bB\u0010CJ\u0011\u0010D\u001a\u00060(j\u0002`)¢\u0006\u0004\bD\u0010EJ\u0013\u0010F\u001a\u00060(j\u0002`)H\u0016¢\u0006\u0004\bF\u0010EJ\u0011\u0010I\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bJ\u0010KJ'\u0010L\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u0002072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010N\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u000203H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0011H\u0014¢\u0006\u0004\bQ\u0010'J\u0017\u0010T\u001a\u00020\u00152\u0006\u0010P\u001a\u00020\u0011H\u0010¢\u0006\u0004\bR\u0010SJ\u0019\u0010X\u001a\u00020\u00152\b\u0010U\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\bV\u0010WJF\u0010a\u001a\u00020`2\u0006\u0010Y\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020\u00052'\u0010_\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150[j\u0002`^¢\u0006\u0004\ba\u0010bJ6\u0010a\u001a\u00020`2'\u0010_\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150[j\u0002`^¢\u0006\u0004\ba\u0010cJ\u0013\u0010d\u001a\u00020\u0015H\u0086@\u00f8\u0001\u0000¢\u0006\u0004\bd\u0010\"J\u000f\u0010e\u001a\u00020\u0005H\u0002¢\u0006\u0004\be\u0010fJ\u0013\u0010g\u001a\u00020\u0015H\u0082@\u00f8\u0001\u0000¢\u0006\u0004\bg\u0010\"J&\u0010j\u001a\u00020i2\u0014\u0010h\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00150[H\u0082\b¢\u0006\u0004\bj\u0010kJ\u0019\u0010l\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bl\u0010-J\u0019\u0010n\u001a\u00020\u00052\b\u0010:\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\bm\u0010-J!\u0010q\u001a\u00020\u00052\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\bo\u0010pJD\u0010r\u001a\u0006\u0012\u0002\b\u00030\r2'\u0010_\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150[j\u0002`^2\u0006\u0010Y\u001a\u00020\u0005H\u0002¢\u0006\u0004\br\u0010sJ\u000f\u0010w\u001a\u00020tH\u0010¢\u0006\u0004\bu\u0010vJ\u001f\u0010x\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0011H\u0002¢\u0006\u0004\bx\u0010yJ2\u0010{\u001a\u00020\u0015\"\u000e\b\u0000\u0010z\u0018\u0001*\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0082\b¢\u0006\u0004\b{\u0010yJ\u0019\u0010Y\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\bY\u0010SJ\u0019\u0010|\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b|\u0010}J\u0010\u0010\u0080\u0001\u001a\u00020\u0015H\u0010¢\u0006\u0004\b~\u0010\u007fJ\u0019\u0010\u0082\u0001\u001a\u00020\u00152\u0007\u0010\u0081\u0001\u001a\u00020\u0003¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001b\u0010\u0085\u0001\u001a\u00020\u00152\u0007\u0010\u0018\u001a\u00030\u0084\u0001H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001e\u0010\u0087\u0001\u001a\u00020\u00152\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001JI\u0010\u008d\u0001\u001a\u00020\u0015\"\u0005\b\u0000\u0010\u0089\u00012\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u008a\u00012\u001d\u0010h\u001a\u0019\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u008c\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t0[\u00f8\u0001\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001JX\u0010\u0092\u0001\u001a\u00020\u0015\"\u0004\b\u0000\u0010z\"\u0005\b\u0001\u0010\u0089\u00012\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008a\u00012$\u0010h\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008c\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t0\u008f\u0001H\u0000\u00f8\u0001\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001e\u0010\u0094\u0001\u001a\u00020\u00152\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0088\u0001JX\u0010\u0096\u0001\u001a\u00020\u0015\"\u0004\b\u0000\u0010z\"\u0005\b\u0001\u0010\u0089\u00012\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u008a\u00012$\u0010h\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u008c\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t0\u008f\u0001H\u0000\u00f8\u0001\u0000¢\u0006\u0006\b\u0095\u0001\u0010\u0091\u0001J\u000f\u0010\u0097\u0001\u001a\u00020\u0005¢\u0006\u0005\b\u0097\u0001\u0010fJ\u001c\u0010\u0098\u0001\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009a\u0001\u001a\u00020t2\b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u0011\u0010\u009c\u0001\u001a\u00020tH\u0007¢\u0006\u0005\b\u009c\u0001\u0010vJ\u0011\u0010\u009d\u0001\u001a\u00020tH\u0016¢\u0006\u0005\b\u009d\u0001\u0010vJ,\u0010\u009e\u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J,\u0010 \u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010¢\u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J.\u0010¤\u0001\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J,\u0010¦\u0001\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J-\u0010¨\u0001\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u0002072\u0006\u0010\u001d\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\tH\u0082\u0010¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010«\u0001\u001a\u0004\u0018\u000108*\u00030ª\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001f\u0010\u00ad\u0001\u001a\u00020\u0015*\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0005\b\u00ad\u0001\u0010yJ'\u0010¯\u0001\u001a\u00060(j\u0002`)*\u00020\u00112\u000b\b\u0002\u0010®\u0001\u001a\u0004\u0018\u00010tH\u0004¢\u0006\u0006\b¯\u0001\u0010°\u0001R\u001d\u0010´\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010±\u00018F@\u0006¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001R\u001a\u0010¶\u0001\u001a\u0004\u0018\u00010\u00118D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010KR\u0018\u0010¸\u0001\u001a\u00020\u00058D@\u0004X\u0084\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010fR\u0018\u0010º\u0001\u001a\u00020\u00058P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010fR\u0018\u0010»\u0001\u001a\u00020\u00058V@\u0016X\u0096\u0004¢\u0006\u0007\u001a\u0005\b»\u0001\u0010fR\u0015\u0010¼\u0001\u001a\u00020\u00058F@\u0006¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010fR\u0015\u0010½\u0001\u001a\u00020\u00058F@\u0006¢\u0006\u0007\u001a\u0005\b½\u0001\u0010fR\u0015\u0010¾\u0001\u001a\u00020\u00058F@\u0006¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010fR\u0018\u0010¿\u0001\u001a\u00020\u00058T@\u0014X\u0094\u0004¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010fR\u001b\u0010\u00c3\u0001\u001a\u0007\u0012\u0002\b\u00030\u00c0\u00018F@\u0006¢\u0006\b\u001a\u0006\b\u00c1\u0001\u0010\u00c2\u0001R\u0018\u0010\u00c5\u0001\u001a\u00020\u00058P@\u0010X\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u00c4\u0001\u0010fR\u0016\u0010\u00c8\u0001\u001a\u00020\u00048F@\u0006¢\u0006\b\u001a\u0006\b\u00c6\u0001\u0010\u00c7\u0001R\u001b\u0010\u00c9\u0001\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0006\b\u00c9\u0001\u0010\u00ca\u0001R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t8@@\u0000X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u00cb\u0001\u0010HR \u0010\u00cd\u0001\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\t8B@\u0002X\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u00cc\u0001\u0010>R\u001d\u0010\u00ce\u0001\u001a\u00020\u0005*\u0002038B@\u0002X\u0082\u0004¢\u0006\b\u001a\u0006\b\u00ce\u0001\u0010\u00cf\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u00d3\u0001" }, d2 = { "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/ChildJob;", "Lkotlinx/coroutines/ParentJob;", "Lkotlinx/coroutines/selects/SelectClause0;", "", "active", "<init>", "(Z)V", "", "expect", "Lkotlinx/coroutines/NodeList;", "list", "Lkotlinx/coroutines/JobNode;", "node", "addLastAtomic", "(Ljava/lang/Object;Lkotlinx/coroutines/NodeList;Lkotlinx/coroutines/JobNode;)Z", "", "rootCause", "", "exceptions", "", "addSuppressedExceptions", "(Ljava/lang/Throwable;Ljava/util/List;)V", "state", "", "mode", "afterCompletionInternal", "(Ljava/lang/Object;I)V", "child", "Lkotlinx/coroutines/ChildHandle;", "attachChild", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "awaitInternal$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitInternal", "awaitSuspend", "cause", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;)V", "cancelCoroutine", "cancelImpl$kotlinx_coroutines_core", "(Ljava/lang/Object;)Z", "cancelImpl", "cancelInternal", "cancelMakeCompleting", "cancelParent", "childCancelled", "Lkotlinx/coroutines/Incomplete;", "update", "completeStateFinalization", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;I)V", "Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/ChildHandleNode;", "lastChild", "proposedUpdate", "continueCompleting", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "createCauseException", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "Lkotlinx/coroutines/JobCancellationException;", "createJobCancellationException", "()Lkotlinx/coroutines/JobCancellationException;", "firstChild", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/ChildHandleNode;", "getCancellationException", "()Ljava/util/concurrent/CancellationException;", "getChildJobCancellationCause", "getCompletedInternal$kotlinx_coroutines_core", "()Ljava/lang/Object;", "getCompletedInternal", "getCompletionExceptionOrNull", "()Ljava/lang/Throwable;", "getFinalRootCause", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;", "getOrPromoteCancellingList", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/NodeList;", "exception", "handleJobException", "handleOnCompletionException$kotlinx_coroutines_core", "(Ljava/lang/Throwable;)V", "handleOnCompletionException", "parent", "initParentJobInternal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/Job;)V", "initParentJobInternal", "onCancelling", "invokeImmediately", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/DisposableHandle;", "invokeOnCompletion", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "join", "joinInternal", "()Z", "joinSuspend", "block", "", "loopOnState", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;", "makeCancelling", "makeCompleting$kotlinx_coroutines_core", "makeCompleting", "makeCompletingOnce$kotlinx_coroutines_core", "(Ljava/lang/Object;I)Z", "makeCompletingOnce", "makeNode", "(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;", "", "nameString$kotlinx_coroutines_core", "()Ljava/lang/String;", "nameString", "notifyCancelling", "(Lkotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V", "T", "notifyHandlers", "onCompletionInternal", "(Ljava/lang/Object;)V", "onStartInternal$kotlinx_coroutines_core", "()V", "onStartInternal", "parentJob", "parentCancelled", "(Lkotlinx/coroutines/ParentJob;)V", "Lkotlinx/coroutines/Empty;", "promoteEmptyToNodeList", "(Lkotlinx/coroutines/Empty;)V", "promoteSingleToNodeList", "(Lkotlinx/coroutines/JobNode;)V", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/coroutines/Continuation;", "registerSelectClause0", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "registerSelectClause1Internal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectClause1Internal", "removeNode$kotlinx_coroutines_core", "removeNode", "selectAwaitCompletion$kotlinx_coroutines_core", "selectAwaitCompletion", "start", "startInternal", "(Ljava/lang/Object;)I", "stateString", "(Ljava/lang/Object;)Ljava/lang/String;", "toDebugString", "toString", "tryFinalizeFinishingState", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/lang/Object;I)Z", "tryFinalizeSimpleState", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;I)Z", "tryMakeCancelling", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z", "tryMakeCompleting", "(Ljava/lang/Object;Ljava/lang/Object;I)I", "tryMakeCompletingSlowPath", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;I)I", "tryWaitForChild", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "nextChild", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/ChildHandleNode;", "notifyCompletion", "message", "toCancellationException", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "getCompletionCause", "completionCause", "getCompletionCauseHandled", "completionCauseHandled", "getHandlesException$kotlinx_coroutines_core", "handlesException", "isActive", "isCancelled", "isCompleted", "isCompletedExceptionally", "isScopedCoroutine", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "getOnCancelComplete$kotlinx_coroutines_core", "onCancelComplete", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "onJoin", "parentHandle", "Lkotlinx/coroutines/ChildHandle;", "getState$kotlinx_coroutines_core", "getExceptionOrNull", "exceptionOrNull", "isCancelling", "(Lkotlinx/coroutines/Incomplete;)Z", "AwaitContinuation", "ChildCompletion", "Finishing", "kotlinx-coroutines-core" })
public class JobSupport implements Job, ChildJob, ParentJob, SelectClause0
{
    private volatile Object _state;
    private static final AtomicReferenceFieldUpdater _state$FU;
    @JvmField
    @Nullable
    public volatile ChildHandle parentHandle;
    
    @NotNull
    @Override
    public final CoroutineContext.Key<?> getKey() {
        return Job.Key;
    }
    
    public final void initParentJobInternal$kotlinx_coroutines_core(@Nullable final Job parent) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.parentHandle != null) {
                throw new AssertionError();
            }
        }
        if (parent == null) {
            this.parentHandle = NonDisposableHandle.INSTANCE;
            return;
        }
        parent.start();
        final ChildHandle handle = parent.attachChild(this);
        this.parentHandle = handle;
        if (this.isCompleted()) {
            handle.dispose();
            this.parentHandle = NonDisposableHandle.INSTANCE;
        }
    }
    
    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        final JobSupport $this$loop$iv = this;
        final int $i$f$loop = 0;
        Object state;
        while (true) {
            state = $this$loop$iv._state;
            final int n = 0;
            if (!(state instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor)state).perform(this);
        }
        return state;
    }
    
    private final Void loopOnState(final Function1<Object, Unit> block) {
        final int $i$f$loopOnState = 0;
        while (true) {
            block.invoke(this.getState$kotlinx_coroutines_core());
        }
    }
    
    @Override
    public boolean isActive() {
        final Object state = this.getState$kotlinx_coroutines_core();
        return state instanceof Incomplete && ((Incomplete)state).isActive();
    }
    
    @Override
    public final boolean isCompleted() {
        return !(this.getState$kotlinx_coroutines_core() instanceof Incomplete);
    }
    
    @Override
    public final boolean isCancelled() {
        final Object state = this.getState$kotlinx_coroutines_core();
        return state instanceof CompletedExceptionally || (state instanceof Finishing && ((Finishing)state).isCancelling());
    }
    
    private final boolean tryFinalizeFinishingState(final Finishing state, final Object proposedUpdate, final int mode) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlinx/coroutines/JobSupport.getState$kotlinx_coroutines_core:()Ljava/lang/Object;
        //     4: aload_1         /* state */
        //     5: if_acmpne       12
        //     8: iconst_1       
        //     9: goto            13
        //    12: iconst_0       
        //    13: istore          4
        //    15: iconst_0       
        //    16: istore          5
        //    18: iconst_0       
        //    19: istore          6
        //    21: iconst_0       
        //    22: istore          6
        //    24: iconst_0       
        //    25: istore          7
        //    27: iload           4
        //    29: ifne            56
        //    32: iconst_0       
        //    33: istore          8
        //    35: ldc_w           "Failed requirement."
        //    38: astore          7
        //    40: new             Ljava/lang/IllegalArgumentException;
        //    43: dup            
        //    44: aload           7
        //    46: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    49: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    52: checkcast       Ljava/lang/Throwable;
        //    55: athrow         
        //    56: aload_1         /* state */
        //    57: invokevirtual   kotlinx/coroutines/JobSupport$Finishing.isSealed:()Z
        //    60: ifne            67
        //    63: iconst_1       
        //    64: goto            68
        //    67: iconst_0       
        //    68: istore          4
        //    70: iconst_0       
        //    71: istore          5
        //    73: iconst_0       
        //    74: istore          6
        //    76: iconst_0       
        //    77: istore          6
        //    79: iconst_0       
        //    80: istore          7
        //    82: iload           4
        //    84: ifne            111
        //    87: iconst_0       
        //    88: istore          8
        //    90: ldc_w           "Failed requirement."
        //    93: astore          7
        //    95: new             Ljava/lang/IllegalArgumentException;
        //    98: dup            
        //    99: aload           7
        //   101: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   104: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   107: checkcast       Ljava/lang/Throwable;
        //   110: athrow         
        //   111: aload_1         /* state */
        //   112: getfield        kotlinx/coroutines/JobSupport$Finishing.isCompleting:Z
        //   115: istore          4
        //   117: iconst_0       
        //   118: istore          5
        //   120: iconst_0       
        //   121: istore          6
        //   123: iconst_0       
        //   124: istore          6
        //   126: iconst_0       
        //   127: istore          7
        //   129: iload           4
        //   131: ifne            158
        //   134: iconst_0       
        //   135: istore          8
        //   137: ldc_w           "Failed requirement."
        //   140: astore          7
        //   142: new             Ljava/lang/IllegalArgumentException;
        //   145: dup            
        //   146: aload           7
        //   148: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   151: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   154: checkcast       Ljava/lang/Throwable;
        //   157: athrow         
        //   158: aload_2         /* proposedUpdate */
        //   159: dup            
        //   160: instanceof      Lkotlinx/coroutines/CompletedExceptionally;
        //   163: ifne            168
        //   166: pop            
        //   167: aconst_null    
        //   168: checkcast       Lkotlinx/coroutines/CompletedExceptionally;
        //   171: dup            
        //   172: ifnull          181
        //   175: getfield        kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   178: goto            183
        //   181: pop            
        //   182: aconst_null    
        //   183: astore          proposedException
        //   185: iconst_0       
        //   186: istore          wasCancelling
        //   188: iconst_0       
        //   189: istore          $i$f$synchronized
        //   191: iconst_0       
        //   192: istore          8
        //   194: iconst_0       
        //   195: istore          9
        //   197: aload_1         /* state */
        //   198: monitorenter   
        //   199: nop            
        //   200: iconst_0       
        //   201: istore          $i$a$-synchronized-JobSupport$tryFinalizeFinishingState$finalException$1
        //   203: aload_1         /* state */
        //   204: invokevirtual   kotlinx/coroutines/JobSupport$Finishing.isCancelling:()Z
        //   207: istore          wasCancelling
        //   209: aload_1         /* state */
        //   210: aload           proposedException
        //   212: invokevirtual   kotlinx/coroutines/JobSupport$Finishing.sealLocked:(Ljava/lang/Throwable;)Ljava/util/List;
        //   215: astore          exceptions
        //   217: aload_0         /* this */
        //   218: aload_1         /* state */
        //   219: aload           exceptions
        //   221: invokespecial   kotlinx/coroutines/JobSupport.getFinalRootCause:(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;
        //   224: astore          finalCause
        //   226: aload           finalCause
        //   228: ifnull          239
        //   231: aload_0         /* this */
        //   232: aload           finalCause
        //   234: aload           exceptions
        //   236: invokespecial   kotlinx/coroutines/JobSupport.addSuppressedExceptions:(Ljava/lang/Throwable;Ljava/util/List;)V
        //   239: aload           finalCause
        //   241: nop            
        //   242: astore          9
        //   244: aload_1         /* state */
        //   245: monitorexit    
        //   246: aload           9
        //   248: goto            258
        //   251: astore          9
        //   253: aload_1         /* state */
        //   254: monitorexit    
        //   255: aload           9
        //   257: athrow         
        //   258: nop            
        //   259: astore          finalException
        //   261: nop            
        //   262: aload           finalException
        //   264: ifnonnull       271
        //   267: aload_2         /* proposedUpdate */
        //   268: goto            294
        //   271: aload           finalException
        //   273: aload           proposedException
        //   275: if_acmpne       282
        //   278: aload_2         /* proposedUpdate */
        //   279: goto            294
        //   282: new             Lkotlinx/coroutines/CompletedExceptionally;
        //   285: dup            
        //   286: aload           finalException
        //   288: iconst_0       
        //   289: iconst_2       
        //   290: aconst_null    
        //   291: invokespecial   kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   294: astore          finalState
        //   296: aload           finalException
        //   298: ifnull          355
        //   301: aload_0         /* this */
        //   302: aload           finalException
        //   304: invokespecial   kotlinx/coroutines/JobSupport.cancelParent:(Ljava/lang/Throwable;)Z
        //   307: ifne            319
        //   310: aload_0         /* this */
        //   311: aload           finalException
        //   313: invokevirtual   kotlinx/coroutines/JobSupport.handleJobException:(Ljava/lang/Throwable;)Z
        //   316: ifeq            323
        //   319: iconst_1       
        //   320: goto            324
        //   323: iconst_0       
        //   324: istore          handled
        //   326: iload           handled
        //   328: ifeq            355
        //   331: aload           finalState
        //   333: dup            
        //   334: ifnonnull       348
        //   337: new             Lkotlin/TypeCastException;
        //   340: dup            
        //   341: ldc_w           "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally"
        //   344: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   347: athrow         
        //   348: checkcast       Lkotlinx/coroutines/CompletedExceptionally;
        //   351: invokevirtual   kotlinx/coroutines/CompletedExceptionally.makeHandled:()Z
        //   354: pop            
        //   355: iload           wasCancelling
        //   357: ifne            366
        //   360: aload_0         /* this */
        //   361: aload           finalException
        //   363: invokevirtual   kotlinx/coroutines/JobSupport.onCancelling:(Ljava/lang/Throwable;)V
        //   366: aload_0         /* this */
        //   367: aload           finalState
        //   369: invokevirtual   kotlinx/coroutines/JobSupport.onCompletionInternal:(Ljava/lang/Object;)V
        //   372: aload_0         /* this */
        //   373: getstatic       kotlinx/coroutines/JobSupport._state$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   376: swap           
        //   377: aload_1         /* state */
        //   378: aload           finalState
        //   380: invokestatic    kotlinx/coroutines/JobSupportKt.boxIncomplete:(Ljava/lang/Object;)Ljava/lang/Object;
        //   383: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   386: istore          8
        //   388: iconst_0       
        //   389: istore          9
        //   391: iconst_0       
        //   392: istore          10
        //   394: iload           8
        //   396: ifne            464
        //   399: iconst_0       
        //   400: istore          $i$a$-require-JobSupport$tryFinalizeFinishingState$1
        //   402: new             Ljava/lang/StringBuilder;
        //   405: dup            
        //   406: invokespecial   java/lang/StringBuilder.<init>:()V
        //   409: ldc_w           "Unexpected state: "
        //   412: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   415: aload_0         /* this */
        //   416: getfield        kotlinx/coroutines/JobSupport._state:Ljava/lang/Object;
        //   419: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   422: ldc_w           ", expected: "
        //   425: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   428: aload_1         /* state */
        //   429: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   432: ldc_w           ", update: "
        //   435: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   438: aload           finalState
        //   440: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   443: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   446: astore          10
        //   448: new             Ljava/lang/IllegalArgumentException;
        //   451: dup            
        //   452: aload           10
        //   454: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   457: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   460: checkcast       Ljava/lang/Throwable;
        //   463: athrow         
        //   464: aload_0         /* this */
        //   465: aload_1         /* state */
        //   466: checkcast       Lkotlinx/coroutines/Incomplete;
        //   469: aload           finalState
        //   471: iload_3         /* mode */
        //   472: invokespecial   kotlinx/coroutines/JobSupport.completeStateFinalization:(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;I)V
        //   475: iconst_1       
        //   476: ireturn        
        //    StackMapTable: 00 17 0C 40 01 FF 00 2A 00 08 07 00 02 07 00 EB 07 00 04 01 01 01 01 01 00 00 0A 40 01 2A 2E 49 07 00 04 4C 07 01 3A 41 07 01 0C FF 00 37 00 0D 07 00 02 07 00 EB 07 00 04 01 07 01 0C 01 01 01 01 01 01 07 01 59 07 01 0C 00 00 FF 00 0B 00 09 07 00 02 07 00 EB 07 00 04 01 07 01 0C 01 01 01 01 00 01 07 01 0C FF 00 06 00 0D 07 00 02 07 00 EB 07 00 04 01 07 01 0C 01 01 01 01 07 01 0C 01 07 01 59 07 01 0C 00 01 07 01 0C FF 00 0C 00 0D 07 00 02 07 00 EB 07 00 04 01 07 01 0C 01 07 01 0C 01 01 07 01 0C 01 07 01 59 07 01 0C 00 00 0A 4B 07 00 04 FF 00 18 00 0D 07 00 02 07 00 EB 07 00 04 01 07 01 0C 01 07 01 0C 07 00 04 01 07 01 0C 01 07 01 59 07 01 0C 00 00 03 40 01 57 07 00 04 06 0A FF 00 61 00 0D 07 00 02 07 00 EB 07 00 04 01 07 01 0C 01 07 01 0C 07 00 04 01 01 01 07 01 59 07 01 0C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  199    244    251    258    Any
        //  251    253    251    258    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.ArrayIndexOutOfBoundsException: -1
        //     at java.util.ArrayList.elementData(ArrayList.java:424)
        //     at java.util.ArrayList.remove(ArrayList.java:501)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
    
    private final Throwable getFinalRootCause(final Finishing state, final List<? extends Throwable> exceptions) {
        if (!exceptions.isEmpty()) {
            final Iterable $this$firstOrNull$iv = exceptions;
            final int $i$f$firstOrNull = 0;
            while (true) {
                for (final Object element$iv : $this$firstOrNull$iv) {
                    final Throwable it = (Throwable)element$iv;
                    final int n = 0;
                    if (!(it instanceof CancellationException)) {
                        final Object o = element$iv;
                        Throwable t;
                        if ((t = (Throwable)o) == null) {
                            t = exceptions.get(0);
                        }
                        return t;
                    }
                }
                final Object o = null;
                continue;
            }
        }
        if (state.isCancelling()) {
            return this.createJobCancellationException();
        }
        return null;
    }
    
    private final void addSuppressedExceptions(final Throwable rootCause, final List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        final Set seenExceptions = ConcurrentKt.identitySet(exceptions.size());
        final Throwable unwrappedCause = StackTraceRecoveryKt.unwrap(rootCause);
        for (final Throwable exception : exceptions) {
            final Throwable unwrapped = StackTraceRecoveryKt.unwrap(exception);
            if (unwrapped != rootCause && unwrapped != unwrappedCause && !(unwrapped instanceof CancellationException) && seenExceptions.add(unwrapped)) {
                final Throwable $this$addSuppressedThrowable$iv = rootCause;
                final int $i$f$addSuppressedThrowable = 0;
                ExceptionsKt__ExceptionsKt.addSuppressed($this$addSuppressedThrowable$iv, unwrapped);
            }
        }
    }
    
    private final boolean tryFinalizeSimpleState(final Incomplete state, final Object update, final int mode) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (!(state instanceof Empty) && !(state instanceof JobNode)) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (update instanceof CompletedExceptionally) {
                throw new AssertionError();
            }
        }
        if (!JobSupport._state$FU.compareAndSet(this, state, JobSupportKt.boxIncomplete(update))) {
            return false;
        }
        this.onCancelling(null);
        this.onCompletionInternal(update);
        this.completeStateFinalization(state, update, mode);
        return true;
    }
    
    private final void completeStateFinalization(final Incomplete state, final Object update, final int mode) {
        final ChildHandle parentHandle = this.parentHandle;
        if (parentHandle != null) {
            final ChildHandle it = parentHandle;
            final int n = 0;
            it.dispose();
            this.parentHandle = NonDisposableHandle.INSTANCE;
        }
        Object o = update;
        if (!(update instanceof CompletedExceptionally)) {
            o = null;
        }
        final CompletedExceptionally completedExceptionally = (CompletedExceptionally)o;
        final Throwable cause = (completedExceptionally != null) ? completedExceptionally.cause : null;
        if (state instanceof JobNode) {
            try {
                ((JobNode)state).invoke(cause);
            }
            catch (final Throwable ex) {
                this.handleOnCompletionException$kotlinx_coroutines_core(new CompletionHandlerException("Exception in completion handler " + state + " for " + this, ex));
            }
        }
        else {
            final NodeList list = state.getList();
            if (list != null) {
                this.notifyCompletion(list, cause);
            }
        }
        this.afterCompletionInternal(update, mode);
    }
    
    private final void notifyCancelling(final NodeList list, final Throwable cause) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_2         /* cause */
        //     2: invokevirtual   kotlinx/coroutines/JobSupport.onCancelling:(Ljava/lang/Throwable;)V
        //     5: aload_0         /* this */
        //     6: astore_3        /* this_$iv */
        //     7: iconst_0       
        //     8: istore          $i$f$notifyHandlers
        //    10: aconst_null    
        //    11: checkcast       Ljava/lang/Throwable;
        //    14: astore          exception$iv
        //    16: aload_1         /* list */
        //    17: astore          this_$iv$iv
        //    19: iconst_0       
        //    20: istore          $i$f$forEach
        //    22: aload           this_$iv$iv
        //    24: invokevirtual   kotlinx/coroutines/internal/LockFreeLinkedListHead.getNext:()Ljava/lang/Object;
        //    27: dup            
        //    28: ifnonnull       42
        //    31: new             Lkotlin/TypeCastException;
        //    34: dup            
        //    35: ldc_w           "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        //    38: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    41: athrow         
        //    42: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    45: astore          cur$iv$iv
        //    47: aload           cur$iv$iv
        //    49: aload           this_$iv$iv
        //    51: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListHead;
        //    54: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    57: iconst_1       
        //    58: ixor           
        //    59: ifeq            223
        //    62: aload           cur$iv$iv
        //    64: instanceof      Lkotlinx/coroutines/JobCancellingNode;
        //    67: ifeq            213
        //    70: aload           cur$iv$iv
        //    72: checkcast       Lkotlinx/coroutines/JobNode;
        //    75: astore          node$iv
        //    77: iconst_0       
        //    78: istore          $i$a$-forEach-JobSupport$notifyHandlers$1$iv
        //    80: nop            
        //    81: aload           node$iv
        //    83: aload_2         /* cause */
        //    84: invokevirtual   kotlinx/coroutines/JobNode.invoke:(Ljava/lang/Throwable;)V
        //    87: goto            211
        //    90: astore          ex$iv
        //    92: aload           exception$iv
        //    94: dup            
        //    95: ifnull          141
        //    98: astore          12
        //   100: iconst_0       
        //   101: istore          13
        //   103: iconst_0       
        //   104: istore          14
        //   106: aload           12
        //   108: astore          $this$apply$iv
        //   110: iconst_0       
        //   111: istore          $i$a$-apply-JobSupport$notifyHandlers$1$1$iv
        //   113: aload           $this$apply$iv
        //   115: astore          17
        //   117: aload           ex$iv
        //   119: astore          other$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$f$addSuppressedThrowable
        //   124: aload           $this$addSuppressedThrowable$iv$iv
        //   126: aload           other$iv$iv
        //   128: invokestatic    kotlin/ExceptionsKt.addSuppressed:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   131: nop            
        //   132: aload           12
        //   134: dup            
        //   135: ifnull          141
        //   138: goto            210
        //   141: pop            
        //   142: aload_3         /* this_$iv */
        //   143: astore          12
        //   145: iconst_0       
        //   146: istore          13
        //   148: iconst_0       
        //   149: istore          14
        //   151: aload           12
        //   153: checkcast       Lkotlinx/coroutines/JobSupport;
        //   156: astore          $this$run$iv
        //   158: iconst_0       
        //   159: istore          $i$a$-run-JobSupport$notifyHandlers$1$2$iv
        //   161: new             Lkotlinx/coroutines/CompletionHandlerException;
        //   164: dup            
        //   165: new             Ljava/lang/StringBuilder;
        //   168: dup            
        //   169: invokespecial   java/lang/StringBuilder.<init>:()V
        //   172: ldc_w           "Exception in completion handler "
        //   175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   178: aload           node$iv
        //   180: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   183: ldc_w           " for "
        //   186: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   189: aload           $this$run$iv
        //   191: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   194: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   197: aload           ex$iv
        //   199: invokespecial   kotlinx/coroutines/CompletionHandlerException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   202: checkcast       Ljava/lang/Throwable;
        //   205: astore          exception$iv
        //   207: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   210: pop            
        //   211: nop            
        //   212: nop            
        //   213: aload           cur$iv$iv
        //   215: invokevirtual   kotlinx/coroutines/internal/LockFreeLinkedListNode.getNextNode:()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   218: astore          cur$iv$iv
        //   220: goto            47
        //   223: nop            
        //   224: aload           exception$iv
        //   226: dup            
        //   227: ifnull          254
        //   230: astore          6
        //   232: iconst_0       
        //   233: istore          7
        //   235: iconst_0       
        //   236: istore          8
        //   238: aload           6
        //   240: astore          it$iv
        //   242: iconst_0       
        //   243: istore          $i$a$-let-JobSupport$notifyHandlers$2$iv
        //   245: aload_3         /* this_$iv */
        //   246: aload           it$iv
        //   248: invokevirtual   kotlinx/coroutines/JobSupport.handleOnCompletionException$kotlinx_coroutines_core:(Ljava/lang/Throwable;)V
        //   251: goto            255
        //   254: pop            
        //   255: nop            
        //   256: aload_0         /* this */
        //   257: aload_2         /* cause */
        //   258: invokespecial   kotlinx/coroutines/JobSupport.cancelParent:(Ljava/lang/Throwable;)Z
        //   261: pop            
        //   262: return         
        //    StackMapTable: 00 0A FF 00 2A 00 08 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 01 F2 01 00 01 07 00 04 FC 00 04 07 01 FF FF 00 2A 00 0B 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 01 F2 01 07 01 FF 07 01 DB 01 00 01 07 01 0C FF 00 32 00 0C 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 01 F2 01 07 01 FF 07 01 DB 01 07 01 0C 00 01 07 01 0C FF 00 44 00 11 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 01 F2 01 07 01 FF 07 01 DB 01 07 01 0C 07 00 04 01 01 07 00 04 01 00 01 07 00 04 FF 00 00 00 0B 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 01 F2 01 07 01 FF 07 01 DB 01 00 00 F9 00 01 09 5E 07 01 0C FF 00 00 00 08 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 00 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  80     87     90     211    Ljava/lang/Throwable;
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
    
    private final boolean cancelParent(final Throwable cause) {
        if (this.isScopedCoroutine()) {
            return true;
        }
        final boolean isCancellation = cause instanceof CancellationException;
        final ChildHandle parent = this.parentHandle;
        if (parent == null || parent == NonDisposableHandle.INSTANCE) {
            return isCancellation;
        }
        return parent.childCancelled(cause) || isCancellation;
    }
    
    private final void notifyCompletion(@NotNull final NodeList $this$notifyCompletion, final Throwable cause) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3        /* this_$iv */
        //     2: iconst_0       
        //     3: istore          $i$f$notifyHandlers
        //     5: aconst_null    
        //     6: checkcast       Ljava/lang/Throwable;
        //     9: astore          exception$iv
        //    11: aload_1         /* $this$notifyCompletion */
        //    12: astore          this_$iv$iv
        //    14: iconst_0       
        //    15: istore          $i$f$forEach
        //    17: aload           this_$iv$iv
        //    19: invokevirtual   kotlinx/coroutines/internal/LockFreeLinkedListHead.getNext:()Ljava/lang/Object;
        //    22: dup            
        //    23: ifnonnull       37
        //    26: new             Lkotlin/TypeCastException;
        //    29: dup            
        //    30: ldc_w           "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        //    33: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    36: athrow         
        //    37: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    40: astore          cur$iv$iv
        //    42: aload           cur$iv$iv
        //    44: aload           this_$iv$iv
        //    46: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListHead;
        //    49: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    52: iconst_1       
        //    53: ixor           
        //    54: ifeq            218
        //    57: aload           cur$iv$iv
        //    59: instanceof      Lkotlinx/coroutines/JobNode;
        //    62: ifeq            208
        //    65: aload           cur$iv$iv
        //    67: checkcast       Lkotlinx/coroutines/JobNode;
        //    70: astore          node$iv
        //    72: iconst_0       
        //    73: istore          $i$a$-forEach-JobSupport$notifyHandlers$1$iv
        //    75: nop            
        //    76: aload           node$iv
        //    78: aload_2         /* cause */
        //    79: invokevirtual   kotlinx/coroutines/JobNode.invoke:(Ljava/lang/Throwable;)V
        //    82: goto            206
        //    85: astore          ex$iv
        //    87: aload           exception$iv
        //    89: dup            
        //    90: ifnull          136
        //    93: astore          12
        //    95: iconst_0       
        //    96: istore          13
        //    98: iconst_0       
        //    99: istore          14
        //   101: aload           12
        //   103: astore          $this$apply$iv
        //   105: iconst_0       
        //   106: istore          $i$a$-apply-JobSupport$notifyHandlers$1$1$iv
        //   108: aload           $this$apply$iv
        //   110: astore          17
        //   112: aload           ex$iv
        //   114: astore          other$iv$iv
        //   116: iconst_0       
        //   117: istore          $i$f$addSuppressedThrowable
        //   119: aload           $this$addSuppressedThrowable$iv$iv
        //   121: aload           other$iv$iv
        //   123: invokestatic    kotlin/ExceptionsKt.addSuppressed:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   126: nop            
        //   127: aload           12
        //   129: dup            
        //   130: ifnull          136
        //   133: goto            205
        //   136: pop            
        //   137: aload_3         /* this_$iv */
        //   138: astore          12
        //   140: iconst_0       
        //   141: istore          13
        //   143: iconst_0       
        //   144: istore          14
        //   146: aload           12
        //   148: checkcast       Lkotlinx/coroutines/JobSupport;
        //   151: astore          $this$run$iv
        //   153: iconst_0       
        //   154: istore          $i$a$-run-JobSupport$notifyHandlers$1$2$iv
        //   156: new             Lkotlinx/coroutines/CompletionHandlerException;
        //   159: dup            
        //   160: new             Ljava/lang/StringBuilder;
        //   163: dup            
        //   164: invokespecial   java/lang/StringBuilder.<init>:()V
        //   167: ldc_w           "Exception in completion handler "
        //   170: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   173: aload           node$iv
        //   175: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   178: ldc_w           " for "
        //   181: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   184: aload           $this$run$iv
        //   186: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   189: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   192: aload           ex$iv
        //   194: invokespecial   kotlinx/coroutines/CompletionHandlerException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   197: checkcast       Ljava/lang/Throwable;
        //   200: astore          exception$iv
        //   202: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   205: pop            
        //   206: nop            
        //   207: nop            
        //   208: aload           cur$iv$iv
        //   210: invokevirtual   kotlinx/coroutines/internal/LockFreeLinkedListNode.getNextNode:()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   213: astore          cur$iv$iv
        //   215: goto            42
        //   218: nop            
        //   219: aload           exception$iv
        //   221: dup            
        //   222: ifnull          249
        //   225: astore          6
        //   227: iconst_0       
        //   228: istore          7
        //   230: iconst_0       
        //   231: istore          8
        //   233: aload           6
        //   235: astore          it$iv
        //   237: iconst_0       
        //   238: istore          $i$a$-let-JobSupport$notifyHandlers$2$iv
        //   240: aload_3         /* this_$iv */
        //   241: aload           it$iv
        //   243: invokevirtual   kotlinx/coroutines/JobSupport.handleOnCompletionException$kotlinx_coroutines_core:(Ljava/lang/Throwable;)V
        //   246: goto            250
        //   249: pop            
        //   250: nop            
        //   251: return         
        //    StackMapTable: 00 0A FF 00 25 00 08 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 01 F2 01 00 01 07 00 04 FC 00 04 07 01 FF FF 00 2A 00 0B 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 01 F2 01 07 01 FF 07 01 DB 01 00 01 07 01 0C FF 00 32 00 0C 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 01 F2 01 07 01 FF 07 01 DB 01 07 01 0C 00 01 07 01 0C FF 00 44 00 11 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 01 F2 01 07 01 FF 07 01 DB 01 07 01 0C 07 00 04 01 01 07 00 04 01 00 01 07 00 04 FF 00 00 00 0B 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 01 F2 01 07 01 FF 07 01 DB 01 00 00 F9 00 01 09 5E 07 01 0C FF 00 00 00 08 07 00 02 07 01 F2 07 01 0C 07 00 02 01 07 01 0C 07 00 04 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  75     82     85     206    Ljava/lang/Throwable;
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
    
    @Override
    public final boolean start() {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            switch (this.startInternal(state)) {
                case 0: {
                    return false;
                }
                case 1: {
                    return true;
                }
                default: {
                    continue;
                }
            }
        }
    }
    
    private final int startInternal(final Object state) {
        if (state instanceof Empty) {
            if (((Empty)state).isActive()) {
                return 0;
            }
            if (!JobSupport._state$FU.compareAndSet(this, state, JobSupportKt.access$getEMPTY_ACTIVE$p())) {
                return -1;
            }
            this.onStartInternal$kotlinx_coroutines_core();
            return 1;
        }
        else {
            if (!(state instanceof InactiveNodeList)) {
                return 0;
            }
            if (!JobSupport._state$FU.compareAndSet(this, state, ((InactiveNodeList)state).getList())) {
                return -1;
            }
            this.onStartInternal$kotlinx_coroutines_core();
            return 1;
        }
    }
    
    public void onStartInternal$kotlinx_coroutines_core() {
    }
    
    @NotNull
    @Override
    public final CancellationException getCancellationException() {
        final Object state = this.getState$kotlinx_coroutines_core();
        CancellationException cancellationException;
        if (state instanceof Finishing) {
            final Throwable rootCause = ((Finishing)state).rootCause;
            if (rootCause == null || (cancellationException = this.toCancellationException(rootCause, DebugStringsKt.getClassSimpleName(this) + " is cancelling")) == null) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
        }
        else {
            if (state instanceof Incomplete) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            cancellationException = ((state instanceof CompletedExceptionally) ? toCancellationException$default(this, ((CompletedExceptionally)state).cause, null, 1, null) : new JobCancellationException(DebugStringsKt.getClassSimpleName(this) + " has completed normally", null, this));
        }
        return cancellationException;
    }
    
    @NotNull
    protected final CancellationException toCancellationException(@NotNull final Throwable $this$toCancellationException, @Nullable final String message) {
        Intrinsics.checkParameterIsNotNull($this$toCancellationException, "$this$toCancellationException");
        Throwable t = $this$toCancellationException;
        if (!($this$toCancellationException instanceof CancellationException)) {
            t = null;
        }
        CancellationException ex;
        if ((ex = (CancellationException)t) == null) {
            String string;
            if ((string = message) == null) {
                string = DebugStringsKt.getClassSimpleName($this$toCancellationException) + " was cancelled";
            }
            ex = new JobCancellationException(string, $this$toCancellationException, this);
        }
        return ex;
    }
    
    public static /* synthetic */ CancellationException toCancellationException$default(final JobSupport jobSupport, final Throwable $this$toCancellationException, String message, final int n, final Object o) {
        if (o != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((n & 0x1) != 0x0) {
            message = null;
        }
        return jobSupport.toCancellationException($this$toCancellationException, message);
    }
    
    @Nullable
    protected final Throwable getCompletionCause() {
        final Object state = this.getState$kotlinx_coroutines_core();
        Throwable rootCause;
        if (state instanceof Finishing) {
            if ((rootCause = ((Finishing)state).rootCause) == null) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
        }
        else {
            if (state instanceof Incomplete) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            rootCause = ((state instanceof CompletedExceptionally) ? ((CompletedExceptionally)state).cause : null);
        }
        return rootCause;
    }
    
    protected final boolean getCompletionCauseHandled() {
        final Object it = this.getState$kotlinx_coroutines_core();
        final int n = 0;
        return it instanceof CompletedExceptionally && ((CompletedExceptionally)it).getHandled();
    }
    
    @NotNull
    @Override
    public final DisposableHandle invokeOnCompletion(@NotNull final Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        return this.invokeOnCompletion(false, true, handler);
    }
    
    @NotNull
    @Override
    public final DisposableHandle invokeOnCompletion(final boolean onCancelling, final boolean invokeImmediately, @NotNull final Function1<? super Throwable, Unit> handler) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "handler"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aconst_null    
        //     8: checkcast       Lkotlinx/coroutines/JobNode;
        //    11: astore          nodeCache
        //    13: aload_0         /* this */
        //    14: astore          this_$iv
        //    16: iconst_0       
        //    17: istore          $i$f$loopOnState
        //    19: nop            
        //    20: aload           this_$iv
        //    22: invokevirtual   kotlinx/coroutines/JobSupport.getState$kotlinx_coroutines_core:()Ljava/lang/Object;
        //    25: astore          state
        //    27: iconst_0       
        //    28: istore          $i$a$-loopOnState-JobSupport$invokeOnCompletion$1
        //    30: aload           state
        //    32: astore          9
        //    34: aload           9
        //    36: instanceof      Lkotlinx/coroutines/Empty;
        //    39: ifeq            125
        //    42: aload           state
        //    44: checkcast       Lkotlinx/coroutines/Empty;
        //    47: invokevirtual   kotlinx/coroutines/Empty.isActive:()Z
        //    50: ifeq            113
        //    53: aload           nodeCache
        //    55: dup            
        //    56: ifnull          62
        //    59: goto            90
        //    62: pop            
        //    63: aload_0         /* this */
        //    64: aload_3         /* handler */
        //    65: iload_1         /* onCancelling */
        //    66: invokespecial   kotlinx/coroutines/JobSupport.makeNode:(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;
        //    69: astore          10
        //    71: iconst_0       
        //    72: istore          11
        //    74: iconst_0       
        //    75: istore          12
        //    77: aload           10
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-also-JobSupport$invokeOnCompletion$1$node$1
        //    84: aload           it
        //    86: astore          nodeCache
        //    88: aload           10
        //    90: astore          node
        //    92: aload_0         /* this */
        //    93: getstatic       kotlinx/coroutines/JobSupport._state$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //    96: swap           
        //    97: aload           state
        //    99: aload           node
        //   101: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   104: ifeq            511
        //   107: aload           node
        //   109: checkcast       Lkotlinx/coroutines/DisposableHandle;
        //   112: areturn        
        //   113: aload_0         /* this */
        //   114: aload           state
        //   116: checkcast       Lkotlinx/coroutines/Empty;
        //   119: invokespecial   kotlinx/coroutines/JobSupport.promoteEmptyToNodeList:(Lkotlinx/coroutines/Empty;)V
        //   122: goto            511
        //   125: aload           9
        //   127: instanceof      Lkotlinx/coroutines/Incomplete;
        //   130: ifeq            456
        //   133: aload           state
        //   135: checkcast       Lkotlinx/coroutines/Incomplete;
        //   138: invokeinterface kotlinx/coroutines/Incomplete.getList:()Lkotlinx/coroutines/NodeList;
        //   143: astore          list
        //   145: aload           list
        //   147: ifnonnull       177
        //   150: aload_0         /* this */
        //   151: aload           state
        //   153: dup            
        //   154: ifnonnull       168
        //   157: new             Lkotlin/TypeCastException;
        //   160: dup            
        //   161: ldc_w           "null cannot be cast to non-null type kotlinx.coroutines.JobNode<*>"
        //   164: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   167: athrow         
        //   168: checkcast       Lkotlinx/coroutines/JobNode;
        //   171: invokespecial   kotlinx/coroutines/JobSupport.promoteSingleToNodeList:(Lkotlinx/coroutines/JobNode;)V
        //   174: goto            511
        //   177: aconst_null    
        //   178: checkcast       Ljava/lang/Throwable;
        //   181: astore          rootCause
        //   183: getstatic       kotlinx/coroutines/NonDisposableHandle.INSTANCE:Lkotlinx/coroutines/NonDisposableHandle;
        //   186: checkcast       Lkotlinx/coroutines/DisposableHandle;
        //   189: astore          handle
        //   191: iload_1         /* onCancelling */
        //   192: ifeq            363
        //   195: aload           state
        //   197: instanceof      Lkotlinx/coroutines/JobSupport$Finishing;
        //   200: ifeq            363
        //   203: iconst_0       
        //   204: istore          $i$f$synchronized
        //   206: iconst_0       
        //   207: istore          13
        //   209: iconst_0       
        //   210: istore          14
        //   212: aload           state
        //   214: monitorenter   
        //   215: nop            
        //   216: iconst_0       
        //   217: istore          $i$a$-synchronized-JobSupport$invokeOnCompletion$1$1
        //   219: aload           state
        //   221: checkcast       Lkotlinx/coroutines/JobSupport$Finishing;
        //   224: getfield        kotlinx/coroutines/JobSupport$Finishing.rootCause:Ljava/lang/Throwable;
        //   227: astore          rootCause
        //   229: aload           rootCause
        //   231: ifnull          259
        //   234: aload_3         /* handler */
        //   235: astore          $this$isHandlerOf$iv
        //   237: iconst_0       
        //   238: istore          $i$f$isHandlerOf
        //   240: aload           $this$isHandlerOf$iv
        //   242: instanceof      Lkotlinx/coroutines/ChildHandleNode;
        //   245: ifeq            342
        //   248: aload           state
        //   250: checkcast       Lkotlinx/coroutines/JobSupport$Finishing;
        //   253: getfield        kotlinx/coroutines/JobSupport$Finishing.isCompleting:Z
        //   256: ifne            342
        //   259: aload           nodeCache
        //   261: dup            
        //   262: ifnull          268
        //   265: goto            296
        //   268: pop            
        //   269: aload_0         /* this */
        //   270: aload_3         /* handler */
        //   271: iload_1         /* onCancelling */
        //   272: invokespecial   kotlinx/coroutines/JobSupport.makeNode:(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;
        //   275: astore          18
        //   277: iconst_0       
        //   278: istore          19
        //   280: iconst_0       
        //   281: istore          20
        //   283: aload           18
        //   285: astore          it
        //   287: iconst_0       
        //   288: istore          $i$a$-also-JobSupport$invokeOnCompletion$1$1$node$1
        //   290: aload           it
        //   292: astore          nodeCache
        //   294: aload           18
        //   296: astore          node
        //   298: aload_0         /* this */
        //   299: aload           state
        //   301: aload           list
        //   303: aload           node
        //   305: invokespecial   kotlinx/coroutines/JobSupport.addLastAtomic:(Ljava/lang/Object;Lkotlinx/coroutines/NodeList;Lkotlinx/coroutines/JobNode;)Z
        //   308: ifne            317
        //   311: aload           state
        //   313: monitorexit    
        //   314: goto            511
        //   317: aload           rootCause
        //   319: ifnonnull       335
        //   322: aload           node
        //   324: checkcast       Lkotlinx/coroutines/DisposableHandle;
        //   327: astore          23
        //   329: aload           state
        //   331: monitorexit    
        //   332: aload           23
        //   334: areturn        
        //   335: aload           node
        //   337: checkcast       Lkotlinx/coroutines/DisposableHandle;
        //   340: astore          handle
        //   342: nop            
        //   343: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   346: astore          14
        //   348: aload           state
        //   350: monitorexit    
        //   351: goto            362
        //   354: astore          14
        //   356: aload           state
        //   358: monitorexit    
        //   359: aload           14
        //   361: athrow         
        //   362: nop            
        //   363: aload           rootCause
        //   365: ifnull          395
        //   368: iload_2         /* invokeImmediately */
        //   369: ifeq            392
        //   372: aload_3         /* handler */
        //   373: astore          12
        //   375: aload           rootCause
        //   377: astore          cause$iv
        //   379: iconst_0       
        //   380: istore          $i$f$invokeIt
        //   382: aload           $this$invokeIt$iv
        //   384: aload           cause$iv
        //   386: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   391: pop            
        //   392: aload           handle
        //   394: areturn        
        //   395: aload           nodeCache
        //   397: dup            
        //   398: ifnull          404
        //   401: goto            432
        //   404: pop            
        //   405: aload_0         /* this */
        //   406: aload_3         /* handler */
        //   407: iload_1         /* onCancelling */
        //   408: invokespecial   kotlinx/coroutines/JobSupport.makeNode:(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;
        //   411: astore          13
        //   413: iconst_0       
        //   414: istore          14
        //   416: iconst_0       
        //   417: istore          16
        //   419: aload           13
        //   421: astore          it
        //   423: iconst_0       
        //   424: istore          $i$a$-also-JobSupport$invokeOnCompletion$1$node$2
        //   426: aload           it
        //   428: astore          nodeCache
        //   430: aload           13
        //   432: astore          node
        //   434: aload_0         /* this */
        //   435: aload           state
        //   437: aload           list
        //   439: aload           node
        //   441: invokespecial   kotlinx/coroutines/JobSupport.addLastAtomic:(Ljava/lang/Object;Lkotlinx/coroutines/NodeList;Lkotlinx/coroutines/JobNode;)Z
        //   444: ifeq            453
        //   447: aload           node
        //   449: checkcast       Lkotlinx/coroutines/DisposableHandle;
        //   452: areturn        
        //   453: goto            511
        //   456: iload_2         /* invokeImmediately */
        //   457: ifeq            504
        //   460: aload_3         /* handler */
        //   461: astore          15
        //   463: aload           state
        //   465: dup            
        //   466: instanceof      Lkotlinx/coroutines/CompletedExceptionally;
        //   469: ifne            474
        //   472: pop            
        //   473: aconst_null    
        //   474: checkcast       Lkotlinx/coroutines/CompletedExceptionally;
        //   477: dup            
        //   478: ifnull          487
        //   481: getfield        kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   484: goto            489
        //   487: pop            
        //   488: aconst_null    
        //   489: astore          cause$iv
        //   491: iconst_0       
        //   492: istore          $i$f$invokeIt
        //   494: aload           $this$invokeIt$iv
        //   496: aload           cause$iv
        //   498: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   503: pop            
        //   504: getstatic       kotlinx/coroutines/NonDisposableHandle.INSTANCE:Lkotlinx/coroutines/NonDisposableHandle;
        //   507: checkcast       Lkotlinx/coroutines/DisposableHandle;
        //   510: areturn        
        //   511: nop            
        //   512: goto            19
        //    Signature:
        //  (ZZLkotlin/jvm/functions/Function1<-Ljava/lang/Throwable;Lkotlin/Unit;>;)Lkotlinx/coroutines/DisposableHandle;
        //    StackMapTable: 00 1B FE 00 13 07 01 DB 07 00 02 01 FF 00 2A 00 0A 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 00 01 07 01 DB 5B 07 01 DB 16 0B FF 00 2A 00 10 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 00 00 00 00 00 07 01 F2 00 02 07 00 02 07 00 04 08 FF 00 51 00 11 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 07 01 0C 07 02 78 01 01 01 07 01 F2 01 00 00 48 07 01 DB 5B 07 01 DB FC 00 14 07 01 DB 11 FF 00 06 00 12 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 07 01 0C 07 02 78 01 01 01 07 01 F2 01 07 01 2F 00 00 FF 00 0B 00 10 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 07 01 0C 07 02 78 01 01 00 07 01 F2 00 01 07 01 0C FF 00 07 00 12 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 07 01 0C 07 02 78 01 01 07 02 09 07 01 F2 01 07 01 2F 00 00 FF 00 00 00 10 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 07 01 0C 07 02 78 00 00 00 07 01 F2 00 00 1C 02 48 07 01 DB 5B 07 01 DB FF 00 14 00 10 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 07 01 0C 07 02 78 07 01 DB 00 00 07 01 F2 00 00 FF 00 02 00 0A 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 00 00 FF 00 11 00 10 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 00 00 00 00 00 07 01 2F 00 01 07 00 04 4C 07 01 3A 41 07 01 0C FF 00 0E 00 0A 07 00 02 01 01 07 01 2F 07 01 DB 07 00 02 01 07 00 04 01 07 00 04 00 00 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  215    311    354    362    Any
        //  317    329    354    362    Any
        //  335    348    354    362    Any
        //  354    356    354    362    Any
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
    
    private final JobNode<?> makeNode(final Function1<? super Throwable, Unit> handler, final boolean onCancelling) {
        JobNode jobNode;
        if (onCancelling) {
            JobCancellingNode jobCancellingNode = (JobCancellingNode)handler;
            if (!(handler instanceof JobCancellingNode)) {
                jobCancellingNode = null;
            }
            final JobCancellingNode jobCancellingNode2 = jobCancellingNode;
            if (jobCancellingNode2 != null) {
                final JobCancellingNode it = jobCancellingNode2;
                final int n = 0;
                if (it.job != (J)this) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                final JobCancellingNode jobCancellingNode3 = it;
                if (jobCancellingNode3 != null) {
                    jobNode = jobCancellingNode3;
                    return jobNode;
                }
            }
            jobNode = new InvokeOnCancelling(this, handler);
        }
        else {
            JobNode jobNode2 = (JobNode)handler;
            if (!(handler instanceof JobNode)) {
                jobNode2 = null;
            }
            final JobNode jobNode3 = jobNode2;
            if (jobNode3 != null) {
                final JobNode it2;
                final JobNode jobNode4 = it2 = jobNode3;
                final int n2 = 0;
                if (it2.job != (J)this || it2 instanceof JobCancellingNode) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                if ((jobNode = jobNode4) != null) {
                    return jobNode;
                }
            }
            jobNode = new InvokeOnCompletion(this, handler);
        }
        return jobNode;
    }
    
    private final boolean addLastAtomic(final Object expect, final NodeList list, final JobNode<?> node) {
        final LockFreeLinkedListNode this_$iv = list;
        final int $i$f$addLastIf = 0;
        final LockFreeLinkedListNode this_$iv$iv = this_$iv;
        final int $i$f$makeCondAddOp = 0;
        final LockFreeLinkedListNode.CondAddOp condAdd$iv = new LockFreeLinkedListNode.CondAddOp(node, node, this, expect) {
            @Nullable
            @Override
            public Object prepare(@NotNull final LockFreeLinkedListNode affected) {
                Intrinsics.checkParameterIsNotNull(affected, "affected");
                final int n = 0;
                return (this.this$0.getState$kotlinx_coroutines_core() == this.$expect$inlined) ? null : LockFreeLinkedListKt.getCONDITION_FALSE();
            }
        };
        boolean b = false;
    Label_0107:
        while (true) {
            final Object prev = this_$iv.getPrev();
            if (prev == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
            final LockFreeLinkedListNode prev$iv = (LockFreeLinkedListNode)prev;
            switch (prev$iv.tryCondAddNext(node, this_$iv, condAdd$iv)) {
                case 1: {
                    b = true;
                    break Label_0107;
                }
                case 2: {
                    b = false;
                    break Label_0107;
                }
                default: {
                    continue;
                }
            }
        }
        return b;
    }
    
    private final void promoteEmptyToNodeList(final Empty state) {
        final NodeList list = new NodeList();
        final Incomplete update = state.isActive() ? list : ((Incomplete)new InactiveNodeList(list));
        JobSupport._state$FU.compareAndSet(this, state, update);
    }
    
    private final void promoteSingleToNodeList(final JobNode<?> state) {
        state.addOneIfEmpty(new NodeList());
        final LockFreeLinkedListNode list = state.getNextNode();
        JobSupport._state$FU.compareAndSet(this, state, list);
    }
    
    @Nullable
    @Override
    public final Object join(@NotNull final Continuation<? super Unit> $completion) {
        if (!this.joinInternal()) {
            YieldKt.checkCompletion($completion.getContext());
            return Unit.INSTANCE;
        }
        return this.joinSuspend($completion);
    }
    
    private final boolean joinInternal() {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            if (!(state instanceof Incomplete)) {
                return false;
            }
            if (this.startInternal(state) >= 0) {
                return true;
            }
        }
    }
    
    @Nullable
    final /* synthetic */ Object joinSuspend(@NotNull final Continuation<? super Unit> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_2        /* $i$f$suspendCancellableCoroutine */
        //     2: aload_1         /* $completion */
        //     3: astore_3        /* uCont$iv */
        //     4: iconst_0       
        //     5: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-CancellableContinuationKt$suspendCancellableCoroutine$2$iv
        //     7: new             Lkotlinx/coroutines/CancellableContinuationImpl;
        //    10: dup            
        //    11: aload_3         /* uCont$iv */
        //    12: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    15: iconst_1       
        //    16: invokespecial   kotlinx/coroutines/CancellableContinuationImpl.<init>:(Lkotlin/coroutines/Continuation;I)V
        //    19: astore          cancellable$iv
        //    21: aload           cancellable$iv
        //    23: checkcast       Lkotlinx/coroutines/CancellableContinuation;
        //    26: astore          cont
        //    28: iconst_0       
        //    29: istore          $i$a$-suspendCancellableCoroutine-JobSupport$joinSuspend$2
        //    31: aload           cont
        //    33: aload_0         /* this */
        //    34: new             Lkotlinx/coroutines/ResumeOnCompletion;
        //    37: dup            
        //    38: aload_0         /* this */
        //    39: checkcast       Lkotlinx/coroutines/Job;
        //    42: aload           cont
        //    44: checkcast       Lkotlin/coroutines/Continuation;
        //    47: invokespecial   kotlinx/coroutines/ResumeOnCompletion.<init>:(Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)V
        //    50: checkcast       Lkotlinx/coroutines/CompletionHandlerBase;
        //    53: astore          8
        //    55: astore          9
        //    57: astore          10
        //    59: iconst_0       
        //    60: istore          $i$f$getAsHandler
        //    62: aload           $this$asHandler$iv
        //    64: checkcast       Lkotlin/jvm/functions/Function1;
        //    67: astore          12
        //    69: aload           10
        //    71: aload           9
        //    73: aload           12
        //    75: invokevirtual   kotlinx/coroutines/JobSupport.invokeOnCompletion:(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;
        //    78: invokestatic    kotlinx/coroutines/CancellableContinuationKt.disposeOnCancellation:(Lkotlinx/coroutines/CancellableContinuation;Lkotlinx/coroutines/DisposableHandle;)V
        //    81: nop            
        //    82: aload           cancellable$iv
        //    84: invokevirtual   kotlinx/coroutines/CancellableContinuationImpl.getResult:()Ljava/lang/Object;
        //    87: nop            
        //    88: dup            
        //    89: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    92: if_acmpne       99
        //    95: aload_1         /* $completion */
        //    96: invokestatic    kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lkotlin/coroutines/Continuation;)V
        //    99: nop            
        //   100: areturn        
        //    Signature:
        //  (Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;)Ljava/lang/Object;
        //    StackMapTable: 00 01 FF 00 63 00 0D 07 00 02 07 02 BC 01 07 02 BC 01 07 02 CC 07 02 D7 01 07 02 DE 07 00 02 07 02 D7 01 07 01 2F 00 01 07 00 04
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
    
    @NotNull
    @Override
    public final SelectClause0 getOnJoin() {
        return this;
    }
    
    @Override
    public final <R> void registerSelectClause0(@NotNull final SelectInstance<? super R> select, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "select"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* block */
        //     8: ldc_w           "block"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_0         /* this */
        //    15: astore_3        /* this_$iv */
        //    16: iconst_0       
        //    17: istore          $i$f$loopOnState
        //    19: nop            
        //    20: aload_3         /* this_$iv */
        //    21: invokevirtual   kotlinx/coroutines/JobSupport.getState$kotlinx_coroutines_core:()Ljava/lang/Object;
        //    24: astore          state
        //    26: iconst_0       
        //    27: istore          $i$a$-loopOnState-JobSupport$registerSelectClause0$1
        //    29: aload_1         /* select */
        //    30: invokeinterface kotlinx/coroutines/selects/SelectInstance.isSelected:()Z
        //    35: ifeq            39
        //    38: return         
        //    39: aload           state
        //    41: instanceof      Lkotlinx/coroutines/Incomplete;
        //    44: ifne            68
        //    47: aload_1         /* select */
        //    48: aconst_null    
        //    49: invokeinterface kotlinx/coroutines/selects/SelectInstance.trySelect:(Ljava/lang/Object;)Z
        //    54: ifeq            67
        //    57: aload_2         /* block */
        //    58: aload_1         /* select */
        //    59: invokeinterface kotlinx/coroutines/selects/SelectInstance.getCompletion:()Lkotlin/coroutines/Continuation;
        //    64: invokestatic    kotlinx/coroutines/intrinsics/UndispatchedKt.startCoroutineUnintercepted:(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V
        //    67: return         
        //    68: aload_0         /* this */
        //    69: aload           state
        //    71: invokespecial   kotlinx/coroutines/JobSupport.startInternal:(Ljava/lang/Object;)I
        //    74: ifne            123
        //    77: aload_1         /* select */
        //    78: aload_0         /* this */
        //    79: new             Lkotlinx/coroutines/SelectJoinOnCompletion;
        //    82: dup            
        //    83: aload_0         /* this */
        //    84: aload_1         /* select */
        //    85: aload_2         /* block */
        //    86: invokespecial   kotlinx/coroutines/SelectJoinOnCompletion.<init>:(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function1;)V
        //    89: checkcast       Lkotlinx/coroutines/CompletionHandlerBase;
        //    92: astore          7
        //    94: astore          8
        //    96: astore          9
        //    98: iconst_0       
        //    99: istore          $i$f$getAsHandler
        //   101: aload           $this$asHandler$iv
        //   103: checkcast       Lkotlin/jvm/functions/Function1;
        //   106: astore          11
        //   108: aload           9
        //   110: aload           8
        //   112: aload           11
        //   114: invokevirtual   kotlinx/coroutines/JobSupport.invokeOnCompletion:(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;
        //   117: invokeinterface kotlinx/coroutines/selects/SelectInstance.disposeOnSelect:(Lkotlinx/coroutines/DisposableHandle;)V
        //   122: return         
        //   123: nop            
        //   124: goto            19
        //    Signature:
        //  <R:Ljava/lang/Object;>(Lkotlinx/coroutines/selects/SelectInstance<-TR;>;Lkotlin/jvm/functions/Function1<-Lkotlin/coroutines/Continuation<-TR;>;*>;)V [from metadata: <R:Ljava/lang/Object;>(Lkotlinx/coroutines/selects/SelectInstance<-TR;>;Lkotlin/jvm/functions/Function1<-Lkotlin/coroutines/Continuation<-TR;>;+Ljava/lang/Object;>;)V]
        //  
        //    StackMapTable: 00 05 FD 00 13 07 00 02 01 FD 00 13 07 00 04 01 1B 00 36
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
    
    public final void removeNode$kotlinx_coroutines_core(@NotNull final JobNode<?> node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            final Object o = state;
            if (o instanceof JobNode) {
                if (state != node) {
                    return;
                }
                if (JobSupport._state$FU.compareAndSet(this, state, JobSupportKt.access$getEMPTY_ACTIVE$p())) {
                    return;
                }
                continue;
            }
            else if (o instanceof Incomplete) {
                if (((Incomplete)state).getList() != null) {
                    node.remove();
                }
            }
        }
    }
    
    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return false;
    }
    
    @Override
    public void cancel(@Nullable final CancellationException cause) {
        this.cancelInternal(cause);
    }
    
    public boolean cancelInternal(@Nullable final Throwable cause) {
        return this.cancelImpl$kotlinx_coroutines_core(cause) && this.getHandlesException$kotlinx_coroutines_core();
    }
    
    @Override
    public final void parentCancelled(@NotNull final ParentJob parentJob) {
        Intrinsics.checkParameterIsNotNull(parentJob, "parentJob");
        this.cancelImpl$kotlinx_coroutines_core(parentJob);
    }
    
    public boolean childCancelled(@NotNull final Throwable cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
        return cause instanceof CancellationException || (this.cancelImpl$kotlinx_coroutines_core(cause) && this.getHandlesException$kotlinx_coroutines_core());
    }
    
    public final boolean cancelCoroutine(@Nullable final Throwable cause) {
        return this.cancelImpl$kotlinx_coroutines_core(cause);
    }
    
    public final boolean cancelImpl$kotlinx_coroutines_core(@Nullable final Object cause) {
        return (this.getOnCancelComplete$kotlinx_coroutines_core() && this.cancelMakeCompleting(cause)) || this.makeCancelling(cause);
    }
    
    private final boolean cancelMakeCompleting(final Object cause) {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            if (!(state instanceof Incomplete) || (state instanceof Finishing && ((Finishing)state).isCompleting)) {
                return false;
            }
            final CompletedExceptionally proposedUpdate = new CompletedExceptionally(this.createCauseException(cause), false, 2, null);
            switch (this.tryMakeCompleting(state, proposedUpdate, 0)) {
                case 0: {
                    return false;
                }
                case 1:
                case 2: {
                    return true;
                }
                case 3: {
                    continue;
                }
                default: {
                    throw new IllegalStateException("unexpected result".toString());
                }
            }
        }
    }
    
    private final JobCancellationException createJobCancellationException() {
        return new JobCancellationException("Job was cancelled", null, this);
    }
    
    @NotNull
    @Override
    public CancellationException getChildJobCancellationCause() {
        final Object state$kotlinx_coroutines_core;
        final Object state = state$kotlinx_coroutines_core = this.getState$kotlinx_coroutines_core();
        Throwable t;
        if (state$kotlinx_coroutines_core instanceof Finishing) {
            t = ((Finishing)state).rootCause;
        }
        else if (state$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            t = ((CompletedExceptionally)state).cause;
        }
        else {
            if (state$kotlinx_coroutines_core instanceof Incomplete) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + state).toString());
            }
            t = null;
        }
        final Throwable rootCause = t;
        Throwable t2;
        if (!((t2 = rootCause) instanceof CancellationException)) {
            t2 = null;
        }
        CancellationException ex;
        if ((ex = (CancellationException)t2) == null) {
            ex = new JobCancellationException("Parent job is " + this.stateString(state), rootCause, this);
        }
        return ex;
    }
    
    private final Throwable createCauseException(final Object cause) {
        Throwable t;
        if (cause == null || cause instanceof Throwable) {
            t = (Throwable)((cause != null) ? cause : ((Throwable)this.createJobCancellationException()));
        }
        else {
            if (cause == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
            }
            t = ((ParentJob)cause).getChildJobCancellationCause();
        }
        return t;
    }
    
    private final boolean makeCancelling(final Object cause) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Throwable;
        //     4: astore_2        /* causeExceptionCache */
        //     5: aload_0         /* this */
        //     6: astore_3        /* this_$iv */
        //     7: iconst_0       
        //     8: istore          $i$f$loopOnState
        //    10: nop            
        //    11: aload_3         /* this_$iv */
        //    12: invokevirtual   kotlinx/coroutines/JobSupport.getState$kotlinx_coroutines_core:()Ljava/lang/Object;
        //    15: astore          state
        //    17: iconst_0       
        //    18: istore          $i$a$-loopOnState-JobSupport$makeCancelling$1
        //    20: aload           state
        //    22: astore          7
        //    24: aload           7
        //    26: instanceof      Lkotlinx/coroutines/JobSupport$Finishing;
        //    29: ifeq            238
        //    32: iconst_0       
        //    33: istore          $i$f$synchronized
        //    35: iconst_0       
        //    36: istore          9
        //    38: iconst_0       
        //    39: istore          10
        //    41: aload           state
        //    43: monitorenter   
        //    44: nop            
        //    45: iconst_0       
        //    46: istore          $i$a$-synchronized-JobSupport$makeCancelling$1$notifyRootCause$1
        //    48: aload           state
        //    50: checkcast       Lkotlinx/coroutines/JobSupport$Finishing;
        //    53: invokevirtual   kotlinx/coroutines/JobSupport$Finishing.isSealed:()Z
        //    56: ifeq            68
        //    59: iconst_0       
        //    60: istore          12
        //    62: aload           state
        //    64: monitorexit    
        //    65: iload           12
        //    67: ireturn        
        //    68: aload           state
        //    70: checkcast       Lkotlinx/coroutines/JobSupport$Finishing;
        //    73: invokevirtual   kotlinx/coroutines/JobSupport$Finishing.isCancelling:()Z
        //    76: istore          wasCancelling
        //    78: aload_1         /* cause */
        //    79: ifnonnull       87
        //    82: iload           wasCancelling
        //    84: ifne            133
        //    87: aload_2         /* causeExceptionCache */
        //    88: dup            
        //    89: ifnull          95
        //    92: goto            121
        //    95: pop            
        //    96: aload_0         /* this */
        //    97: aload_1         /* cause */
        //    98: invokespecial   kotlinx/coroutines/JobSupport.createCauseException:(Ljava/lang/Object;)Ljava/lang/Throwable;
        //   101: astore          14
        //   103: iconst_0       
        //   104: istore          15
        //   106: iconst_0       
        //   107: istore          16
        //   109: aload           14
        //   111: astore          it
        //   113: iconst_0       
        //   114: istore          $i$a$-also-JobSupport$makeCancelling$1$notifyRootCause$1$causeException$1
        //   116: aload           it
        //   118: astore_2        /* causeExceptionCache */
        //   119: aload           14
        //   121: astore          causeException
        //   123: aload           state
        //   125: checkcast       Lkotlinx/coroutines/JobSupport$Finishing;
        //   128: aload           causeException
        //   130: invokevirtual   kotlinx/coroutines/JobSupport$Finishing.addExceptionLocked:(Ljava/lang/Throwable;)V
        //   133: aload           state
        //   135: checkcast       Lkotlinx/coroutines/JobSupport$Finishing;
        //   138: getfield        kotlinx/coroutines/JobSupport$Finishing.rootCause:Ljava/lang/Throwable;
        //   141: astore          19
        //   143: iconst_0       
        //   144: istore          14
        //   146: iconst_0       
        //   147: istore          15
        //   149: aload           19
        //   151: astore          it
        //   153: iconst_0       
        //   154: istore          $i$a$-takeIf-JobSupport$makeCancelling$1$notifyRootCause$1$1
        //   156: iload           wasCancelling
        //   158: ifne            165
        //   161: iconst_1       
        //   162: goto            166
        //   165: iconst_0       
        //   166: ifeq            174
        //   169: aload           19
        //   171: goto            175
        //   174: aconst_null    
        //   175: nop            
        //   176: astore          10
        //   178: aload           state
        //   180: monitorexit    
        //   181: aload           10
        //   183: goto            194
        //   186: astore          10
        //   188: aload           state
        //   190: monitorexit    
        //   191: aload           10
        //   193: athrow         
        //   194: nop            
        //   195: astore          notifyRootCause
        //   197: aload           notifyRootCause
        //   199: dup            
        //   200: ifnull          235
        //   203: astore          8
        //   205: iconst_0       
        //   206: istore          9
        //   208: iconst_0       
        //   209: istore          10
        //   211: aload           8
        //   213: astore          it
        //   215: iconst_0       
        //   216: istore          $i$a$-let-JobSupport$makeCancelling$1$1
        //   218: aload_0         /* this */
        //   219: aload           state
        //   221: checkcast       Lkotlinx/coroutines/JobSupport$Finishing;
        //   224: invokevirtual   kotlinx/coroutines/JobSupport$Finishing.getList:()Lkotlinx/coroutines/NodeList;
        //   227: aload           it
        //   229: invokespecial   kotlinx/coroutines/JobSupport.notifyCancelling:(Lkotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V
        //   232: goto            236
        //   235: pop            
        //   236: iconst_1       
        //   237: ireturn        
        //   238: aload           7
        //   240: instanceof      Lkotlinx/coroutines/Incomplete;
        //   243: ifeq            431
        //   246: aload_2         /* causeExceptionCache */
        //   247: dup            
        //   248: ifnull          254
        //   251: goto            280
        //   254: pop            
        //   255: aload_0         /* this */
        //   256: aload_1         /* cause */
        //   257: invokespecial   kotlinx/coroutines/JobSupport.createCauseException:(Ljava/lang/Object;)Ljava/lang/Throwable;
        //   260: astore          8
        //   262: iconst_0       
        //   263: istore          9
        //   265: iconst_0       
        //   266: istore          10
        //   268: aload           8
        //   270: astore          it
        //   272: iconst_0       
        //   273: istore          $i$a$-also-JobSupport$makeCancelling$1$causeException$1
        //   275: aload           it
        //   277: astore_2        /* causeExceptionCache */
        //   278: aload           8
        //   280: astore          causeException
        //   282: aload           state
        //   284: checkcast       Lkotlinx/coroutines/Incomplete;
        //   287: invokeinterface kotlinx/coroutines/Incomplete.isActive:()Z
        //   292: ifeq            311
        //   295: aload_0         /* this */
        //   296: aload           state
        //   298: checkcast       Lkotlinx/coroutines/Incomplete;
        //   301: aload           causeException
        //   303: invokespecial   kotlinx/coroutines/JobSupport.tryMakeCancelling:(Lkotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z
        //   306: ifeq            433
        //   309: iconst_1       
        //   310: ireturn        
        //   311: aload_0         /* this */
        //   312: aload           state
        //   314: new             Lkotlinx/coroutines/CompletedExceptionally;
        //   317: dup            
        //   318: aload           causeException
        //   320: iconst_0       
        //   321: iconst_2       
        //   322: aconst_null    
        //   323: invokespecial   kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   326: iconst_0       
        //   327: invokespecial   kotlinx/coroutines/JobSupport.tryMakeCompleting:(Ljava/lang/Object;Ljava/lang/Object;I)I
        //   330: tableswitch {
        //                0: 360
        //                1: 402
        //                2: 402
        //                3: 404
        //          default: 407
        //        }
        //   360: new             Ljava/lang/StringBuilder;
        //   363: dup            
        //   364: invokespecial   java/lang/StringBuilder.<init>:()V
        //   367: ldc_w           "Cannot happen in "
        //   370: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   373: aload           state
        //   375: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   378: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   381: astore          8
        //   383: iconst_0       
        //   384: istore          9
        //   386: new             Ljava/lang/IllegalStateException;
        //   389: dup            
        //   390: aload           8
        //   392: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   395: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   398: checkcast       Ljava/lang/Throwable;
        //   401: athrow         
        //   402: iconst_1       
        //   403: ireturn        
        //   404: goto            433
        //   407: ldc_w           "unexpected result"
        //   410: astore          8
        //   412: iconst_0       
        //   413: istore          9
        //   415: new             Ljava/lang/IllegalStateException;
        //   418: dup            
        //   419: aload           8
        //   421: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   424: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   427: checkcast       Ljava/lang/Throwable;
        //   430: athrow         
        //   431: iconst_0       
        //   432: ireturn        
        //   433: nop            
        //   434: goto            10
        //    StackMapTable: 00 18 FE 00 0A 07 01 0C 07 00 02 01 FF 00 39 00 0C 07 00 02 07 00 04 07 01 0C 07 00 02 01 07 00 04 01 07 00 04 01 01 01 01 00 00 FD 00 12 00 01 47 07 01 0C 59 07 01 0C 0B FF 00 1F 00 14 07 00 02 07 00 04 07 01 0C 07 00 02 01 07 00 04 01 07 00 04 01 01 01 01 00 01 01 01 07 01 0C 01 00 07 01 0C 00 00 40 01 07 40 07 01 0C FF 00 0A 00 0A 07 00 02 07 00 04 07 01 0C 07 00 02 01 07 00 04 01 07 00 04 01 01 00 01 07 01 0C FF 00 07 00 14 07 00 02 07 00 04 07 01 0C 07 00 02 01 07 00 04 01 07 00 04 01 01 07 01 0C 01 00 01 01 01 07 01 0C 01 00 07 01 0C 00 01 07 01 0C FF 00 28 00 15 07 00 02 07 00 04 07 01 0C 07 00 02 01 07 00 04 01 07 00 04 01 01 07 01 0C 01 00 01 01 01 07 01 0C 01 00 07 01 0C 07 01 0C 00 01 07 01 0C FF 00 00 00 15 07 00 02 07 00 04 07 01 0C 07 00 02 01 07 00 04 01 07 00 04 00 01 00 00 00 01 01 01 07 01 0C 01 00 07 01 0C 07 01 0C 00 00 FF 00 01 00 08 07 00 02 07 00 04 07 01 0C 07 00 02 01 07 00 04 01 07 00 04 00 00 4F 07 01 0C 59 07 01 0C FF 00 1E 00 15 07 00 02 07 00 04 07 01 0C 07 00 02 01 07 00 04 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 07 01 0C 00 00 30 29 01 02 FF 00 17 00 08 07 00 02 07 00 04 07 01 0C 07 00 02 01 07 00 04 01 07 00 04 00 00 FF 00 01 00 15 07 00 02 07 00 04 07 01 0C 07 00 02 01 07 00 04 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 07 01 0C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  44     62     186    194    Any
        //  68     178    186    194    Any
        //  186    188    186    194    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.ArrayIndexOutOfBoundsException: -1
        //     at java.util.ArrayList.elementData(ArrayList.java:424)
        //     at java.util.ArrayList.remove(ArrayList.java:501)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
    
    private final NodeList getOrPromoteCancellingList(final Incomplete state) {
        NodeList list;
        if ((list = state.getList()) == null) {
            if (state instanceof Empty) {
                list = new NodeList();
            }
            else {
                if (!(state instanceof JobNode)) {
                    throw new IllegalStateException(("State should have list: " + state).toString());
                }
                this.promoteSingleToNodeList((JobNode<?>)state);
                list = null;
            }
        }
        return list;
    }
    
    private final boolean tryMakeCancelling(final Incomplete state, final Throwable rootCause) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (state instanceof Finishing) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (!state.isActive()) {
                throw new AssertionError();
            }
        }
        final NodeList orPromoteCancellingList = this.getOrPromoteCancellingList(state);
        if (orPromoteCancellingList == null) {
            return false;
        }
        final NodeList list = orPromoteCancellingList;
        final Finishing cancelling = new Finishing(list, false, rootCause);
        if (!JobSupport._state$FU.compareAndSet(this, state, cancelling)) {
            return false;
        }
        this.notifyCancelling(list, rootCause);
        return true;
    }
    
    public final boolean makeCompleting$kotlinx_coroutines_core(@Nullable final Object proposedUpdate) {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            switch (this.tryMakeCompleting(state, proposedUpdate, 0)) {
                case 0: {
                    return false;
                }
                case 1:
                case 2: {
                    return true;
                }
                case 3: {
                    continue;
                }
                default: {
                    throw new IllegalStateException("unexpected result".toString());
                }
            }
        }
    }
    
    public final boolean makeCompletingOnce$kotlinx_coroutines_core(@Nullable final Object proposedUpdate, final int mode) {
        final JobSupport this_$iv = this;
        final int $i$f$loopOnState = 0;
        while (true) {
            final Object state = this_$iv.getState$kotlinx_coroutines_core();
            final int n = 0;
            switch (this.tryMakeCompleting(state, proposedUpdate, mode)) {
                case 0: {
                    throw new IllegalStateException("Job " + this + " is already complete or completing, " + "but is being completed with " + proposedUpdate, this.getExceptionOrNull(proposedUpdate));
                }
                case 1: {
                    return true;
                }
                case 2: {
                    return false;
                }
                case 3: {
                    continue;
                }
                default: {
                    throw new IllegalStateException("unexpected result".toString());
                }
            }
        }
    }
    
    private final int tryMakeCompleting(final Object state, final Object proposedUpdate, final int mode) {
        if (!(state instanceof Incomplete)) {
            return 0;
        }
        if ((!(state instanceof Empty) && !(state instanceof JobNode)) || state instanceof ChildHandleNode || proposedUpdate instanceof CompletedExceptionally) {
            return this.tryMakeCompletingSlowPath((Incomplete)state, proposedUpdate, mode);
        }
        if (!this.tryFinalizeSimpleState((Incomplete)state, proposedUpdate, mode)) {
            return 3;
        }
        return 1;
    }
    
    private final int tryMakeCompletingSlowPath(final Incomplete state, final Object proposedUpdate, final int mode) {
        final NodeList orPromoteCancellingList = this.getOrPromoteCancellingList(state);
        if (orPromoteCancellingList == null) {
            return 3;
        }
        final NodeList list = orPromoteCancellingList;
        Incomplete incomplete = state;
        if (!(state instanceof Finishing)) {
            incomplete = null;
        }
        Finishing finishing2;
        if ((finishing2 = (Finishing)incomplete) == null) {
            finishing2 = new Finishing(list, false, null);
        }
        final Finishing finishing = finishing2;
        Object notifyRootCause = null;
        final int $i$f$synchronized = 0;
        synchronized (finishing) {
            final int n = 0;
            if (finishing.isCompleting) {
                return 0;
            }
            finishing.isCompleting = true;
            if (finishing != state && !JobSupport._state$FU.compareAndSet(this, state, finishing)) {
                return 3;
            }
            if (finishing.isSealed()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            final boolean wasCancelling = finishing.isCancelling();
            Object o = proposedUpdate;
            if (!(proposedUpdate instanceof CompletedExceptionally)) {
                o = null;
            }
            final CompletedExceptionally completedExceptionally = (CompletedExceptionally)o;
            if (completedExceptionally != null) {
                final CompletedExceptionally it = completedExceptionally;
                final int n2 = 0;
                finishing.addExceptionLocked(it.cause);
            }
            final Throwable it2 = finishing.rootCause;
            final int n3 = 0;
            notifyRootCause = (wasCancelling ? null : it2);
            final Unit instance = Unit.INSTANCE;
        }
        final Object o2 = notifyRootCause;
        if (o2 != null) {
            final Throwable it3 = (Throwable)o2;
            final int n4 = 0;
            this.notifyCancelling(list, it3);
        }
        final ChildHandleNode child = this.firstChild(state);
        if (child != null && this.tryWaitForChild(finishing, child, proposedUpdate)) {
            return 2;
        }
        if (this.tryFinalizeFinishingState(finishing, proposedUpdate, mode)) {
            return 1;
        }
        return 3;
    }
    
    private final Throwable getExceptionOrNull(@Nullable final Object $this$exceptionOrNull) {
        Object o = $this$exceptionOrNull;
        if (!($this$exceptionOrNull instanceof CompletedExceptionally)) {
            o = null;
        }
        final CompletedExceptionally completedExceptionally = (CompletedExceptionally)o;
        return (completedExceptionally != null) ? completedExceptionally.cause : null;
    }
    
    private final ChildHandleNode firstChild(final Incomplete state) {
        Incomplete incomplete = state;
        if (!(state instanceof ChildHandleNode)) {
            incomplete = null;
        }
        ChildHandleNode childHandleNode;
        if ((childHandleNode = (ChildHandleNode)incomplete) == null) {
            final NodeList list = state.getList();
            childHandleNode = ((list != null) ? this.nextChild(list) : null);
        }
        return childHandleNode;
    }
    
    private final boolean tryWaitForChild(final Finishing state, final ChildHandleNode child, final Object proposedUpdate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/coroutines/ChildHandleNode.childJob:Lkotlinx/coroutines/ChildJob;
        //     4: iconst_0       
        //     5: iconst_0       
        //     6: new             Lkotlinx/coroutines/JobSupport$ChildCompletion;
        //     9: dup            
        //    10: aload_0         /* this */
        //    11: aload_1         /* state */
        //    12: aload_2         /* child */
        //    13: aload_3         /* proposedUpdate */
        //    14: invokespecial   kotlinx/coroutines/JobSupport$ChildCompletion.<init>:(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V
        //    17: checkcast       Lkotlinx/coroutines/CompletionHandlerBase;
        //    20: astore          5
        //    22: istore          9
        //    24: istore          8
        //    26: astore          7
        //    28: iconst_0       
        //    29: istore          $i$f$getAsHandler
        //    31: aload           $this$asHandler$iv
        //    33: checkcast       Lkotlin/jvm/functions/Function1;
        //    36: astore          10
        //    38: aload           7
        //    40: iload           8
        //    42: iload           9
        //    44: aload           10
        //    46: iconst_1       
        //    47: aconst_null    
        //    48: invokestatic    kotlinx/coroutines/Job$DefaultImpls.invokeOnCompletion$default:(Lkotlinx/coroutines/Job;ZZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/DisposableHandle;
        //    51: astore          handle
        //    53: aload           handle
        //    55: getstatic       kotlinx/coroutines/NonDisposableHandle.INSTANCE:Lkotlinx/coroutines/NonDisposableHandle;
        //    58: if_acmpeq       63
        //    61: iconst_1       
        //    62: ireturn        
        //    63: aload_0         /* this */
        //    64: aload_2         /* child */
        //    65: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListNode;
        //    68: invokespecial   kotlinx/coroutines/JobSupport.nextChild:(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/ChildHandleNode;
        //    71: dup            
        //    72: ifnull          78
        //    75: goto            81
        //    78: pop            
        //    79: iconst_0       
        //    80: ireturn        
        //    81: astore          nextChild
        //    83: aload           nextChild
        //    85: astore_2        /* child */
        //    86: goto            0
        //    StackMapTable: 00 04 00 FF 00 3E 00 0B 07 00 02 07 00 EB 07 02 80 07 00 04 07 02 78 07 02 DE 01 07 00 08 01 01 07 01 2F 00 00 4E 07 02 80 42 07 02 80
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
    
    private final void continueCompleting(final Finishing state, final ChildHandleNode lastChild, final Object proposedUpdate) {
        if (this.getState$kotlinx_coroutines_core() != state) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final ChildHandleNode waitChild = this.nextChild(lastChild);
        if (waitChild != null && this.tryWaitForChild(state, waitChild, proposedUpdate)) {
            return;
        }
        if (this.tryFinalizeFinishingState(state, proposedUpdate, 0)) {
            return;
        }
    }
    
    private final ChildHandleNode nextChild(@NotNull final LockFreeLinkedListNode $this$nextChild) {
        LockFreeLinkedListNode cur;
        for (cur = $this$nextChild; cur.isRemoved(); cur = cur.getPrevNode()) {}
        while (true) {
            cur = cur.getNextNode();
            if (cur.isRemoved()) {
                continue;
            }
            if (cur instanceof ChildHandleNode) {
                return (ChildHandleNode)cur;
            }
            if (cur instanceof NodeList) {
                return null;
            }
        }
    }
    
    @NotNull
    @Override
    public final Sequence<Job> getChildren() {
        return SequencesKt__SequenceBuilderKt.sequence((Function2<? super SequenceScope<? super Job>, ? super Continuation<? super Unit>, ?>)new JobSupport$children.JobSupport$children$1(this, (Continuation)null));
    }
    
    @NotNull
    @Override
    public final ChildHandle attachChild(@NotNull final ChildJob child) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "child"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: iconst_1       
        //     9: iconst_0       
        //    10: new             Lkotlinx/coroutines/ChildHandleNode;
        //    13: dup            
        //    14: aload_0         /* this */
        //    15: aload_1         /* child */
        //    16: invokespecial   kotlinx/coroutines/ChildHandleNode.<init>:(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/ChildJob;)V
        //    19: checkcast       Lkotlinx/coroutines/CompletionHandlerBase;
        //    22: astore_2       
        //    23: istore          6
        //    25: istore          5
        //    27: astore          4
        //    29: iconst_0       
        //    30: istore_3        /* $i$f$getAsHandler */
        //    31: aload_2         /* $this$asHandler$iv */
        //    32: checkcast       Lkotlin/jvm/functions/Function1;
        //    35: astore          7
        //    37: aload           4
        //    39: iload           5
        //    41: iload           6
        //    43: aload           7
        //    45: iconst_2       
        //    46: aconst_null    
        //    47: invokestatic    kotlinx/coroutines/Job$DefaultImpls.invokeOnCompletion$default:(Lkotlinx/coroutines/Job;ZZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/DisposableHandle;
        //    50: dup            
        //    51: ifnonnull       65
        //    54: new             Lkotlin/TypeCastException;
        //    57: dup            
        //    58: ldc_w           "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle"
        //    61: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    64: athrow         
        //    65: checkcast       Lkotlinx/coroutines/ChildHandle;
        //    68: areturn        
        //    StackMapTable: 00 01 FF 00 41 00 08 07 00 02 07 00 08 07 02 DE 01 07 00 02 01 01 07 01 2F 00 01 07 02 78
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
    
    public void handleOnCompletionException$kotlinx_coroutines_core(@NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        throw exception;
    }
    
    protected void onCancelling(@Nullable final Throwable cause) {
    }
    
    protected boolean isScopedCoroutine() {
        return false;
    }
    
    public boolean getHandlesException$kotlinx_coroutines_core() {
        return true;
    }
    
    protected boolean handleJobException(@NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        return false;
    }
    
    protected void onCompletionInternal(@Nullable final Object state) {
    }
    
    protected void afterCompletionInternal(@Nullable final Object state, final int mode) {
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.toDebugString() + '@' + DebugStringsKt.getHexAddress(this);
    }
    
    @InternalCoroutinesApi
    @NotNull
    public final String toDebugString() {
        return this.nameString$kotlinx_coroutines_core() + '{' + this.stateString(this.getState$kotlinx_coroutines_core()) + '}';
    }
    
    @NotNull
    public String nameString$kotlinx_coroutines_core() {
        return DebugStringsKt.getClassSimpleName(this);
    }
    
    private final String stateString(final Object state) {
        return (state instanceof Finishing) ? (((Finishing)state).isCancelling() ? "Cancelling" : (((Finishing)state).isCompleting ? "Completing" : "Active")) : ((state instanceof Incomplete) ? (((Incomplete)state).isActive() ? "Active" : "New") : ((state instanceof CompletedExceptionally) ? "Cancelled" : "Completed"));
    }
    
    private final boolean isCancelling(@NotNull final Incomplete $this$isCancelling) {
        return $this$isCancelling instanceof Finishing && ((Finishing)$this$isCancelling).isCancelling();
    }
    
    public final boolean isCompletedExceptionally() {
        return this.getState$kotlinx_coroutines_core() instanceof CompletedExceptionally;
    }
    
    @Nullable
    public final Throwable getCompletionExceptionOrNull() {
        final Object state = this.getState$kotlinx_coroutines_core();
        if (state instanceof Incomplete) {
            final int n = 0;
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        return this.getExceptionOrNull(state);
    }
    
    @Nullable
    public final Object getCompletedInternal$kotlinx_coroutines_core() {
        final Object state = this.getState$kotlinx_coroutines_core();
        if (state instanceof Incomplete) {
            final int n = 0;
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (state instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally)state).cause;
        }
        return JobSupportKt.unboxState(state);
    }
    
    @Nullable
    public final Object awaitInternal$kotlinx_coroutines_core(@NotNull final Continuation<Object> $completion) {
        while (true) {
            final Object state = this.getState$kotlinx_coroutines_core();
            if (!(state instanceof Incomplete)) {
                if (!(state instanceof CompletedExceptionally)) {
                    return JobSupportKt.unboxState(state);
                }
                final Throwable exception$iv = ((CompletedExceptionally)state).cause;
                final int $i$f$recoverAndThrow = 0;
                if (!DebugKt.getRECOVER_STACK_TRACES()) {
                    throw exception$iv;
                }
                InlineMarker.mark(0);
                final Continuation it$iv = $completion;
                final int n = 0;
                if (!(it$iv instanceof CoroutineStackFrame)) {
                    throw exception$iv;
                }
                throw StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv, (CoroutineStackFrame)it$iv);
            }
            else {
                if (this.startInternal(state) >= 0) {
                    return this.awaitSuspend($completion);
                }
                continue;
            }
        }
    }
    
    @Nullable
    final /* synthetic */ Object awaitSuspend(@NotNull final Continuation<Object> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* uCont */
        //     2: iconst_0       
        //     3: istore_3        /* $i$a$-suspendCoroutineUninterceptedOrReturn-JobSupport$awaitSuspend$2 */
        //     4: new             Lkotlinx/coroutines/JobSupport$AwaitContinuation;
        //     7: dup            
        //     8: aload_2         /* uCont */
        //     9: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    12: aload_0         /* this */
        //    13: invokespecial   kotlinx/coroutines/JobSupport$AwaitContinuation.<init>:(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/JobSupport;)V
        //    16: astore          cont
        //    18: aload           cont
        //    20: checkcast       Lkotlinx/coroutines/CancellableContinuation;
        //    23: aload_0         /* this */
        //    24: new             Lkotlinx/coroutines/ResumeAwaitOnCompletion;
        //    27: dup            
        //    28: aload_0         /* this */
        //    29: aload           cont
        //    31: checkcast       Lkotlinx/coroutines/CancellableContinuationImpl;
        //    34: invokespecial   kotlinx/coroutines/ResumeAwaitOnCompletion.<init>:(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/CancellableContinuationImpl;)V
        //    37: checkcast       Lkotlinx/coroutines/CompletionHandlerBase;
        //    40: astore          5
        //    42: astore          6
        //    44: astore          7
        //    46: iconst_0       
        //    47: istore          $i$f$getAsHandler
        //    49: aload           $this$asHandler$iv
        //    51: checkcast       Lkotlin/jvm/functions/Function1;
        //    54: astore          9
        //    56: aload           7
        //    58: aload           6
        //    60: aload           9
        //    62: invokevirtual   kotlinx/coroutines/JobSupport.invokeOnCompletion:(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;
        //    65: invokestatic    kotlinx/coroutines/CancellableContinuationKt.disposeOnCancellation:(Lkotlinx/coroutines/CancellableContinuation;Lkotlinx/coroutines/DisposableHandle;)V
        //    68: aload           cont
        //    70: invokevirtual   kotlinx/coroutines/JobSupport$AwaitContinuation.getResult:()Ljava/lang/Object;
        //    73: nop            
        //    74: dup            
        //    75: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    78: if_acmpne       85
        //    81: aload_1         /* $completion */
        //    82: invokestatic    kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lkotlin/coroutines/Continuation;)V
        //    85: areturn        
        //    Signature:
        //  (Lkotlin/coroutines/Continuation<Ljava/lang/Object;>;)Ljava/lang/Object;
        //    StackMapTable: 00 01 FF 00 55 00 0A 07 00 02 07 02 BC 07 02 BC 01 07 00 EF 07 02 DE 07 00 02 07 02 D7 01 07 01 2F 00 01 07 00 04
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
    
    public final <T, R> void registerSelectClause1Internal$kotlinx_coroutines_core(@NotNull final SelectInstance<? super R> select, @NotNull final Function2<? super T, ? super Continuation<? super R>, ?> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "select"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* block */
        //     8: ldc_w           "block"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_0         /* this */
        //    15: astore_3        /* this_$iv */
        //    16: iconst_0       
        //    17: istore          $i$f$loopOnState
        //    19: nop            
        //    20: aload_3         /* this_$iv */
        //    21: invokevirtual   kotlinx/coroutines/JobSupport.getState$kotlinx_coroutines_core:()Ljava/lang/Object;
        //    24: astore          state
        //    26: iconst_0       
        //    27: istore          $i$a$-loopOnState-JobSupport$registerSelectClause1Internal$1
        //    29: aload_1         /* select */
        //    30: invokeinterface kotlinx/coroutines/selects/SelectInstance.isSelected:()Z
        //    35: ifeq            39
        //    38: return         
        //    39: aload           state
        //    41: instanceof      Lkotlinx/coroutines/Incomplete;
        //    44: ifne            98
        //    47: aload_1         /* select */
        //    48: aconst_null    
        //    49: invokeinterface kotlinx/coroutines/selects/SelectInstance.trySelect:(Ljava/lang/Object;)Z
        //    54: ifeq            97
        //    57: aload           state
        //    59: instanceof      Lkotlinx/coroutines/CompletedExceptionally;
        //    62: ifeq            82
        //    65: aload_1         /* select */
        //    66: aload           state
        //    68: checkcast       Lkotlinx/coroutines/CompletedExceptionally;
        //    71: getfield        kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //    74: invokeinterface kotlinx/coroutines/selects/SelectInstance.resumeSelectCancellableWithException:(Ljava/lang/Throwable;)V
        //    79: goto            97
        //    82: aload_2         /* block */
        //    83: aload           state
        //    85: invokestatic    kotlinx/coroutines/JobSupportKt.unboxState:(Ljava/lang/Object;)Ljava/lang/Object;
        //    88: aload_1         /* select */
        //    89: invokeinterface kotlinx/coroutines/selects/SelectInstance.getCompletion:()Lkotlin/coroutines/Continuation;
        //    94: invokestatic    kotlinx/coroutines/intrinsics/UndispatchedKt.startCoroutineUnintercepted:(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V
        //    97: return         
        //    98: aload_0         /* this */
        //    99: aload           state
        //   101: invokespecial   kotlinx/coroutines/JobSupport.startInternal:(Ljava/lang/Object;)I
        //   104: ifne            153
        //   107: aload_1         /* select */
        //   108: aload_0         /* this */
        //   109: new             Lkotlinx/coroutines/SelectAwaitOnCompletion;
        //   112: dup            
        //   113: aload_0         /* this */
        //   114: aload_1         /* select */
        //   115: aload_2         /* block */
        //   116: invokespecial   kotlinx/coroutines/SelectAwaitOnCompletion.<init>:(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V
        //   119: checkcast       Lkotlinx/coroutines/CompletionHandlerBase;
        //   122: astore          7
        //   124: astore          8
        //   126: astore          9
        //   128: iconst_0       
        //   129: istore          $i$f$getAsHandler
        //   131: aload           $this$asHandler$iv
        //   133: checkcast       Lkotlin/jvm/functions/Function1;
        //   136: astore          11
        //   138: aload           9
        //   140: aload           8
        //   142: aload           11
        //   144: invokevirtual   kotlinx/coroutines/JobSupport.invokeOnCompletion:(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;
        //   147: invokeinterface kotlinx/coroutines/selects/SelectInstance.disposeOnSelect:(Lkotlinx/coroutines/DisposableHandle;)V
        //   152: return         
        //   153: nop            
        //   154: goto            19
        //    Signature:
        //  <T:Ljava/lang/Object;R:Ljava/lang/Object;>(Lkotlinx/coroutines/selects/SelectInstance<-TR;>;Lkotlin/jvm/functions/Function2<-TT;-Lkotlin/coroutines/Continuation<-TR;>;*>;)V [from metadata: <T:Ljava/lang/Object;R:Ljava/lang/Object;>(Lkotlinx/coroutines/selects/SelectInstance<-TR;>;Lkotlin/jvm/functions/Function2<-TT;-Lkotlin/coroutines/Continuation<-TR;>;+Ljava/lang/Object;>;)V]
        //  
        //    StackMapTable: 00 06 FD 00 13 07 00 02 01 FD 00 13 07 00 04 01 2A 0E 00 36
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
    
    public final <T, R> void selectAwaitCompletion$kotlinx_coroutines_core(@NotNull final SelectInstance<? super R> select, @NotNull final Function2<? super T, ? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        Intrinsics.checkParameterIsNotNull(block, "block");
        final Object state = this.getState$kotlinx_coroutines_core();
        if (state instanceof CompletedExceptionally) {
            select.resumeSelectCancellableWithException(((CompletedExceptionally)state).cause);
        }
        else {
            CancellableKt.startCoroutineCancellable((Function2<? super Object, ? super Continuation<? super Object>, ?>)block, JobSupportKt.unboxState(state), select.getCompletion());
        }
    }
    
    public JobSupport(final boolean active) {
        this._state = (active ? JobSupportKt.access$getEMPTY_ACTIVE$p() : JobSupportKt.access$getEMPTY_NEW$p());
    }
    
    @Deprecated(message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.", level = DeprecationLevel.ERROR)
    @NotNull
    @Override
    @java.lang.Deprecated
    public Job plus(@NotNull final Job other) {
        Intrinsics.checkParameterIsNotNull(other, "other");
        return Job.DefaultImpls.plus(this, other);
    }
    
    @NotNull
    @Override
    public CoroutineContext plus(@NotNull final CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return Job.DefaultImpls.plus(this, context);
    }
    
    @Override
    public <R> R fold(final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
        Intrinsics.checkParameterIsNotNull(operation, "operation");
        return Job.DefaultImpls.fold(this, initial, operation);
    }
    
    @Nullable
    @Override
    public <E extends Element> E get(@NotNull final CoroutineContext.Key<E> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return Job.DefaultImpls.get(this, key);
    }
    
    @NotNull
    @Override
    public CoroutineContext minusKey(@NotNull final CoroutineContext.Key<?> key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return Job.DefaultImpls.minusKey(this, key);
    }
    
    static {
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tJ\u0018\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0016j\b\u0012\u0004\u0012\u00020\t`\u0017H\u0002J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\tJ\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\rR\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d" }, d2 = { "Lkotlinx/coroutines/JobSupport$Finishing;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/Incomplete;", "list", "Lkotlinx/coroutines/NodeList;", "isCompleting", "", "rootCause", "", "(Lkotlinx/coroutines/NodeList;ZLjava/lang/Throwable;)V", "_exceptionsHolder", "isActive", "()Z", "isCancelling", "isSealed", "getList", "()Lkotlinx/coroutines/NodeList;", "addExceptionLocked", "", "exception", "allocateList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "sealLocked", "", "proposedException", "toString", "", "kotlinx-coroutines-core" })
    private static final class Finishing implements Incomplete
    {
        private volatile Object _exceptionsHolder;
        @NotNull
        private final NodeList list;
        @JvmField
        public volatile boolean isCompleting;
        @JvmField
        @Nullable
        public volatile Throwable rootCause;
        
        public final boolean isSealed() {
            return this._exceptionsHolder == JobSupportKt.access$getSEALED$p();
        }
        
        public final boolean isCancelling() {
            return this.rootCause != null;
        }
        
        @Override
        public boolean isActive() {
            return this.rootCause == null;
        }
        
        @NotNull
        public final List<Throwable> sealLocked(@Nullable final Throwable proposedException) {
            final Object eh = this._exceptionsHolder;
            ArrayList<Throwable> allocateList;
            if (eh == null) {
                allocateList = this.allocateList();
            }
            else if (eh instanceof Throwable) {
                final ArrayList it;
                final ArrayList list2 = it = this.allocateList();
                final int n = 0;
                it.add(eh);
                allocateList = list2;
            }
            else {
                if (!(eh instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + eh).toString());
                }
                allocateList = (ArrayList)eh;
            }
            final ArrayList list = allocateList;
            final Throwable rootCause2;
            final Throwable rootCause = rootCause2 = this.rootCause;
            if (rootCause2 != null) {
                final Throwable it2 = rootCause2;
                final int n2 = 0;
                list.add(0, it2);
            }
            if (proposedException != null && (Intrinsics.areEqual(proposedException, rootCause) ^ true)) {
                list.add(proposedException);
            }
            this._exceptionsHolder = JobSupportKt.access$getSEALED$p();
            return list;
        }
        
        public final void addExceptionLocked(@NotNull final Throwable exception) {
            Intrinsics.checkParameterIsNotNull(exception, "exception");
            final Throwable rootCause = this.rootCause;
            if (rootCause == null) {
                this.rootCause = exception;
                return;
            }
            if (exception == rootCause) {
                return;
            }
            final Object eh = this._exceptionsHolder;
            if (eh == null) {
                this._exceptionsHolder = exception;
            }
            else if (eh instanceof Throwable) {
                if (exception == eh) {
                    return;
                }
                final ArrayList $this$apply;
                final ArrayList<Throwable> exceptionsHolder = $this$apply = this.allocateList();
                final int n = 0;
                $this$apply.add(eh);
                $this$apply.add(exception);
                this._exceptionsHolder = exceptionsHolder;
            }
            else {
                if (!(eh instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + eh).toString());
                }
                ((ArrayList)eh).add(exception);
            }
        }
        
        private final ArrayList<Throwable> allocateList() {
            return new ArrayList<Throwable>(4);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Finishing[cancelling=" + this.isCancelling() + ", completing=" + this.isCompleting + ", rootCause=" + this.rootCause + ", exceptions=" + this._exceptionsHolder + ", list=" + this.getList() + ']';
        }
        
        @NotNull
        @Override
        public NodeList getList() {
            return this.list;
        }
        
        public Finishing(@NotNull final NodeList list, final boolean isCompleting, @Nullable final Throwable rootCause) {
            Intrinsics.checkParameterIsNotNull(list, "list");
            this.list = list;
            this.isCompleting = isCompleting;
            this.rootCause = rootCause;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lkotlinx/coroutines/JobSupport$ChildCompletion;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/Job;", "parent", "Lkotlinx/coroutines/JobSupport;", "state", "Lkotlinx/coroutines/JobSupport$Finishing;", "child", "Lkotlinx/coroutines/ChildHandleNode;", "proposedUpdate", "", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "invoke", "", "cause", "", "toString", "", "kotlinx-coroutines-core" })
    private static final class ChildCompletion extends JobNode<Job>
    {
        private final JobSupport parent;
        private final Finishing state;
        private final ChildHandleNode child;
        private final Object proposedUpdate;
        
        @Override
        public void invoke(@Nullable final Throwable cause) {
            this.parent.continueCompleting(this.state, this.child, this.proposedUpdate);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ChildCompletion[" + this.child + ", " + this.proposedUpdate + ']';
        }
        
        public ChildCompletion(@NotNull final JobSupport parent, @NotNull final Finishing state, @NotNull final ChildHandleNode child, @Nullable final Object proposedUpdate) {
            Intrinsics.checkParameterIsNotNull(parent, "parent");
            Intrinsics.checkParameterIsNotNull(state, "state");
            Intrinsics.checkParameterIsNotNull(child, "child");
            super(child.childJob);
            this.parent = parent;
            this.state = state;
            this.child = child;
            this.proposedUpdate = proposedUpdate;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lkotlinx/coroutines/JobSupport$AwaitContinuation;", "T", "Lkotlinx/coroutines/CancellableContinuationImpl;", "delegate", "Lkotlin/coroutines/Continuation;", "job", "Lkotlinx/coroutines/JobSupport;", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/JobSupport;)V", "getContinuationCancellationCause", "", "parent", "Lkotlinx/coroutines/Job;", "nameString", "", "kotlinx-coroutines-core" })
    private static final class AwaitContinuation<T> extends CancellableContinuationImpl<T>
    {
        private final JobSupport job;
        
        @NotNull
        @Override
        public Throwable getContinuationCancellationCause(@NotNull final Job parent) {
            Intrinsics.checkParameterIsNotNull(parent, "parent");
            final Object state = this.job.getState$kotlinx_coroutines_core();
            if (state instanceof Finishing) {
                final Throwable rootCause = ((Finishing)state).rootCause;
                if (rootCause != null) {
                    final Throwable it = rootCause;
                    final int n = 0;
                    return it;
                }
            }
            if (state instanceof CompletedExceptionally) {
                return ((CompletedExceptionally)state).cause;
            }
            return parent.getCancellationException();
        }
        
        @NotNull
        @Override
        protected String nameString() {
            return "AwaitContinuation";
        }
        
        public AwaitContinuation(@NotNull final Continuation<? super T> delegate, @NotNull final JobSupport job) {
            Intrinsics.checkParameterIsNotNull(delegate, "delegate");
            Intrinsics.checkParameterIsNotNull(job, "job");
            super(delegate, 1);
            this.job = job;
        }
    }
}
