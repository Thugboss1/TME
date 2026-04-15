// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.items;

import net.minecraft.block.SoundType;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockSlab;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import knightminer.ceramics.blocks.BlockEnumSlabBase;
import knightminer.ceramics.blocks.BlockEnumBase;
import net.minecraft.util.IStringSerializable;

public class ItemBlockEnumSlab<T extends Enum<T> & IStringSerializable & BlockEnumBase.IEnumMeta> extends ItemBlockEnum
{
    private BlockEnumSlabBase<T> slab;
    
    public ItemBlockEnumSlab(final BlockEnumSlabBase<T> block) {
        super(block);
        this.slab = block;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_190926_b() || !player.func_175151_a(pos.func_177972_a(facing), facing, stack)) {
            return EnumActionResult.FAIL;
        }
        if (this.tryPlace(player, stack, world, pos, facing)) {
            return EnumActionResult.SUCCESS;
        }
        if (this.tryPlace(player, stack, world, pos.func_177972_a(facing), null)) {
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_179222_a(final World world, BlockPos pos, final EnumFacing side, final EntityPlayer player, final ItemStack stack) {
        final BlockPos oldPos = pos;
        final Comparable<?> type = this.slab.func_185674_a(stack);
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == this.slab) {
            final boolean flag = state.func_177229_b((IProperty)BlockSlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP;
            if (((side == EnumFacing.UP && !flag) || (side == EnumFacing.DOWN && flag)) && type == state.func_177229_b((IProperty)this.slab.getMappingProperty()) && this.slab.getFullBlock(state) != null) {
                return true;
            }
        }
        pos = pos.func_177972_a(side);
        state = world.func_180495_p(pos);
        return (state.func_177230_c() == this.slab && type == state.func_177229_b((IProperty)this.slab.getMappingProperty())) || super.func_179222_a(world, oldPos, side, player, stack);
    }
    
    private boolean tryPlace(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        final IBlockState state = world.func_180495_p(pos);
        final Comparable<?> type = this.slab.func_185674_a(stack);
        if (state.func_177230_c() == this.slab) {
            final BlockSlab.EnumBlockHalf half = (BlockSlab.EnumBlockHalf)state.func_177229_b((IProperty)BlockSlab.field_176554_a);
            if (type == state.func_177229_b((IProperty)this.slab.getMappingProperty()) && (side == null || (side == EnumFacing.UP && half == BlockSlab.EnumBlockHalf.BOTTOM) || (side == EnumFacing.DOWN && half == BlockSlab.EnumBlockHalf.TOP))) {
                final IBlockState fullBlock = this.slab.getFullBlock(state);
                if (fullBlock != null) {
                    final AxisAlignedBB axisalignedbb = fullBlock.func_185890_d((IBlockAccess)world, pos);
                    if (axisalignedbb != Block.field_185506_k && world.func_72855_b(axisalignedbb.func_186670_a(pos)) && world.func_180501_a(pos, fullBlock, 11)) {
                        final SoundType soundtype = fullBlock.func_177230_c().getSoundType(state, world, pos, (Entity)player);
                        world.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
                        stack.func_190918_g(1);
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
