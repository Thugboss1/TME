// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import net.minecraftforge.fluids.IFluidTank;
import java.util.ArrayList;
import techreborn.tiles.generator.fluid.TileFluidGenerator;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import reborncore.common.RebornCoreConfig;
import reborncore.common.powerSystem.PowerSystem;
import reborncore.api.power.IEnergyInterfaceTile;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import reborncore.common.powerSystem.PoweredItemContainerProvider;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import reborncore.common.powerSystem.forge.ForgePowerItemManager;
import techreborn.api.TechRebornAPI;
import net.minecraft.item.ItemStack;

public class CrossTechReborn extends CrossModBase
{
    @Override
    public ItemStack getItemStack(final String name) {
        switch (name) {
            case "glassfiber": {
                return new ItemStack(TechRebornAPI.getBlock("CABLE"), 1, 4);
            }
            case "carbon_plate": {
                return new ItemStack(TechRebornAPI.getItem("PLATES"), 1, 2);
            }
            case "energy_crystal": {
                return new ItemStack(TechRebornAPI.getItem("ENERGY_CRYSTAL"));
            }
            case "circuit": {
                return new ItemStack(TechRebornAPI.getItem("PARTS"), 1, 29);
            }
            default: {
                return ItemStack.field_190927_a;
            }
        }
    }
    
    @Override
    public ItemStack getChargedStack(final ItemStack stack) {
        final ForgePowerItemManager capEnergy = new ForgePowerItemManager(stack);
        capEnergy.setEnergyStored(capEnergy.getMaxEnergyStored());
        return stack;
    }
    
    @Override
    public ICapabilityProvider initCapabilities(final ItemStack stack) {
        if (Loader.isModLoaded("ic2")) {
            return null;
        }
        return (ICapabilityProvider)new PoweredItemContainerProvider(stack);
    }
    
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        if (te instanceof IEnergyInterfaceTile) {
            final NBTTagCompound tag = new NBTTagCompound();
            final IEnergyInterfaceTile storage = (IEnergyInterfaceTile)te;
            tag.func_74768_a("type", 12);
            tag.func_74778_a("euType", PowerSystem.getDisplayPower().abbreviation);
            if (PowerSystem.getDisplayPower() == PowerSystem.EnergySystem.EU) {
                tag.func_74780_a("storage", storage.getEnergy());
                tag.func_74780_a("maxStorage", storage.getMaxPower());
            }
            else {
                tag.func_74780_a("storage", storage.getEnergy() * RebornCoreConfig.euPerFU);
                tag.func_74780_a("maxStorage", storage.getMaxPower() * RebornCoreConfig.euPerFU);
            }
            return tag;
        }
        return null;
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        if (te instanceof TileFluidGenerator) {
            final List<FluidInfo> result = new ArrayList<FluidInfo>();
            result.add(new FluidInfo((IFluidTank)((TileFluidGenerator)te).tank));
            return result;
        }
        return null;
    }
}
