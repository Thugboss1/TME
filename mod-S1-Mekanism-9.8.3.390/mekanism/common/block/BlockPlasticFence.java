// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import mekanism.api.EnumColor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import mekanism.common.block.states.BlockStatePlastic;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.BlockFence;

public class BlockPlasticFence extends BlockFence
{
    public BlockPlasticFence() {
        super(BlockPlastic.PLASTIC, BlockPlastic.PLASTIC.func_151565_r());
        this.func_149711_c(5.0f);
        this.func_149752_b(10.0f);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockPlasticFence.field_176526_a, (IProperty)BlockPlasticFence.field_176525_b, (IProperty)BlockPlasticFence.field_176528_N, (IProperty)BlockPlasticFence.field_176527_M, (IProperty)BlockStatePlastic.colorProperty });
    }
    
    @Nonnull
    @Deprecated
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockStatePlastic.colorProperty, (Comparable)EnumDyeColor.func_176766_a(meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumDyeColor)state.func_177229_b((IProperty)BlockStatePlastic.colorProperty)).func_176767_b();
    }
    
    public void func_149666_a(final CreativeTabs creativetabs, final NonNullList<ItemStack> list) {
        for (int i = 0; i < EnumColor.DYES.length; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public static class PlasticFenceStateMapper extends StateMapperBase
    {
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            String properties = "east=" + state.func_177229_b((IProperty)BlockFence.field_176525_b) + ",";
            properties = properties + "north=" + state.func_177229_b((IProperty)BlockFence.field_176526_a) + ",";
            properties = properties + "south=" + state.func_177229_b((IProperty)BlockFence.field_176527_M) + ",";
            properties = properties + "west=" + state.func_177229_b((IProperty)BlockFence.field_176528_N);
            final ResourceLocation baseLocation = new ResourceLocation("mekanism", "PlasticFence");
            return new ModelResourceLocation(baseLocation, properties);
        }
    }
}
