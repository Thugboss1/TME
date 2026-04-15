// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import com.zuxelus.energycontrol.items.cards.ItemCardBase;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.cards.ItemCardMekanism;
import com.zuxelus.energycontrol.items.kits.ItemKitBase;
import java.util.function.Supplier;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.kits.ItemKitMekanism;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import mekanism.generators.common.tile.TileEntityBioGenerator;
import mekanism.generators.common.tile.TileEntitySolarGenerator;
import mekanism.common.config.MekanismConfig;
import mekanism.generators.common.tile.TileEntityWindGenerator;
import mekanism.generators.common.tile.TileEntityGenerator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import mekanism.generators.common.tile.TileEntityGasGenerator;
import net.minecraftforge.fluids.IFluidTank;
import mekanism.generators.common.tile.TileEntityHeatGenerator;
import java.util.ArrayList;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import mekanism.generators.common.FusionReactor;
import mekanism.generators.common.tile.reactor.TileEntityReactorFrame;
import mekanism.common.util.MekanismUtils;
import mekanism.generators.common.content.turbine.SynchronizedTurbineData;
import mekanism.generators.common.tile.turbine.TileEntityTurbineCasing;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class CrossMekanismGenerators extends CrossModBase
{
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        final String euType = CrossMekanism.getEUType();
        if (te instanceof TileEntityTurbineCasing) {
            final SynchronizedTurbineData turbine = (SynchronizedTurbineData)((TileEntityTurbineCasing)te).structure;
            if (turbine == null) {
                return null;
            }
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("euType", euType);
            tag.func_74780_a("energy", MekanismUtils.convertToDisplay(turbine.electricityStored));
            tag.func_74780_a("capacity", MekanismUtils.convertToDisplay(turbine.getEnergyCapacity()));
            return tag;
        }
        else {
            if (!(te instanceof TileEntityReactorFrame)) {
                return null;
            }
            final FusionReactor reactor = ((TileEntityReactorFrame)te).fusionReactor;
            if (reactor == null) {
                return null;
            }
            final TileEntityReactorController controller = reactor.controller;
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74778_a("euType", euType);
            tag2.func_74780_a("energy", MekanismUtils.convertToDisplay(controller.electricityStored));
            tag2.func_74780_a("capacity", MekanismUtils.convertToDisplay(controller.maxEnergy));
            return tag2;
        }
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        final List<FluidInfo> result = new ArrayList<FluidInfo>();
        if (te instanceof TileEntityHeatGenerator) {
            result.add(new FluidInfo((IFluidTank)((TileEntityHeatGenerator)te).lavaTank));
            return result;
        }
        if (te instanceof TileEntityGasGenerator) {
            result.add(CrossMekanism.toFluidInfo(((TileEntityGasGenerator)te).fuelTank));
            return result;
        }
        if (te instanceof TileEntityTurbineCasing) {
            final SynchronizedTurbineData turbine = (SynchronizedTurbineData)((TileEntityTurbineCasing)te).structure;
            if (turbine == null) {
                return null;
            }
            final NBTTagCompound tag = new NBTTagCompound();
            result.add(new FluidInfo(turbine.fluidStored, turbine.getFluidCapacity()));
            return result;
        }
        else {
            if (!(te instanceof TileEntityReactorFrame)) {
                return null;
            }
            final FusionReactor reactor = ((TileEntityReactorFrame)te).fusionReactor;
            if (reactor == null) {
                return null;
            }
            final TileEntityReactorController controller = reactor.controller;
            result.add(CrossMekanism.toFluidInfo(controller.deuteriumTank));
            result.add(CrossMekanism.toFluidInfo(controller.tritiumTank));
            result.add(CrossMekanism.toFluidInfo(controller.fuelTank));
            result.add(new FluidInfo((IFluidTank)controller.waterTank));
            result.add(new FluidInfo((IFluidTank)controller.steamTank));
            return result;
        }
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityGenerator) {
            final NBTTagCompound tag = CrossMekanism.setStorage(te);
            if (te instanceof TileEntityHeatGenerator) {
                final double production = MekanismUtils.convertToDisplay(((TileEntityHeatGenerator)te).producingEnergy);
                tag.func_74780_a("output", production);
                tag.func_74757_a("active", production > 0.0);
                tag.func_74778_a("temp", CrossMekanism.getTempString(((TileEntityHeatGenerator)te).temperature));
                FluidInfo.addTank("tank", tag, ((TileEntityHeatGenerator)te).lavaTank);
            }
            if (te instanceof TileEntityWindGenerator) {
                final double production = MekanismUtils.convertToDisplay(MekanismConfig.current().generators.windGenerationMin.val() * ((TileEntityWindGenerator)te).getMultiplier());
                tag.func_74780_a("output", production);
                tag.func_74757_a("active", production > 0.0);
            }
            if (te instanceof TileEntitySolarGenerator) {
                final double production = MekanismUtils.convertToDisplay(((TileEntitySolarGenerator)te).getProduction());
                tag.func_74780_a("output", production);
                tag.func_74757_a("active", production > 0.0);
            }
            if (te instanceof TileEntityGasGenerator) {
                if (((TileEntityGasGenerator)te).getActive()) {
                    tag.func_74780_a("output", MekanismUtils.convertToDisplay(((TileEntityGasGenerator)te).generationRate * ((TileEntityGasGenerator)te).clientUsed));
                    tag.func_74757_a("active", true);
                }
                else {
                    tag.func_74780_a("output", 0.0);
                    tag.func_74757_a("active", false);
                }
                CrossMekanism.addTank("tank", tag, ((TileEntityGasGenerator)te).fuelTank);
            }
            if (te instanceof TileEntityBioGenerator) {
                if (((TileEntityBioGenerator)te).getActive()) {
                    tag.func_74780_a("output", MekanismUtils.convertToDisplay(MekanismConfig.current().generators.bioGeneration.val()));
                    tag.func_74757_a("active", true);
                }
                else {
                    tag.func_74780_a("output", 0.0);
                    tag.func_74757_a("active", false);
                }
                CrossMekanism.addTank("tank", tag, ((TileEntityBioGenerator)te).bioFuelSlot, "bioethanol");
            }
            return tag;
        }
        if (te instanceof TileEntityTurbineCasing) {
            final SynchronizedTurbineData turbine = (SynchronizedTurbineData)((TileEntityTurbineCasing)te).structure;
            if (turbine == null) {
                return null;
            }
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74778_a("euType", CrossMekanism.getEUType());
            tag2.func_74780_a("energy", MekanismUtils.convertToDisplay(turbine.electricityStored));
            tag2.func_74780_a("capacity", MekanismUtils.convertToDisplay(turbine.getEnergyCapacity()));
            final double energyMultiplier = MekanismConfig.current().general.maxEnergyPerSteam.val() / 28.0 * Math.min(turbine.blades, turbine.coils * MekanismConfig.current().generators.turbineBladesPerCoil.val());
            final double rate = turbine.lowerVolume * turbine.getDispersers() * MekanismConfig.current().generators.turbineDisperserGasFlow.val();
            tag2.func_74780_a("output", MekanismUtils.convertToDisplay(turbine.clientFlow * energyMultiplier));
            tag2.func_74780_a("flow_rate", (double)turbine.clientFlow);
            tag2.func_74780_a("max_flow_rate", Math.min(rate, turbine.vents * MekanismConfig.current().generators.turbineVentGasFlow.val()));
            tag2.func_74757_a("active", turbine.clientRotation > 0.0f);
            FluidInfo.addTank("tank", tag2, turbine.fluidStored);
            return tag2;
        }
        else {
            if (!(te instanceof TileEntityReactorFrame)) {
                return null;
            }
            final FusionReactor reactor = ((TileEntityReactorFrame)te).fusionReactor;
            if (reactor == null) {
                return null;
            }
            final TileEntityReactorController controller = reactor.controller;
            final NBTTagCompound tag3 = new NBTTagCompound();
            tag3.func_74778_a("euType", CrossMekanism.getEUType());
            tag3.func_74780_a("energy", MekanismUtils.convertToDisplay(controller.electricityStored));
            tag3.func_74780_a("capacity", MekanismUtils.convertToDisplay(controller.maxEnergy));
            tag3.func_74780_a("output", MekanismUtils.convertToDisplay(reactor.getPassiveGeneration(false, true)));
            tag3.func_74778_a("temp", CrossMekanism.getTempString(reactor.lastCaseTemperature));
            tag3.func_74778_a("plasma", CrossMekanism.getTempString(reactor.plasmaTemperature));
            tag3.func_74780_a("injection_rate", (double)reactor.injectionRate);
            CrossMekanism.addTank("tank", tag3, controller.deuteriumTank);
            CrossMekanism.addTank("tank2", tag3, controller.tritiumTank);
            CrossMekanism.addTank("tank3", tag3, controller.fuelTank);
            FluidInfo.addTank("tank4", tag3, controller.waterTank);
            FluidInfo.addTank("tank5", tag3, controller.steamTank);
            return tag3;
        }
    }
    
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        ItemKitMain.register((Supplier<ItemKitBase>)ItemKitMekanism::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardMekanism::new);
    }
}
