// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.world.IBlockAccess;
import mekanism.api.EnumColor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import mekanism.common.block.states.BlockStatePlastic;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockPlastic extends Block
{
    public static final Material PLASTIC;
    public BlockStatePlastic.PlasticBlockType type;
    
    public BlockPlastic(final BlockStatePlastic.PlasticBlockType blockType) {
        super(BlockPlastic.PLASTIC);
        this.type = blockType;
        this.func_149711_c((this.type == BlockStatePlastic.PlasticBlockType.REINFORCED) ? 50.0f : 5.0f);
        this.func_149752_b((this.type == BlockStatePlastic.PlasticBlockType.REINFORCED) ? 2000.0f : 10.0f);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
        if (this.type == BlockStatePlastic.PlasticBlockType.SLICK) {
            this.field_149765_K = 0.98f;
        }
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStatePlastic(this);
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockStatePlastic.colorProperty, (Comparable)EnumDyeColor.func_176766_a(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumDyeColor)state.func_177229_b((IProperty)BlockStatePlastic.colorProperty)).func_176767_b();
    }
    
    public void func_176199_a(final World worldIn, final BlockPos pos, final Entity entityIn) {
        if (this.type == BlockStatePlastic.PlasticBlockType.ROAD) {
            final double boost = 1.6;
            final double a = Math.atan2(entityIn.field_70159_w, entityIn.field_70179_y);
            entityIn.field_70159_w += Math.sin(a) * boost * this.field_149765_K;
            entityIn.field_70179_y += Math.cos(a) * boost * this.field_149765_K;
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs creativetabs, final NonNullList<ItemStack> list) {
        for (int i = 0; i < EnumColor.DYES.length; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (this.type == BlockStatePlastic.PlasticBlockType.GLOW) {
            return 10;
        }
        return 0;
    }
    
    static {
        PLASTIC = new Material(MapColor.field_151667_k);
    }
}
