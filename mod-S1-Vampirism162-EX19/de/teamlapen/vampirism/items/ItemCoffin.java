// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockCoffin;
import de.teamlapen.vampirism.core.ModBlocks;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemCoffin extends VampirismItem
{
    public static final String name = "item_coffin";
    
    public ItemCoffin() {
        super("item_coffin");
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos targetPos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (side != EnumFacing.UP) {
            return EnumActionResult.FAIL;
        }
        if (world.field_72995_K) {
            return EnumActionResult.PASS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState iblockstate = world.func_180495_p(targetPos);
        final Block block = iblockstate.func_177230_c();
        final boolean replaceable = block.func_176200_f((IBlockAccess)world, targetPos);
        final BlockPos pos = replaceable ? targetPos : targetPos.func_177984_a();
        final int direction = MathHelper.func_76128_c(player.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        final EnumFacing facing = EnumFacing.func_176731_b(direction);
        final BlockPos other = pos.func_177972_a(facing);
        final boolean other_replaceable = block.func_176200_f((IBlockAccess)world, other);
        final boolean flag1 = world.func_175623_d(pos) || replaceable;
        final boolean flag2 = world.func_175623_d(other) || other_replaceable;
        if (player.func_175151_a(pos, side, stack) && player.func_175151_a(other, side, stack) && flag1 && flag2 && UtilLib.doesBlockHaveSolidTopSurface(world, pos.func_177977_b()) && UtilLib.doesBlockHaveSolidTopSurface(world, other.func_177977_b())) {
            final IBlockState state1 = ModBlocks.block_coffin.func_176223_P().func_177226_a((IProperty)BlockCoffin.OCCUPIED, (Comparable)Boolean.FALSE).func_177226_a((IProperty)BlockCoffin.PART, (Comparable)BlockCoffin.EnumPartType.FOOT).func_177226_a((IProperty)BlockCoffin.FACING, (Comparable)facing);
            if (world.func_180501_a(pos, state1, 3)) {
                final IBlockState state2 = state1.func_177226_a((IProperty)BlockCoffin.PART, (Comparable)BlockCoffin.EnumPartType.HEAD).func_177226_a((IProperty)BlockCoffin.FACING, (Comparable)facing);
                world.func_180501_a(other, state2, 3);
            }
            stack.func_190918_g(1);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
}
