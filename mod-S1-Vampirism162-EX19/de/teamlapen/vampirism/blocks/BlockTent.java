// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import com.google.common.base.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.properties.PropertyDirection;

public class BlockTent extends VampirismBlock
{
    public static final PropertyDirection FACING;
    public static final PropertyInteger POSITION;
    private static final String name = "tent";
    
    public BlockTent() {
        this("tent");
    }
    
    protected BlockTent(final String name) {
        super(name, Material.field_151580_n);
        this.func_149647_a((CreativeTabs)null);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockTent.FACING, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)BlockTent.POSITION, (Comparable)0));
        this.func_149711_c(0.6f);
    }
    
    public void func_180663_b(final World worldIn, BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
        EnumFacing dir = (EnumFacing)state.func_177229_b((IProperty)BlockTent.FACING);
        final int p = (int)state.func_177229_b((IProperty)BlockTent.POSITION);
        if (p == 0) {
            dir = dir.func_176734_d();
        }
        else if (p == 1) {
            pos = pos.func_177972_a(dir.func_176746_e());
        }
        else if (p == 2) {
            pos = pos.func_177972_a(dir.func_176746_e()).func_177972_a(dir.func_176734_d());
        }
        else if (p == 3) {
            pos = pos.func_177972_a(dir);
            dir = dir.func_176734_d();
        }
        worldIn.func_175698_g(pos);
        worldIn.func_175698_g(pos.func_177972_a(dir));
        worldIn.func_175698_g(pos.func_177972_a(dir.func_176735_f()));
        worldIn.func_175698_g(pos.func_177972_a(dir).func_177972_a(dir.func_176735_f()));
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = ((EnumFacing)state.func_177229_b((IProperty)BlockTent.FACING)).func_176736_b();
        meta += (int)state.func_177229_b((IProperty)BlockTent.POSITION) << 2;
        return meta;
    }
    
    public IBlockState func_176203_a(final int meta) {
        final int dir = meta & 0x3;
        final int pos = meta >> 2;
        return this.func_176223_P().func_177226_a((IProperty)BlockTent.FACING, (Comparable)EnumFacing.func_176731_b(dir)).func_177226_a((IProperty)BlockTent.POSITION, (Comparable)pos);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockTent.FACING, (IProperty)BlockTent.POSITION });
    }
    
    static {
        FACING = PropertyDirection.func_177712_a("facing", (Predicate)EnumFacing.Plane.HORIZONTAL);
        POSITION = PropertyInteger.func_177719_a("position", 0, 3);
    }
}
