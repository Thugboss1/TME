// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import java.util.HashMap;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.nbt.NBTBase;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import java.util.ArrayList;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.api.ItemStackHelper;
import com.zuxelus.energycontrol.init.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.crossmod.opencomputers.CrossOpenComputers;
import com.zuxelus.energycontrol.crossmod.computercraft.CrossComputerCraft;
import net.minecraftforge.fml.common.ModContainer;
import java.util.function.Supplier;
import net.minecraftforge.fml.common.Loader;
import java.util.Map;

public class CrossModLoader
{
    private static final Map<String, CrossModBase> CROSS_MODS;
    
    public static void preInit() {
        CrossModLoader.CROSS_MODS.put("ic2", Loader.isModLoaded("ic2-classic-spmod") ? new CrossIC2Classic() : (Loader.isModLoaded("ic2") ? new CrossIC2Exp() : new CrossModBase()));
        loadCrossMod("techreborn", CrossTechReborn::new);
        loadCrossModSafely("appliedenergistics2", () -> CrossAppEng::new);
        loadCrossMod("bigreactors", CrossExtremeReactors::new);
        loadCrossMod("buildcraftcore", CrossBuildCraft::new);
        loadCrossModSafely("draconicevolution", () -> CrossDraconicEvolution::new);
        loadCrossModSafely("enderio", () -> CrossEnderIO::new);
        loadCrossMod("galacticraftplanets", CrossGalacticraft::new);
        loadCrossMod("gregtech", CrossGregTech::new);
        loadCrossModSafely("hbm", () -> CrossHBM::new);
        loadCrossMod("mekanism", CrossMekanism::new);
        loadCrossMod("mekanismgenerators", CrossMekanismGenerators::new);
        final ModContainer nc = Loader.instance().getIndexedModList().get("nuclearcraft");
        if (nc != null) {
            loadCrossMod("nuclearcraft", CrossNuclearCraft::new);
        }
        loadCrossModSafely("computercraft", () -> CrossComputerCraft::new);
        loadCrossMod("pneumaticcraft", CrossPneumaticCraft::new);
        loadCrossModSafely("railcraft", () -> CrossRailcraft::new);
        loadCrossMod("thermalexpansion", CrossThermalExpansion::new);
    }
    
    private static void loadCrossMod(final String modid, final Supplier<? extends CrossModBase> factory) {
        CrossModLoader.CROSS_MODS.put(modid, Loader.isModLoaded(modid) ? ((CrossModBase)factory.get()) : new CrossModBase());
    }
    
    private static void loadCrossModSafely(final String modid, final Supplier<Supplier<? extends CrossModBase>> factory) {
        CrossModLoader.CROSS_MODS.put(modid, Loader.isModLoaded(modid) ? factory.get().get() : new CrossModBase());
    }
    
    public static void init() {
        loadCrossMod("opencomputers", CrossOpenComputers::new);
    }
    
    public static CrossModBase getCrossMod(final String modid) {
        return CrossModLoader.CROSS_MODS.get(modid);
    }
    
    public static ItemStack getEnergyCard(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te == null) {
            return ItemStack.field_190927_a;
        }
        final NBTTagCompound data = getEnergyData(te);
        if (data != null) {
            final ItemStack card = new ItemStack(ModItems.itemCard, 1, 0);
            ItemStackHelper.setCoordinates(card, pos);
            return card;
        }
        return ItemStack.field_190927_a;
    }
    
    public static NBTTagCompound getEnergyData(final TileEntity te) {
        if (te == null) {
            return null;
        }
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            final NBTTagCompound tag = crossMod.getEnergyData(te);
            if (tag != null) {
                return tag;
            }
        }
        final IEnergyStorage storage = (IEnergyStorage)te.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
        if (storage != null) {
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74778_a("euType", "FE");
            tag2.func_74780_a("storage", (double)storage.getEnergyStored());
            tag2.func_74780_a("maxStorage", (double)storage.getMaxEnergyStored());
            return tag2;
        }
        return null;
    }
    
    public static List<FluidInfo> getAllTanks(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te == null) {
            return null;
        }
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            final List<FluidInfo> list = crossMod.getAllTanks(te);
            if (list != null) {
                return list;
            }
        }
        final IFluidHandler fluid = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
        if (fluid != null) {
            final IFluidTankProperties[] tanks = fluid.getTankProperties();
            final List<FluidInfo> result = new ArrayList<FluidInfo>();
            for (final IFluidTankProperties tank : tanks) {
                result.add(new FluidInfo(tank.getContents(), tank.getCapacity()));
            }
            return result;
        }
        return null;
    }
    
    public static FluidInfo getTankAt(final World world, final BlockPos pos) {
        final List<FluidInfo> tanks = getAllTanks(world, pos);
        return (tanks != null && tanks.size() > 0) ? tanks.get(0) : null;
    }
    
    public static int getHeat(final World world, final BlockPos pos) {
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            final int heat = crossMod.getHeat(world, pos);
            if (heat != -1) {
                return heat;
            }
        }
        return -1;
    }
    
    public static NBTTagCompound getInventoryData(final TileEntity te) {
        if (te == null) {
            return null;
        }
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            final NBTTagCompound tag = crossMod.getInventoryData(te);
            if (tag != null) {
                return tag;
            }
        }
        final IItemHandler storage = (IItemHandler)te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        if (storage == null && !(te instanceof IInventory)) {
            return null;
        }
        final NBTTagCompound tag2 = new NBTTagCompound();
        if (storage != null) {
            int inUse = 0;
            int items = 0;
            tag2.func_74768_a("size", storage.getSlots());
            for (int i = 0; i < Math.min(6, storage.getSlots()); ++i) {
                if (storage.getStackInSlot(i) != ItemStack.field_190927_a) {
                    ++inUse;
                    items += storage.getStackInSlot(i).func_190916_E();
                }
                tag2.func_74782_a("slot" + Integer.toString(i), (NBTBase)storage.getStackInSlot(i).func_77955_b(new NBTTagCompound()));
            }
            tag2.func_74768_a("used", inUse);
            tag2.func_74768_a("items", items);
        }
        if (te instanceof IInventory) {
            final IInventory inv = (IInventory)te;
            tag2.func_74778_a("name", inv.func_70005_c_());
            tag2.func_74757_a("sided", inv instanceof ISidedInventory);
            if (storage == null) {
                int inUse2 = 0;
                int items2 = 0;
                tag2.func_74768_a("size", inv.func_70302_i_());
                for (int j = 0; j < Math.min(6, inv.func_70302_i_()); ++j) {
                    if (inv.func_70301_a(j) != ItemStack.field_190927_a) {
                        ++inUse2;
                        items2 += inv.func_70301_a(j).func_190916_E();
                    }
                    tag2.func_74782_a("slot" + Integer.toString(j), (NBTBase)inv.func_70301_a(j).func_77955_b(new NBTTagCompound()));
                }
                tag2.func_74768_a("used", inUse2);
                tag2.func_74768_a("items", items2);
            }
        }
        return tag2;
    }
    
    public static boolean isElectricItem(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            if (crossMod.isElectricItem(stack)) {
                return true;
            }
        }
        return false;
    }
    
    public static double dischargeItem(final ItemStack stack, final double amount, final int tier) {
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            if (crossMod.isElectricItem(stack)) {
                final double result = crossMod.dischargeItem(stack, amount, tier);
                if (result > 0.0) {
                    return result;
                }
                continue;
            }
        }
        return 0.0;
    }
    
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            crossMod.registerBlocks(event);
        }
    }
    
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            crossMod.registerItems(event);
        }
    }
    
    public static void registerModels(final ModelRegistryEvent event) {
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            crossMod.registerModels(event);
        }
    }
    
    public static void registerTileEntities() {
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            crossMod.registerTileEntities();
        }
    }
    
    public static void loadOreInfo() {
        for (final CrossModBase crossMod : CrossModLoader.CROSS_MODS.values()) {
            crossMod.loadOreInfo();
        }
    }
    
    static {
        CROSS_MODS = new HashMap<String, CrossModBase>();
    }
}
