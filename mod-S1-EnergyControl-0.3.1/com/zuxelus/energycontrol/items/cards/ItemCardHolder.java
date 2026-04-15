// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.cards;

import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.item.Item;

public class ItemCardHolder extends Item
{
    public ItemCardHolder() {
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.func_70093_af() && !world.field_72995_K && stack.func_190916_E() == 1) {
            player.openGui((Object)EnergyControl.instance, 12, world, 0, 0, 0);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}
