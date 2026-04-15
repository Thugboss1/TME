// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.function;

import net.minecraft.item.ItemStack;

@FunctionalInterface
public interface IInventoryObserver
{
    void onSlotChanged(final int p0, final ItemStack p1, final ItemStack p2);
}
