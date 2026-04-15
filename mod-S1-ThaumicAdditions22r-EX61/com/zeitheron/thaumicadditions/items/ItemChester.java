// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import com.zeitheron.thaumicadditions.entity.EntityChester;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;

public class ItemChester extends Item
{
    public ItemChester() {
        this.func_77655_b("chester");
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack held = player.func_184586_b(hand);
        final BlockPos sp = pos.func_177972_a(facing);
        if (!worldIn.field_72995_K) {
            worldIn.func_72838_d((Entity)new EntityChester(worldIn, player, sp.func_177958_n() + 0.5, sp.func_177956_o(), sp.func_177952_p() + 0.5));
        }
        held.func_190918_g(1);
        player.func_184609_a(hand);
        return EnumActionResult.SUCCESS;
    }
}
