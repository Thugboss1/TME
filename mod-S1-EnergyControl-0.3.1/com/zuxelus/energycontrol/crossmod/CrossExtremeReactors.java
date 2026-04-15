// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import com.zuxelus.energycontrol.items.cards.ItemCardBase;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.cards.ItemCardExtremeReactors;
import com.zuxelus.energycontrol.items.kits.ItemKitBase;
import java.util.function.Supplier;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.kits.ItemKitExtremeReactors;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidTankInfo;
import erogenousbeef.bigreactors.common.multiblock.IInputOutputPort;
import java.util.ArrayList;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import erogenousbeef.bigreactors.common.multiblock.MultiblockTurbine;
import erogenousbeef.bigreactors.common.multiblock.MultiblockReactor;
import erogenousbeef.bigreactors.common.multiblock.tileentity.TileEntityTurbinePartBase;
import erogenousbeef.bigreactors.common.multiblock.tileentity.TileEntityReactorPartBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class CrossExtremeReactors extends CrossModBase
{
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("euType", "FE");
        if (te instanceof TileEntityReactorPartBase) {
            final MultiblockReactor reactor = ((TileEntityReactorPartBase)te).getReactorController();
            if (reactor == null) {
                return null;
            }
            tag.func_74780_a("energy", (double)reactor.getEnergyStored());
            tag.func_74780_a("capacity", (double)reactor.getEnergyCapacity());
            return tag;
        }
        else {
            if (!(te instanceof TileEntityTurbinePartBase)) {
                return null;
            }
            final MultiblockTurbine turbine = ((TileEntityTurbinePartBase)te).getTurbine();
            if (turbine == null) {
                return null;
            }
            tag.func_74780_a("energy", (double)turbine.getEnergyStored());
            tag.func_74780_a("capacity", (double)turbine.getEnergyCapacity());
            return tag;
        }
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        if (te instanceof TileEntityReactorPartBase) {
            final MultiblockReactor reactor = ((TileEntityReactorPartBase)te).getReactorController();
            if (reactor == null) {
                return null;
            }
            if (reactor.isPassivelyCooled()) {
                return null;
            }
            final FluidTankInfo[] info = reactor.getCoolantContainer().getTankInfo(-1);
            final List<FluidInfo> result = new ArrayList<FluidInfo>();
            for (final FluidTankInfo tank : info) {
                result.add(new FluidInfo(tank.fluid, tank.capacity));
            }
            return result;
        }
        else {
            if (!(te instanceof TileEntityTurbinePartBase)) {
                return null;
            }
            final MultiblockTurbine turbine = ((TileEntityTurbinePartBase)te).getTurbine();
            if (turbine == null) {
                return null;
            }
            final IFluidHandler input = turbine.getFluidHandler(IInputOutputPort.Direction.Input);
            final IFluidHandler output = turbine.getFluidHandler(IInputOutputPort.Direction.Output);
            final List<FluidInfo> result2 = new ArrayList<FluidInfo>();
            result2.add(new FluidInfo(input.getTankProperties()[0].getContents(), input.getTankProperties()[0].getCapacity()));
            result2.add(new FluidInfo(output.getTankProperties()[0].getContents(), output.getTankProperties()[0].getCapacity()));
            return result2;
        }
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        final NBTTagCompound tag = new NBTTagCompound();
        if (te instanceof TileEntityReactorPartBase) {
            final MultiblockReactor reactor = ((TileEntityReactorPartBase)te).getReactorController();
            if (reactor == null) {
                return null;
            }
            tag.func_74757_a("active", reactor.getActive());
            tag.func_74757_a("cooling", reactor.isPassivelyCooled());
            tag.func_74780_a("fuelHeat", (double)reactor.getFuelHeat());
            tag.func_74780_a("heat", (double)reactor.getReactorHeat());
            tag.func_74780_a("energy", (double)reactor.getEnergyStored());
            tag.func_74780_a("capacity", (double)reactor.getEnergyCapacity());
            tag.func_74780_a("output", (double)reactor.getEnergyGeneratedLastTick());
            tag.func_74768_a("rods", reactor.getFuelRodCount());
            tag.func_74768_a("fuel", reactor.getFuelAmount());
            tag.func_74768_a("waste", reactor.getWasteAmount());
            tag.func_74768_a("fuelCapacity", reactor.getCapacity());
            tag.func_74780_a("consumption", (double)reactor.getFuelConsumedLastTick());
            final BlockPos min = reactor.getMinimumCoord();
            final BlockPos max = reactor.getMaximumCoord();
            tag.func_74778_a("size", String.format("%sx%sx%s", max.func_177958_n() - min.func_177958_n() + 1, max.func_177956_o() - min.func_177956_o() + 1, max.func_177952_p() - min.func_177952_p() + 1));
            return tag;
        }
        else {
            if (!(te instanceof TileEntityTurbinePartBase)) {
                return null;
            }
            final MultiblockTurbine turbine = ((TileEntityTurbinePartBase)te).getTurbine();
            if (turbine == null) {
                return null;
            }
            tag.func_74757_a("active", turbine.getActive());
            tag.func_74780_a("energy", (double)turbine.getEnergyStored());
            tag.func_74780_a("capacity", (double)turbine.getEnergyCapacity());
            tag.func_74780_a("output", (double)turbine.getEnergyGeneratedLastTick());
            tag.func_74780_a("speed", (double)turbine.getRotorSpeed());
            tag.func_74780_a("speedMax", (double)turbine.getMaxRotorSpeed());
            tag.func_74780_a("efficiency", (double)turbine.getRotorEfficiencyLastTick());
            tag.func_74780_a("consumption", (double)turbine.getFluidConsumedLastTick());
            tag.func_74768_a("blades", turbine.getNumRotorBlades());
            tag.func_74768_a("mass", turbine.getRotorMass());
            final BlockPos min = turbine.getMinimumCoord();
            final BlockPos max = turbine.getMaximumCoord();
            tag.func_74778_a("size", String.format("%sx%sx%s", max.func_177958_n() - min.func_177958_n() + 1, max.func_177956_o() - min.func_177956_o() + 1, max.func_177952_p() - min.func_177952_p() + 1));
            return tag;
        }
    }
    
    @Override
    public int getHeat(final World world, final BlockPos pos) {
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            final TileEntity te = world.func_175625_s(pos.func_177972_a(dir));
            if (te instanceof TileEntityReactorPartBase) {
                final MultiblockReactor reactor = ((TileEntityReactorPartBase)te).getReactorController();
                if (reactor != null) {
                    return (int)reactor.getReactorHeat();
                }
            }
        }
        return -1;
    }
    
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        ItemKitMain.register((Supplier<ItemKitBase>)ItemKitExtremeReactors::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardExtremeReactors::new);
    }
}
