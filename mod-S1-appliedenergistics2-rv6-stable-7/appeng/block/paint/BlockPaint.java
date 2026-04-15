// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.paint;

import appeng.util.Platform;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.BlockRenderLayer;
import appeng.helpers.Splotch;
import java.util.Collection;
import java.util.Collections;
import appeng.tile.misc.TilePaint;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialLiquid;
import net.minecraft.block.material.MapColor;
import appeng.block.AEBaseTileBlock;

public class BlockPaint extends AEBaseTileBlock
{
    static final PaintSplotchesProperty SPLOTCHES;
    
    public BlockPaint() {
        super((Material)new MaterialLiquid(MapColor.field_151660_b));
        this.func_149713_g(0);
        this.setFullSize(false);
        this.setOpaque(false);
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[0], new IUnlistedProperty[] { (IUnlistedProperty)BlockPaint.SPLOTCHES });
    }
    
    @Override
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final IExtendedBlockState extState = (IExtendedBlockState)state;
        final TilePaint te = this.getTileEntity(world, pos);
        Collection<Splotch> splotches = (Collection<Splotch>)Collections.emptyList();
        if (te != null) {
            splotches = te.getDots();
        }
        return (IBlockState)extState.withProperty((IUnlistedProperty)BlockPaint.SPLOTCHES, (Object)new PaintSplotches(splotches));
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tabs, final NonNullList<ItemStack> itemStacks) {
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public boolean func_176209_a(final IBlockState state, final boolean hitIfLiquid) {
        return false;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TilePaint tp = this.getTileEntity((IBlockAccess)world, pos);
        if (tp != null) {
            tp.neighborChanged();
        }
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return null;
    }
    
    public void func_180653_a(final World worldIn, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
    }
    
    public void func_176224_k(final World w, final BlockPos pos) {
        if (Platform.isServer()) {
            w.func_175698_g(pos);
        }
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess w, final BlockPos pos) {
        final TilePaint tp = this.getTileEntity(w, pos);
        if (tp != null) {
            return tp.getLightLevel();
        }
        return 0;
    }
    
    public boolean isAir(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public boolean func_176200_f(final IBlockAccess worldIn, final BlockPos pos) {
        return true;
    }
    
    static {
        SPLOTCHES = new PaintSplotchesProperty();
    }
}
