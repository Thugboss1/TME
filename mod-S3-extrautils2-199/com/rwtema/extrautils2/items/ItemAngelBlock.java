// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.backend.XUItemBlock;

public class ItemAngelBlock extends XUItemBlock
{
    public ItemAngelBlock(final Block block) {
        super(block);
    }
    
    @Nonnull
    @Override
    public ActionResult<ItemStack> onItemRightClick(@Nonnull final ItemStack itemStackIn, final World worldIn, final EntityPlayer player, final EnumHand hand) {
        if (worldIn.field_72995_K) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
        }
        int x = (int)Math.floor(player.field_70165_t);
        int y = (int)Math.floor(player.field_70163_u + player.func_70047_e());
        int z = (int)Math.floor(player.field_70161_v);
        final Vec3d look = player.func_70040_Z();
        final EnumFacing side = EnumFacing.func_176737_a((float)look.field_72450_a, (float)look.field_72448_b, (float)look.field_72449_c);
        switch (side) {
            case DOWN: {
                y = (int)(Math.floor(player.func_174813_aQ().field_72338_b) - 1.0);
                break;
            }
            case UP: {
                y = (int)(Math.ceil(player.func_174813_aQ().field_72337_e) + 1.0);
                break;
            }
            case NORTH: {
                z = (int)(Math.floor(player.func_174813_aQ().field_72339_c) - 1.0);
                break;
            }
            case SOUTH: {
                z = (int)(Math.floor(player.func_174813_aQ().field_72334_f) + 1.0);
                break;
            }
            case WEST: {
                x = (int)(Math.floor(player.func_174813_aQ().field_72340_a) - 1.0);
                break;
            }
            case EAST: {
                x = (int)(Math.floor(player.func_174813_aQ().field_72336_d) + 1.0);
                break;
            }
        }
        final BlockPos pos = new BlockPos(x, y, z);
        if (CompatHelper.canPlaceBlockHere(worldIn, this.field_150939_a, pos, false, side, (Entity)player, itemStackIn)) {
            itemStackIn.func_179546_a(player, worldIn, pos, hand, side, 0.0f, 0.0f, 0.0f);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
}
