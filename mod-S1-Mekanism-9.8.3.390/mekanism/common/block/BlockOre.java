// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import mekanism.common.block.states.BlockStateOre;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockOre extends Block
{
    public BlockOre() {
        super(Material.field_151576_e);
        this.func_149711_c(3.0f);
        this.func_149752_b(5.0f);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateOre(this);
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockStateOre.typeProperty, (Comparable)BlockStateOre.EnumOreType.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BlockStateOre.EnumOreType)state.func_177229_b((IProperty)BlockStateOre.typeProperty)).ordinal();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs creativetabs, final NonNullList<ItemStack> list) {
        for (final BlockStateOre.EnumOreType ore : BlockStateOre.EnumOreType.values()) {
            list.add((Object)new ItemStack((Block)this, 1, ore.ordinal()));
        }
    }
}
