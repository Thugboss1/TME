// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.block;

import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.Block;
import net.minecraft.util.IStringSerializable;

public class EnumBlock<E extends Enum<E> & IEnumMeta & IStringSerializable> extends Block
{
    public final PropertyEnum<E> prop;
    private final E[] values;
    protected static PropertyEnum<?> tmp;
    
    public EnumBlock(final Material material, final PropertyEnum<E> prop, final Class<E> clazz) {
        super(preInit(material, prop));
        this.prop = prop;
        this.values = clazz.getEnumConstants();
    }
    
    private static Material preInit(final Material material, final PropertyEnum<?> property) {
        EnumBlock.tmp = property;
        return material;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final E type : this.values) {
            list.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
        }
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        if (this.prop == null) {
            return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)EnumBlock.tmp });
        }
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.prop });
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.prop, (Comparable)this.fromMeta(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((IEnumMeta)state.func_177229_b((IProperty)this.prop)).getMeta();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    protected E fromMeta(int meta) {
        if (meta < 0 || meta >= this.values.length) {
            meta = 0;
        }
        return this.values[meta];
    }
    
    public interface IEnumMeta
    {
        int getMeta();
    }
}
