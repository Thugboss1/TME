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
import java.util.Random;
import thecodex6824.thaumicaugmentation.common.util.BitUtil;
import net.minecraft.block.material.MapColor;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import net.minecraft.item.ItemMultiTexture;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockTAStone extends BlockTABase implements ITAStoneType, IItemBlockProvider
{
    public BlockTAStone() {
        super(Material.field_151576_e);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)StoneType.STONE_VOID));
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149675_a(true);
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return (ItemBlock)new ItemMultiTexture((Block)this, (Block)null, (String[])ITAStoneType.STONE_TYPE.func_177700_c().stream().map((Function<? super Object, ?>)ITAStoneType.STONE_TYPE::func_177702_a).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()).toArray(new String[ITAStoneType.STONE_TYPE.func_177700_c().size()]));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)ITAStoneType.STONE_TYPE });
    }
    
    public Material func_149688_o(final IBlockState state) {
        return ((StoneType)state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE)).getMaterial();
    }
    
    public SoundType getSoundType(final IBlockState state, final World world, final BlockPos pos, @Nullable final Entity entity) {
        return ((StoneType)state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE)).getSoundType();
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return ((StoneType)state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE)).getMapColor();
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ((StoneType)state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE)).getLightLevel();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)StoneType.fromMeta(BitUtil.getBits(meta, 0, 4)));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((StoneType)state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE)).getMeta();
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((StoneType)state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE)).getMeta();
    }
    
    public void func_180645_a(final World world, final BlockPos pos, final IBlockState state, final Random random) {
        ((StoneType)state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE)).randomTick(world, pos, state, random);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            for (final StoneType type : StoneType.values()) {
                items.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        for (final StoneType type : StoneType.values()) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), type.getMeta(), new ModelResourceLocation(this.getRegistryName().func_110624_b() + ":" + type.func_176610_l(), "inventory"));
        }
    }
}
