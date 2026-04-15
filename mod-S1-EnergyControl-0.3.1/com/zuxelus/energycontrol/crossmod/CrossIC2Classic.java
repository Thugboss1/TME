// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import net.minecraftforge.client.event.ModelRegistryEvent;
import com.zuxelus.energycontrol.items.cards.ItemCardBase;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.cards.ItemCardIC2;
import com.zuxelus.energycontrol.items.kits.ItemKitBase;
import java.util.function.Supplier;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.kits.ItemKitIC2;
import com.zuxelus.energycontrol.init.ModItems;
import com.zuxelus.energycontrol.items.ItemDigitalThermometer;
import net.minecraftforge.event.RegistryEvent;
import com.zuxelus.energycontrol.hooks.IC2ClassicHooks;
import net.minecraft.item.Item;
import ic2.api.item.ICustomDamageItem;
import ic2.core.item.reactor.ItemReactorUraniumRod;
import ic2.api.classic.reactor.IChamberReactor;
import ic2.api.reactor.IReactor;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import ic2.core.block.generator.tile.TileEntitySteamReactorChamber;
import ic2.core.block.generator.tile.TileEntityReactorChamberElectric;
import ic2.core.block.generator.tile.TileEntityNuclearReactorElectric;
import ic2.core.block.generator.tile.TileEntityFuelBoiler;
import ic2.core.block.generator.tile.TileEntitySolarPanel;
import ic2.core.block.generator.tile.TileEntityBasicSteamTurbine;
import ic2.core.block.generator.tile.TileEntityWindGenerator;
import ic2.core.block.base.tile.TileEntityElectricBlock;
import ic2.core.IC2;
import ic2.core.block.generator.tile.TileEntityWaterGenerator;
import ic2.core.block.base.tile.TileEntityGeneratorBase;
import ic2.core.block.base.tile.TileEntityFuelGeneratorBase;
import ic2.api.classic.tile.machine.IEUStorage;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import ic2.core.block.generator.tile.TileEntityLiquidFuelGenerator;
import ic2.core.block.personal.tile.TileEntityPersonalTank;
import ic2.core.block.machine.low.TileEntityMachineTank;
import net.minecraftforge.fluids.IFluidTank;
import ic2.core.block.generator.tile.TileEntityNuclearSteamReactor;
import java.util.ArrayList;
import com.zuxelus.energycontrol.utils.FluidInfo;
import ic2.api.tile.IEnergyStorage;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import ic2.core.platform.lang.storage.Ic2InfoLang;
import java.util.List;
import ic2.api.item.IElectricItem;
import ic2.core.item.tool.ItemToolWrench;
import ic2.api.item.ElectricItem;
import ic2.api.item.IC2Items;
import net.minecraft.item.ItemStack;

public class CrossIC2Classic extends CrossModBase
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
    public void addEuInfo(final List<String> tooltip) {
        tooltip.add(Ic2InfoLang.euReaderSinkInfo.getLocalizedFormatted(new Object[] { 32 }));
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
        return null;
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        final List<FluidInfo> result = new ArrayList<FluidInfo>();
        if (te instanceof TileEntityNuclearSteamReactor) {
            result.add(new FluidInfo((IFluidTank)((TileEntityNuclearSteamReactor)te).getWaterTank()));
            result.add(new FluidInfo((IFluidTank)((TileEntityNuclearSteamReactor)te).getSteamTank()));
        }
        if (te instanceof TileEntityMachineTank) {
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineTank)te).tank));
        }
        if (te instanceof TileEntityPersonalTank) {
            result.add(new FluidInfo((IFluidTank)((TileEntityPersonalTank)te).tank));
        }
        if (te instanceof TileEntityLiquidFuelGenerator) {
            result.add(new FluidInfo((IFluidTank)((TileEntityLiquidFuelGenerator)te).tank));
        }
        if (result.size() == 0) {
            return null;
        }
        return result;
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        try {
            final NBTTagCompound tag = new NBTTagCompound();
            if (te instanceof IEUStorage) {
                tag.func_74780_a("energy", (double)((IEUStorage)te).getStoredEU());
                tag.func_74780_a("capacity", (double)((IEUStorage)te).getMaxEU());
                if (te instanceof TileEntityFuelGeneratorBase) {
                    tag.func_74757_a("active", ((TileEntityFuelGeneratorBase)te).fuel > 0);
                    tag.func_74780_a("output", (((TileEntityFuelGeneratorBase)te).fuel > 0) ? ((double)((TileEntityGeneratorBase)te).getOutput()) : 0.0);
                    tag.func_74768_a("fuel", ((TileEntityFuelGeneratorBase)te).fuel);
                    if (te instanceof TileEntityWaterGenerator) {
                        tag.func_74757_a("active", ((TileEntityFuelGeneratorBase)te).fuel > 0 || ((TileEntityWaterGenerator)te).water > 0);
                        tag.func_74780_a("output", (((TileEntityFuelGeneratorBase)te).fuel > 0) ? ((double)((TileEntityGeneratorBase)te).getOutput()) : (((TileEntityWaterGenerator)te).water * IC2.config.getInt("energyGeneratorWater") / 10000.0));
                    }
                }
                if (te instanceof TileEntityElectricBlock) {
                    final ArrayList values = this.getHookValues(te);
                    if (values != null) {
                        tag.func_74780_a("diff", (values.get(0) - values.get(20)) / 20.0);
                    }
                }
                if (te instanceof TileEntityWindGenerator) {
                    tag.func_74780_a("output", ((TileEntityWindGenerator)te).subProduction * 4.0);
                }
                if (te instanceof TileEntityBasicSteamTurbine) {
                    tag.func_74757_a("active", ((TileEntityBasicSteamTurbine)te).getActive());
                    final double speed = ((TileEntityBasicSteamTurbine)te).speed;
                    final ArrayList values2 = this.getHookValues(te);
                    if (values2 != null) {
                        tag.func_74780_a("output", (double)values2.get(0));
                    }
                    FluidInfo.addTank("tank", tag, ((TileEntityBasicSteamTurbine)te).tank);
                }
                return tag;
            }
            if (te instanceof TileEntitySolarPanel) {
                tag.func_74757_a("active", ((TileEntitySolarPanel)te).getActive());
                tag.func_74780_a("output", ((TileEntitySolarPanel)te).getActive() ? ((double)((TileEntitySolarPanel)te).getOutput()) : 0.0);
                return tag;
            }
            if (te instanceof TileEntityFuelBoiler) {
                final int realHeat = ((TileEntityFuelBoiler)te).heat / 30;
                tag.func_74768_a("heat", realHeat);
                tag.func_74768_a("maxHeat", 800);
                tag.func_74780_a("consumption", (realHeat >= 100) ? ((double)(realHeat * 0.32f / 160.0f)) : 0.0);
                tag.func_74780_a("outputmb", (realHeat >= 100) ? ((double)(int)(realHeat * 0.32f)) : 0.0);
                final IFluidTankProperties[] tanks = ((TileEntityFuelBoiler)te).getTankProperties();
                FluidInfo.addTank("tank", tag, tanks[0].getContents());
                FluidInfo.addTank("tank2", tag, tanks[1].getContents());
                return tag;
            }
            if (te instanceof TileEntityNuclearReactorElectric) {
                return this.getReactorData((TileEntityNuclearReactorElectric)te);
            }
            if (te instanceof TileEntityReactorChamberElectric) {
                final IReactor reactor = ((TileEntityReactorChamberElectric)te).getReactorInstance();
                if (reactor instanceof TileEntityNuclearReactorElectric) {
                    return this.getReactorData((TileEntityNuclearReactorElectric)reactor);
                }
            }
            if (te instanceof TileEntityNuclearSteamReactor) {
                return this.getReactorData((TileEntityNuclearSteamReactor)te);
            }
            if (te instanceof TileEntitySteamReactorChamber) {
                final IReactor reactor = (IReactor)((TileEntitySteamReactorChamber)te).getReactorInstance();
                if (reactor instanceof TileEntityNuclearSteamReactor) {
                    return this.getReactorData((TileEntityNuclearSteamReactor)reactor);
                }
            }
        }
        catch (final Throwable t) {}
        return null;
    }
    
    private NBTTagCompound getReactorData(final TileEntityNuclearReactorElectric reactor) {
        if (reactor == null) {
            return null;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("heat", reactor.getHeat());
        tag.func_74768_a("maxHeat", reactor.getMaxHeat());
        tag.func_74757_a("active", reactor.produceEnergy());
        tag.func_74768_a("output", (int)Math.round(reactor.getReactorEUEnergyOutput()));
        final IChamberReactor chamber = (IChamberReactor)reactor;
        final int size = chamber.getReactorSize();
        int dmgLeft = 0;
        for (int y = 0; y < 6; ++y) {
            for (int x = 0; x < size; ++x) {
                final ItemStack stack = chamber.getItemAt(x, y);
                if (!stack.func_190926_b()) {
                    dmgLeft = Math.max(dmgLeft, this.getNuclearCellTimeLeft(stack));
                }
            }
        }
        tag.func_74768_a("timeLeft", dmgLeft * reactor.getTickRate() / 20);
        return tag;
    }
    
    private NBTTagCompound getReactorData(final TileEntityNuclearSteamReactor reactor) {
        if (reactor == null) {
            return null;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("heat", reactor.getHeat());
        tag.func_74768_a("maxHeat", reactor.getMaxHeat());
        tag.func_74757_a("active", reactor.produceEnergy());
        tag.func_74780_a("consumption", reactor.output * 3.2 / 160.0);
        tag.func_74780_a("outputmb", reactor.output * 3.2);
        final IChamberReactor chamber = (IChamberReactor)reactor;
        final int size = chamber.getReactorSize();
        int dmgLeft = 0;
        for (int y = 0; y < 6; ++y) {
            for (int x = 0; x < size; ++x) {
                final ItemStack stack = chamber.getItemAt(x, y);
                if (!stack.func_190926_b()) {
                    dmgLeft = Math.max(dmgLeft, this.getNuclearCellTimeLeft(stack));
                }
            }
        }
        tag.func_74768_a("timeLeft", dmgLeft);
        FluidInfo.addTank("tank", tag, reactor.getWaterTank());
        FluidInfo.addTank("tank2", tag, reactor.getSteamTank());
        return tag;
    }
    
    private int getNuclearCellTimeLeft(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        final Item item = stack.func_77973_b();
        if (item instanceof ItemReactorUraniumRod) {
            return ((ICustomDamageItem)item).getMaxCustomDamage(stack) - ((ICustomDamageItem)item).getCustomDamage(stack);
        }
        return 0;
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
        final ArrayList values = IC2ClassicHooks.map.get(te);
        if (values == null) {
            IC2ClassicHooks.map.put(te, null);
        }
        return values;
    }
    
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        ModItems.itemThermometerDigital = ModItems.register(event, new ItemDigitalThermometer(), "thermometer_digital");
        ItemKitMain.register((Supplier<ItemKitBase>)ItemKitIC2::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardIC2::new);
    }
    
    @Override
    public void registerModels(final ModelRegistryEvent event) {
        ModItems.registerItemModel(ModItems.itemThermometerDigital, 0, "thermometer_digital");
    }
}
