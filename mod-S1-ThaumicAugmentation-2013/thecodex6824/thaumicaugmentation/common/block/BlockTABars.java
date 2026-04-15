// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemMultiTexture;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import net.minecraft.block.Block;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import thecodex6824.thaumicaugmentation.api.block.property.ITABarsType;
import net.minecraft.block.BlockPane;

public class BlockTABars extends BlockPane implements ITABarsType, IModelProvider<Block>, IItemBlockProvider
{
    public BlockTABars() {
        super(Material.field_151573_f, true);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.setHarvestLevel("pickaxe", 0);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)ITABarsType.BARS_TYPE, (Comparable)BarsType.BARS_ANCIENT));
    }
    
    public ItemBlock createItemBlock() {
        return (ItemBlock)new ItemMultiTexture((Block)this, (Block)null, (String[])ITABarsType.BARS_TYPE.func_177700_c().stream().map((Function<? super Object, ?>)ITABarsType.BARS_TYPE::func_177702_a).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()).toArray(new String[ITABarsType.BARS_TYPE.func_177700_c().size()]));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockTABars.field_176241_b, (IProperty)BlockTABars.field_176242_M, (IProperty)BlockTABars.field_176244_O, (IProperty)BlockTABars.field_176243_N, (IProperty)ITABarsType.BARS_TYPE });
    }
    
    public Material func_149688_o(final IBlockState state) {
        return ((BarsType)state.func_177229_b((IProperty)ITABarsType.BARS_TYPE)).getMaterial();
    }
    
    public SoundType getSoundType(final IBlockState state, final World world, final BlockPos pos, @Nullable final Entity entity) {
        return ((BarsType)state.func_177229_b((IProperty)ITABarsType.BARS_TYPE)).getSoundType();
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BarsType)state.func_177229_b((IProperty)ITABarsType.BARS_TYPE)).getMeta();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)ITABarsType.BARS_TYPE, (Comparable)BarsType.fromMeta(meta));
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((BarsType)state.func_177229_b((IProperty)ITABarsType.BARS_TYPE)).getMeta();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            for (final BarsType type : BarsType.values()) {
                items.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        for (final BarsType type : BarsType.values()) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), type.getMeta(), new ModelResourceLocation("thaumicaugmentation:" + type.func_176610_l(), "inventory"));
        }
    }
}
