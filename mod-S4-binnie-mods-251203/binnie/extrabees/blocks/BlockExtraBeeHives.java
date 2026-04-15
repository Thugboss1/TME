// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.blocks;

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
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nullable;
import forestry.apiculture.tiles.TileHive;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import binnie.core.util.TileUtil;
import forestry.api.apiculture.IHiveTile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import forestry.api.core.Tabs;
import binnie.extrabees.modules.ModuleCore;
import binnie.extrabees.blocks.type.EnumHiveType;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.Block;

public class BlockExtraBeeHives extends Block implements ITileEntityProvider
{
    public static final PropertyEnum<EnumHiveType> HIVE_TYPE;
    
    public BlockExtraBeeHives() {
        super(ModuleCore.materialBeehive);
        this.func_149715_a(0.2f);
        this.func_149711_c(1.0f);
        this.func_149675_a(true);
        this.setRegistryName("hive");
        this.setHarvestLevel("scoop", 0);
        this.func_149647_a(Tabs.tabApiculture);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> itemList) {
        for (int i = 0; i < EnumHiveType.values().length; ++i) {
            itemList.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumHiveType)state.func_177229_b((IProperty)BlockExtraBeeHives.HIVE_TYPE)).ordinal();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockExtraBeeHives.HIVE_TYPE, (Comparable)EnumHiveType.getHiveTypeForMeta(meta));
    }
    
    public void func_180649_a(final World world, final BlockPos pos, final EntityPlayer player) {
        super.func_180649_a(world, pos, player);
        TileUtil.actOnTile((IBlockAccess)world, pos, IHiveTile.class, tile -> tile.onAttack(world, pos, player));
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        final boolean canHarvest = this.canHarvestBlock((IBlockAccess)world, pos, player);
        TileUtil.actOnTile((IBlockAccess)world, pos, IHiveTile.class, tile -> tile.onBroken(world, pos, player, canHarvest));
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileHive();
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockExtraBeeHives.HIVE_TYPE });
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final Random random = (world instanceof World) ? ((World)world).field_73012_v : BlockExtraBeeHives.RANDOM;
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
                    final ItemStack princess = BeeManager.beeRoot.getMemberStack((IIndividual)bee, (ISpeciesType)EnumBeeType.PRINCESS);
                    drops.add((Object)princess);
                    break;
                }
            }
        }
        for (final IHiveDrop drop : hiveDrops) {
            if (random.nextDouble() < drop.getChance(world, pos, fortune)) {
                final IBee bee = drop.getBeeType(world, pos);
                final ItemStack drone = BeeManager.beeRoot.getMemberStack((IIndividual)bee, (ISpeciesType)EnumBeeType.DRONE);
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
    
    private static List<IHiveDrop> getDropsForHive(final int meta) {
        final EnumHiveType hive = EnumHiveType.getHiveTypeForMeta(meta);
        if (hive == null) {
            return Collections.emptyList();
        }
        return hive.getDrops();
    }
    
    static {
        HIVE_TYPE = PropertyEnum.func_177709_a("type", (Class)EnumHiveType.class);
    }
}
