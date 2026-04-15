// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;

public interface IAlloyInteraction
{
    void onAlloyInteraction(final EntityPlayer p0, final EnumHand p1, final ItemStack p2, final int p3);
}
