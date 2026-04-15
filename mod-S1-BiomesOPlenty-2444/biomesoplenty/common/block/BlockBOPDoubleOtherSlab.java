// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import biomesoplenty.api.block.BOPBlocks;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;

public class BlockBOPDoubleOtherSlab extends BlockBOPHalfOtherSlab
{
    @Override
    public IProperty[] getNonRenderingProperties() {
        return new IProperty[] { (IProperty)BlockBOPDoubleOtherSlab.field_176554_a };
    }
    
    @Override
    public String getStateName(final IBlockState state) {
        return "double_" + ((SlabType)state.func_177229_b((IProperty)BlockBOPDoubleOtherSlab.VARIANT)).func_176610_l() + "_slab";
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        final SlabType type = (SlabType)state.func_177229_b((IProperty)BlockBOPHalfOtherSlab.VARIANT);
        final IBlockState halfState = BOPBlocks.other_slab.func_176223_P().func_177226_a((IProperty)BlockBOPHalfOtherSlab.VARIANT, (Comparable)type);
        ret.add(new ItemStack(halfState.func_177230_c(), 2, halfState.func_177230_c().func_176201_c(halfState)));
        return ret;
    }
    
    @Override
    public boolean func_176552_j() {
        return true;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing facing) {
        return BlockFaceShape.SOLID;
    }
}
