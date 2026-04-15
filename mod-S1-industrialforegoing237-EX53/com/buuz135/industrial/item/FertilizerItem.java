// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemDye;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class FertilizerItem extends IFCustomItem
{
    public FertilizerItem() {
        super("fertilizer");
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack itemstack = player.func_184586_b(hand);
        if (!player.func_175151_a(pos.func_177972_a(facing), facing, itemstack)) {
            return EnumActionResult.FAIL;
        }
        if (ItemDye.applyBonemeal(itemstack, worldIn, pos, player, hand)) {
            if (!worldIn.field_72995_K) {
                worldIn.func_175718_b(2005, pos, 0);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
}
