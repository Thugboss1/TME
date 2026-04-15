// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import com.zuxelus.energycontrol.items.cards.ItemCardBase;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.cards.ItemCardEnderIO;
import com.zuxelus.energycontrol.items.kits.ItemKitBase;
import java.util.function.Supplier;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.kits.ItemKitEnderIO;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import java.lang.reflect.Field;
import crazypants.enderio.machines.machine.solar.TileSolarPanel;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import crazypants.enderio.machines.machine.vat.TileVat;
import crazypants.enderio.base.machine.baselegacy.AbstractPoweredTaskEntity;
import crazypants.enderio.base.capacitor.CapacitorKey;
import crazypants.enderio.machines.machine.generator.combustion.CombustionMath;
import crazypants.enderio.api.capacitor.ICapacitorKey;
import net.minecraftforge.fluids.FluidTank;
import crazypants.enderio.machines.machine.generator.combustion.TileCombustionGenerator;
import crazypants.enderio.machines.machine.generator.stirling.TileStirlingGenerator;
import crazypants.enderio.base.machine.baselegacy.AbstractGeneratorEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import crazypants.enderio.powertools.machine.capbank.TileCapBank;
import crazypants.enderio.base.machine.baselegacy.AbstractPoweredMachineEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class CrossEnderIO extends CrossModBase
{
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("euType", "µI");
        if (te instanceof AbstractPoweredMachineEntity) {
            tag.func_74780_a("energy", (double)((AbstractPoweredMachineEntity)te).getEnergyStored());
            tag.func_74780_a("capacity", (double)((AbstractPoweredMachineEntity)te).getMaxEnergyStored());
            return tag;
        }
        if (te instanceof TileCapBank) {
            tag.func_74780_a("energy", (double)((TileCapBank)te).getEnergyStored());
            tag.func_74780_a("capacity", (double)((TileCapBank)te).getMaxEnergyStored());
            return tag;
        }
        return null;
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        return null;
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof AbstractPoweredMachineEntity) {
            final AbstractPoweredMachineEntity machine = (AbstractPoweredMachineEntity)te;
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74780_a("energy", (double)machine.getEnergyStored());
            tag.func_74780_a("capacity", (double)machine.getMaxEnergyStored());
            tag.func_74757_a("active", machine.isActive());
            if (machine.getPowerLossPerTick() > 0.0f) {
                tag.func_74780_a("leakage", (double)machine.getPowerLossPerTick());
            }
            if (te instanceof AbstractGeneratorEntity) {
                if (te instanceof TileStirlingGenerator) {
                    if (machine.isActive()) {
                        tag.func_74780_a("output", (double)machine.getPowerUsePerTick());
                    }
                    else {
                        tag.func_74780_a("output", 0.0);
                    }
                    tag.func_74780_a("efficiency", (double)(((TileStirlingGenerator)te).getBurnEfficiency() * 100.0f));
                }
                if (te instanceof TileCombustionGenerator) {
                    final TileCombustionGenerator comb = (TileCombustionGenerator)te;
                    tag.func_74780_a("output", (double)comb.getGeneratedLastTick());
                    FluidInfo.addTank("tank", tag, (FluidTank)comb.getFuelTank());
                    FluidInfo.addTank("tank2", tag, (FluidTank)comb.getCoolantTank());
                    try {
                        final Field field = AbstractPoweredMachineEntity.class.getDeclaredField("maxEnergyUsed");
                        field.setAccessible(true);
                        final ICapacitorKey maxEnergyUsed = (ICapacitorKey)field.get(te);
                        final CombustionMath math = new CombustionMath(CombustionMath.toCoolant(comb.getCoolantTank()), CombustionMath.toFuel(comb.getFuelTank()), maxEnergyUsed.getFloat(comb.getCapacitorData()), CapacitorKey.LEGACY_ENERGY_EFFICIENCY.getFloat(comb.getCapacitorData()));
                        tag.func_74780_a("usage1", (double)math.getTicksPerFuel());
                        tag.func_74780_a("usage2", (double)math.getTicksPerCoolant());
                    }
                    catch (final Throwable t) {}
                }
            }
            if (te instanceof AbstractPoweredTaskEntity) {
                if (machine.isActive()) {
                    tag.func_74780_a("usage", (double)machine.getPowerUsePerTick());
                }
                else {
                    tag.func_74780_a("usage", 0.0);
                }
                if (te instanceof TileVat) {
                    FluidInfo.addTank("tank", tag, ((TileVat)te).getInputTank(new FluidStack(FluidRegistry.WATER, 1000)));
                    FluidInfo.addTank("tank2", tag, ((TileVat)te).getOutputTanks()[0]);
                }
            }
            return tag;
        }
        if (te instanceof TileCapBank) {
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74780_a("energy", (double)((TileCapBank)te).getEnergyStored());
            tag2.func_74780_a("capacity", (double)((TileCapBank)te).getMaxEnergyStored());
            tag2.func_74780_a("maxInput", (double)((TileCapBank)te).getMaxInput());
            tag2.func_74780_a("maxOutput", (double)((TileCapBank)te).getMaxOutput());
            tag2.func_74780_a("diff", (double)((TileCapBank)te).getAverageIOPerTick());
            return tag2;
        }
        if (te instanceof TileSolarPanel) {
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74757_a("active", ((TileSolarPanel)te).getEnergyStored() > 0);
            tag2.func_74780_a("output", (double)((TileSolarPanel)te).getEnergyStored());
            tag2.func_74780_a("maxOutput", (double)((TileSolarPanel)te).getMaxEnergyStored());
            return tag2;
        }
        return null;
    }
    
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        ItemKitMain.register((Supplier<ItemKitBase>)ItemKitEnderIO::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardEnderIO::new);
    }
}
