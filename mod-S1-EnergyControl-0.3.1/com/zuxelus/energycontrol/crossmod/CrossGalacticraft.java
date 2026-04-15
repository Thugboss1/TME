// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import com.zuxelus.energycontrol.items.cards.ItemCardBase;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.cards.ItemCardGalacticraft;
import com.zuxelus.energycontrol.items.kits.ItemKitBase;
import java.util.function.Supplier;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.kits.ItemKitGalacticraft;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import com.zuxelus.energycontrol.hooks.GalacticraftHooks;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.block.state.IBlockState;
import micdoodle8.mods.galacticraft.core.tile.TileEntityCoalGenerator;
import micdoodle8.mods.galacticraft.core.tile.TileEntityOxygenDistributor;
import micdoodle8.mods.galacticraft.planets.venus.tile.TileEntitySolarArrayController;
import micdoodle8.mods.galacticraft.planets.mars.tile.TileEntityLaunchController;
import micdoodle8.mods.galacticraft.core.tile.TileEntitySolar;
import micdoodle8.mods.galacticraft.core.tile.TileEntityEnergyStorageModule;
import micdoodle8.mods.galacticraft.core.tile.TileEntityOxygenStorageModule;
import micdoodle8.mods.galacticraft.planets.mars.tile.TileEntityGasLiquefier;
import micdoodle8.mods.galacticraft.planets.asteroids.items.ItemAtmosphericValve;
import net.minecraft.item.ItemStack;
import micdoodle8.mods.galacticraft.planets.mars.tile.TileEntityMethaneSynthesizer;
import micdoodle8.mods.galacticraft.planets.mars.tile.TileEntityElectrolyzer;
import micdoodle8.mods.galacticraft.core.tile.TileEntityRefinery;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.block.properties.IProperty;
import micdoodle8.mods.galacticraft.core.blocks.BlockOxygenDetector;
import micdoodle8.mods.galacticraft.core.tile.TileEntityOxygenDetector;
import micdoodle8.mods.galacticraft.core.tile.TileEntityOxygenSealer;
import micdoodle8.mods.galacticraft.core.tile.TileEntityOxygenCollector;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidTankInfo;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import micdoodle8.mods.galacticraft.core.wrappers.IFluidHandlerWrapper;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import micdoodle8.mods.galacticraft.api.power.EnergySource;
import micdoodle8.mods.galacticraft.api.power.IEnergyHandlerGC;
import com.zuxelus.energycontrol.tileentities.TileEntityAFSU;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class CrossGalacticraft extends CrossModBase
{
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("euType", "gJ");
        if (te instanceof TileEntityAFSU) {
            return null;
        }
        if (te instanceof IEnergyHandlerGC) {
            final IEnergyHandlerGC storage = (IEnergyHandlerGC)te;
            tag.func_74780_a("energy", (double)storage.getEnergyStoredGC((EnergySource)null));
            tag.func_74780_a("capacity", (double)storage.getMaxEnergyStoredGC((EnergySource)null));
            return tag;
        }
        return null;
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        if (!(te instanceof IFluidHandlerWrapper)) {
            return null;
        }
        FluidTankInfo[] info = ((IFluidHandlerWrapper)te).getTankInfo((EnumFacing)null);
        final List<FluidInfo> result = new ArrayList<FluidInfo>();
        for (final FluidTankInfo tank : info) {
            result.add(new FluidInfo(tank.fluid, tank.capacity));
        }
        if (result.size() > 0) {
            return result;
        }
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            final FluidTankInfo[] tankInfo;
            info = (tankInfo = ((IFluidHandlerWrapper)te).getTankInfo(facing));
            for (final FluidTankInfo tank2 : tankInfo) {
                result.add(new FluidInfo(tank2.fluid, tank2.capacity));
            }
        }
        return result;
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        final NBTTagCompound tag = new NBTTagCompound();
        if (te instanceof TileEntityOxygenCollector) {
            tag.func_74778_a("status", GalacticraftHelper.getStatus((TileEntityOxygenCollector)te));
            tag.func_74780_a("oxygenPerTick", (double)(((TileEntityOxygenCollector)te).lastOxygenCollected * 20.0f));
            tag.func_74768_a("oxygenStored", ((TileEntityOxygenCollector)te).getOxygenStored());
            tag.func_74768_a("oxygenCapacity", ((TileEntityOxygenCollector)te).getMaxOxygenStored());
            tag.func_74780_a("energy", (double)((TileEntityOxygenCollector)te).storage.getEnergyStoredGC());
            tag.func_74780_a("capacity", (double)((TileEntityOxygenCollector)te).storage.getCapacityGC());
            return tag;
        }
        if (te instanceof TileEntityOxygenSealer) {
            tag.func_74778_a("status", GalacticraftHelper.getStatus((TileEntityOxygenSealer)te));
            tag.func_74780_a("oxygenUse", (double)(((TileEntityOxygenSealer)te).oxygenPerTick * 20));
            tag.func_74778_a("thermalStatus", GalacticraftHelper.getThermalStatus((TileEntityOxygenSealer)te));
            tag.func_74768_a("oxygenStored", ((TileEntityOxygenSealer)te).getOxygenStored());
            tag.func_74768_a("oxygenCapacity", ((TileEntityOxygenSealer)te).getMaxOxygenStored());
            tag.func_74780_a("energy", (double)((TileEntityOxygenSealer)te).storage.getEnergyStoredGC());
            tag.func_74780_a("capacity", (double)((TileEntityOxygenSealer)te).storage.getCapacityGC());
            return tag;
        }
        if (te instanceof TileEntityOxygenDetector) {
            final IBlockState state = world.func_180495_p(pos);
            if (state != null && state.func_177230_c() instanceof BlockOxygenDetector) {
                tag.func_74757_a("active", (boolean)state.func_177229_b((IProperty)BlockOxygenDetector.ACTIVE));
                tag.func_74778_a("oxygenDetected", ((boolean)state.func_177229_b((IProperty)BlockOxygenDetector.ACTIVE)) ? (TextFormatting.GREEN + I18n.func_74838_a("msg.ec.InfoPanelTrue")) : (TextFormatting.RED + I18n.func_74838_a("msg.ec.InfoPanelFalse")));
                return tag;
            }
            return null;
        }
        else {
            if (te instanceof TileEntityRefinery) {
                final TileEntityRefinery ref = (TileEntityRefinery)te;
                tag.func_74778_a("status", GalacticraftHelper.getStatus(ref));
                tag.func_74780_a("energy", (double)ref.storage.getEnergyStoredGC());
                tag.func_74780_a("capacity", (double)ref.storage.getCapacityGC());
                tag.func_74778_a("oilTank", String.format("%s / %s mB", ref.oilTank.getFluidAmount(), ref.oilTank.getCapacity()));
                tag.func_74778_a("fuelTank", String.format("%s / %s mB", ref.fuelTank.getFluidAmount(), ref.fuelTank.getCapacity()));
                return tag;
            }
            if (te instanceof TileEntityElectrolyzer) {
                final TileEntityElectrolyzer el = (TileEntityElectrolyzer)te;
                tag.func_74778_a("status", GalacticraftHelper.getStatus(el));
                tag.func_74780_a("energy", (double)el.storage.getEnergyStoredGC());
                tag.func_74780_a("capacity", (double)el.storage.getCapacityGC());
                tag.func_74778_a("waterTank", String.format("%s / %s mB", el.waterTank.getFluidAmount(), el.waterTank.getCapacity()));
                tag.func_74778_a("oxygenTank", String.format("%s / %s mB", el.liquidTank.getFluidAmount(), el.liquidTank.getCapacity()));
                tag.func_74778_a("hydrogenTank", String.format("%s / %s mB", el.liquidTank2.getFluidAmount(), el.liquidTank2.getCapacity()));
                return tag;
            }
            if (te instanceof TileEntityMethaneSynthesizer) {
                final TileEntityMethaneSynthesizer meth = (TileEntityMethaneSynthesizer)te;
                tag.func_74778_a("status", GalacticraftHelper.getStatus(meth));
                tag.func_74780_a("energy", (double)meth.storage.getEnergyStoredGC());
                tag.func_74780_a("capacity", (double)meth.storage.getCapacityGC());
                tag.func_74778_a("methaneTank", String.format("%s / %s mB", meth.liquidTank.getFluidAmount(), meth.liquidTank.getCapacity()));
                tag.func_74778_a("hydrogenTank", String.format("%s / %s mB", meth.gasTank.getFluidAmount(), meth.gasTank.getCapacity()));
                tag.func_74778_a("dioxideTank", String.format("%s / %s mB", meth.gasTank2.getFluidAmount(), meth.gasTank2.getCapacity()));
                int counter = 0;
                ItemStack stack = (ItemStack)meth.inventory.get(2);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemAtmosphericValve) {
                    counter = stack.func_190916_E();
                }
                tag.func_74768_a("valve", counter);
                counter = 0;
                stack = (ItemStack)meth.inventory.get(3);
                if (!stack.func_190926_b()) {
                    counter = stack.func_190916_E();
                }
                tag.func_74768_a("carbon", counter);
                return tag;
            }
            if (te instanceof TileEntityGasLiquefier) {
                final TileEntityGasLiquefier gas = (TileEntityGasLiquefier)te;
                tag.func_74778_a("status", GalacticraftHelper.getStatus(gas));
                tag.func_74780_a("energy", (double)gas.storage.getEnergyStoredGC());
                tag.func_74780_a("capacity", (double)gas.storage.getCapacityGC());
                tag.func_74778_a("gasTank", String.format("%s / %s mB", gas.gasTank.getFluidAmount(), gas.gasTank.getCapacity()));
                FluidStack liquid = gas.gasTank.getFluid();
                if (liquid != null && liquid.getFluid() != null) {
                    tag.func_74778_a("gasTankName", liquid.getFluid().getUnlocalizedName());
                }
                else {
                    tag.func_74778_a("gasTankName", "");
                }
                tag.func_74778_a("liquidTank", String.format("%s / %s mB", gas.liquidTank.getFluidAmount(), gas.liquidTank.getCapacity()));
                liquid = gas.liquidTank.getFluid();
                if (liquid != null && liquid.getFluid() != null) {
                    tag.func_74778_a("liquidTankName", liquid.getFluid().getUnlocalizedName());
                }
                else {
                    tag.func_74778_a("liquidTankName", "");
                }
                tag.func_74778_a("liquidTank2", String.format("%s / %s mB", gas.liquidTank2.getFluidAmount(), gas.liquidTank2.getCapacity()));
                liquid = gas.liquidTank2.getFluid();
                if (liquid != null && liquid.getFluid() != null) {
                    tag.func_74778_a("liquidTank2Name", liquid.getFluid().getUnlocalizedName());
                }
                else {
                    tag.func_74778_a("liquidTank2Name", "");
                }
                int counter2 = 0;
                final ItemStack stack2 = (ItemStack)gas.inventory.get(1);
                if (!stack2.func_190926_b() && stack2.func_77973_b() instanceof ItemAtmosphericValve) {
                    counter2 = stack2.func_190916_E();
                }
                tag.func_74768_a("valve", counter2);
                return tag;
            }
            if (te instanceof TileEntityOxygenStorageModule) {
                tag.func_74768_a("oxygenStored", ((TileEntityOxygenStorageModule)te).getOxygenStored());
                tag.func_74768_a("oxygenCapacity", ((TileEntityOxygenStorageModule)te).getMaxOxygenStored());
                return tag;
            }
            if (te instanceof TileEntityEnergyStorageModule) {
                tag.func_74780_a("energy", (double)((TileEntityEnergyStorageModule)te).storage.getEnergyStoredGC());
                tag.func_74780_a("capacity", (double)((TileEntityEnergyStorageModule)te).storage.getCapacityGC());
                final ArrayList values = this.getHookValues(te);
                if (values != null) {
                    tag.func_74780_a("diff", (values.get(0) - values.get(20)) / 20.0);
                }
                return tag;
            }
            if (te instanceof TileEntitySolar) {
                tag.func_74778_a("status", GalacticraftHelper.getStatus((TileEntitySolar)te));
                tag.func_74780_a("energy", (double)((TileEntitySolar)te).storage.getEnergyStoredGC());
                tag.func_74780_a("capacity", (double)((TileEntitySolar)te).storage.getCapacityGC());
                tag.func_74768_a("output", ((TileEntitySolar)te).generateWatts);
                tag.func_74780_a("boost", Math.round((((TileEntitySolar)te).getSolarBoost() - 1.0f) * 1000.0f) / 10.0);
                tag.func_74780_a("sunVisible", Math.round(((TileEntitySolar)te).solarStrength / 9.0f * 1000.0f) / 10.0);
                return tag;
            }
            if (te instanceof TileEntityLaunchController) {
                tag.func_74778_a("status", GalacticraftHelper.getStatus((TileEntityLaunchController)te));
                tag.func_74780_a("energy", (double)((TileEntityLaunchController)te).storage.getEnergyStoredGC());
                tag.func_74780_a("capacity", (double)((TileEntityLaunchController)te).storage.getCapacityGC());
                tag.func_74768_a("frequency", ((TileEntityLaunchController)te).frequency);
                tag.func_74768_a("target", ((TileEntityLaunchController)te).destFrequency);
                return tag;
            }
            if (te instanceof TileEntitySolarArrayController) {
                tag.func_74778_a("status", GalacticraftHelper.getStatus((TileEntitySolarArrayController)te));
                tag.func_74780_a("energy", (double)((TileEntitySolarArrayController)te).storage.getEnergyStoredGC());
                tag.func_74780_a("capacity", (double)((TileEntitySolarArrayController)te).storage.getCapacityGC());
                tag.func_74768_a("output", ((TileEntitySolarArrayController)te).generateWatts);
                tag.func_74780_a("boost", Math.round((((TileEntitySolarArrayController)te).getSolarBoost() - 1.0f) * 1000.0f) / 10.0);
                return tag;
            }
            if (te instanceof TileEntityOxygenDistributor) {
                tag.func_74778_a("status", GalacticraftHelper.getStatus((TileEntityOxygenDistributor)te));
                tag.func_74780_a("energy", (double)((TileEntityOxygenDistributor)te).storage.getEnergyStoredGC());
                tag.func_74780_a("capacity", (double)((TileEntityOxygenDistributor)te).storage.getCapacityGC());
                tag.func_74780_a("oxygenUse", (double)(((TileEntityOxygenDistributor)te).oxygenPerTick * 20));
                tag.func_74768_a("oxygenStored", ((TileEntityOxygenDistributor)te).getOxygenStored());
                tag.func_74768_a("oxygenCapacity", ((TileEntityOxygenDistributor)te).getMaxOxygenStored());
                return tag;
            }
            if (te instanceof TileEntityCoalGenerator) {
                tag.func_74780_a("output", (((TileEntityCoalGenerator)te).heatGJperTick > 30.0f) ? ((double)(((TileEntityCoalGenerator)te).heatGJperTick - 30.0f)) : 0.0);
                return tag;
            }
            return null;
        }
    }
    
    @Override
    public ArrayList getHookValues(final TileEntity te) {
        final ArrayList values = GalacticraftHooks.map.get(te);
        if (values == null) {
            GalacticraftHooks.map.put(te, null);
        }
        return values;
    }
    
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        ItemKitMain.register((Supplier<ItemKitBase>)ItemKitGalacticraft::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardGalacticraft::new);
    }
}
