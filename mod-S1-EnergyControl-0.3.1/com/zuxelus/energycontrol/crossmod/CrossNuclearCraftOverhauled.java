// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import com.zuxelus.energycontrol.OreHelper;
import nc.init.NCBlocks;
import com.zuxelus.energycontrol.EnergyControl;
import nc.config.NCConfig;
import com.zuxelus.energycontrol.items.cards.ItemCardBase;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.cards.ItemCardNuclearCraft;
import com.zuxelus.energycontrol.items.kits.ItemKitBase;
import java.util.function.Supplier;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.kits.ItemKitNuclearCraft;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import nc.multiblock.fission.salt.MoltenSaltFissionLogic;
import nc.multiblock.fission.salt.tile.TileSaltFissionController;
import nc.multiblock.fission.solid.SolidFuelFissionLogic;
import nc.multiblock.fission.FissionReactor;
import nc.multiblock.fission.solid.tile.TileSolidFissionController;
import nc.tile.generator.TileSolarPanel;
import nc.tile.processor.TileFluidProcessor;
import nc.tile.processor.TileItemProcessor;
import nc.tile.generator.TileDecayGenerator;
import java.util.Iterator;
import net.minecraftforge.fluids.IFluidTank;
import nc.tile.internal.fluid.Tank;
import java.util.ArrayList;
import nc.tile.energyFluid.TileEnergyFluid;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import nc.multiblock.battery.tile.TileBattery;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class CrossNuclearCraftOverhauled extends CrossModBase
{
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        if (te instanceof TileBattery) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74778_a("euType", "RF");
            tag.func_74780_a("energy", (double)((TileBattery)te).getEnergyStored());
            tag.func_74780_a("capacity", (double)((TileBattery)te).getMaxEnergyStored());
            return tag;
        }
        return null;
    }
    
    @Override
    public int getHeat(final World world, final BlockPos pos) {
        for (int xoffset = -1; xoffset < 2; ++xoffset) {
            for (int yoffset = -1; yoffset < 2; ++yoffset) {
                for (int zoffset = -1; zoffset < 2; ++zoffset) {
                    final TileEntity te = world.func_175625_s(pos.func_177965_g(xoffset).func_177981_b(yoffset).func_177970_e(zoffset));
                }
            }
        }
        return -1;
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        if (te instanceof TileEnergyFluid) {
            final List<Tank> tanks = ((TileEnergyFluid)te).getTanks();
            final List<FluidInfo> result = new ArrayList<FluidInfo>();
            for (final Tank tank : tanks) {
                result.add(new FluidInfo((IFluidTank)tank));
            }
            return result;
        }
        return null;
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileDecayGenerator) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("type", 1);
            tag.func_74768_a("energy", ((TileDecayGenerator)te).getEnergyStored());
            tag.func_74768_a("capacity", ((TileDecayGenerator)te).getMaxEnergyStored());
            tag.func_74768_a("output", ((TileDecayGenerator)te).getGenerated());
            tag.func_74780_a("radiation", ((TileDecayGenerator)te).getRadiation());
            return tag;
        }
        if (te instanceof TileItemProcessor) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("type", 2);
            tag.func_74768_a("energy", ((TileItemProcessor)te).getEnergyStored());
            tag.func_74768_a("capacity", ((TileItemProcessor)te).getMaxEnergyStored());
            tag.func_74768_a("power", ((TileItemProcessor)te).getProcessPower());
            tag.func_74780_a("speedM", ((TileItemProcessor)te).getSpeedMultiplier());
            tag.func_74780_a("powerM", ((TileItemProcessor)te).getPowerMultiplier());
            tag.func_74768_a("time", ((TileItemProcessor)te).getProcessTime());
            return tag;
        }
        if (te instanceof TileFluidProcessor) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("type", 2);
            tag.func_74768_a("energy", ((TileFluidProcessor)te).getEnergyStored());
            tag.func_74768_a("capacity", ((TileFluidProcessor)te).getMaxEnergyStored());
            tag.func_74768_a("power", ((TileFluidProcessor)te).getProcessPower());
            tag.func_74780_a("speedM", ((TileFluidProcessor)te).getSpeedMultiplier());
            tag.func_74780_a("powerM", ((TileFluidProcessor)te).getPowerMultiplier());
            tag.func_74768_a("time", ((TileFluidProcessor)te).getProcessTime());
            return tag;
        }
        if (te instanceof TileSolarPanel) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("type", 4);
            tag.func_74768_a("energy", ((TileSolarPanel)te).getEnergyStored());
            tag.func_74768_a("capacity", ((TileSolarPanel)te).getMaxEnergyStored());
            tag.func_74768_a("output", ((TileSolarPanel)te).getGenerated());
            return tag;
        }
        if (te instanceof TileSolidFissionController) {
            final FissionReactor reactor = (FissionReactor)((TileSolidFissionController)te).getMultiblock();
            final SolidFuelFissionLogic logic = (SolidFuelFissionLogic)reactor.getLogic();
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74768_a("type", 8);
            tag2.func_74757_a("active", reactor.isReactorOn);
            tag2.func_74778_a("size", reactor.getInteriorLengthX() + "*" + reactor.getInteriorLengthY() + "*" + reactor.getInteriorLengthZ());
            tag2.func_74768_a("clusterCount", reactor.clusterCount);
            tag2.func_74780_a("meanEfficiency", reactor.meanEfficiency * 100.0);
            tag2.func_74780_a("outputRate", logic.heatingOutputRateFP);
            tag2.func_74780_a("sparsityEfficiencyMult", reactor.sparsityEfficiencyMult);
            tag2.func_74768_a("temp", logic.getTemperature());
            tag2.func_74772_a("rawHeating", reactor.rawHeating);
            tag2.func_74772_a("heat", logic.getNetClusterHeating());
            tag2.func_74778_a("level", String.format("%s / %s H", logic.heatBuffer.getHeatStored(), logic.heatBuffer.getHeatCapacity()));
            tag2.func_74772_a("cooling", -reactor.cooling);
            return tag2;
        }
        if (te instanceof TileSaltFissionController) {
            final FissionReactor reactor = (FissionReactor)((TileSaltFissionController)te).getMultiblock();
            final MoltenSaltFissionLogic logic2 = (MoltenSaltFissionLogic)reactor.getLogic();
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74768_a("type", 9);
            tag2.func_74757_a("active", reactor.isReactorOn);
            tag2.func_74778_a("size", reactor.getInteriorLengthX() + "*" + reactor.getInteriorLengthY() + "*" + reactor.getInteriorLengthZ());
            tag2.func_74768_a("clusterCount", reactor.clusterCount);
            tag2.func_74780_a("meanEfficiency", reactor.meanEfficiency * 100.0);
            tag2.func_74780_a("sparsityEfficiencyMult", reactor.sparsityEfficiencyMult);
            tag2.func_74768_a("temp", logic2.getTemperature());
            tag2.func_74772_a("rawHeating", reactor.rawHeating);
            tag2.func_74772_a("heat", logic2.getNetClusterHeating());
            tag2.func_74778_a("level", String.format("%s / %s H", logic2.heatBuffer.getHeatStored(), logic2.heatBuffer.getHeatCapacity()));
            tag2.func_74772_a("cooling", -reactor.cooling);
            return tag2;
        }
        return null;
    }
    
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        ItemKitMain.register((Supplier<ItemKitBase>)ItemKitNuclearCraft::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardNuclearCraft::new);
    }
    
    @Override
    public void loadOreInfo() {
        for (int i = 0; i < 8; ++i) {
            if (NCConfig.ore_gen[i]) {
                EnergyControl.oreHelper.put(OreHelper.getId(NCBlocks.ore, i), new OreHelper(NCConfig.ore_min_height[i], NCConfig.ore_max_height[i], NCConfig.ore_size[i] + 2, NCConfig.ore_rate[i]));
            }
        }
    }
}
