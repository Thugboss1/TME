// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import kotlin.text.StringsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.minecraftforge.items.ItemStackHandler;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\b\u0016\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0014J\u001a\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/SyncItemHandler;", "Lnet/minecraftforge/items/ItemStackHandler;", "Lnet/ndrei/teslacorelib/inventory/ISyncProvider;", "stacks", "Lnet/minecraft/util/NonNullList;", "Lnet/minecraft/item/ItemStack;", "(Lnet/minecraft/util/NonNullList;)V", "size", "", "(I)V", "syncKey", "", "syncTarget", "Lnet/ndrei/teslacorelib/inventory/ISyncTarget;", "onContentsChanged", "", "slot", "setSyncTarget", "target", "key", "tesla-core-lib" })
public class SyncItemHandler extends ItemStackHandler implements ISyncProvider
{
    private ISyncTarget syncTarget;
    private String syncKey;
    
    public void setSyncTarget(@NotNull final ISyncTarget target, @Nullable final String key) {
        Intrinsics.checkParameterIsNotNull((Object)target, "target");
        this.syncTarget = target;
        this.syncKey = key;
    }
    
    protected void onContentsChanged(final int slot) {
        super.onContentsChanged(slot);
        final ISyncTarget syncTarget = this.syncTarget;
        if (syncTarget != null) {
            final ISyncTarget it = syncTarget;
            final CharSequence charSequence = this.syncKey;
            if (charSequence == null || StringsKt.isBlank(charSequence)) {
                it.forceSync();
            }
            else {
                final ISyncTarget syncTarget2 = it;
                final String syncKey = this.syncKey;
                if (syncKey == null) {
                    Intrinsics.throwNpe();
                }
                syncTarget2.partialSync(syncKey);
            }
        }
    }
    
    public SyncItemHandler(@NotNull final NonNullList<ItemStack> stacks) {
        Intrinsics.checkParameterIsNotNull((Object)stacks, "stacks");
        super((NonNullList)stacks);
    }
    
    public SyncItemHandler(final int size) {
        super(size);
    }
}
