// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import ic2.core.util.ConfigUtil;
import com.zuxelus.energycontrol.OreHelper;
import com.zuxelus.energycontrol.EnergyControl;
import ic2.core.util.Config;
import ic2.core.block.state.IIdProvider;
import ic2.core.block.type.ResourceBlock;
import ic2.core.ref.BlockName;
import ic2.core.init.MainConfig;
import ic2.core.profile.Version;
import ic2.core.profile.ProfileManager;
import com.zuxelus.energycontrol.tileentities.TileEntitySeedLibrary;
import com.zuxelus.energycontrol.tileentities.TileEntitySeedAnalyzer;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.zuxelus.energycontrol.tileentities.TileEntityAFSU;
import net.minecraftforge.client.event.ModelRegistryEvent;
import com.zuxelus.energycontrol.items.cards.ItemCardBase;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.cards.ItemCardIC2;
import com.zuxelus.energycontrol.items.kits.ItemKitBase;
import java.util.function.Supplier;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.kits.ItemKitIC2;
import com.zuxelus.energycontrol.items.ItemAFSUUpgradeKit;
import com.zuxelus.energycontrol.items.ItemAFB;
import com.zuxelus.energycontrol.items.ItemDigitalThermometer;
import net.minecraft.item.ItemBlock;
import com.zuxelus.energycontrol.items.ItemAFSU;
import com.zuxelus.energycontrol.blocks.SeedLibrary;
import com.zuxelus.energycontrol.blocks.SeedAnalyzer;
import com.zuxelus.energycontrol.init.ModItems;
import com.zuxelus.energycontrol.blocks.AFSU;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import com.zuxelus.energycontrol.hooks.IC2Hooks;
import ic2.api.reactor.IReactor;
import net.minecraft.item.Item;
import ic2.api.item.ICustomDamageItem;
import ic2.core.item.reactor.ItemReactorLithiumCell;
import ic2.core.item.reactor.ItemReactorUranium;
import net.minecraft.inventory.IInventory;
import java.lang.reflect.Field;
import ic2.core.block.reactor.tileentity.TileEntityReactorVessel;
import ic2.core.block.reactor.tileentity.TileEntityNuclearReactorElectric;
import ic2.core.block.reactor.tileentity.TileEntityReactorChamberElectric;
import ic2.core.block.machine.tileentity.TileEntityFluidRegulator;
import ic2.core.block.machine.tileentity.TileEntitySteamGenerator;
import ic2.core.block.heatgenerator.tileentity.TileEntitySolidHeatGenerator;
import ic2.core.block.heatgenerator.tileentity.TileEntityRTHeatGenerator;
import ic2.core.block.machine.tileentity.TileEntityLiquidHeatExchanger;
import ic2.core.block.heatgenerator.tileentity.TileEntityFluidHeatGenerator;
import ic2.core.block.TileEntityHeatSourceInventory;
import ic2.core.block.kineticgenerator.tileentity.TileEntityWindKineticGenerator;
import ic2.core.block.kineticgenerator.tileentity.TileEntityWaterKineticGenerator;
import ic2.core.block.kineticgenerator.tileentity.TileEntityStirlingKineticGenerator;
import ic2.core.block.kineticgenerator.tileentity.TileEntitySteamKineticGenerator;
import ic2.core.block.kineticgenerator.tileentity.TileEntityManualKineticGenerator;
import ic2.core.block.generator.tileentity.TileEntityKineticGenerator;
import ic2.core.block.generator.tileentity.TileEntityConversionGenerator;
import ic2.core.WorldData;
import ic2.core.block.generator.tileentity.TileEntityWindGenerator;
import ic2.core.block.generator.tileentity.TileEntityWaterGenerator;
import ic2.core.block.generator.tileentity.TileEntitySolarGenerator;
import ic2.core.block.generator.tileentity.TileEntityRTGenerator;
import com.zuxelus.energycontrol.utils.DataHelper;
import ic2.core.block.generator.tileentity.TileEntityGenerator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.FluidTank;
import java.util.ArrayList;
import ic2.core.block.comp.Fluids;
import ic2.core.block.TileEntityBlock;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import ic2.core.block.machine.tileentity.TileEntityCondenser;
import ic2.core.block.heatgenerator.tileentity.TileEntityElectricHeatGenerator;
import ic2.core.block.kineticgenerator.tileentity.TileEntityElectricKineticGenerator;
import ic2.core.block.generator.tileentity.TileEntityGeoGenerator;
import ic2.core.block.generator.tileentity.TileEntityStirlingGenerator;
import ic2.core.block.generator.tileentity.TileEntitySemifluidGenerator;
import ic2.core.block.comp.Energy;
import ic2.core.block.generator.tileentity.TileEntityBaseGenerator;
import ic2.api.tile.IEnergyStorage;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import ic2.api.item.IElectricItem;
import ic2.core.item.tool.ItemToolWrench;
import ic2.api.item.ElectricItem;
import ic2.api.item.IC2Items;
import net.minecraft.item.ItemStack;

public class CrossIC2Exp extends CrossModBase
{
    @Override
    public ItemStack getItemStack(final String name) {
        switch (name) {
            case "transformer": {
                return IC2Items.getItem("upgrade", "transformer");
            }
            case "energy_storage": {
                return IC2Items.getItem("upgrade", "energy_storage");
            }
            case "mfsu": {
                return IC2Items.getItem("te", "mfsu");
            }
            default: {
                return ItemStack.field_190927_a;
            }
        }
    }
    
    @Override
    public ItemStack getChargedStack(final ItemStack stack) {
        ElectricItem.manager.charge(stack, 2.147483647E9, Integer.MAX_VALUE, true, false);
        return stack;
    }
    
    @Override
    public boolean isWrench(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof ItemToolWrench;
    }
    
    @Override
    public boolean isElectricItem(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof IElectricItem;
    }
    
    @Override
    public double dischargeItem(final ItemStack stack, final double needed, final int tier) {
        final IElectricItem item = (IElectricItem)stack.func_77973_b();
        if (item.canProvideEnergy(stack)) {
            return ElectricItem.manager.discharge(stack, needed, tier, false, false, false);
        }
        return 0.0;
    }
    
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("euType", "EU");
        if (te instanceof IEnergyStorage) {
            tag.func_74780_a("energy", (double)((IEnergyStorage)te).getStored());
            tag.func_74780_a("capacity", (double)((IEnergyStorage)te).getCapacity());
            return tag;
        }
        if (te instanceof TileEntityBaseGenerator) {
            final Energy energy = (Energy)((TileEntityBaseGenerator)te).getComponent((Class)Energy.class);
            tag.func_74780_a("energy", energy.getEnergy());
            tag.func_74780_a("capacity", energy.getCapacity());
            return tag;
        }
        if (te instanceof TileEntitySemifluidGenerator) {
            final Energy energy = (Energy)((TileEntitySemifluidGenerator)te).getComponent((Class)Energy.class);
            tag.func_74780_a("energy", energy.getEnergy());
            tag.func_74780_a("capacity", energy.getCapacity());
            return tag;
        }
        if (te instanceof TileEntityStirlingGenerator) {
            final Energy energy = (Energy)((TileEntityStirlingGenerator)te).getComponent((Class)Energy.class);
            tag.func_74780_a("energy", energy.getEnergy());
            tag.func_74780_a("capacity", energy.getCapacity());
            return tag;
        }
        if (te instanceof TileEntityGeoGenerator) {
            final Energy energy = (Energy)((TileEntityGeoGenerator)te).getComponent((Class)Energy.class);
            tag.func_74780_a("energy", energy.getEnergy());
            tag.func_74780_a("capacity", energy.getCapacity());
            return tag;
        }
        if (te instanceof TileEntityElectricKineticGenerator) {
            final Energy energy = (Energy)((TileEntityElectricKineticGenerator)te).getComponent((Class)Energy.class);
            tag.func_74780_a("energy", energy.getEnergy());
            tag.func_74780_a("capacity", energy.getCapacity());
            return tag;
        }
        if (te instanceof TileEntityElectricHeatGenerator) {
            final Energy energy = (Energy)((TileEntityElectricHeatGenerator)te).getComponent((Class)Energy.class);
            tag.func_74780_a("energy", energy.getEnergy());
            tag.func_74780_a("capacity", energy.getCapacity());
            return tag;
        }
        if (te instanceof TileEntityCondenser) {
            final Energy energy = (Energy)((TileEntityCondenser)te).getComponent((Class)Energy.class);
            tag.func_74780_a("energy", energy.getEnergy());
            tag.func_74780_a("capacity", energy.getCapacity());
            return tag;
        }
        return null;
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        if (!(te instanceof TileEntityBlock)) {
            return null;
        }
        if (!((TileEntityBlock)te).hasComponent((Class)Fluids.class)) {
            return null;
        }
        final Fluids fluid = (Fluids)((TileEntityBlock)te).getComponent((Class)Fluids.class);
        final List<FluidInfo> result = new ArrayList<FluidInfo>();
        for (final FluidTank tank : fluid.getAllTanks()) {
            result.add(new FluidInfo((IFluidTank)tank));
        }
        return result;
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        try {
            final NBTTagCompound tag = new NBTTagCompound();
            if (te instanceof IEnergyStorage) {
                tag.func_74780_a("energy", (double)((IEnergyStorage)te).getStored());
                tag.func_74780_a("capacity", (double)((IEnergyStorage)te).getCapacity());
                final ArrayList values = this.getHookValues(te);
                if (values != null) {
                    tag.func_74780_a("diff", (values.get(0) - values.get(20)) / 20.0);
                }
                return tag;
            }
            if (te instanceof TileEntityBaseGenerator) {
                final Energy energy = (Energy)((TileEntityBaseGenerator)te).getComponent((Class)Energy.class);
                tag.func_74780_a("energy", energy.getEnergy());
                tag.func_74780_a("capacity", energy.getCapacity());
                if (te instanceof TileEntityGenerator) {
                    tag.func_74780_a("output", this.isActive(te) ? DataHelper.getDouble(TileEntityBaseGenerator.class, "production", te) : 0.0);
                    return tag;
                }
                if (te instanceof TileEntityRTGenerator) {
                    int counter = 0;
                    for (int i = 0; i < ((TileEntityRTGenerator)te).fuelSlot.size(); ++i) {
                        if (!((TileEntityRTGenerator)te).fuelSlot.isEmpty(i)) {
                            ++counter;
                        }
                    }
                    tag.func_74768_a("pellets", counter);
                    if (counter == 0 || energy.getEnergy() >= energy.getCapacity()) {
                        tag.func_74757_a("active", false);
                        tag.func_74780_a("output", 0.0);
                        return tag;
                    }
                    tag.func_74757_a("active", true);
                    final double efficiency = DataHelper.getFloat(TileEntityRTGenerator.class, "efficiency", te);
                    tag.func_74780_a("multiplier", efficiency);
                    tag.func_74780_a("output", Math.pow(2.0, counter - 1) * efficiency);
                    return tag;
                }
                else {
                    if (te instanceof TileEntitySolarGenerator) {
                        final double multiplier = DataHelper.getDouble(TileEntitySolarGenerator.class, "energyMultiplier", te);
                        final boolean active = ((TileEntitySolarGenerator)te).skyLight > 0.0f && energy.getEnergy() < energy.getCapacity();
                        tag.func_74780_a("multiplier", multiplier);
                        tag.func_74757_a("active", active);
                        tag.func_74780_a("output", active ? (multiplier * ((TileEntitySolarGenerator)te).skyLight) : 0.0);
                        return tag;
                    }
                    if (te instanceof TileEntityWaterGenerator) {
                        final boolean active2 = ((TileEntityWaterGenerator)te).water > 0 || ((TileEntityWaterGenerator)te).fuel > 0;
                        final double multiplier2 = DataHelper.getDouble(TileEntityWaterGenerator.class, "energyMultiplier", te);
                        tag.func_74780_a("multiplier", multiplier2);
                        tag.func_74757_a("active", active2);
                        if (((TileEntityWaterGenerator)te).fuel <= 0) {
                            tag.func_74780_a("output", multiplier2 * ((TileEntityWaterGenerator)te).water / 100.0);
                        }
                        else {
                            tag.func_74780_a("output", DataHelper.getDouble(TileEntityBaseGenerator.class, "production", te));
                        }
                        return tag;
                    }
                    if (te instanceof TileEntityWindGenerator) {
                        final double production = DataHelper.getDouble(TileEntityBaseGenerator.class, "production", te);
                        final boolean active = production > 0.0 && energy.getEnergy() < 4.0;
                        final double multiplier3 = DataHelper.getDouble(TileEntityWindGenerator.class, "energyMultiplier", te);
                        tag.func_74780_a("multiplier", multiplier3 * 0.1);
                        tag.func_74757_a("active", active);
                        tag.func_74780_a("output", active ? production : 0.0);
                        final int obstructedBlocks = DataHelper.getInt(TileEntityWindGenerator.class, "obstructedBlockCount", te);
                        tag.func_74768_a("height", te.func_174877_v().func_177956_o());
                        tag.func_74768_a("obstructedBlocks", obstructedBlocks);
                        tag.func_74780_a("wind", WorldData.get(te.func_145831_w()).windSim.getWindAt((double)te.func_174877_v().func_177956_o()) * (1.0 - obstructedBlocks / 567.0));
                        return tag;
                    }
                }
            }
            if (te instanceof TileEntitySemifluidGenerator) {
                final Energy energy = (Energy)((TileEntitySemifluidGenerator)te).getComponent((Class)Energy.class);
                tag.func_74780_a("energy", energy.getEnergy());
                tag.func_74780_a("capacity", energy.getCapacity());
                tag.func_74780_a("output", ((TileEntitySemifluidGenerator)te).isConverting() ? DataHelper.getDouble(TileEntityBaseGenerator.class, "production", te) : 0.0);
                tag.func_74757_a("active", ((TileEntitySemifluidGenerator)te).isConverting());
                final Fluids fluids = (Fluids)((TileEntitySemifluidGenerator)te).getComponent((Class)Fluids.class);
                FluidInfo.addTank("tank", tag, fluids.getFluidTank("fluid"));
                return tag;
            }
            if (te instanceof TileEntityStirlingGenerator) {
                final double production2 = DataHelper.getDouble(TileEntityConversionGenerator.class, "lastProduction", te);
                tag.func_74757_a("active", production2 > 0.0);
                tag.func_74780_a("output", production2);
                tag.func_74780_a("multiplier", DataHelper.getDouble(TileEntityStirlingGenerator.class, "productionpeerheat", te));
                return tag;
            }
            if (te instanceof TileEntityGeoGenerator) {
                final Energy energy = (Energy)((TileEntityGeoGenerator)te).getComponent((Class)Energy.class);
                tag.func_74780_a("energy", energy.getEnergy());
                tag.func_74780_a("capacity", energy.getCapacity());
                final boolean active2 = ((TileEntityGeoGenerator)te).getActive();
                tag.func_74757_a("active", active2);
                tag.func_74780_a("output", active2 ? DataHelper.getDouble(TileEntityBaseGenerator.class, "production", te) : 0.0);
                final Fluids fluids2 = (Fluids)((TileEntityGeoGenerator)te).getComponent((Class)Fluids.class);
                FluidInfo.addTank("tank", tag, fluids2.getFluidTank("fluid"));
                return tag;
            }
            if (te instanceof TileEntityKineticGenerator) {
                final boolean active3 = ((TileEntityKineticGenerator)te).getActive();
                tag.func_74757_a("active", active3);
                tag.func_74780_a("output", DataHelper.getDouble(TileEntityConversionGenerator.class, "lastProduction", te));
                tag.func_74780_a("multiplier", DataHelper.getDouble(TileEntityKineticGenerator.class, "euPerKu", te));
                return tag;
            }
            if (te instanceof TileEntityElectricKineticGenerator) {
                final TileEntityElectricKineticGenerator generator = (TileEntityElectricKineticGenerator)te;
                int counter = 0;
                for (int i = 0; i < generator.slotMotor.size(); ++i) {
                    if (!generator.slotMotor.get(i).func_190926_b()) {
                        ++counter;
                    }
                }
                tag.func_74768_a("motors", counter);
                final Energy energy2 = (Energy)generator.getComponent((Class)Energy.class);
                tag.func_74780_a("energy", energy2.getEnergy());
                tag.func_74780_a("capacity", energy2.getCapacity());
                tag.func_74757_a("active", energy2.getEnergy() > 0.0 && counter > 0);
                tag.func_74780_a("energyKU", generator.ku);
                final NBTTagCompound nbtTagCompound = tag;
                final String s = "capacityKU";
                generator.getClass();
                nbtTagCompound.func_74780_a(s, 1000.0);
                final ArrayList values2 = this.getHookValues(te);
                if (values2 != null) {
                    tag.func_74780_a("outputKU", (double)values2.get(0));
                }
                tag.func_74780_a("multiplier", (double)DataHelper.getFloat(TileEntityElectricKineticGenerator.class, "kuPerEU", te));
                return tag;
            }
            if (te instanceof TileEntityManualKineticGenerator) {
                tag.func_74780_a("energy", (double)((TileEntityManualKineticGenerator)te).currentKU);
                final NBTTagCompound nbtTagCompound2 = tag;
                final String s2 = "capacity";
                ((TileEntityManualKineticGenerator)te).getClass();
                nbtTagCompound2.func_74780_a(s2, 1000.0);
                return tag;
            }
            if (te instanceof TileEntitySteamKineticGenerator) {
                tag.func_74757_a("active", ((TileEntityBlock)te).getActive());
                tag.func_74780_a("outputKU", (double)((TileEntitySteamKineticGenerator)te).getKUoutput());
                final Field field = TileEntitySteamKineticGenerator.class.getDeclaredField("steamTank");
                field.setAccessible(true);
                FluidInfo.addTank("tank", tag, (FluidTank)field.get(te));
                return tag;
            }
            if (te instanceof TileEntityStirlingKineticGenerator) {
                tag.func_74757_a("active", ((TileEntityBlock)te).getActive());
                tag.func_74780_a("energyKU", (double)DataHelper.getInt(TileEntityStirlingKineticGenerator.class, "kUBuffer", te));
                tag.func_74780_a("capacityKU", (double)DataHelper.getInt(TileEntityStirlingKineticGenerator.class, "maxkUBuffer", te));
                tag.func_74780_a("energyHU", (double)DataHelper.getInt(TileEntityStirlingKineticGenerator.class, "heatbuffer", te));
                tag.func_74780_a("capacityHU", (double)DataHelper.getInt(TileEntityStirlingKineticGenerator.class, "maxHeatbuffer", te));
                tag.func_74780_a("multiplier", 3.0);
                return tag;
            }
            if (te instanceof TileEntityWaterKineticGenerator) {
                final TileEntityWaterKineticGenerator generator2 = (TileEntityWaterKineticGenerator)te;
                tag.func_74780_a("outputKU", (double)generator2.getKuOutput());
                tag.func_74780_a("waterFlow", (double)DataHelper.getInt(TileEntityWaterKineticGenerator.class, "waterFlow", te));
                tag.func_74780_a("multiplier", (double)DataHelper.getFloat(TileEntityWaterKineticGenerator.class, "outputModifier", te));
                tag.func_74768_a("height", generator2.func_174877_v().func_177956_o());
                if (generator2.rotorSlot.isEmpty()) {
                    tag.func_74780_a("health", -1.0);
                }
                else {
                    tag.func_74780_a("health", (double)(100.0f - generator2.rotorSlot.get().func_77952_i() * 100.0f / generator2.rotorSlot.get().func_77958_k()));
                }
                return tag;
            }
            if (te instanceof TileEntityWindKineticGenerator) {
                final TileEntityWindKineticGenerator generator3 = (TileEntityWindKineticGenerator)te;
                tag.func_74780_a("outputKU", (double)generator3.getKuOutput());
                tag.func_74780_a("wind", DataHelper.getDouble(TileEntityWindKineticGenerator.class, "windStrength", te));
                tag.func_74780_a("multiplier", (double)(generator3.getEfficiency() * TileEntityWindKineticGenerator.outputModifier));
                tag.func_74768_a("height", generator3.func_174877_v().func_177956_o());
                if (generator3.rotorSlot.isEmpty()) {
                    tag.func_74780_a("health", -1.0);
                }
                else {
                    tag.func_74780_a("health", (double)(100.0f - generator3.rotorSlot.get().func_77952_i() * 100.0f / generator3.rotorSlot.get().func_77958_k()));
                }
                return tag;
            }
            if (te instanceof TileEntityHeatSourceInventory) {
                final int buffer = ((TileEntityHeatSourceInventory)te).getHeatBuffer();
                tag.func_74768_a("energyHU", buffer);
                if (te instanceof TileEntityElectricHeatGenerator) {
                    final Energy energy3 = (Energy)((TileEntityElectricHeatGenerator)te).getComponent((Class)Energy.class);
                    tag.func_74780_a("energy", energy3.getEnergy());
                    tag.func_74780_a("capacity", energy3.getCapacity());
                    int counter2 = 0;
                    for (int j = 0; j < ((TileEntityElectricHeatGenerator)te).coilSlot.size(); ++j) {
                        if (!((TileEntityElectricHeatGenerator)te).coilSlot.get(j).func_190926_b()) {
                            ++counter2;
                        }
                    }
                    tag.func_74768_a("coils", counter2);
                    final boolean active = ((TileEntityHeatSourceInventory)te).getActive();
                    tag.func_74757_a("active", active);
                    tag.func_74768_a("outputHU", active ? ((TileEntityHeatSourceInventory)te).gettransmitHeat() : 0);
                    tag.func_74780_a("multiplier", DataHelper.getDouble(TileEntityElectricHeatGenerator.class, "outputMultiplier", te));
                    return tag;
                }
                if (te instanceof TileEntityFluidHeatGenerator) {
                    final boolean active2 = DataHelper.getInt(TileEntityFluidHeatGenerator.class, "production", te) > 0;
                    tag.func_74757_a("active", active2);
                    tag.func_74768_a("outputHU", active2 ? ((TileEntityHeatSourceInventory)te).gettransmitHeat() : 0);
                    FluidInfo.addTank("tank", tag, ((TileEntityFluidHeatGenerator)te).getFluidTank());
                    return tag;
                }
                if (te instanceof TileEntityLiquidHeatExchanger) {
                    FluidInfo.addTank("tank", tag, ((TileEntityLiquidHeatExchanger)te).inputTank);
                    FluidInfo.addTank("tank2", tag, ((TileEntityLiquidHeatExchanger)te).outputTank);
                    int counter = 0;
                    for (int i = 0; i < ((TileEntityLiquidHeatExchanger)te).heatexchangerslots.size(); ++i) {
                        if (((TileEntityLiquidHeatExchanger)te).heatexchangerslots.get(i) != null) {
                            ++counter;
                        }
                    }
                    final boolean active4 = buffer == 0;
                    tag.func_74757_a("active", active4);
                    tag.func_74768_a("outputHU", active4 ? ((TileEntityHeatSourceInventory)te).gettransmitHeat() : 0);
                    tag.func_74768_a("conductors", counter);
                    return tag;
                }
                if (te instanceof TileEntityRTHeatGenerator) {
                    int counter = 0;
                    for (int i = 0; i < ((TileEntityRTHeatGenerator)te).fuelSlot.size(); ++i) {
                        if (!((TileEntityRTHeatGenerator)te).fuelSlot.get(i).func_190926_b()) {
                            ++counter;
                        }
                    }
                    tag.func_74768_a("pellets", counter);
                    final boolean active4 = counter > 0;
                    tag.func_74757_a("active", active4);
                    tag.func_74768_a("outputHU", active4 ? ((TileEntityHeatSourceInventory)te).gettransmitHeat() : 0);
                    tag.func_74780_a("multiplier", (double)TileEntityRTHeatGenerator.outputMultiplier);
                    return tag;
                }
                if (te instanceof TileEntitySolidHeatGenerator) {
                    final boolean active2 = ((TileEntityBlock)te).getActive();
                    tag.func_74757_a("active", active2);
                    tag.func_74768_a("outputHU", active2 ? ((TileEntityHeatSourceInventory)te).gettransmitHeat() : 0);
                    tag.func_74768_a("energy", DataHelper.getInt(TileEntitySolidHeatGenerator.class, "heatbuffer", te) + ((TileEntitySolidHeatGenerator)te).getHeatBuffer());
                    return tag;
                }
            }
            if (te instanceof TileEntitySteamGenerator) {
                tag.func_74757_a("active", ((TileEntitySteamGenerator)te).getHeatInput() > 0);
                tag.func_74780_a("heatD", (double)((TileEntitySteamGenerator)te).getSystemHeat());
                tag.func_74768_a("outputmb", ((TileEntitySteamGenerator)te).getOutputMB());
                tag.func_74768_a("consumption", ((TileEntitySteamGenerator)te).getInputMB());
                tag.func_74768_a("heatChange", ((TileEntitySteamGenerator)te).getHeatInput());
                FluidInfo.addTank("tank", tag, ((TileEntitySteamGenerator)te).waterTank);
                tag.func_74780_a("calcification", (double)((TileEntitySteamGenerator)te).getCalcification());
                tag.func_74768_a("pressure", ((TileEntitySteamGenerator)te).getPressure());
                return tag;
            }
            if (te instanceof TileEntityCondenser) {
                tag.func_74757_a("active", true);
                final Energy energy = (Energy)((TileEntityCondenser)te).getComponent((Class)Energy.class);
                tag.func_74780_a("energy", energy.getEnergy());
                tag.func_74780_a("capacity", energy.getCapacity());
                final NBTTagCompound nbtTagCompound3 = tag;
                final String s3 = "progress";
                final double n = ((TileEntityCondenser)te).progress * 100.0;
                ((TileEntityCondenser)te).getClass();
                nbtTagCompound3.func_74780_a(s3, n / 10000.0);
                FluidInfo.addTank("tank", tag, ((TileEntityCondenser)te).getInputTank());
                FluidInfo.addTank("tank2", tag, ((TileEntityCondenser)te).getOutputTank());
                return tag;
            }
            if (te instanceof TileEntityFluidRegulator) {
                final TileEntityFluidRegulator regulator = (TileEntityFluidRegulator)te;
                final int mode = DataHelper.getInt(TileEntityFluidRegulator.class, "mode", te);
                tag.func_74757_a("active", true);
                final Energy energy2 = (Energy)regulator.getComponent((Class)Energy.class);
                tag.func_74780_a("energy", energy2.getEnergy());
                tag.func_74780_a("capacity", energy2.getCapacity());
                tag.func_74780_a("outputmb", (mode == 0) ? (regulator.getoutputmb() / 20.0) : ((double)regulator.getoutputmb()));
                FluidInfo.addTank("tank", tag, regulator.getFluidTank());
                return tag;
            }
            if (te instanceof TileEntityReactorChamberElectric) {
                return this.getReactorData(((TileEntityReactorChamberElectric)te).getReactorInstance());
            }
            if (te instanceof TileEntityNuclearReactorElectric) {
                return this.getReactorData((TileEntityNuclearReactorElectric)te);
            }
            if (te instanceof TileEntityReactorVessel) {
                return this.getReactorData(((TileEntityReactorVessel)te).getReactorInstance());
            }
        }
        catch (final Throwable t) {}
        return null;
    }
    
    private boolean isActive(final TileEntity te) {
        if (te instanceof TileEntityGeoGenerator || te instanceof TileEntityStirlingGenerator || te instanceof TileEntitySolarGenerator) {
            return ((TileEntityBlock)te).getActive();
        }
        return te instanceof TileEntityBaseGenerator && ((TileEntityBaseGenerator)te).isConverting();
    }
    
    private NBTTagCompound getReactorData(final TileEntityNuclearReactorElectric reactor) {
        if (reactor == null) {
            return null;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("heat", reactor.getHeat());
        tag.func_74768_a("maxHeat", reactor.getMaxHeat());
        tag.func_74757_a("active", reactor.produceEnergy());
        if (reactor.isFluidCooled()) {
            tag.func_74780_a("outputmb", (double)(reactor.EmitHeat / 20));
        }
        else {
            tag.func_74780_a("output", reactor.getReactorEUEnergyOutput());
        }
        final IInventory inventory = (IInventory)reactor;
        final int slotCount = inventory.func_70302_i_();
        int dmgLeft = 0;
        for (int i = 0; i < slotCount; ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (stack != null) {
                dmgLeft = Math.max(dmgLeft, getNuclearCellTimeLeft(stack));
            }
        }
        tag.func_74768_a("timeLeft", dmgLeft * reactor.getTickRate() / 20);
        FluidInfo.addTank("tank", tag, (FluidTank)reactor.inputTank);
        FluidInfo.addTank("tank2", tag, (FluidTank)reactor.outputTank);
        return tag;
    }
    
    private static int getNuclearCellTimeLeft(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        final Item item = stack.func_77973_b();
        if (item instanceof ItemReactorUranium || item instanceof ItemReactorLithiumCell) {
            return ((ICustomDamageItem)item).getMaxCustomDamage(stack) - ((ICustomDamageItem)item).getCustomDamage(stack);
        }
        if (item.getClass().getName().equals("com.sm.FirstMod.items.ItemCoaxiumRod") || item.getClass().getName().equals("com.sm.FirstMod.items.ItemCesiumRod")) {
            return stack.func_77958_k() - getCoaxiumDamage(stack);
        }
        return 0;
    }
    
    private static int getCoaxiumDamage(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            return 0;
        }
        return stack.func_77978_p().func_74762_e("fuelRodDamage");
    }
    
    @Override
    public int getHeat(final World world, final BlockPos pos) {
        IReactor reactor = IC2ReactorHelper.getReactorAround(world, pos);
        if (reactor != null) {
            return reactor.getHeat();
        }
        reactor = IC2ReactorHelper.getReactor3x3(world, pos);
        if (reactor != null) {
            return reactor.getHeat();
        }
        return -1;
    }
    
    @Override
    public ArrayList getHookValues(final TileEntity te) {
        final ArrayList values = IC2Hooks.map.get(te);
        if (values == null) {
            IC2Hooks.map.put(te, null);
        }
        return values;
    }
    
    @Override
    public void registerBlocks(final RegistryEvent.Register<Block> event) {
        if (this.getProfile() == 0) {
            ModItems.blockAfsu = ModItems.register(event, (Block)new AFSU(), "afsu");
        }
        ModItems.blockSeedAnalyzer = ModItems.register(event, (Block)new SeedAnalyzer(), "seed_analyzer");
        ModItems.blockSeedLibrary = ModItems.register(event, (Block)new SeedLibrary(), "seed_library");
    }
    
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        if (this.getProfile() == 0) {
            event.getRegistry().register(new ItemAFSU(ModItems.blockAfsu).setRegistryName("afsu"));
        }
        event.getRegistry().register(new ItemBlock(ModItems.blockSeedAnalyzer).setRegistryName("seed_analyzer"));
        event.getRegistry().register(new ItemBlock(ModItems.blockSeedLibrary).setRegistryName("seed_library"));
        ModItems.itemThermometerDigital = ModItems.register(event, new ItemDigitalThermometer(), "thermometer_digital");
        if (this.getProfile() == 0) {
            ModItems.itemAFB = ModItems.register(event, (Item)new ItemAFB(), "afb");
            ModItems.itemAFSUUpgradeKit = ModItems.register(event, new ItemAFSUUpgradeKit(), "afsu_upgrade_kit");
        }
        ItemKitMain.register((Supplier<ItemKitBase>)ItemKitIC2::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardIC2::new);
    }
    
    @Override
    public void registerModels(final ModelRegistryEvent event) {
        if (this.getProfile() == 0) {
            ModItems.registerBlockModel(ModItems.blockAfsu, 0, "afsu");
        }
        ModItems.registerBlockModel(ModItems.blockSeedAnalyzer, 0, "seed_analyzer");
        ModItems.registerBlockModel(ModItems.blockSeedLibrary, 0, "seed_library");
        ModItems.registerItemModel(ModItems.itemThermometerDigital, 0, "thermometer_digital");
        if (this.getProfile() == 0) {
            ModItems.registerItemModel(ModItems.itemAFB, 0, "afb");
            ModItems.registerItemModel(ModItems.itemAFSUUpgradeKit, 0, "afsu_upgrade_kit");
        }
    }
    
    @Override
    public void registerTileEntities() {
        if (this.getProfile() == 0) {
            GameRegistry.registerTileEntity((Class)TileEntityAFSU.class, "energycontrol:afsu");
        }
        GameRegistry.registerTileEntity((Class)TileEntitySeedAnalyzer.class, "energycontrol:seed_analyzer");
        GameRegistry.registerTileEntity((Class)TileEntitySeedLibrary.class, "energycontrol:seed_library");
    }
    
    @Override
    public int getProfile() {
        return (ProfileManager.selected.style == Version.OLD) ? 1 : 0;
    }
    
    @Override
    public void loadOreInfo() {
        final Config config = MainConfig.get().getSub("worldgen");
        this.loadOre(BlockName.resource.getBlockState((IIdProvider)ResourceBlock.copper_ore).func_177230_c(), 1, config.getSub("copper"));
        this.loadOre(BlockName.resource.getBlockState((IIdProvider)ResourceBlock.lead_ore).func_177230_c(), 2, config.getSub("lead"));
        this.loadOre(BlockName.resource.getBlockState((IIdProvider)ResourceBlock.tin_ore).func_177230_c(), 3, config.getSub("tin"));
        this.loadOre(BlockName.resource.getBlockState((IIdProvider)ResourceBlock.uranium_ore).func_177230_c(), 4, config.getSub("uranium"));
    }
    
    private void loadOre(final Block block, final int meta, final Config config) {
        EnergyControl.oreHelper.put(OreHelper.getId(block, meta), new OreHelper(ConfigUtil.getInt(config, "minHeight"), ConfigUtil.getInt(config, "maxHeight"), ConfigUtil.getInt(config, "size"), ConfigUtil.getInt(config, "count")));
    }
}
