// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.BlockWall;
import net.minecraft.util.IStringSerializable;

public class BlockEnumWallBase<T extends Enum<T> & IStringSerializable & BlockEnumBase.IEnumMeta> extends BlockWall implements IBlockEnum<T>
{
    private PropertyEnum<T> prop;
    private T[] values;
    private static PropertyEnum<?> temp;
    
    public BlockEnumWallBase(final Material material, final PropertyEnum<T> prop) {
        super((Block)setTemp(material, prop));
        this.prop = prop;
        this.values = prop.func_177699_b().getEnumConstants();
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockEnumWallBase.field_176256_a, (Comparable)false).func_177226_a((IProperty)BlockEnumWallBase.field_176254_b, (Comparable)false).func_177226_a((IProperty)BlockEnumWallBase.field_176257_M, (Comparable)false).func_177226_a((IProperty)BlockEnumWallBase.field_176258_N, (Comparable)false).func_177226_a((IProperty)BlockEnumWallBase.field_176259_O, (Comparable)false));
    }
    
    private static BlockMaterial setTemp(final Material material, final PropertyEnum<?> prop) {
        BlockEnumWallBase.temp = prop;
        return new BlockMaterial(material);
    }
    
    public PropertyEnum<T> getMappingProperty() {
        return this.prop;
    }
    
    protected BlockStateContainer func_180661_e() {
        if (this.prop == null) {
            return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockEnumWallBase.temp, (IProperty)BlockEnumWallBase.field_176256_a, (IProperty)BlockEnumWallBase.field_176254_b, (IProperty)BlockEnumWallBase.field_176257_M, (IProperty)BlockEnumWallBase.field_176259_O, (IProperty)BlockEnumWallBase.field_176258_N, (IProperty)BlockEnumWallBase.field_176255_P });
        }
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.prop, (IProperty)BlockEnumWallBase.field_176256_a, (IProperty)BlockEnumWallBase.field_176254_b, (IProperty)BlockEnumWallBase.field_176257_M, (IProperty)BlockEnumWallBase.field_176259_O, (IProperty)BlockEnumWallBase.field_176258_N, (IProperty)BlockEnumWallBase.field_176255_P });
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
        return ((BlockEnumBase.IEnumMeta)state.func_177229_b((IProperty)this.prop)).getMeta();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((BlockEnumBase.IEnumMeta)state.func_177229_b((IProperty)this.prop)).getMeta();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final T type : this.values) {
            if (type.shouldDisplay()) {
                list.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
            }
        }
    }
    
    public boolean canPlaceTorchOnTop(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    private static class BlockMaterial extends Block
    {
        public BlockMaterial(final Material material) {
            super(material);
        }
    }
}
