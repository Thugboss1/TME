// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.farming;

import net.minecraft.tileentity.TileEntity;
import binnie.botany.tile.TileEntityFlower;
import forestry.core.owner.IOwnedTile;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Collections;
import forestry.api.farming.ICrop;
import java.util.Collection;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.Binnie;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import forestry.core.utils.BlockUtil;
import binnie.botany.modules.ModuleGardening;
import binnie.botany.api.gardening.EnumSoilType;
import binnie.botany.api.gardening.IBlockSoil;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import binnie.botany.api.gardening.IGardeningManager;
import binnie.botany.api.gardening.EnumFertiliserType;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import binnie.botany.core.BotanyCore;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import binnie.botany.api.gardening.EnumAcidity;
import binnie.botany.api.gardening.EnumMoisture;
import forestry.api.farming.IFarmable;
import java.util.List;

public class GardenLogic extends FarmLogic
{
    private final List<IFarmable> farmables;
    private final EnumMoisture moisture;
    @Nullable
    private final EnumAcidity acidity;
    private final boolean fertilised;
    private final String name;
    private NonNullList<ItemStack> produce;
    private ItemStack icon;
    
    public GardenLogic(final EnumMoisture moisture, @Nullable final EnumAcidity acidity, final boolean isManual, final boolean isFertilised, final ItemStack icon, final String name) {
        this.setManual(isManual);
        this.moisture = moisture;
        this.acidity = acidity;
        this.fertilised = isFertilised;
        this.icon = icon;
        this.name = name;
        this.produce = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        (this.farmables = new ArrayList<IFarmable>()).add((IFarmable)new FarmableFlower());
        this.farmables.add((IFarmable)new FarmableVanillaFlower());
    }
    
    public int getFertilizerConsumption() {
        return this.fertilised ? 8 : 2;
    }
    
    public int getWaterConsumption(final float hydrationModifier) {
        return (int)(this.moisture.ordinal() * 40 * hydrationModifier);
    }
    
    public boolean isAcceptedResource(final ItemStack itemstack) {
        final IGardeningManager gardening = BotanyCore.getGardening();
        return gardening.isSoil(itemstack.func_77973_b()) || itemstack.func_77973_b() == Item.func_150898_a((Block)Blocks.field_150354_m) || itemstack.func_77973_b() == Item.func_150898_a(Blocks.field_150346_d) || gardening.isFertiliser(EnumFertiliserType.ACID, itemstack) || gardening.isFertiliser(EnumFertiliserType.ALKALINE, itemstack);
    }
    
    public NonNullList<ItemStack> collect(final World world, final IFarmHousing farmHousing) {
        final NonNullList<ItemStack> products = this.produce;
        this.produce = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        return products;
    }
    
    public boolean cultivate(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        return this.maintainSoil(world, pos, direction, extent, farmHousing) || (!this.isManual() && this.maintainWater(world, pos, direction, extent, farmHousing)) || this.maintainCrops(world, pos.func_177984_a(), direction, extent, farmHousing);
    }
    
    private boolean isWaste(final ItemStack stack) {
        return stack.func_77973_b() == Item.func_150898_a(Blocks.field_150346_d);
    }
    
    private boolean maintainSoil(final World world, final BlockPos pos, final FarmDirection direction, final int extent, final IFarmHousing housing) {
        final IGardeningManager gardening = BotanyCore.getGardening();
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = pos.func_177967_a(direction.getFacing(), i);
            if (this.fertilised && gardening.isSoil(this.getBlock(world, position))) {
                final IBlockSoil soil = (IBlockSoil)this.getBlock(world, position);
                if (soil.fertilise(world, position, EnumSoilType.FLOWERBED)) {
                    continue;
                }
            }
            if (this.getBlock(world, position.func_177984_a()) == ModuleGardening.plant) {
                world.func_175698_g(position.func_177984_a());
            }
            else {
                if (this.acidity != null && gardening.isSoil(this.getBlock(world, position))) {
                    final IBlockSoil soil = (IBlockSoil)this.getBlock(world, position);
                    final EnumAcidity pH = soil.getPH(world, position);
                    if (pH.ordinal() < this.acidity.ordinal()) {
                        final ItemStack stack = this.getAvailableFertiliser(housing, EnumFertiliserType.ALKALINE);
                        if (!stack.func_190926_b() && soil.setPH(world, position, EnumAcidity.values()[pH.ordinal() + 1])) {
                            final NonNullList<ItemStack> resources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                            resources.add((Object)stack);
                            housing.getFarmInventory().removeResources((NonNullList)resources);
                            continue;
                        }
                    }
                    if (pH.ordinal() > this.acidity.ordinal()) {
                        final ItemStack stack = this.getAvailableFertiliser(housing, EnumFertiliserType.ACID);
                        if (!stack.func_190926_b() && soil.setPH(world, position, EnumAcidity.values()[pH.ordinal() - 1])) {
                            final NonNullList<ItemStack> resources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                            resources.add((Object)stack);
                            housing.getFarmInventory().removeResources((NonNullList)resources);
                            continue;
                        }
                    }
                }
                if (!this.isAirBlock(world, position) && !BlockUtil.isReplaceableBlock(this.getBlockState(world, position), world, position)) {
                    final ItemStack block = this.getAsItemStack(world, position);
                    final ItemStack loam = this.getAvailableLoam(housing);
                    if (this.isWaste(block) && !loam.func_190926_b()) {
                        final IBlockState blockState = Block.func_149634_a(block.func_77973_b()).func_176203_a(block.func_77952_i());
                        Blocks.field_150346_d.getDrops((NonNullList)this.produce, (IBlockAccess)world, position, blockState, 0);
                        this.setBlock(world, position, Blocks.field_150350_a, 0);
                        return this.trySetSoil(world, position, loam, housing);
                    }
                }
                else if (!this.isManual() && !this.isWaterBlock(world, position)) {
                    if (i % 2 == 0) {
                        return this.trySetSoil(world, position, housing);
                    }
                    FarmDirection cclock = FarmDirection.EAST;
                    if (direction == FarmDirection.EAST) {
                        cclock = FarmDirection.SOUTH;
                    }
                    else if (direction == FarmDirection.SOUTH) {
                        cclock = FarmDirection.EAST;
                    }
                    else if (direction == FarmDirection.WEST) {
                        cclock = FarmDirection.SOUTH;
                    }
                    final BlockPos previous = position.func_177972_a(cclock.getFacing());
                    final ItemStack soil2 = this.getAsItemStack(world, previous);
                    if (!gardening.isSoil(soil2.func_77973_b())) {
                        this.trySetSoil(world, position, housing);
                    }
                }
            }
        }
        return false;
    }
    
    private boolean maintainWater(final World world, final BlockPos pos, final FarmDirection direction, final int extent, final IFarmHousing housing) {
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = pos.func_177967_a(direction.getFacing(), i);
            if (this.isAirBlock(world, position) || BlockUtil.isReplaceableBlock(this.getBlockState(world, position), world, position)) {
                if (!this.isWaterBlock(world, position)) {
                    boolean isEnclosed = true;
                    if (world.func_175623_d(position.func_177974_f())) {
                        isEnclosed = false;
                    }
                    else if (world.func_175623_d(position.func_177976_e())) {
                        isEnclosed = false;
                    }
                    else if (world.func_175623_d(position.func_177968_d())) {
                        isEnclosed = false;
                    }
                    else if (world.func_175623_d(position.func_177978_c())) {
                        isEnclosed = false;
                    }
                    isEnclosed = (isEnclosed || this.moisture != EnumMoisture.DAMP);
                    if (isEnclosed) {
                        return this.trySetWater(world, position, housing);
                    }
                }
            }
        }
        return false;
    }
    
    private ItemStack getAvailableLoam(final IFarmHousing housing) {
        EnumMoisture[] moistures;
        if (this.moisture == EnumMoisture.DAMP) {
            moistures = new EnumMoisture[] { EnumMoisture.DAMP, EnumMoisture.NORMAL, EnumMoisture.DRY };
        }
        else if (this.moisture == EnumMoisture.DRY) {
            moistures = new EnumMoisture[] { EnumMoisture.DRY, EnumMoisture.DAMP, EnumMoisture.DRY };
        }
        else {
            moistures = new EnumMoisture[] { EnumMoisture.DRY, EnumMoisture.NORMAL, EnumMoisture.DAMP };
        }
        final EnumAcidity[] acidities = { EnumAcidity.NEUTRAL, EnumAcidity.ACID, EnumAcidity.ALKALINE };
        for (final EnumMoisture moist : moistures) {
            for (final EnumAcidity acid : acidities) {
                for (final Block type : new Block[] { ModuleGardening.flowerbed, ModuleGardening.loam, ModuleGardening.soil }) {
                    final int meta = acid.ordinal() * 3 + moist.ordinal();
                    final NonNullList<ItemStack> resources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    final ItemStack resourceStack = new ItemStack(type, 1, meta);
                    resources.add((Object)resourceStack);
                    if (housing.getFarmInventory().hasResources((NonNullList)resources)) {
                        return resourceStack;
                    }
                }
            }
        }
        final NonNullList<ItemStack> resources2 = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final ItemStack resourceStack2 = new ItemStack(Blocks.field_150346_d);
        resources2.add((Object)resourceStack2);
        if (housing.getFarmInventory().hasResources((NonNullList)resources2)) {
            return new ItemStack(Blocks.field_150346_d);
        }
        return ItemStack.field_190927_a;
    }
    
    private boolean trySetSoil(final World world, final BlockPos position, final IFarmHousing housing) {
        return this.trySetSoil(world, position, this.getAvailableLoam(housing), housing);
    }
    
    private boolean trySetSoil(final World world, final BlockPos position, ItemStack loam, final IFarmHousing housing) {
        final ItemStack copy = loam;
        if (loam.func_190926_b()) {
            return false;
        }
        if (loam.func_77973_b() == Item.func_150898_a(Blocks.field_150346_d)) {
            loam = new ItemStack((Block)ModuleGardening.soil, 1, 4);
        }
        this.setBlock(world, position, ((ItemBlock)loam.func_77973_b()).func_179223_d(), loam.func_77952_i());
        final NonNullList<ItemStack> resources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        resources.add((Object)copy);
        housing.getFarmInventory().removeResources((NonNullList)resources);
        return true;
    }
    
    private boolean trySetWater(final World world, final BlockPos position, final IFarmHousing housing) {
        final FluidStack water = Binnie.LIQUID.getFluidStack("water", 1000);
        if (this.moisture == EnumMoisture.DAMP) {
            if (water == null || !housing.hasLiquid(water)) {
                return false;
            }
            this.setBlock(world, position, (Block)Blocks.field_150355_j, 0);
            housing.removeLiquid(water);
            return true;
        }
        else {
            if (this.moisture != EnumMoisture.DRY) {
                return this.trySetSoil(world, position, housing);
            }
            final ItemStack sand = new ItemStack((Block)Blocks.field_150354_m, 1);
            final NonNullList<ItemStack> resources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            resources.add((Object)sand);
            if (!housing.getFarmInventory().hasResources((NonNullList)resources)) {
                return false;
            }
            this.setBlock(world, position, (Block)Blocks.field_150354_m, 0);
            housing.getFarmInventory().removeResources((NonNullList)resources);
            return true;
        }
    }
    
    public void setIcon(final ItemStack icon) {
        this.icon = icon;
    }
    
    public boolean isAcceptedGermling(final ItemStack itemstack) {
        for (final IFarmable farmable : this.farmables) {
            if (farmable.isGermling(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    public Collection<ICrop> harvest(final World world, final BlockPos pos, final FarmDirection direction, final int extent) {
        if (this.isManual()) {
            return (Collection<ICrop>)Collections.emptyList();
        }
        return this.farmables.stream().map(farmable -> farmable.getCropAt(world, pos.func_177984_a(), world.func_180495_p(pos.func_177984_a()))).filter(Objects::nonNull).collect((Collector<? super Object, ?, Collection<ICrop>>)Collectors.toList());
    }
    
    public String getName() {
        return this.name;
    }
    
    public ItemStack getIconItemStack() {
        return this.icon;
    }
    
    protected boolean maintainCrops(final World world, final BlockPos pos, final FarmDirection direction, final int extent, final IFarmHousing housing) {
        final IGardeningManager gardening = BotanyCore.getGardening();
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = pos.func_177967_a(direction.getFacing(), i);
            if (this.isAirBlock(world, position) || BlockUtil.isReplaceableBlock(this.getBlockState(world, position), world, position)) {
                final ItemStack below = this.getAsItemStack(world, position.func_177977_b());
                if (gardening.isSoil(below.func_77973_b())) {
                    return this.trySetCrop(world, position, direction, housing);
                }
            }
        }
        return false;
    }
    
    private boolean trySetCrop(final World world, final BlockPos position, final FarmDirection direction, final IFarmHousing housing) {
        for (final IFarmable farmable : this.farmables) {
            if (!housing.plantGermling(farmable, world, position, direction)) {
                continue;
            }
            if (housing instanceof IOwnedTile) {
                final TileEntity tile = world.func_175625_s(position);
                if (tile instanceof TileEntityFlower) {
                    final TileEntityFlower flower = (TileEntityFlower)tile;
                    final IOwnedTile owned = (IOwnedTile)housing;
                    flower.setOwner(owned.getOwnerHandler().getOwner());
                }
            }
            return true;
        }
        return false;
    }
    
    public ItemStack getAvailableFertiliser(final IFarmHousing housing, final EnumFertiliserType type) {
        for (final ItemStack stack : BotanyCore.getGardening().getFertilisers(type)) {
            if (!stack.func_190926_b()) {
                final NonNullList<ItemStack> resources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                resources.add((Object)stack);
                if (housing.getFarmInventory().hasResources((NonNullList)resources)) {
                    return stack;
                }
                continue;
            }
        }
        return ItemStack.field_190927_a;
    }
}
