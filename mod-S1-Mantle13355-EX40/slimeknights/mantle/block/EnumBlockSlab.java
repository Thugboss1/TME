// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.block;

import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.BlockSlab;
import net.minecraft.util.IStringSerializable;

public abstract class EnumBlockSlab<E extends Enum<E> & EnumBlock.IEnumMeta & IStringSerializable> extends BlockSlab
{
    public final PropertyEnum<E> prop;
    private final E[] values;
    private static PropertyEnum<?> tmp;
    
    public EnumBlockSlab(final Material material, final PropertyEnum<E> prop, final Class<E> clazz) {
        super(preInit(material, prop));
        this.prop = prop;
        this.values = clazz.getEnumConstants();
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM));
        this.field_149783_u = true;
    }
    
    private static Material preInit(final Material material, final PropertyEnum<?> property) {
        EnumBlockSlab.tmp = property;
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
            return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)EnumBlockSlab.field_176554_a, (IProperty)EnumBlockSlab.tmp });
        }
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)EnumBlockSlab.field_176554_a, (IProperty)this.prop });
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.prop, (Comparable)this.fromMeta(meta & 0x7)).func_177226_a((IProperty)EnumBlockSlab.field_176554_a, (Comparable)(((meta & 0x8) == 0x0) ? BlockSlab.EnumBlockHalf.BOTTOM : BlockSlab.EnumBlockHalf.TOP));
    }
    
    public int func_176201_c(final IBlockState state) {
        int i = 0;
        i |= ((EnumBlock.IEnumMeta)state.func_177229_b((IProperty)this.prop)).getMeta();
        if (state.func_177229_b((IProperty)EnumBlockSlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP) {
            i |= 0x8;
        }
        return i;
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((EnumBlock.IEnumMeta)state.func_177229_b((IProperty)this.prop)).getMeta();
    }
    
    protected E fromMeta(int meta) {
        if (meta < 0 || meta >= this.values.length) {
            meta = 0;
        }
        return this.values[meta];
    }
    
    @Nonnull
    public IProperty<E> func_176551_l() {
        return (IProperty<E>)this.prop;
    }
    
    @Nonnull
    public Comparable<?> func_185674_a(@Nonnull final ItemStack stack) {
        return this.fromMeta(stack.func_77952_i() & 0x7);
    }
    
    @Nonnull
    public String func_150002_b(final int meta) {
        return super.func_149739_a() + "." + this.fromMeta(meta & 0x7).func_176610_l();
    }
    
    public abstract IBlockState getFullBlock(final IBlockState p0);
    
    public boolean func_176552_j() {
        return false;
    }
}
