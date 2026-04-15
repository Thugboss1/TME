// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import com.zuxelus.energycontrol.items.cards.ItemCardBase;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.cards.ItemCardThermalExpansion;
import com.zuxelus.energycontrol.items.kits.ItemKitBase;
import java.util.function.Supplier;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.kits.ItemKitThermalExpansion;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import cofh.core.fluid.FluidTankCore;
import net.minecraft.item.ItemStack;
import java.lang.reflect.Field;
import cofh.thermalexpansion.block.machine.TileInsolator;
import cofh.thermalexpansion.block.machine.TileSmelter;
import cofh.thermalexpansion.item.ItemAugment;
import cofh.core.util.helpers.StringHelper;
import cofh.core.util.core.EnergyConfig;
import cofh.thermalexpansion.block.machine.TileMachineBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.IFluidTank;
import cofh.thermalexpansion.block.dynamo.TileDynamoBase;
import cofh.core.block.TileNameable;
import cofh.thermalexpansion.block.device.TileFluidBuffer;
import cofh.thermalexpansion.block.machine.TileBrewer;
import cofh.thermalexpansion.block.machine.TileRefinery;
import cofh.thermalexpansion.block.dynamo.TileDynamoMagmatic;
import cofh.thermalexpansion.block.dynamo.TileDynamoCompression;
import java.util.ArrayList;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import cofh.redstoneflux.api.IEnergyStorage;
import cofh.core.block.TilePowered;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class CrossThermalExpansion extends CrossModBase
{
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        if (te instanceof TilePowered) {
            final NBTTagCompound tag = new NBTTagCompound();
            final IEnergyStorage storage = ((TilePowered)te).getEnergyStorage();
            if (storage != null) {
                tag.func_74778_a("euType", "RF");
                tag.func_74780_a("storage", (double)storage.getEnergyStored());
                tag.func_74780_a("maxStorage", (double)storage.getMaxEnergyStored());
                return tag;
            }
        }
        return null;
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        final List<FluidInfo> result = new ArrayList<FluidInfo>();
        if (te instanceof TileDynamoCompression) {
            final IFluidTank tank0 = (IFluidTank)((TileDynamoCompression)te).getTank(0);
            final IFluidTank tank2 = (IFluidTank)((TileDynamoCompression)te).getTank(1);
            if (tank0 != null && tank2 != null) {
                result.add(new FluidInfo(tank0));
                result.add(new FluidInfo(tank2));
                return result;
            }
        }
        if (te instanceof TileDynamoMagmatic) {
            final IFluidTank tank0 = (IFluidTank)((TileDynamoMagmatic)te).getTank(0);
            final IFluidTank tank2 = (IFluidTank)((TileDynamoMagmatic)te).getTank(1);
            if (tank0 != null && tank2 != null) {
                result.add(new FluidInfo(tank0));
                result.add(new FluidInfo(tank2));
                return result;
            }
        }
        if (te instanceof TileRefinery) {
            final IFluidTank tank0 = (IFluidTank)((TileRefinery)te).getTank(0);
            final IFluidTank tank2 = (IFluidTank)((TileRefinery)te).getTank(1);
            if (tank0 != null && tank2 != null) {
                result.add(new FluidInfo(tank0));
                result.add(new FluidInfo(tank2));
                return result;
            }
        }
        if (te instanceof TileBrewer) {
            final IFluidTank tank0 = (IFluidTank)((TileBrewer)te).getTank(0);
            final IFluidTank tank2 = (IFluidTank)((TileBrewer)te).getTank(1);
            if (tank0 != null && tank2 != null) {
                result.add(new FluidInfo(tank0));
                result.add(new FluidInfo(tank2));
                return result;
            }
        }
        if (te instanceof TileFluidBuffer) {
            final IFluidTank tank0 = (IFluidTank)((TileFluidBuffer)te).getTank(0);
            final IFluidTank tank2 = (IFluidTank)((TileFluidBuffer)te).getTank(1);
            final IFluidTank tank3 = (IFluidTank)((TileFluidBuffer)te).getTank(2);
            if (tank0 != null && tank2 != null && tank3 != null) {
                result.add(new FluidInfo(tank0));
                result.add(new FluidInfo(tank2));
                result.add(new FluidInfo(tank3));
                return result;
            }
        }
        if (te instanceof TileNameable) {
            final IFluidTank tank4 = (IFluidTank)((TileNameable)te).getTank();
            if (tank4 != null) {
                result.add(new FluidInfo(tank4));
                return result;
            }
        }
        if (te instanceof TileDynamoBase) {
            final IFluidTank tank4 = (IFluidTank)((TileDynamoBase)te).getTank(0);
            if (tank4 != null) {
                result.add(new FluidInfo(tank4));
                return result;
            }
        }
        return null;
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        try {
            if (te instanceof TileMachineBase) {
                final NBTTagCompound tag = new NBTTagCompound();
                final TileMachineBase machine = (TileMachineBase)te;
                tag.func_74768_a("type", 1);
                tag.func_74757_a("active", machine.isActive);
                tag.func_74768_a("usage", machine.getInfoEnergyPerTick());
                tag.func_74778_a("rsmode", machine.getControl().name());
                final IEnergyStorage storage = machine.getEnergyStorage();
                if (storage != null) {
                    tag.func_74768_a("storage", storage.getEnergyStored());
                    tag.func_74768_a("maxStorage", storage.getMaxEnergyStored());
                }
                final Field field = TileMachineBase.class.getDeclaredField("energyConfig");
                field.setAccessible(true);
                final EnergyConfig energyConfig = (EnergyConfig)field.get(machine);
                tag.func_74778_a("power", String.format("%s-%s RF/t", energyConfig.minPower, energyConfig.maxPower));
                String augmentation = "";
                if (machine.getAugmentSlots().length == 0) {
                    augmentation = StringHelper.localize("info.cofh.upgradeRequired");
                }
                else {
                    for (int i = 0; i < machine.getAugmentSlots().length; ++i) {
                        final ItemStack stack = machine.getAugmentSlots()[i];
                        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemAugment) {
                            final ItemAugment item = (ItemAugment)stack.func_77973_b();
                            if (augmentation.equals("")) {
                                augmentation = StringHelper.localize(String.format("item.thermalexpansion.augment.%s.name", item.getAugmentIdentifier(stack)));
                            }
                            else {
                                augmentation = augmentation + "," + StringHelper.localize(String.format("item.thermalexpansion.augment.%s.name", item.getAugmentIdentifier(stack)));
                            }
                        }
                    }
                }
                tag.func_74778_a("augmentation", augmentation);
                if (te instanceof TileSmelter) {
                    tag.func_74768_a("type", 2);
                    if (((TileSmelter)machine).lockPrimary) {
                        tag.func_74778_a("lock", StringHelper.localize("gui.thermalexpansion.machine.smelter.modeLocked"));
                    }
                    else {
                        tag.func_74778_a("lock", StringHelper.localize("gui.thermalexpansion.machine.smelter.modeUnlocked"));
                    }
                }
                if (te instanceof TileInsolator) {
                    tag.func_74768_a("type", 3);
                    if (((TileInsolator)machine).lockPrimary) {
                        tag.func_74778_a("lock", StringHelper.localize("gui.thermalexpansion.machine.insolator.modeLocked"));
                    }
                    else {
                        tag.func_74778_a("lock", StringHelper.localize("gui.thermalexpansion.machine.insolator.modeUnlocked"));
                    }
                    final FluidTankCore tank = ((TileInsolator)machine).getTank();
                    tag.func_74778_a("water", String.format("%s / %s mB", tank.getFluidAmount(), tank.getCapacity()));
                }
                return tag;
            }
        }
        catch (final Throwable t) {}
        return null;
    }
    
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        ItemKitMain.register((Supplier<ItemKitBase>)ItemKitThermalExpansion::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardThermalExpansion::new);
    }
}
