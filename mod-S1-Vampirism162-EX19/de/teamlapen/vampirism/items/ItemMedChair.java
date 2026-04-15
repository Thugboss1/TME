// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockMedChair;
import de.teamlapen.vampirism.core.ModBlocks;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemMedChair extends VampirismItem
{
    private static final String regName = "item_med_chair";
    
    public ItemMedChair() {
        super("item_med_chair");
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos targetPos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (side != EnumFacing.UP) {
            return EnumActionResult.FAIL;
        }
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState iblockstate = world.func_180495_p(targetPos);
        final Block block = iblockstate.func_177230_c();
        final boolean replaceable = block.func_176200_f((IBlockAccess)world, targetPos);
        final BlockPos pos = replaceable ? targetPos : targetPos.func_177984_a();
        final int direction = MathHelper.func_76128_c(player.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        final EnumFacing facing = EnumFacing.func_176731_b(direction);
        final BlockPos otherPos = pos.func_177972_a(facing);
        final Block otherBlock = world.func_180495_p(otherPos).func_177230_c();
        final boolean other_replaceable = otherBlock.func_176200_f((IBlockAccess)world, otherPos);
        final boolean flag1 = world.func_175623_d(pos) || replaceable;
        final boolean flag2 = world.func_175623_d(otherPos) || other_replaceable;
        VampirismMod.log.d("item_med_chair", "Trying to place itemMedChair. Targeted Block %s (at %s, replaceable %b) -> Final Target %s (at %s, %b air) ", block, targetPos, replaceable, world.func_180495_p(pos).func_177230_c(), pos, world.func_175623_d(pos));
        VampirismMod.log.d("item_med_chair", "Looking to %s so adjacent block is %s (at %s, replaceable %b, air %b)", facing, otherBlock, otherPos, other_replaceable, world.func_175623_d(otherPos));
        if (player.func_175151_a(pos, side, stack) && player.func_175151_a(otherPos, side, stack)) {
            VampirismMod.log.d("item_med_chair", "F1 %b, F2 %b, S1 %b, S2 %b", flag1, flag2, UtilLib.doesBlockHaveSolidTopSurface(world, pos.func_177977_b()), UtilLib.doesBlockHaveSolidTopSurface(world, otherPos.func_177977_b()));
            if (flag1 && flag2 && UtilLib.doesBlockHaveSolidTopSurface(world, pos.func_177977_b()) && UtilLib.doesBlockHaveSolidTopSurface(world, otherPos.func_177977_b())) {
                final IBlockState state1 = ModBlocks.med_chair.func_176223_P().func_177226_a((IProperty)BlockMedChair.PART, (Comparable)BlockMedChair.EnumPart.BOTTOM).func_177226_a((IProperty)BlockMedChair.FACING, (Comparable)facing.func_176734_d());
                if (world.func_180501_a(pos, state1, 3)) {
                    final IBlockState state2 = state1.func_177226_a((IProperty)BlockMedChair.PART, (Comparable)BlockMedChair.EnumPart.TOP).func_177226_a((IProperty)BlockMedChair.FACING, (Comparable)facing.func_176734_d());
                    world.func_180501_a(otherPos, state2, 3);
                }
                stack.func_190918_g(1);
                return EnumActionResult.SUCCESS;
            }
            VampirismMod.log.d("item_med_chair", "Failed. First down %s, Second down %s  ", world.func_180495_p(pos.func_177977_b()).func_177230_c(), world.func_180495_p(otherPos.func_177977_b()).func_177230_c());
        }
        else {
            VampirismMod.log.d("item_med_chair", "Player cannot edit %b %b", player.func_175151_a(pos, side, stack), player.func_175151_a(otherPos, side, stack));
        }
        return EnumActionResult.FAIL;
    }
}
