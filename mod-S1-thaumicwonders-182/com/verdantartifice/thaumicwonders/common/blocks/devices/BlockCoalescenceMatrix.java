// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileCoalescenceMatrix;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockDeviceTW;

public class BlockCoalescenceMatrix extends BlockDeviceTW<TileCoalescenceMatrix>
{
    public static final PropertyInteger CHARGE;
    
    public BlockCoalescenceMatrix() {
        super(Material.field_151573_f, TileCoalescenceMatrix.class, "coalescence_matrix");
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149647_a((CreativeTabs)null);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockCoalescenceMatrix.CHARGE, (Comparable)0));
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCoalescenceMatrix.CHARGE });
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockCoalescenceMatrix.CHARGE, (Comparable)meta);
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockCoalescenceMatrix.CHARGE);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a(BlocksTW.COALESCENCE_MATRIX_PRECURSOR);
    }
    
    protected boolean func_149700_E() {
        return false;
    }
    
    static {
        CHARGE = PropertyInteger.func_177719_a("charge", 0, 10);
    }
}
