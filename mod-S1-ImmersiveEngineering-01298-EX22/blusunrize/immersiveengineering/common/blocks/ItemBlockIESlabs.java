// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundCategory;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class ItemBlockIESlabs extends ItemBlockIEBase
{
    public ItemBlockIESlabs(final Block b) {
        super(b);
    }
    
    @Override
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag tooltipFlag) {
        super.func_77624_a(stack, world, tooltip, tooltipFlag);
    }
    
    @Override
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, BlockPos pos, final EnumHand hand, EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState iblockstate = world.func_180495_p(pos);
        final Block localBlock = iblockstate.func_177230_c();
        final BlockPos posThere = pos;
        final BlockPos posOffset = pos.func_177972_a(side);
        if (localBlock == Blocks.field_150431_aC && localBlock.func_176200_f((IBlockAccess)world, pos)) {
            side = EnumFacing.UP;
        }
        else if (!localBlock.func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(side);
        }
        TileEntityIESlab stackSlab = null;
        if (side.func_176740_k().func_176720_b() && this.field_150939_a.equals(world.func_180495_p(posThere).func_177230_c()) && world.func_180495_p(posThere).func_177230_c().func_176201_c(world.func_180495_p(posThere)) == stack.func_77952_i()) {
            final TileEntity te = world.func_175625_s(posThere);
            if (te instanceof TileEntityIESlab && ((TileEntityIESlab)te).slabType + side.ordinal() == 1) {
                stackSlab = (TileEntityIESlab)te;
            }
        }
        else {
            if (!this.field_150939_a.equals(world.func_180495_p(posOffset).func_177230_c()) || world.func_180495_p(posOffset).func_177230_c().func_176201_c(world.func_180495_p(posOffset)) != stack.func_77952_i()) {
                return super.func_180614_a(player, world, pos, hand, side, hitX, hitY, hitZ);
            }
            final TileEntity te = world.func_175625_s(posOffset);
            if (te instanceof TileEntityIESlab) {
                final int type = ((TileEntityIESlab)te).slabType;
                if ((type == 0 && (side == EnumFacing.DOWN || hitY >= 0.5)) || (type == 1 && (side == EnumFacing.UP || hitY <= 0.5))) {
                    stackSlab = (TileEntityIESlab)te;
                }
            }
        }
        if (stackSlab != null) {
            stackSlab.slabType = 2;
            stackSlab.markContainingBlockForUpdate(null);
            world.func_184134_a(stackSlab.func_174877_v().func_177958_n() + 0.5, stackSlab.func_174877_v().func_177956_o() + 0.5, stackSlab.func_174877_v().func_177952_p() + 0.5, this.field_150939_a.func_185467_w().func_185841_e(), SoundCategory.BLOCKS, (this.field_150939_a.func_185467_w().func_185843_a() + 1.0f) / 2.0f, this.field_150939_a.func_185467_w().func_185847_b() * 0.8f, false);
            stack.func_190918_g(1);
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(player, world, pos, hand, side, hitX, hitY, hitZ);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean func_179222_a(final World worldIn, final BlockPos pos, final EnumFacing side, final EntityPlayer player, final ItemStack stack) {
        return true;
    }
    
    @Override
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        final boolean ret = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
        if (ret) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileEntityIESlab) {
                ((TileEntityIESlab)tileEntity).slabType = ((side == EnumFacing.DOWN || (side != EnumFacing.UP && hitY >= 0.5)) ? 1 : 0);
            }
        }
        return ret;
    }
}
