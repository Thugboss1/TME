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
import net.minecraft.creativetab.CreativeTabs;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.block.SoundType;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.world.storage.loot.LootTable;
import java.util.Collection;
import net.minecraft.world.storage.loot.LootContext;
import thecodex6824.thaumicaugmentation.api.TALootTables;
import net.minecraft.world.WorldServer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import net.minecraft.item.ItemMultiTexture;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import thecodex6824.thaumicaugmentation.common.block.trait.IItemBlockProvider;
import thecodex6824.thaumicaugmentation.api.block.property.IUrnType;
import thecodex6824.thaumicaugmentation.common.block.prefab.BlockTABase;

public class BlockTAUrn extends BlockTABase implements IUrnType, IItemBlockProvider
{
    protected static final AxisAlignedBB BOUNDING_BOX;
    
    public BlockTAUrn() {
        super(Material.field_151576_e);
        this.func_149711_c(0.25f);
        this.func_149752_b(3.0f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)IUrnType.URN_TYPE, (Comparable)UrnType.URN_COMMON));
    }
    
    @Override
    public ItemBlock createItemBlock() {
        return (ItemBlock)new ItemMultiTexture((Block)this, (Block)null, (String[])IUrnType.URN_TYPE.func_177700_c().stream().map((Function<? super Object, ?>)IUrnType.URN_TYPE::func_177702_a).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()).toArray(new String[IUrnType.URN_TYPE.func_177700_c().size()]));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)IUrnType.URN_TYPE });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((UrnType)state.func_177229_b((IProperty)IUrnType.URN_TYPE)).getMeta();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)IUrnType.URN_TYPE, (Comparable)UrnType.fromMeta(meta));
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((UrnType)state.func_177229_b((IProperty)IUrnType.URN_TYPE)).getMeta();
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149637_q(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockTAUrn.BOUNDING_BOX;
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return true;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        if (world instanceof WorldServer) {
            LootTable table = null;
            switch ((UrnType)state.func_177229_b((IProperty)IUrnType.URN_TYPE)) {
                case URN_COMMON: {
                    table = ((WorldServer)world).func_184146_ak().func_186521_a(TALootTables.LOOT_COMMON);
                    break;
                }
                case URN_UNCOMMON: {
                    table = ((WorldServer)world).func_184146_ak().func_186521_a(TALootTables.LOOT_UNCOMMON);
                    break;
                }
                case URN_RARE: {
                    table = ((WorldServer)world).func_184146_ak().func_186521_a(TALootTables.LOOT_RARE);
                    break;
                }
                default: {
                    return;
                }
            }
            final LootContext context = new LootContext.Builder((WorldServer)world).func_186471_a();
            drops.addAll((Collection)table.func_186462_a(((WorldServer)world).field_73012_v, context));
        }
    }
    
    public SoundType getSoundType(final IBlockState state, final World world, final BlockPos pos, @Nullable final Entity entity) {
        return SoundsTC.URN;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == TAItems.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            for (final UrnType type : UrnType.values()) {
                items.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        for (final UrnType type : UrnType.values()) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), type.getMeta(), new ModelResourceLocation(this.getRegistryName().func_110624_b() + ":" + type.func_176610_l(), "inventory"));
        }
    }
    
    static {
        BOUNDING_BOX = new AxisAlignedBB(0.125, 0.0625, 0.125, 0.875, 0.8125, 0.875);
    }
}
