// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.Block;
import net.minecraft.util.IStringSerializable;

public abstract class BlockEnumBase<T extends Enum<T> & IStringSerializable & IEnumMeta> extends Block implements IBlockEnum<T>
{
    private PropertyEnum<T> prop;
    private T[] values;
    private static PropertyEnum<?> temp;
    
    public BlockEnumBase(final Material material, final PropertyEnum<T> prop) {
        super(setTemp(material, prop));
        this.prop = prop;
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.values = prop.func_177699_b().getEnumConstants();
    }
    
    private static Material setTemp(final Material material, final PropertyEnum<?> prop) {
        BlockEnumBase.temp = prop;
        return material;
    }
    
    public PropertyEnum<T> getMappingProperty() {
        return this.prop;
    }
    
    protected BlockStateContainer func_180661_e() {
        if (this.prop == null) {
            return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockEnumBase.temp });
        }
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.prop });
    }
    
    public T fromMeta(int meta) {
        if (meta >= this.values.length || meta < 0) {
            meta = 0;
        }
        return this.values[meta];
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.prop, (Comparable)this.fromMeta(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((IEnumMeta)state.func_177229_b((IProperty)this.prop)).getMeta();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final T type : this.values) {
            if (type.shouldDisplay()) {
                list.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
            }
        }
    }
    
    public interface IEnumMeta
    {
        int getMeta();
        
        boolean shouldDisplay();
    }
}
