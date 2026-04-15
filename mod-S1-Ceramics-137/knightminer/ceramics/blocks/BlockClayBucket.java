// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import knightminer.ceramics.library.Config;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.Block;

public class BlockClayBucket extends Block
{
    protected static final AxisAlignedBB BOUNDS;
    
    public BlockClayBucket() {
        super(Material.field_151571_B);
        this.func_149711_c(0.0f);
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.func_149672_a(SoundType.field_185849_b);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176205_b(final IBlockAccess worldIn, final BlockPos pos) {
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @Deprecated
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockClayBucket.BOUNDS;
    }
    
    @Deprecated
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (Config.placeClayBucket) {
            list.add((Object)new ItemStack((Block)this, 1));
        }
    }
    
    static {
        BOUNDS = new AxisAlignedBB(0.3125, 0.0, 0.3125, 0.6875, 0.4375, 0.6875);
    }
}
