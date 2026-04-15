// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.items;

import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.wrench.IWrenchItem;
import net.minecraft.item.Item;

public class ItemWrench extends Item implements IWrenchItem
{
    public static void enable() {
        System.setProperty("hammercore.enableWrench", "true");
    }
    
    public ItemWrench() {
        this.func_77655_b("wrench");
        this.func_77625_d(1);
    }
    
    public boolean canWrench(final ItemStack stack) {
        return true;
    }
    
    public void onWrenchUsed(final EntityPlayer player, final BlockPos pos, final EnumHand hand) {
    }
}
