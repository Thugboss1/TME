// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/ISyncProvider;", "", "setSyncTarget", "", "target", "Lnet/ndrei/teslacorelib/inventory/ISyncTarget;", "key", "", "tesla-core-lib" })
public interface ISyncProvider
{
    void setSyncTarget(@NotNull final ISyncTarget p0, @Nullable final String p1);
}
