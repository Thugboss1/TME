// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.tile.base;

import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.collection.Accrue;

public interface IDroppableInventory
{
    void collectDrops(final Accrue<ItemStack> p0);
}
