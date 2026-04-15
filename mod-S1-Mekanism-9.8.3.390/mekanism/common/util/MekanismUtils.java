// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import java.util.HashMap;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nullable;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import com.mojang.authlib.GameProfile;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.common.UsernameCache;
import mekanism.api.IMekWrench;
import java.util.Iterator;
import mekanism.api.Chunk3D;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.Gas;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collections;
import net.minecraft.client.gui.FontRenderer;
import ic2.api.energy.EnergyNet;
import mekanism.common.integration.tesla.TeslaIntegration;
import mekanism.common.integration.ic2.IC2Integration;
import mekanism.common.integration.redstoneflux.RFIntegration;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import mekanism.common.base.IRedstoneControl;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import mekanism.common.Mekanism;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fluids.IFluidBlock;
import mekanism.common.MekanismFluids;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.world.EnumSkyBlock;
import mekanism.common.tile.TileEntityAdvancedBoundingBlock;
import mekanism.common.tile.TileEntityBoundingBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import mekanism.api.Coord4D;
import net.minecraft.world.World;
import mekanism.common.config.MekanismConfig;
import mekanism.common.Upgrade;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.tile.component.SideConfig;
import mekanism.common.SideData;
import java.util.ArrayList;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.base.ISideConfiguration;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.base.IActiveState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.base.IFactory;
import mekanism.common.tier.FactoryTier;
import mekanism.common.item.ItemBlockTransmitter;
import mekanism.common.tier.BaseTier;
import mekanism.common.block.states.BlockStateTransmitter;
import mekanism.common.MekanismBlocks;
import mekanism.common.item.ItemBlockGasTank;
import net.minecraft.item.ItemStack;
import mekanism.common.tier.GasTankTier;
import java.util.UUID;
import java.util.List;
import java.util.Map;
import net.minecraft.util.EnumFacing;

public final class MekanismUtils
{
    public static final EnumFacing[] SIDE_DIRS;
    public static final Map<String, Class<?>> classesFound;
    private static final List<UUID> warnedFails;
    private static final EnumFacing[][] baseOrientations;
    
    public static ItemStack getEmptyGasTank(final GasTankTier tier) {
        return ((ItemBlockGasTank)new ItemStack(MekanismBlocks.GasTank).func_77973_b()).getEmptyItem(tier);
    }
    
    public static ItemStack getTransmitter(final BlockStateTransmitter.TransmitterType type, final BaseTier tier, final int amount) {
        final ItemStack stack = new ItemStack(MekanismBlocks.Transmitter, amount, type.ordinal());
        final ItemBlockTransmitter itemTransmitter = (ItemBlockTransmitter)stack.func_77973_b();
        itemTransmitter.setBaseTier(stack, tier);
        return stack;
    }
    
    public static ItemStack getFactory(final FactoryTier tier, final IFactory.RecipeType type) {
        final ItemStack itemstack = new ItemStack(MekanismBlocks.MachineBlock, 1, BlockStateMachine.MachineType.BASIC_FACTORY.ordinal() + tier.ordinal());
        ((IFactory)itemstack.func_77973_b()).setRecipeType(type.ordinal(), itemstack);
        return itemstack;
    }
    
    public static boolean isActive(final IBlockAccess world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        return tileEntity != null && tileEntity instanceof IActiveState && ((IActiveState)tileEntity).getActive();
    }
    
    public static EnumFacing getLeft(final EnumFacing orientation) {
        return orientation.func_176746_e();
    }
    
    public static EnumFacing getRight(final EnumFacing orientation) {
        return orientation.func_176735_f();
    }
    
    public static EnumFacing getBack(final EnumFacing orientation) {
        return orientation.func_176734_d();
    }
    
    public static EnumFacing[] getBaseOrientations(final EnumFacing blockFacing) {
        return MekanismUtils.baseOrientations[blockFacing.ordinal()];
    }
    
    public static EnumFacing getBaseOrientation(final EnumFacing side, final EnumFacing blockFacing) {
        if (blockFacing == EnumFacing.DOWN) {
            switch (side) {
                case DOWN: {
                    return EnumFacing.NORTH;
                }
                case UP: {
                    return EnumFacing.SOUTH;
                }
                case NORTH: {
                    return EnumFacing.UP;
                }
                case SOUTH: {
                    return EnumFacing.DOWN;
                }
                default: {
                    return side;
                }
            }
        }
        else if (blockFacing == EnumFacing.UP) {
            switch (side) {
                case DOWN: {
                    return EnumFacing.SOUTH;
                }
                case UP: {
                    return EnumFacing.NORTH;
                }
                case NORTH: {
                    return EnumFacing.DOWN;
                }
                case SOUTH: {
                    return EnumFacing.UP;
                }
                default: {
                    return side;
                }
            }
        }
        else if (blockFacing == EnumFacing.SOUTH || side.func_176740_k() == EnumFacing.Axis.Y) {
            if (side.func_176740_k() == EnumFacing.Axis.Z) {
                return side.func_176734_d();
            }
            return side;
        }
        else if (blockFacing == EnumFacing.NORTH) {
            if (side.func_176740_k() == EnumFacing.Axis.Z) {
                return side;
            }
            return side.func_176734_d();
        }
        else if (blockFacing == EnumFacing.WEST) {
            if (side.func_176740_k() == EnumFacing.Axis.Z) {
                return getRight(side);
            }
            return getLeft(side);
        }
        else {
            if (blockFacing != EnumFacing.EAST) {
                return side;
            }
            if (side.func_176740_k() == EnumFacing.Axis.Z) {
                return getLeft(side);
            }
            return getRight(side);
        }
    }
    
    public static void incrementOutput(final ISideConfiguration config, final TransmissionType type, final EnumFacing direction) {
        final ArrayList<SideData> outputs = config.getConfig().getOutputs(type);
        final SideConfig sideConfig = config.getConfig().getConfig(type);
        final int max = outputs.size() - 1;
        final int current = outputs.indexOf(outputs.get(sideConfig.get(direction)));
        if (current < max) {
            sideConfig.set(direction, (byte)(current + 1));
        }
        else if (current == max) {
            sideConfig.set(direction, (byte)0);
        }
        assert config instanceof TileEntity;
        final TileEntity tile = (TileEntity)config;
        tile.func_70296_d();
    }
    
    public static void decrementOutput(final ISideConfiguration config, final TransmissionType type, final EnumFacing direction) {
        final ArrayList<SideData> outputs = config.getConfig().getOutputs(type);
        final SideConfig sideConfig = config.getConfig().getConfig(type);
        final int max = outputs.size() - 1;
        final int current = outputs.indexOf(outputs.get(sideConfig.get(direction)));
        if (current > 0) {
            sideConfig.set(direction, (byte)(current - 1));
        }
        else if (current == 0) {
            sideConfig.set(direction, (byte)max);
        }
        assert config instanceof TileEntity;
        final TileEntity tile = (TileEntity)config;
        tile.func_70296_d();
    }
    
    public static float fractionUpgrades(final IUpgradeTile mgmt, final Upgrade type) {
        return mgmt.getComponent().getUpgrades(type) / (float)type.getMax();
    }
    
    public static int getTicks(final IUpgradeTile mgmt, final int def) {
        return (int)(def * Math.pow(MekanismConfig.current().general.maxUpgradeMultiplier.val(), -fractionUpgrades(mgmt, Upgrade.SPEED)));
    }
    
    public static double getEnergyPerTick(final IUpgradeTile mgmt, final double def) {
        return def * Math.pow(MekanismConfig.current().general.maxUpgradeMultiplier.val(), 2.0f * fractionUpgrades(mgmt, Upgrade.SPEED) - fractionUpgrades(mgmt, Upgrade.ENERGY));
    }
    
    public static double getBaseEnergyPerTick(final IUpgradeTile mgmt, final double def) {
        return def * Math.pow(MekanismConfig.current().general.maxUpgradeMultiplier.val(), -fractionUpgrades(mgmt, Upgrade.ENERGY));
    }
    
    public static double getSecondaryEnergyPerTickMean(final IUpgradeTile mgmt, final int def) {
        if (mgmt.getComponent().supports(Upgrade.GAS)) {
            return def * Math.pow(MekanismConfig.current().general.maxUpgradeMultiplier.val(), 2.0f * fractionUpgrades(mgmt, Upgrade.SPEED) - fractionUpgrades(mgmt, Upgrade.GAS));
        }
        return def * Math.pow(MekanismConfig.current().general.maxUpgradeMultiplier.val(), fractionUpgrades(mgmt, Upgrade.SPEED));
    }
    
    public static double getMaxEnergy(final IUpgradeTile mgmt, final double def) {
        return def * Math.pow(MekanismConfig.current().general.maxUpgradeMultiplier.val(), fractionUpgrades(mgmt, Upgrade.ENERGY));
    }
    
    public static double getMaxEnergy(final ItemStack itemStack, final double def) {
        final Map<Upgrade, Integer> upgrades = Upgrade.buildMap(ItemDataUtils.getDataMap(itemStack));
        final float numUpgrades = (float)((upgrades.get(Upgrade.ENERGY) == null) ? 0.0f : upgrades.get(Upgrade.ENERGY));
        return def * Math.pow(MekanismConfig.current().general.maxUpgradeMultiplier.val(), numUpgrades / Upgrade.ENERGY.getMax());
    }
    
    public static boolean isGettingPowered(final World world, final Coord4D coord) {
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final Coord4D sideCoord = coord.offset(side);
            if (sideCoord.exists(world) && sideCoord.offset(side).exists(world)) {
                final IBlockState blockState = sideCoord.getBlockState((IBlockAccess)world);
                final boolean weakPower = blockState.func_177230_c().shouldCheckWeakPower(blockState, (IBlockAccess)world, coord.getPos(), side);
                if (weakPower && isDirectlyGettingPowered(world, sideCoord)) {
                    return true;
                }
                if (!weakPower && blockState.func_185911_a((IBlockAccess)world, sideCoord.getPos(), side) > 0) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean isDirectlyGettingPowered(final World world, final Coord4D coord) {
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final Coord4D sideCoord = coord.offset(side);
            if (sideCoord.exists(world) && world.func_175651_c(coord.getPos(), side) > 0) {
                return true;
            }
        }
        return false;
    }
    
    public static void notifyLoadedNeighborsOfTileChange(final World world, final Coord4D coord) {
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            Coord4D offset = coord.offset(dir);
            if (offset.exists(world)) {
                notifyNeighborofChange(world, offset, coord.getPos());
                if (offset.getBlockState((IBlockAccess)world).func_185915_l()) {
                    offset = offset.offset(dir);
                    if (offset.exists(world)) {
                        final Block block1 = offset.getBlock((IBlockAccess)world);
                        if (block1.getWeakChanges((IBlockAccess)world, offset.getPos())) {
                            block1.onNeighborChange((IBlockAccess)world, offset.getPos(), coord.getPos());
                        }
                    }
                }
            }
        }
    }
    
    public static void notifyNeighborofChange(final World world, final Coord4D coord, final BlockPos fromPos) {
        final IBlockState state = coord.getBlockState((IBlockAccess)world);
        state.func_177230_c().onNeighborChange((IBlockAccess)world, coord.getPos(), fromPos);
        state.func_189546_a(world, coord.getPos(), world.func_180495_p(fromPos).func_177230_c(), fromPos);
    }
    
    public static void notifyNeighborOfChange(final World world, final EnumFacing neighborSide, final BlockPos fromPos) {
        final BlockPos neighbor = fromPos.func_177972_a(neighborSide);
        final IBlockState state = world.func_180495_p(neighbor);
        state.func_177230_c().onNeighborChange((IBlockAccess)world, neighbor, fromPos);
        state.func_189546_a(world, neighbor, world.func_180495_p(fromPos).func_177230_c(), fromPos);
    }
    
    public static void makeBoundingBlock(final World world, final BlockPos boundingLocation, final Coord4D orig) {
        world.func_175656_a(boundingLocation, MekanismBlocks.BoundingBlock.func_176203_a(0));
        if (!world.field_72995_K) {
            ((TileEntityBoundingBlock)world.func_175625_s(boundingLocation)).setMainLocation(orig.getPos());
        }
    }
    
    public static void makeAdvancedBoundingBlock(final World world, final BlockPos boundingLocation, final Coord4D orig) {
        world.func_175656_a(boundingLocation, MekanismBlocks.BoundingBlock.func_176203_a(1));
        if (!world.field_72995_K) {
            ((TileEntityAdvancedBoundingBlock)world.func_175625_s(boundingLocation)).setMainLocation(orig.getPos());
        }
    }
    
    public static void updateBlock(final World world, final BlockPos pos) {
        if (!world.func_175667_e(pos)) {
            return;
        }
        world.func_175704_b(pos, pos);
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (!(tileEntity instanceof IActiveState) || (((IActiveState)tileEntity).lightUpdate() && MekanismConfig.current().client.machineEffects.val())) {
            updateAllLightTypes(world, pos);
        }
    }
    
    public static void updateAllLightTypes(final World world, final BlockPos pos) {
        world.func_180500_c(EnumSkyBlock.BLOCK, pos);
        world.func_180500_c(EnumSkyBlock.SKY, pos);
    }
    
    public static boolean isFluid(final World world, final Coord4D pos) {
        return getFluid(world, pos, false) != null;
    }
    
    public static FluidStack getFluid(final World world, final Coord4D pos, final boolean filter) {
        final IBlockState state = pos.getBlockState((IBlockAccess)world);
        final Block block = state.func_177230_c();
        if ((block == Blocks.field_150355_j || block == Blocks.field_150358_i) && (int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0) {
            if (!filter) {
                return new FluidStack(FluidRegistry.WATER, 1000);
            }
            return new FluidStack(MekanismFluids.HeavyWater, 10);
        }
        else {
            if ((block == Blocks.field_150353_l || block == Blocks.field_150356_k) && (int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0) {
                return new FluidStack(FluidRegistry.LAVA, 1000);
            }
            if (block instanceof IFluidBlock) {
                final IFluidBlock fluid = (IFluidBlock)block;
                if (state.func_177228_b().containsKey((Object)BlockFluidBase.LEVEL) && (int)state.func_177229_b((IProperty)BlockFluidBase.LEVEL) == 0) {
                    return fluid.drain(world, pos.getPos(), false);
                }
            }
            return null;
        }
    }
    
    public static boolean isDeadFluid(final World world, final Coord4D pos) {
        final IBlockState state = pos.getBlockState((IBlockAccess)world);
        final Block block = state.func_177230_c();
        return block.func_176201_c(state) != 0 && (block instanceof BlockLiquid || block instanceof IFluidBlock);
    }
    
    public static Block getFlowingBlock(final Fluid fluid) {
        if (fluid == null) {
            return null;
        }
        if (fluid == FluidRegistry.WATER) {
            return (Block)Blocks.field_150358_i;
        }
        if (fluid == FluidRegistry.LAVA) {
            return (Block)Blocks.field_150356_k;
        }
        return fluid.getBlock();
    }
    
    public static void openItemGui(final EntityPlayer player, final EnumHand hand, final int guiID) {
        player.openGui((Object)Mekanism.instance, 0, player.field_70170_p, player.field_71071_by.field_70461_c, hand.ordinal(), guiID);
    }
    
    public static void openEntityGui(final EntityPlayer player, final Entity entity, final int guiID) {
        player.openGui((Object)Mekanism.instance, 1, player.field_70170_p, entity.func_145782_y(), guiID, 0);
    }
    
    public static ResourceLocation getResource(final ResourceType type, final String name) {
        return new ResourceLocation("mekanism", type.getPrefix() + name);
    }
    
    public static void saveChunk(final TileEntity tileEntity) {
        if (tileEntity == null || tileEntity.func_145837_r() || tileEntity.func_145831_w() == null) {
            return;
        }
        tileEntity.func_145831_w().func_175646_b(tileEntity.func_174877_v(), tileEntity);
    }
    
    public static boolean canFunction(final TileEntity tileEntity) {
        if (!(tileEntity instanceof IRedstoneControl)) {
            return true;
        }
        final IRedstoneControl control = (IRedstoneControl)tileEntity;
        switch (control.getControlType()) {
            case DISABLED: {
                return true;
            }
            case HIGH: {
                return control.isPowered();
            }
            case LOW: {
                return !control.isPowered();
            }
            case PULSE: {
                return control.isPowered() && !control.wasPowered();
            }
            default: {
                return false;
            }
        }
    }
    
    public static RayTraceResult rayTrace(final World world, final EntityPlayer player) {
        final double reach = Mekanism.proxy.getReach(player);
        final Vec3d headVec = getHeadVec(player);
        final Vec3d lookVec = player.func_70676_i(1.0f);
        final Vec3d endVec = headVec.func_72441_c(lookVec.field_72450_a * reach, lookVec.field_72448_b * reach, lookVec.field_72449_c * reach);
        return world.func_72901_a(headVec, endVec, true);
    }
    
    private static Vec3d getHeadVec(final EntityPlayer player) {
        final double posX = player.field_70165_t;
        double posY = player.field_70163_u;
        final double posZ = player.field_70161_v;
        if (!player.field_70170_p.field_72995_K) {
            posY += player.func_70047_e();
            if (player instanceof EntityPlayerMP && player.func_70093_af()) {
                posY -= 0.08;
            }
        }
        return new Vec3d(posX, posY, posZ);
    }
    
    public static String getEnergyDisplay(final double energy) {
        if (energy == Double.MAX_VALUE) {
            return LangUtils.localize("gui.infinite");
        }
        switch (MekanismConfig.current().general.energyUnit.val()) {
            case J: {
                return UnitDisplayUtils.getDisplayShort(energy, UnitDisplayUtils.ElectricUnit.JOULES);
            }
            case RF: {
                return UnitDisplayUtils.getDisplayShort(RFIntegration.toRFAsDouble(energy), UnitDisplayUtils.ElectricUnit.REDSTONE_FLUX);
            }
            case EU: {
                return UnitDisplayUtils.getDisplayShort(IC2Integration.toEU(energy), UnitDisplayUtils.ElectricUnit.ELECTRICAL_UNITS);
            }
            case T: {
                return UnitDisplayUtils.getDisplayShort(TeslaIntegration.toTeslaAsDouble(energy), UnitDisplayUtils.ElectricUnit.TESLA);
            }
            default: {
                return "error";
            }
        }
    }
    
    public static String getEnergyDisplay(final double energy, final double max) {
        if (energy == Double.MAX_VALUE) {
            return LangUtils.localize("gui.infinite");
        }
        final String energyString = getEnergyDisplay(energy);
        final String maxString = getEnergyDisplay(max);
        return energyString + "/" + maxString;
    }
    
    public static double convertToJoules(final double energy) {
        switch (MekanismConfig.current().general.energyUnit.val()) {
            case RF: {
                return RFIntegration.fromRF(energy);
            }
            case EU: {
                return IC2Integration.fromEU(energy);
            }
            case T: {
                return TeslaIntegration.fromTesla(energy);
            }
            default: {
                return energy;
            }
        }
    }
    
    public static double convertToDisplay(final double energy) {
        switch (MekanismConfig.current().general.energyUnit.val()) {
            case RF: {
                return RFIntegration.toRFAsDouble(energy);
            }
            case EU: {
                return IC2Integration.toEU(energy);
            }
            case T: {
                return TeslaIntegration.toTeslaAsDouble(energy);
            }
            default: {
                return energy;
            }
        }
    }
    
    public static String getTemperatureDisplay(final double T, final UnitDisplayUtils.TemperatureUnit unit) {
        final double TK = unit.convertToK(T, true);
        switch (MekanismConfig.current().general.tempUnit.val()) {
            case K: {
                return UnitDisplayUtils.getDisplayShort(TK, UnitDisplayUtils.TemperatureUnit.KELVIN);
            }
            case C: {
                return UnitDisplayUtils.getDisplayShort(TK, UnitDisplayUtils.TemperatureUnit.CELSIUS);
            }
            case R: {
                return UnitDisplayUtils.getDisplayShort(TK, UnitDisplayUtils.TemperatureUnit.RANKINE);
            }
            case F: {
                return UnitDisplayUtils.getDisplayShort(TK, UnitDisplayUtils.TemperatureUnit.FAHRENHEIT);
            }
            case STP: {
                return UnitDisplayUtils.getDisplayShort(TK, UnitDisplayUtils.TemperatureUnit.AMBIENT);
            }
            default: {
                return "error";
            }
        }
    }
    
    public static boolean useIC2() {
        return Mekanism.hooks.IC2Loaded && EnergyNet.instance != null && !MekanismConfig.current().general.blacklistIC2.val();
    }
    
    public static boolean useRF() {
        return Mekanism.hooks.RFLoaded && !MekanismConfig.current().general.blacklistRF.val();
    }
    
    public static boolean useTesla() {
        return Mekanism.hooks.TeslaLoaded && !MekanismConfig.current().general.blacklistTesla.val();
    }
    
    public static boolean useForge() {
        return !MekanismConfig.current().general.blacklistForge.val();
    }
    
    public static String getCoordDisplay(final Coord4D obj) {
        return "[" + obj.x + ", " + obj.y + ", " + obj.z + "]";
    }
    
    @SideOnly(Side.CLIENT)
    public static List<String> splitTooltip(String s, final ItemStack stack) {
        s = s.trim();
        FontRenderer renderer = (FontRenderer)Mekanism.proxy.getFontRenderer();
        if (!stack.func_190926_b() && stack.func_77973_b().getFontRenderer(stack) != null) {
            renderer = stack.func_77973_b().getFontRenderer(stack);
        }
        if (renderer != null) {
            return renderer.func_78271_c(s, 200);
        }
        return Collections.emptyList();
    }
    
    public static ItemStack getFullGasTank(final GasTankTier tier, final Gas gas) {
        final ItemStack tank = getEmptyGasTank(tier);
        final ItemBlockGasTank item = (ItemBlockGasTank)tank.func_77973_b();
        item.setGas(tank, new GasStack(gas, item.MAX_GAS));
        return tank;
    }
    
    public static InventoryCrafting getDummyCraftingInv() {
        final Container tempContainer = new Container() {
            public boolean func_75145_c(@Nonnull final EntityPlayer player) {
                return false;
            }
        };
        return new InventoryCrafting(tempContainer, 3, 3);
    }
    
    public static ItemStack findRepairRecipe(final InventoryCrafting inv, final World world) {
        final NonNullList<ItemStack> dmgItems = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            if (!inv.func_70301_a(i).func_190926_b()) {
                if (!((ItemStack)dmgItems.get(0)).func_190926_b()) {
                    dmgItems.set(1, (Object)inv.func_70301_a(i));
                    break;
                }
                dmgItems.set(0, (Object)inv.func_70301_a(i));
            }
        }
        if (((ItemStack)dmgItems.get(0)).func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (!((ItemStack)dmgItems.get(1)).func_190926_b() && ((ItemStack)dmgItems.get(0)).func_77973_b() == ((ItemStack)dmgItems.get(1)).func_77973_b() && ((ItemStack)dmgItems.get(0)).func_190916_E() == 1 && ((ItemStack)dmgItems.get(1)).func_190916_E() == 1 && ((ItemStack)dmgItems.get(0)).func_77973_b().isRepairable()) {
            final Item theItem = ((ItemStack)dmgItems.get(0)).func_77973_b();
            final int dmgDiff0 = theItem.func_77612_l() - ((ItemStack)dmgItems.get(0)).func_77952_i();
            final int dmgDiff2 = theItem.func_77612_l() - ((ItemStack)dmgItems.get(1)).func_77952_i();
            final int value = dmgDiff0 + dmgDiff2 + theItem.func_77612_l() * 5 / 100;
            final int solve = Math.max(0, theItem.func_77612_l() - value);
            return new ItemStack(((ItemStack)dmgItems.get(0)).func_77973_b(), 1, solve);
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean isChunkVibrated(final Chunk3D chunk) {
        for (final Coord4D coord : Mekanism.activeVibrators) {
            if (coord.getChunk3D().equals(chunk)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isOp(final EntityPlayer p) {
        if (!(p instanceof EntityPlayerMP)) {
            return false;
        }
        final EntityPlayerMP player = (EntityPlayerMP)p;
        return MekanismConfig.current().general.opsBypassRestrictions.val() && player.field_71133_b.func_184103_al().func_152596_g(player.func_146103_bH());
    }
    
    public static int getID(final ItemStack itemStack) {
        if (itemStack.func_190926_b()) {
            return -1;
        }
        return Item.func_150891_b(itemStack.func_77973_b());
    }
    
    @Deprecated
    public static boolean classExists(final String className) {
        if (MekanismUtils.classesFound.containsKey(className)) {
            return MekanismUtils.classesFound.get(className) != null;
        }
        Class<?> found;
        try {
            found = Class.forName(className);
        }
        catch (final ClassNotFoundException e) {
            found = null;
        }
        MekanismUtils.classesFound.put(className, found);
        return found != null;
    }
    
    @Deprecated
    public static boolean existsAndInstance(final Object obj, final String className) {
        Class<?> theClass;
        if (MekanismUtils.classesFound.containsKey(className)) {
            theClass = MekanismUtils.classesFound.get(className);
        }
        else {
            try {
                theClass = Class.forName(className);
                MekanismUtils.classesFound.put(className, theClass);
            }
            catch (final ClassNotFoundException e) {
                MekanismUtils.classesFound.put(className, null);
                return false;
            }
        }
        return theClass != null && theClass.isInstance(obj);
    }
    
    public static boolean isBCWrench(final Item tool) {
        return existsAndInstance(tool, "buildcraft.api.tools.IToolWrench");
    }
    
    public static boolean isCoFHHammer(final Item tool) {
        return existsAndInstance(tool, "cofh.api.item.IToolHammer");
    }
    
    @Deprecated
    public static boolean hasUsableWrench(final EntityPlayer player, final BlockPos pos) {
        final ItemStack tool = player.field_71071_by.func_70448_g();
        if (tool.func_190926_b()) {
            return false;
        }
        if (tool.func_77973_b() instanceof IMekWrench && ((IMekWrench)tool.func_77973_b()).canUseWrench(tool, player, pos)) {
            return true;
        }
        try {
            if (isBCWrench(tool.func_77973_b())) {
                return true;
            }
            if (isCoFHHammer(tool.func_77973_b())) {
                return true;
            }
        }
        catch (final Throwable t) {}
        return false;
    }
    
    @Nonnull
    public static String getLastKnownUsername(final UUID uuid) {
        String ret = UsernameCache.getLastKnownUsername(uuid);
        if (ret == null && !MekanismUtils.warnedFails.contains(uuid) && FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            final GameProfile gp = FMLCommonHandler.instance().getMinecraftServerInstance().func_152358_ax().func_152652_a(uuid);
            if (gp != null) {
                ret = gp.getName();
            }
        }
        if (ret == null && !MekanismUtils.warnedFails.contains(uuid)) {
            Mekanism.logger.warn("Failed to retrieve username for UUID {}, you might want to add it to the JSON cache", (Object)uuid);
            MekanismUtils.warnedFails.add(uuid);
        }
        return (ret != null) ? ret : "<???>";
    }
    
    public static TileEntity getTileEntitySafe(final IBlockAccess worldIn, final BlockPos pos) {
        return (worldIn instanceof ChunkCache) ? ((ChunkCache)worldIn).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK) : worldIn.func_175625_s(pos);
    }
    
    @Nullable
    public static TileEntity getTileEntity(final World world, final BlockPos pos) {
        if (world != null && world.func_175667_e(pos)) {
            return world.func_175625_s(pos);
        }
        return null;
    }
    
    public static void dismantleBlock(final Block block, final IBlockState state, final World world, final BlockPos pos) {
        block.func_176226_b(world, pos, state, 0);
        world.func_175698_g(pos);
    }
    
    public static int redstoneLevelFromContents(final double amount, final double capacity) {
        final double fractionFull = (capacity == 0.0) ? 0.0 : (amount / capacity);
        return MathHelper.func_76141_d((float)(fractionFull * 14.0)) + ((fractionFull > 0.0) ? 1 : 0);
    }
    
    public static int clampToInt(final double d) {
        if (d < 2.147483647E9) {
            return (int)d;
        }
        return Integer.MAX_VALUE;
    }
    
    static {
        SIDE_DIRS = new EnumFacing[] { EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST };
        classesFound = new HashMap<String, Class<?>>();
        warnedFails = new ArrayList<UUID>();
        baseOrientations = new EnumFacing[EnumFacing.field_82609_l.length][EnumFacing.field_82609_l.length];
        for (int blockFacing = 0; blockFacing < EnumFacing.field_82609_l.length; ++blockFacing) {
            for (int side = 0; side < EnumFacing.field_82609_l.length; ++side) {
                MekanismUtils.baseOrientations[blockFacing][side] = getBaseOrientation(EnumFacing.field_82609_l[side], EnumFacing.field_82609_l[blockFacing]);
            }
        }
    }
    
    public enum ResourceType
    {
        GUI("gui"), 
        GUI_ELEMENT("gui/elements"), 
        SOUND("sound"), 
        RENDER("render"), 
        TEXTURE_BLOCKS("textures/blocks"), 
        TEXTURE_ITEMS("textures/items"), 
        MODEL("models"), 
        INFUSE("infuse");
        
        private String prefix;
        
        private ResourceType(final String s) {
            this.prefix = s;
        }
        
        public String getPrefix() {
            return this.prefix + "/";
        }
    }
}
