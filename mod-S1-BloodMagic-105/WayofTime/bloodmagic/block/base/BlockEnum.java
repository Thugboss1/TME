// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.base;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import WayofTime.bloodmagic.item.block.base.ItemBlockEnum;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.block.IBMBlock;
import net.minecraft.block.Block;
import net.minecraft.util.IStringSerializable;

public class BlockEnum<E extends Enum<E> & IStringSerializable> extends Block implements IBMBlock, IVariantProvider
{
    private final E[] types;
    private final PropertyEnum<E> property;
    private final BlockStateContainer realStateContainer;
    
    public BlockEnum(final Material material, final Class<E> enumClass, final String propName) {
        super(material);
        this.types = enumClass.getEnumConstants();
        this.property = (PropertyEnum<E>)PropertyEnum.func_177709_a(propName, (Class)enumClass);
        this.realStateContainer = this.createStateContainer();
        this.func_180632_j(this.func_176194_O().func_177621_b());
    }
    
    public BlockEnum(final Material material, final Class<E> enumClass) {
        this(material, enumClass, "type");
    }
    
    protected final BlockStateContainer func_180661_e() {
        return new BlockStateContainer.Builder((Block)this).build();
    }
    
    public final BlockStateContainer func_176194_O() {
        return this.realStateContainer;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.property, (Comparable)this.types[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((Enum)state.func_177229_b((IProperty)this.property)).ordinal();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> subBlocks) {
        for (final E type : this.types) {
            subBlocks.add((Object)new ItemStack((Block)this, 1, type.ordinal()));
        }
    }
    
    protected BlockStateContainer createStateContainer() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)this.property }).build();
    }
    
    public ItemBlock getItem() {
        return new ItemBlockEnum<Object>(this);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        if (this.getItem() == null) {
            return;
        }
        for (int i = 0; i < this.types.length; ++i) {
            variants.put(i, (Object)(this.getProperty().func_177701_a() + "=" + this.types[i].name()));
        }
    }
    
    public E[] getTypes() {
        return this.types;
    }
    
    public PropertyEnum<E> getProperty() {
        return this.property;
    }
    
    public BlockStateContainer getRealStateContainer() {
        return this.realStateContainer;
    }
}
