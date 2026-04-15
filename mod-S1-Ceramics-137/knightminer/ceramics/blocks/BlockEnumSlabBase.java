// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.BlockSlab;
import net.minecraft.util.IStringSerializable;

public abstract class BlockEnumSlabBase<T extends Enum<T> & IStringSerializable & BlockEnumBase.IEnumMeta> extends BlockSlab implements IBlockEnum<T>
{
    private PropertyEnum<T> prop;
    private T[] values;
    private static PropertyEnum<?> temp;
    
    public BlockEnumSlabBase(final Material material, final PropertyEnum<T> prop) {
        super(setTemp(material, prop));
        this.prop = prop;
        this.field_149783_u = true;
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.values = prop.func_177699_b().getEnumConstants();
    }
    
    private static Material setTemp(final Material material, final PropertyEnum<?> prop) {
        BlockEnumSlabBase.temp = prop;
        return material;
    }
    
    public PropertyEnum<T> getMappingProperty() {
        return this.prop;
    }
    
    protected BlockStateContainer func_180661_e() {
        if (this.prop == null) {
            return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockEnumSlabBase.temp, (IProperty)BlockEnumSlabBase.field_176554_a });
        }
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.prop, (IProperty)BlockEnumSlabBase.field_176554_a });
    }
    
    public T fromMeta(int meta) {
        if (meta >= this.values.length || meta < 0) {
            meta = 0;
        }
        return this.values[meta];
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.prop, (Comparable)this.fromMeta(meta & 0x7)).func_177226_a((IProperty)BlockEnumSlabBase.field_176554_a, (Comparable)(((meta & 0x8) > 0) ? BlockSlab.EnumBlockHalf.TOP : BlockSlab.EnumBlockHalf.BOTTOM));
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = ((BlockEnumBase.IEnumMeta)state.func_177229_b((IProperty)this.prop)).getMeta();
        meta |= ((state.func_177229_b((IProperty)BlockEnumSlabBase.field_176554_a) == BlockSlab.EnumBlockHalf.TOP) ? 8 : 0);
        return meta;
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((BlockEnumBase.IEnumMeta)state.func_177229_b((IProperty)this.prop)).getMeta();
    }
    
    public String func_150002_b(final int meta) {
        final IBlockState state = this.func_176203_a(meta);
        final String name = ((IStringSerializable)state.func_177229_b((IProperty)this.prop)).func_176610_l();
        return super.func_149739_a() + "." + name;
    }
    
    public abstract IBlockState getFullBlock(final IBlockState p0);
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final T type : this.values) {
            if (type.shouldDisplay()) {
                list.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
            }
        }
    }
    
    public boolean func_176552_j() {
        return false;
    }
    
    public IProperty<?> func_176551_l() {
        return (IProperty<?>)this.prop;
    }
    
    public Comparable<?> func_185674_a(final ItemStack stack) {
        return this.fromMeta(stack.func_77960_j());
    }
}
