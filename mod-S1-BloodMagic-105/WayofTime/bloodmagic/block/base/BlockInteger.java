// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block.base;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.Block;

public class BlockInteger extends Block
{
    private final int maxMeta;
    private final PropertyInteger property;
    private final BlockStateContainer realStateContainer;
    
    public BlockInteger(final Material material, final int maxMeta, final String propName) {
        super(material);
        this.maxMeta = maxMeta;
        this.property = PropertyInteger.func_177719_a(propName, 0, maxMeta);
        this.realStateContainer = this.createStateContainer();
        this.func_180632_j(this.func_176194_O().func_177621_b());
    }
    
    public BlockInteger(final Material material, final int maxMeta) {
        this(material, maxMeta, "meta");
    }
    
    protected final BlockStateContainer func_180661_e() {
        return new BlockStateContainer.Builder((Block)this).build();
    }
    
    public final BlockStateContainer func_176194_O() {
        return this.realStateContainer;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.property, (Comparable)meta);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)this.property);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> subBlocks) {
        for (int i = 0; i < this.maxMeta; ++i) {
            subBlocks.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    protected BlockStateContainer createStateContainer() {
        return new BlockStateContainer.Builder((Block)this).add(new IProperty[] { (IProperty)this.property }).build();
    }
    
    public int getMaxMeta() {
        return this.maxMeta;
    }
    
    public PropertyInteger getProperty() {
        return this.property;
    }
    
    public BlockStateContainer getRealStateContainer() {
        return this.realStateContainer;
    }
}
