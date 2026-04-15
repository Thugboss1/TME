// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nullable;
import forestry.apiculture.ModuleApiculture;
import forestry.api.apiculture.IBee;
import java.util.Iterator;
import java.util.Random;
import java.util.Collection;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IHiveDrop;
import java.util.List;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.apiculture.IHiveTile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import forestry.apiculture.tiles.TileHive;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import forestry.api.core.Tabs;
import net.minecraft.block.material.Material;
import forestry.apiculture.MaterialBeehive;
import forestry.api.apiculture.hives.IHiveRegistry;
import net.minecraft.block.properties.PropertyEnum;
import forestry.core.blocks.IBlockWithMeta;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.BlockContainer;

public class BlockBeeHives extends BlockContainer implements IItemModelRegister, IBlockWithMeta
{
    private static final PropertyEnum<IHiveRegistry.HiveType> HIVE_TYPES;
    
    public BlockBeeHives() {
        super((Material)new MaterialBeehive(true));
        this.func_149715_a(0.4f);
        this.func_149711_c(2.5f);
        this.func_149647_a(Tabs.tabApiculture);
        this.setHarvestLevel("scoop", 0);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBeeHives.HIVE_TYPES, (Comparable)IHiveRegistry.HiveType.FOREST));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBeeHives.HIVE_TYPES });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((IHiveRegistry.HiveType)state.func_177229_b((IProperty)BlockBeeHives.HIVE_TYPES)).getMeta();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBeeHives.HIVE_TYPES, (Comparable)IHiveRegistry.HiveType.VALUES[meta]);
    }
    
    public IBlockState getStateForType(final IHiveRegistry.HiveType type) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBeeHives.HIVE_TYPES, (Comparable)type);
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        return new TileHive();
    }
    
    public void func_180649_a(final World world, final BlockPos pos, final EntityPlayer player) {
        super.func_180649_a(world, pos, player);
        TileUtil.actOnTile((IBlockAccess)world, pos, IHiveTile.class, tile -> tile.onAttack(world, pos, player));
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        final boolean canHarvest = this.canHarvestBlock((IBlockAccess)world, pos, player);
        TileUtil.actOnTile((IBlockAccess)world, pos, IHiveTile.class, tile -> tile.onBroken(world, pos, player, canHarvest));
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final Random random = (world instanceof World) ? ((World)world).field_73012_v : BlockBeeHives.RANDOM;
        final List<IHiveDrop> hiveDrops = getDropsForHive(this.func_176201_c(state));
        Collections.shuffle(hiveDrops);
        int tries = 0;
        for (boolean hasPrincess = false; tries <= 10 && !hasPrincess; hasPrincess = true) {
            ++tries;
            for (final IHiveDrop drop : hiveDrops) {
                if (random.nextDouble() < drop.getChance(world, pos, fortune)) {
                    final IBee bee = drop.getBeeType(world, pos);
                    if (random.nextFloat() < drop.getIgnobleChance(world, pos, fortune)) {
                        bee.setIsNatural(false);
                    }
                    final ItemStack princess = BeeManager.beeRoot.getMemberStack(bee, EnumBeeType.PRINCESS);
                    drops.add((Object)princess);
                    break;
                }
            }
        }
        for (final IHiveDrop drop : hiveDrops) {
            if (random.nextDouble() < drop.getChance(world, pos, fortune)) {
                final IBee bee = drop.getBeeType(world, pos);
                final ItemStack drone = BeeManager.beeRoot.getMemberStack(bee, EnumBeeType.DRONE);
                drops.add((Object)drone);
                break;
            }
        }
        for (final IHiveDrop drop : hiveDrops) {
            if (random.nextDouble() < drop.getChance(world, pos, fortune)) {
                drops.addAll((Collection)drop.getExtraItems(world, pos, fortune));
                break;
            }
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    private static List<IHiveDrop> getDropsForHive(final int meta) {
        final String hiveName = getHiveNameForMeta(meta);
        if (hiveName == null || hiveName.equals(IHiveRegistry.HiveType.SWARM.getHiveUid())) {
            return Collections.emptyList();
        }
        return ModuleApiculture.getHiveRegistry().getDrops(hiveName);
    }
    
    @Nullable
    private static String getHiveNameForMeta(final int meta) {
        if (meta < 0 || meta >= IHiveRegistry.HiveType.VALUES.length) {
            return null;
        }
        return IHiveRegistry.HiveType.VALUES[meta].getHiveUid();
    }
    
    public static IHiveRegistry.HiveType getHiveType(final IBlockState state) {
        return (IHiveRegistry.HiveType)state.func_177229_b((IProperty)BlockBeeHives.HIVE_TYPES);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final IBlockState blockState : this.func_176194_O().func_177619_a()) {
            if (getHiveType(blockState) != IHiveRegistry.HiveType.SWARM) {
                final int meta = this.func_176201_c(blockState);
                list.add((Object)new ItemStack((Block)this, 1, meta));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final IHiveRegistry.HiveType hiveType : IHiveRegistry.HiveType.VALUES) {
            manager.registerItemModel(item, hiveType.getMeta(), "beehives/" + hiveType.func_176610_l());
        }
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public String getNameFromMeta(final int meta) {
        return IHiveRegistry.HiveType.VALUES[meta].func_176610_l();
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 5;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return true;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 5;
    }
    
    static {
        HIVE_TYPES = PropertyEnum.func_177709_a("hive", (Class)IHiveRegistry.HiveType.class);
    }
}
