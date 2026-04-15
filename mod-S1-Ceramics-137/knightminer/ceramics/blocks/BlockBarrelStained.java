// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import net.minecraft.item.EnumDyeColor;
import knightminer.ceramics.library.Config;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;

public class BlockBarrelStained extends BlockBarrel
{
    private boolean extension;
    
    public BlockBarrelStained(final boolean extension) {
        super(Material.field_151576_e);
        this.func_180632_j(this.func_176194_O().func_177621_b().func_177226_a((IProperty)BlockStained.COLOR, (Comparable)BlockStained.StainedColor.WHITE));
        this.extension = extension;
    }
    
    @Override
    public boolean isExtension(final IBlockState state) {
        return this.extension;
    }
    
    @Override
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (Config.barrelEnabled) {
            for (final EnumDyeColor enumdyecolor : EnumDyeColor.values()) {
                list.add((Object)new ItemStack((Block)this, 1, enumdyecolor.func_176765_a()));
            }
        }
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockStained.COLOR, (Comparable)BlockStained.StainedColor.fromMeta(meta));
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return ((BlockStained.StainedColor)state.func_177229_b((IProperty)BlockStained.COLOR)).getMeta();
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockStained.COLOR });
    }
}
