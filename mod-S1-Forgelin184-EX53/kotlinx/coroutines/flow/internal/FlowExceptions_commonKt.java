// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.flow.internal;

import kotlin.PublishedApi;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0011\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0081\b¨\u0006\u0003" }, d2 = { "checkIndexOverflow", "", "index", "kotlinx-coroutines-core" })
public final class FlowExceptions_commonKt
{
    @PublishedApi
    public static final int checkIndexOverflow(final int index) {
        final int $i$f$checkIndexOverflow = 0;
        if (index < 0) {
            throw new ArithmeticException("Index overflow has happened");
        }
        return index;
    }
}
