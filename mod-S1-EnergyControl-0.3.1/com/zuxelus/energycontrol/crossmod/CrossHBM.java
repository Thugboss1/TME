// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import com.zuxelus.energycontrol.OreHelper;
import com.zuxelus.energycontrol.EnergyControl;
import com.hbm.config.WorldConfig;
import com.zuxelus.energycontrol.items.cards.ItemCardBase;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import com.zuxelus.energycontrol.items.cards.ItemCardHBM;
import com.zuxelus.energycontrol.items.kits.ItemKitBase;
import java.util.function.Supplier;
import com.zuxelus.energycontrol.items.kits.ItemKitMain;
import com.zuxelus.energycontrol.items.kits.ItemKitHBM;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import com.zuxelus.energycontrol.hooks.HBMHooks;
import com.hbm.interfaces.IItemFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.FluidStack;
import com.hbm.items.machine.ItemCatalyst;
import com.hbm.items.special.ItemAMSCore;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import com.hbm.util.ContaminationUtil;
import com.hbm.saveddata.RadiationSavedData;
import com.hbm.tileentity.machine.TileEntityGeiger;
import com.hbm.tileentity.machine.TileEntityCoreTitanium;
import com.hbm.items.machine.ItemRBMKRod;
import com.hbm.tileentity.machine.rbmk.TileEntityRBMKRod;
import com.hbm.tileentity.machine.rbmk.TileEntityRBMKBoiler;
import com.hbm.forgefluid.ModForgeFluids;
import com.hbm.items.ModItems;
import com.hbm.tileentity.machine.TileEntityTowerSmall;
import com.hbm.tileentity.machine.TileEntityTowerLarge;
import com.hbm.inventory.FusionRecipes;
import com.hbm.inventory.MachineRecipes;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import com.hbm.tileentity.machine.TileEntityReactorHatch;
import com.hbm.tileentity.machine.TileEntityMachineFluidTank;
import com.hbm.tileentity.machine.TileEntityMachineFractionTower;
import com.hbm.tileentity.machine.TileEntityMachineOrbus;
import com.hbm.tileentity.machine.TileEntitySolarBoiler;
import com.hbm.tileentity.machine.TileEntityBarrel;
import com.hbm.tileentity.machine.TileEntityMachineBoiler;
import net.minecraftforge.fluids.IFluidTank;
import java.util.ArrayList;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import com.hbm.tileentity.machine.TileEntityMachineReactorLarge;
import com.hbm.tileentity.machine.TileEntityMachineReactorSmall;
import com.hbm.tileentity.machine.rbmk.TileEntityRBMKBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.hbm.tileentity.machine.TileEntityFusionMultiblock;
import com.hbm.tileentity.machine.TileEntityFusionHatch;
import com.hbm.tileentity.machine.TileEntityWatzCore;
import net.minecraft.util.EnumFacing;
import com.hbm.tileentity.machine.TileEntityWatzHatch;
import com.hbm.tileentity.machine.TileEntityMachineRefinery;
import com.hbm.tileentity.machine.TileEntityMachinePumpjack;
import com.hbm.tileentity.machine.TileEntityMachineAssembler;
import com.hbm.tileentity.machine.TileEntityMachineOilWell;
import com.hbm.tileentity.machine.TileEntityAMSEmitter;
import com.hbm.tileentity.machine.TileEntityAMSBase;
import com.hbm.tileentity.machine.TileEntityAMSLimiter;
import com.hbm.tileentity.machine.TileEntityMachineRadGen;
import com.hbm.tileentity.machine.TileEntityMachineTurbofan;
import com.hbm.tileentity.machine.TileEntityMachineGasFlare;
import com.hbm.tileentity.machine.TileEntityMachineChemplant;
import com.hbm.tileentity.machine.TileEntityDummy;
import com.hbm.tileentity.machine.TileEntityChungus;
import com.hbm.tileentity.machine.TileEntityMachineCrystallizer;
import com.hbm.tileentity.machine.TileEntityMachinePlasmaHeater;
import com.hbm.tileentity.machine.TileEntityITER;
import com.hbm.tileentity.machine.TileEntityMachineIGenerator;
import com.hbm.tileentity.machine.TileEntityMachineLargeTurbine;
import com.hbm.tileentity.TileEntityProxyCombo;
import com.hbm.tileentity.machine.TileEntityMachineGasCent;
import com.hbm.tileentity.machine.TileEntityMachineCentrifuge;
import com.hbm.tileentity.machine.TileEntityMachineArcFurnace;
import com.hbm.tileentity.machine.TileEntityMachineBoilerElectric;
import com.hbm.tileentity.machine.TileEntityMachineShredder;
import com.hbm.tileentity.machine.TileEntityMachineTurbine;
import com.hbm.tileentity.machine.TileEntityMachineSPP;
import com.hbm.tileentity.machine.TileEntityMachineAmgen;
import com.hbm.blocks.ModBlocks;
import com.hbm.tileentity.machine.TileEntityMachineMiniRTG;
import com.hbm.tileentity.machine.TileEntityMachineRTG;
import com.hbm.tileentity.machine.TileEntityMachineSeleniumEngine;
import com.hbm.tileentity.machine.TileEntityMachineDiesel;
import com.hbm.tileentity.machine.TileEntityMachineCoal;
import com.hbm.tileentity.machine.TileEntityMachineBattery;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import com.hbm.items.machine.ItemBattery;
import net.minecraft.item.ItemStack;

public class CrossHBM extends CrossModBase
{
    @Override
    public boolean isElectricItem(final ItemStack stack) {
        return stack.func_77973_b() instanceof ItemBattery;
    }
    
    @Override
    public double dischargeItem(final ItemStack stack, final double needed, final int tier) {
        final ItemBattery item = (ItemBattery)stack.func_77973_b();
        final long amount = Math.min(Math.min((long)needed, item.getDischargeRate()), item.getCharge(stack));
        item.dischargeBattery(stack, amount);
        return (double)amount;
    }
    
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("euType", "HE");
        if (te instanceof TileEntityMachineBattery) {
            tag.func_74780_a("energy", (double)((TileEntityMachineBattery)te).getSPower());
            tag.func_74780_a("capacity", (double)((TileEntityMachineBattery)te).maxPower);
            return tag;
        }
        if (te instanceof TileEntityMachineCoal) {
            tag.func_74780_a("energy", (double)((TileEntityMachineCoal)te).getSPower());
            final NBTTagCompound nbtTagCompound = tag;
            final String s = "capacity";
            final TileEntityMachineCoal tileEntityMachineCoal = (TileEntityMachineCoal)te;
            nbtTagCompound.func_74780_a(s, 100000.0);
            return tag;
        }
        if (te instanceof TileEntityMachineDiesel) {
            tag.func_74780_a("energy", (double)((TileEntityMachineDiesel)te).getSPower());
            final NBTTagCompound nbtTagCompound2 = tag;
            final String s2 = "capacity";
            final TileEntityMachineDiesel tileEntityMachineDiesel = (TileEntityMachineDiesel)te;
            nbtTagCompound2.func_74780_a(s2, 50000.0);
            return tag;
        }
        if (te instanceof TileEntityMachineSeleniumEngine) {
            tag.func_74780_a("energy", (double)((TileEntityMachineSeleniumEngine)te).getSPower());
            final NBTTagCompound nbtTagCompound3 = tag;
            final String s3 = "capacity";
            final TileEntityMachineSeleniumEngine tileEntityMachineSeleniumEngine = (TileEntityMachineSeleniumEngine)te;
            nbtTagCompound3.func_74780_a(s3, 250000.0);
            return tag;
        }
        if (te instanceof TileEntityMachineRTG) {
            tag.func_74780_a("energy", (double)((TileEntityMachineRTG)te).getSPower());
            final NBTTagCompound nbtTagCompound4 = tag;
            final String s4 = "capacity";
            ((TileEntityMachineRTG)te).getClass();
            nbtTagCompound4.func_74780_a(s4, 90000.0);
            return tag;
        }
        if (te instanceof TileEntityMachineMiniRTG) {
            tag.func_74780_a("energy", (double)((TileEntityMachineMiniRTG)te).getSPower());
            tag.func_74780_a("capacity", (((TileEntityMachineMiniRTG)te).func_145838_q() == ModBlocks.machine_powerrtg) ? 50000.0 : 1400.0);
            return tag;
        }
        if (te instanceof TileEntityMachineAmgen) {
            tag.func_74780_a("energy", (double)((TileEntityMachineAmgen)te).getSPower());
            tag.func_74780_a("capacity", (double)((TileEntityMachineAmgen)te).maxPower);
            return tag;
        }
        if (te instanceof TileEntityMachineSPP) {
            tag.func_74780_a("energy", (double)((TileEntityMachineSPP)te).getSPower());
            final NBTTagCompound nbtTagCompound5 = tag;
            final String s5 = "capacity";
            final TileEntityMachineSPP tileEntityMachineSPP = (TileEntityMachineSPP)te;
            nbtTagCompound5.func_74780_a(s5, 100000.0);
            return tag;
        }
        if (te instanceof TileEntityMachineTurbine) {
            tag.func_74780_a("energy", (double)((TileEntityMachineTurbine)te).getSPower());
            final NBTTagCompound nbtTagCompound6 = tag;
            final String s6 = "capacity";
            final TileEntityMachineTurbine tileEntityMachineTurbine = (TileEntityMachineTurbine)te;
            nbtTagCompound6.func_74780_a(s6, 1000000.0);
            return tag;
        }
        if (te instanceof TileEntityMachineShredder) {
            tag.func_74780_a("energy", (double)((TileEntityMachineShredder)te).getPower());
            final NBTTagCompound nbtTagCompound7 = tag;
            final String s7 = "capacity";
            final TileEntityMachineShredder tileEntityMachineShredder = (TileEntityMachineShredder)te;
            nbtTagCompound7.func_74780_a(s7, 10000.0);
            return tag;
        }
        if (te instanceof TileEntityMachineBoilerElectric) {
            tag.func_74780_a("energy", (double)((TileEntityMachineBoilerElectric)te).getPower());
            final NBTTagCompound nbtTagCompound8 = tag;
            final String s8 = "capacity";
            final TileEntityMachineBoilerElectric tileEntityMachineBoilerElectric = (TileEntityMachineBoilerElectric)te;
            nbtTagCompound8.func_74780_a(s8, 10000.0);
            return tag;
        }
        if (te instanceof TileEntityMachineArcFurnace) {
            tag.func_74780_a("energy", (double)((TileEntityMachineArcFurnace)te).getPower());
            final NBTTagCompound nbtTagCompound9 = tag;
            final String s9 = "capacity";
            final TileEntityMachineArcFurnace tileEntityMachineArcFurnace = (TileEntityMachineArcFurnace)te;
            nbtTagCompound9.func_74780_a(s9, 50000.0);
            return tag;
        }
        if (te instanceof TileEntityMachineCentrifuge) {
            tag.func_74780_a("energy", (double)((TileEntityMachineCentrifuge)te).getPower());
            final NBTTagCompound nbtTagCompound10 = tag;
            final String s10 = "capacity";
            final TileEntityMachineCentrifuge tileEntityMachineCentrifuge = (TileEntityMachineCentrifuge)te;
            nbtTagCompound10.func_74780_a(s10, 100000.0);
            return tag;
        }
        if (te instanceof TileEntityMachineGasCent) {
            tag.func_74780_a("energy", (double)((TileEntityMachineGasCent)te).getPower());
            final NBTTagCompound nbtTagCompound11 = tag;
            final String s11 = "capacity";
            final TileEntityMachineGasCent tileEntityMachineGasCent = (TileEntityMachineGasCent)te;
            nbtTagCompound11.func_74780_a(s11, 100000.0);
            return tag;
        }
        if (te instanceof TileEntityProxyCombo) {
            final TileEntity base = ((TileEntityProxyCombo)te).getTile();
            if (base instanceof TileEntityMachineLargeTurbine) {
                tag.func_74780_a("energy", (double)((TileEntityMachineLargeTurbine)base).getSPower());
                final NBTTagCompound nbtTagCompound12 = tag;
                final String s12 = "capacity";
                final TileEntityMachineLargeTurbine tileEntityMachineLargeTurbine = (TileEntityMachineLargeTurbine)base;
                nbtTagCompound12.func_74780_a(s12, 1.0E8);
                return tag;
            }
            if (base instanceof TileEntityMachineIGenerator) {
                tag.func_74780_a("energy", (double)((TileEntityMachineIGenerator)base).getSPower());
                final NBTTagCompound nbtTagCompound13 = tag;
                final String s13 = "capacity";
                final TileEntityMachineIGenerator tileEntityMachineIGenerator = (TileEntityMachineIGenerator)base;
                nbtTagCompound13.func_74780_a(s13, 1000000.0);
                return tag;
            }
            if (base instanceof TileEntityITER) {
                tag.func_74780_a("energy", (double)((TileEntityITER)base).getPower());
                final NBTTagCompound nbtTagCompound14 = tag;
                final String s14 = "capacity";
                final TileEntityITER tileEntityITER = (TileEntityITER)base;
                nbtTagCompound14.func_74780_a(s14, 1.0E7);
                return tag;
            }
            if (base instanceof TileEntityMachinePlasmaHeater) {
                tag.func_74780_a("energy", (double)((TileEntityMachinePlasmaHeater)base).getPower());
                final NBTTagCompound nbtTagCompound15 = tag;
                final String s15 = "capacity";
                final TileEntityMachinePlasmaHeater tileEntityMachinePlasmaHeater = (TileEntityMachinePlasmaHeater)base;
                nbtTagCompound15.func_74780_a(s15, 1.0E8);
                return tag;
            }
            if (base instanceof TileEntityMachineCrystallizer) {
                tag.func_74780_a("energy", (double)((TileEntityMachineCrystallizer)base).getPower());
                final NBTTagCompound nbtTagCompound16 = tag;
                final String s16 = "capacity";
                final TileEntityMachineCrystallizer tileEntityMachineCrystallizer = (TileEntityMachineCrystallizer)base;
                nbtTagCompound16.func_74780_a(s16, 1000000.0);
                return tag;
            }
            if (base instanceof TileEntityChungus) {
                tag.func_74780_a("energy", (double)((TileEntityChungus)base).getSPower());
                final NBTTagCompound nbtTagCompound17 = tag;
                final String s17 = "capacity";
                final TileEntityChungus tileEntityChungus = (TileEntityChungus)base;
                nbtTagCompound17.func_74780_a(s17, 1.0E11);
                return tag;
            }
        }
        if (te instanceof TileEntityDummy) {
            final TileEntity base = te.func_145831_w().func_175625_s(((TileEntityDummy)te).target);
            if (base instanceof TileEntityMachineChemplant) {
                tag.func_74772_a("energy", ((TileEntityMachineChemplant)base).getPower());
                final NBTTagCompound nbtTagCompound18 = tag;
                final String s18 = "capacity";
                final TileEntityMachineChemplant tileEntityMachineChemplant = (TileEntityMachineChemplant)base;
                nbtTagCompound18.func_74772_a(s18, 100000L);
                return tag;
            }
            if (base instanceof TileEntityMachineGasFlare) {
                tag.func_74780_a("energy", (double)((TileEntityMachineGasFlare)base).getSPower());
                final NBTTagCompound nbtTagCompound19 = tag;
                final String s19 = "capacity";
                final TileEntityMachineGasFlare tileEntityMachineGasFlare = (TileEntityMachineGasFlare)base;
                nbtTagCompound19.func_74780_a(s19, 100000.0);
                return tag;
            }
            if (base instanceof TileEntityMachineTurbofan) {
                tag.func_74780_a("energy", (double)((TileEntityMachineTurbofan)base).getSPower());
                final NBTTagCompound nbtTagCompound20 = tag;
                final String s20 = "capacity";
                final TileEntityMachineTurbofan tileEntityMachineTurbofan = (TileEntityMachineTurbofan)base;
                nbtTagCompound20.func_74780_a(s20, 150000.0);
                return tag;
            }
            if (base instanceof TileEntityMachineRadGen) {
                tag.func_74780_a("energy", (double)((TileEntityMachineRadGen)base).getSPower());
                final NBTTagCompound nbtTagCompound21 = tag;
                final String s21 = "capacity";
                final TileEntityMachineRadGen tileEntityMachineRadGen = (TileEntityMachineRadGen)base;
                nbtTagCompound21.func_74780_a(s21, 100000.0);
                return tag;
            }
            if (base instanceof TileEntityAMSLimiter) {
                tag.func_74780_a("energy", (double)((TileEntityAMSLimiter)base).getPower());
                final NBTTagCompound nbtTagCompound22 = tag;
                final String s22 = "capacity";
                final TileEntityAMSLimiter tileEntityAMSLimiter = (TileEntityAMSLimiter)base;
                nbtTagCompound22.func_74780_a(s22, 1.0E7);
                return tag;
            }
            if (base instanceof TileEntityAMSBase) {
                tag.func_74780_a("energy", (double)((TileEntityAMSBase)base).getSPower());
                final NBTTagCompound nbtTagCompound23 = tag;
                final String s23 = "capacity";
                final TileEntityAMSBase tileEntityAMSBase = (TileEntityAMSBase)base;
                nbtTagCompound23.func_74780_a(s23, 1.0E15);
                return tag;
            }
            if (base instanceof TileEntityAMSEmitter) {
                tag.func_74780_a("energy", (double)((TileEntityAMSEmitter)base).getPower());
                final NBTTagCompound nbtTagCompound24 = tag;
                final String s24 = "capacity";
                final TileEntityAMSEmitter tileEntityAMSEmitter = (TileEntityAMSEmitter)base;
                nbtTagCompound24.func_74780_a(s24, 1.0E8);
                return tag;
            }
            if (base instanceof TileEntityMachineOilWell) {
                tag.func_74780_a("energy", (double)((TileEntityMachineOilWell)base).getPower());
                final NBTTagCompound nbtTagCompound25 = tag;
                final String s25 = "capacity";
                final TileEntityMachineOilWell tileEntityMachineOilWell = (TileEntityMachineOilWell)base;
                nbtTagCompound25.func_74780_a(s25, 100000.0);
                return tag;
            }
            if (base instanceof TileEntityMachineAssembler) {
                tag.func_74780_a("energy", (double)((TileEntityMachineAssembler)base).getPower());
                final NBTTagCompound nbtTagCompound26 = tag;
                final String s26 = "capacity";
                final TileEntityMachineAssembler tileEntityMachineAssembler = (TileEntityMachineAssembler)base;
                nbtTagCompound26.func_74780_a(s26, 100000.0);
                return tag;
            }
            if (base instanceof TileEntityMachinePumpjack) {
                tag.func_74780_a("energy", (double)((TileEntityMachinePumpjack)base).getPower());
                final NBTTagCompound nbtTagCompound27 = tag;
                final String s27 = "capacity";
                final TileEntityMachinePumpjack tileEntityMachinePumpjack = (TileEntityMachinePumpjack)base;
                nbtTagCompound27.func_74780_a(s27, 100000.0);
                return tag;
            }
            if (base instanceof TileEntityMachineRefinery) {
                tag.func_74780_a("energy", (double)((TileEntityMachineRefinery)base).getPower());
                final NBTTagCompound nbtTagCompound28 = tag;
                final String s28 = "capacity";
                final TileEntityMachineRefinery tileEntityMachineRefinery = (TileEntityMachineRefinery)base;
                nbtTagCompound28.func_74780_a(s28, 1000.0);
                return tag;
            }
        }
        if (te instanceof TileEntityWatzHatch) {
            for (final EnumFacing side : EnumFacing.field_176754_o) {
                final TileEntity core = te.func_145831_w().func_175625_s(te.func_174877_v().func_177967_a(side, 3));
                if (core instanceof TileEntityWatzCore) {
                    tag.func_74780_a("energy", (double)((TileEntityWatzCore)core).getSPower());
                    final NBTTagCompound nbtTagCompound29 = tag;
                    final String s29 = "capacity";
                    final TileEntityWatzCore tileEntityWatzCore = (TileEntityWatzCore)core;
                    nbtTagCompound29.func_74780_a(s29, 1.0E8);
                    return tag;
                }
            }
        }
        if (te instanceof TileEntityFusionHatch) {
            for (final EnumFacing side : EnumFacing.field_176754_o) {
                final TileEntity core = te.func_145831_w().func_175625_s(te.func_174877_v().func_177967_a(side, 8));
                if (core instanceof TileEntityFusionMultiblock) {
                    tag.func_74780_a("energy", (double)((TileEntityFusionMultiblock)core).getSPower());
                    final NBTTagCompound nbtTagCompound30 = tag;
                    final String s30 = "capacity";
                    final TileEntityFusionMultiblock tileEntityFusionMultiblock = (TileEntityFusionMultiblock)core;
                    nbtTagCompound30.func_74780_a(s30, 1.0E8);
                    return tag;
                }
            }
        }
        return null;
    }
    
    @Override
    public int getHeat(final World world, final BlockPos pos) {
        if (world == null) {
            return -1;
        }
        int t = -1;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            final TileEntity te = world.func_175625_s(pos.func_177972_a(dir));
            t = this.getHeat(te);
            if (t > 0) {
                return t;
            }
        }
        for (int xoffset = -3; xoffset < 4; ++xoffset) {
            for (int yoffset = -1; yoffset < 2; ++yoffset) {
                for (int zoffset = -3; zoffset < 4; ++zoffset) {
                    final TileEntity te2 = world.func_175625_s(pos.func_177965_g(xoffset).func_177981_b(yoffset).func_177970_e(zoffset));
                    t = this.getHeat(te2);
                    if (t > 0) {
                        return t;
                    }
                }
            }
        }
        return t;
    }
    
    private int getHeat(final TileEntity te) {
        if (te instanceof TileEntityRBMKBase) {
            return (int)((TileEntityRBMKBase)te).heat;
        }
        if (te instanceof TileEntityMachineReactorSmall) {
            return (int)Math.round(((TileEntityMachineReactorSmall)te).hullHeat * 1.0E-5 * 980.0 + 20.0);
        }
        if (te instanceof TileEntityMachineReactorLarge) {
            return (int)Math.round(((TileEntityMachineReactorLarge)te).hullHeat * 1.0E-5 * 980.0 + 20.0);
        }
        return -1;
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        final List<FluidInfo> result = new ArrayList<FluidInfo>();
        if (te instanceof TileEntityMachineCoal) {
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineCoal)te).tank));
            return result;
        }
        if (te instanceof TileEntityMachineDiesel) {
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineDiesel)te).tank));
            return result;
        }
        if (te instanceof TileEntityMachineSeleniumEngine) {
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineSeleniumEngine)te).tank));
            return result;
        }
        if (te instanceof TileEntityMachineTurbine) {
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineTurbine)te).tanks[0]));
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineTurbine)te).tanks[1]));
            return result;
        }
        if (te instanceof TileEntityMachineBoiler) {
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineBoiler)te).tanks[0]));
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineBoiler)te).tanks[1]));
            return result;
        }
        if (te instanceof TileEntityMachineBoilerElectric) {
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineBoilerElectric)te).tanks[0]));
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineBoilerElectric)te).tanks[1]));
            return result;
        }
        if (te instanceof TileEntityMachineGasCent) {
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineGasCent)te).tank));
            return result;
        }
        if (te instanceof TileEntityBarrel) {
            result.add(new FluidInfo((IFluidTank)((TileEntityBarrel)te).tank));
            return result;
        }
        if (te instanceof TileEntityProxyCombo) {
            final TileEntity base = ((TileEntityProxyCombo)te).getTile();
            if (base instanceof TileEntityMachineLargeTurbine) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineLargeTurbine)base).tanks[0]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineLargeTurbine)base).tanks[1]));
                return result;
            }
            if (base instanceof TileEntitySolarBoiler) {
                final IFluidTankProperties[] tanks = ((TileEntitySolarBoiler)base).getTankProperties();
                result.add(new FluidInfo(tanks[0].getContents(), tanks[0].getCapacity()));
                result.add(new FluidInfo(tanks[1].getContents(), tanks[1].getCapacity()));
                return result;
            }
            if (base instanceof TileEntityMachineIGenerator) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineIGenerator)base).tanks[0]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineIGenerator)base).tanks[1]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineIGenerator)base).tanks[2]));
                return result;
            }
            if (base instanceof TileEntityITER) {
                result.add(new FluidInfo((IFluidTank)((TileEntityITER)base).tanks[0]));
                result.add(new FluidInfo((IFluidTank)((TileEntityITER)base).tanks[1]));
                result.add(new FluidInfo((IFluidTank)((TileEntityITER)base).plasma));
                return result;
            }
            if (base instanceof TileEntityMachinePlasmaHeater) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachinePlasmaHeater)base).tanks[0]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachinePlasmaHeater)base).tanks[1]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachinePlasmaHeater)base).plasma));
                return result;
            }
            if (base instanceof TileEntityMachineOrbus) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineOrbus)base).tank));
                return result;
            }
            if (base instanceof TileEntityMachineFractionTower) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineFractionTower)base).tanks[0]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineFractionTower)base).tanks[1]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineFractionTower)base).tanks[2]));
                return result;
            }
            if (base instanceof TileEntityMachineCrystallizer) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineCrystallizer)base).tank));
                return result;
            }
        }
        if (te instanceof TileEntityDummy) {
            final TileEntity base = te.func_145831_w().func_175625_s(((TileEntityDummy)te).target);
            if (base instanceof TileEntityMachineChemplant) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineChemplant)base).tanks[0]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineChemplant)base).tanks[1]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineChemplant)base).tanks[2]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineChemplant)base).tanks[3]));
                return result;
            }
            if (base instanceof TileEntityMachineFluidTank) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineFluidTank)base).tank));
                return result;
            }
            if (base instanceof TileEntityMachineGasFlare) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineGasFlare)base).tank));
                return result;
            }
            if (base instanceof TileEntityMachineTurbofan) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineTurbofan)base).tank));
                return result;
            }
            if (base instanceof TileEntityAMSLimiter) {
                result.add(new FluidInfo((IFluidTank)((TileEntityAMSLimiter)base).tank));
                return result;
            }
            if (base instanceof TileEntityAMSBase) {
                result.add(new FluidInfo((IFluidTank)((TileEntityAMSBase)base).tanks[0]));
                result.add(new FluidInfo((IFluidTank)((TileEntityAMSBase)base).tanks[1]));
                result.add(new FluidInfo((IFluidTank)((TileEntityAMSBase)base).tanks[2]));
                result.add(new FluidInfo((IFluidTank)((TileEntityAMSBase)base).tanks[3]));
                return result;
            }
            if (base instanceof TileEntityAMSEmitter) {
                result.add(new FluidInfo((IFluidTank)((TileEntityAMSEmitter)base).tank));
                return result;
            }
            if (base instanceof TileEntityMachineOilWell) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineOilWell)base).tanks[0]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineOilWell)base).tanks[1]));
                return result;
            }
            if (base instanceof TileEntityMachinePumpjack) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachinePumpjack)base).tanks[0]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachinePumpjack)base).tanks[1]));
                return result;
            }
            if (base instanceof TileEntityMachineRefinery) {
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineRefinery)base).tanks[0]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineRefinery)base).tanks[1]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineRefinery)base).tanks[2]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineRefinery)base).tanks[3]));
                result.add(new FluidInfo((IFluidTank)((TileEntityMachineRefinery)base).tanks[4]));
                return result;
            }
        }
        if (te instanceof TileEntityMachineReactorSmall) {
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineReactorSmall)te).tanks[0]));
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineReactorSmall)te).tanks[1]));
            result.add(new FluidInfo((IFluidTank)((TileEntityMachineReactorSmall)te).tanks[2]));
            return result;
        }
        if (te instanceof TileEntityReactorHatch) {
            for (final EnumFacing side : EnumFacing.field_176754_o) {
                final TileEntity core = te.func_145831_w().func_175625_s(te.func_174877_v().func_177967_a(side, 2));
                if (core instanceof TileEntityMachineReactorLarge) {
                    result.add(new FluidInfo((IFluidTank)((TileEntityMachineReactorLarge)core).tanks[0]));
                    result.add(new FluidInfo((IFluidTank)((TileEntityMachineReactorLarge)core).tanks[1]));
                    result.add(new FluidInfo((IFluidTank)((TileEntityMachineReactorLarge)core).tanks[2]));
                    return result;
                }
            }
        }
        if (te instanceof TileEntityWatzHatch) {
            for (final EnumFacing side : EnumFacing.field_176754_o) {
                final TileEntity core = te.func_145831_w().func_175625_s(te.func_174877_v().func_177967_a(side, 3));
                if (core instanceof TileEntityWatzCore) {
                    result.add(new FluidInfo((IFluidTank)((TileEntityWatzCore)core).tank));
                    return result;
                }
            }
        }
        if (te instanceof TileEntityFusionHatch) {
            for (final EnumFacing side : EnumFacing.field_176754_o) {
                final TileEntity core = te.func_145831_w().func_175625_s(te.func_174877_v().func_177967_a(side, 8));
                if (core instanceof TileEntityFusionMultiblock) {
                    result.add(new FluidInfo((IFluidTank)((TileEntityFusionMultiblock)core).tanks[0]));
                    result.add(new FluidInfo((IFluidTank)((TileEntityFusionMultiblock)core).tanks[1]));
                    result.add(new FluidInfo((IFluidTank)((TileEntityFusionMultiblock)core).tanks[2]));
                    return result;
                }
            }
        }
        return null;
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        TileEntity te = world.func_175625_s(pos);
        if (te == null) {
            final IBlockState state = world.func_180495_p(pos);
            if (state.func_177230_c() != null && state.func_177230_c().getClass().getName().equals("com.hbm.blocks.machine.FactoryHatch")) {
                for (final EnumFacing dir : EnumFacing.field_176754_o) {
                    te = world.func_175625_s(pos.func_177972_a(dir));
                    if (te != null) {
                        break;
                    }
                }
            }
        }
        if (te instanceof TileEntityMachineBattery) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a("energy", ((TileEntityMachineBattery)te).getSPower());
            tag.func_74772_a("capacity", ((TileEntityMachineBattery)te).maxPower);
            final ArrayList values = this.getHookValues(te);
            if (values != null) {
                tag.func_74772_a("diff", (values.get(0) - values.get(20)) / 20L);
            }
            return tag;
        }
        if (te instanceof TileEntityMachineCoal) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74757_a("active", ((TileEntityMachineCoal)te).burnTime > 0);
            tag.func_74772_a("energy", ((TileEntityMachineCoal)te).getSPower());
            final NBTTagCompound nbtTagCompound = tag;
            final String s = "capacity";
            final TileEntityMachineCoal tileEntityMachineCoal = (TileEntityMachineCoal)te;
            nbtTagCompound.func_74772_a(s, 100000L);
            if (((TileEntityMachineCoal)te).burnTime > 0) {
                tag.func_74780_a("output", 25.0);
            }
            else {
                tag.func_74780_a("output", 0.0);
            }
            FluidInfo.addTank("tank", tag, ((TileEntityMachineCoal)te).tank);
            return tag;
        }
        if (te instanceof TileEntityMachineDiesel) {
            final NBTTagCompound tag = new NBTTagCompound();
            final TileEntityMachineDiesel diesel = (TileEntityMachineDiesel)te;
            if (diesel.hasAcceptableFuel() && diesel.tank.getFluidAmount() > 0) {
                tag.func_74757_a("active", true);
                tag.func_74780_a("output", (double)diesel.getHEFromFuel());
            }
            else {
                tag.func_74757_a("active", false);
                tag.func_74780_a("output", 0.0);
            }
            tag.func_74772_a("energy", ((TileEntityMachineDiesel)te).getSPower());
            final NBTTagCompound nbtTagCompound2 = tag;
            final String s2 = "capacity";
            final TileEntityMachineDiesel tileEntityMachineDiesel = (TileEntityMachineDiesel)te;
            nbtTagCompound2.func_74772_a(s2, 50000L);
            FluidInfo.addTank("tank", tag, ((TileEntityMachineDiesel)te).tank);
            return tag;
        }
        if (te instanceof TileEntityMachineSeleniumEngine) {
            final NBTTagCompound tag = new NBTTagCompound();
            final TileEntityMachineSeleniumEngine diesel2 = (TileEntityMachineSeleniumEngine)te;
            if (diesel2.hasAcceptableFuel() && diesel2.tank.getFluidAmount() > 0 && diesel2.pistonCount > 2) {
                tag.func_74757_a("active", true);
                tag.func_74780_a("output", diesel2.getHEFromFuel() * Math.pow(diesel2.pistonCount, 1.15));
            }
            else {
                tag.func_74757_a("active", false);
                tag.func_74780_a("output", 0.0);
            }
            tag.func_74772_a("energy", ((TileEntityMachineSeleniumEngine)te).getSPower());
            final NBTTagCompound nbtTagCompound3 = tag;
            final String s3 = "capacity";
            final TileEntityMachineSeleniumEngine tileEntityMachineSeleniumEngine = (TileEntityMachineSeleniumEngine)te;
            nbtTagCompound3.func_74772_a(s3, 250000L);
            FluidInfo.addTank("tank", tag, ((TileEntityMachineSeleniumEngine)te).tank);
            return tag;
        }
        if (te instanceof TileEntityMachineRTG) {
            final NBTTagCompound tag = new NBTTagCompound();
            if (((TileEntityMachineRTG)te).heat > 0) {
                tag.func_74757_a("active", true);
                tag.func_74780_a("output", (double)((TileEntityMachineRTG)te).heat);
            }
            else {
                tag.func_74757_a("active", false);
                tag.func_74780_a("output", 0.0);
            }
            tag.func_74772_a("energy", ((TileEntityMachineRTG)te).getSPower());
            final NBTTagCompound nbtTagCompound4 = tag;
            final String s4 = "capacity";
            ((TileEntityMachineRTG)te).getClass();
            nbtTagCompound4.func_74772_a(s4, 90000L);
            return tag;
        }
        if (te instanceof TileEntityMachineMiniRTG) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74757_a("active", true);
            tag.func_74780_a("output", (((TileEntityMachineMiniRTG)te).func_145838_q() == ModBlocks.machine_powerrtg) ? 2500.0 : 70.0);
            tag.func_74772_a("energy", ((TileEntityMachineMiniRTG)te).getSPower());
            tag.func_74772_a("capacity", (((TileEntityMachineMiniRTG)te).func_145838_q() == ModBlocks.machine_powerrtg) ? 50000L : 1400L);
            return tag;
        }
        if (te instanceof TileEntityMachineAmgen) {
            final NBTTagCompound tag = new NBTTagCompound();
            final double output = this.calcAmgenOutput(te.func_145831_w(), te.func_145838_q(), te.func_174877_v());
            tag.func_74757_a("active", output > 0.0);
            tag.func_74780_a("output", output);
            tag.func_74772_a("energy", ((TileEntityMachineAmgen)te).getSPower());
            tag.func_74772_a("capacity", ((TileEntityMachineAmgen)te).maxPower);
            return tag;
        }
        if (te instanceof TileEntityMachineSPP) {
            final NBTTagCompound tag = new NBTTagCompound();
            final double output = Math.max(((TileEntityMachineSPP)te).checkStructure() * 15, 0);
            tag.func_74757_a("active", output > 0.0);
            tag.func_74780_a("output", output);
            tag.func_74772_a("energy", ((TileEntityMachineSPP)te).getSPower());
            final NBTTagCompound nbtTagCompound5 = tag;
            final String s5 = "capacity";
            final TileEntityMachineSPP tileEntityMachineSPP = (TileEntityMachineSPP)te;
            nbtTagCompound5.func_74772_a(s5, 100000L);
            return tag;
        }
        if (te instanceof TileEntityMachineTurbine) {
            final TileEntityMachineTurbine turbine = (TileEntityMachineTurbine)te;
            final NBTTagCompound tag2 = new NBTTagCompound();
            final ArrayList values2 = this.getHookValues((TileEntity)turbine);
            if (values2 != null) {
                final Object[] outs = MachineRecipes.getTurbineOutput((turbine.tanks[0].getFluid() == null) ? null : turbine.tanks[0].getFluid().getFluid());
                if (outs != null) {
                    double cycles = 0.0;
                    for (int i = 0; i < 20; ++i) {
                        cycles += values2.get(i);
                    }
                    cycles /= 20.0;
                    tag2.func_74757_a("active", cycles > 0.0);
                    tag2.func_74780_a("consumption", (int)outs[2] * cycles);
                    tag2.func_74780_a("output", (int)outs[3] * cycles);
                    tag2.func_74780_a("outputmb", (int)outs[1] * cycles);
                }
                else {
                    tag2.func_74757_a("active", false);
                    tag2.func_74780_a("consumption", 0.0);
                    tag2.func_74780_a("output", 0.0);
                    tag2.func_74780_a("outputmb", 0.0);
                }
            }
            tag2.func_74772_a("energy", ((TileEntityMachineTurbine)te).getSPower());
            final NBTTagCompound nbtTagCompound6 = tag2;
            final String s6 = "capacity";
            final TileEntityMachineTurbine tileEntityMachineTurbine = (TileEntityMachineTurbine)te;
            nbtTagCompound6.func_74772_a(s6, 1000000L);
            FluidInfo.addTank("tank", tag2, ((TileEntityMachineTurbine)te).tanks[0]);
            FluidInfo.addTank("tank2", tag2, ((TileEntityMachineTurbine)te).tanks[1]);
            return tag2;
        }
        if (te instanceof TileEntityMachineShredder) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a("energy", ((TileEntityMachineShredder)te).getPower());
            final NBTTagCompound nbtTagCompound7 = tag;
            final String s7 = "capacity";
            final TileEntityMachineShredder tileEntityMachineShredder = (TileEntityMachineShredder)te;
            nbtTagCompound7.func_74772_a(s7, 10000L);
            return tag;
        }
        if (te instanceof TileEntityMachineBoiler) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a("hull", (long)(((TileEntityMachineBoiler)te).heat / 100));
            FluidInfo.addTank("tank", tag, ((TileEntityMachineBoiler)te).tanks[0]);
            FluidInfo.addTank("tank2", tag, ((TileEntityMachineBoiler)te).tanks[1]);
            return tag;
        }
        if (te instanceof TileEntityMachineBoilerElectric) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a("energy", ((TileEntityMachineBoilerElectric)te).getPower());
            final NBTTagCompound nbtTagCompound8 = tag;
            final String s8 = "capacity";
            final TileEntityMachineBoilerElectric tileEntityMachineBoilerElectric = (TileEntityMachineBoilerElectric)te;
            nbtTagCompound8.func_74772_a(s8, 10000L);
            tag.func_74772_a("hull", (long)(((TileEntityMachineBoilerElectric)te).heat / 100));
            final ArrayList values = this.getHookValues(te);
            if (values != null) {
                tag.func_74780_a("consumption", (double)values.get(0));
                tag.func_74780_a("outputmb", (double)values.get(1));
            }
            FluidInfo.addTank("tank", tag, ((TileEntityMachineBoilerElectric)te).tanks[0]);
            FluidInfo.addTank("tank2", tag, ((TileEntityMachineBoilerElectric)te).tanks[1]);
            return tag;
        }
        if (te instanceof TileEntityMachineArcFurnace) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a("energy", ((TileEntityMachineArcFurnace)te).getPower());
            final NBTTagCompound nbtTagCompound9 = tag;
            final String s9 = "capacity";
            final TileEntityMachineArcFurnace tileEntityMachineArcFurnace = (TileEntityMachineArcFurnace)te;
            nbtTagCompound9.func_74772_a(s9, 50000L);
            return tag;
        }
        if (te instanceof TileEntityMachineCentrifuge) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a("energy", ((TileEntityMachineCentrifuge)te).getPower());
            final NBTTagCompound nbtTagCompound10 = tag;
            final String s10 = "capacity";
            final TileEntityMachineCentrifuge tileEntityMachineCentrifuge = (TileEntityMachineCentrifuge)te;
            nbtTagCompound10.func_74772_a(s10, 100000L);
            return tag;
        }
        if (te instanceof TileEntityMachineGasCent) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a("energy", ((TileEntityMachineGasCent)te).getPower());
            final NBTTagCompound nbtTagCompound11 = tag;
            final String s11 = "capacity";
            final TileEntityMachineGasCent tileEntityMachineGasCent = (TileEntityMachineGasCent)te;
            nbtTagCompound11.func_74772_a(s11, 100000L);
            FluidInfo.addTank("tank", tag, ((TileEntityMachineGasCent)te).tank);
            return tag;
        }
        if (te instanceof TileEntityBarrel) {
            final NBTTagCompound tag = new NBTTagCompound();
            FluidInfo.addTank("tank", tag, ((TileEntityBarrel)te).tank);
            return tag;
        }
        if (te instanceof TileEntityProxyCombo) {
            final NBTTagCompound tag = new NBTTagCompound();
            final TileEntity base = ((TileEntityProxyCombo)te).getTile();
            if (base instanceof TileEntityMachineLargeTurbine) {
                final ArrayList values2 = this.getHookValues(base);
                if (values2 != null) {
                    tag.func_74757_a("active", values2.get(1) > 0);
                    tag.func_74780_a("consumption", (double)values2.get(0));
                    tag.func_74780_a("output", (double)values2.get(2));
                    tag.func_74780_a("outputmb", (double)values2.get(1));
                }
                tag.func_74772_a("energy", ((TileEntityMachineLargeTurbine)base).getSPower());
                final NBTTagCompound nbtTagCompound12 = tag;
                final String s12 = "capacity";
                final TileEntityMachineLargeTurbine tileEntityMachineLargeTurbine = (TileEntityMachineLargeTurbine)base;
                nbtTagCompound12.func_74772_a(s12, 100000000L);
                FluidInfo.addTank("tank", tag, ((TileEntityMachineLargeTurbine)base).tanks[0]);
                FluidInfo.addTank("tank2", tag, ((TileEntityMachineLargeTurbine)base).tanks[1]);
                return tag;
            }
            if (base instanceof TileEntitySolarBoiler) {
                final IFluidTankProperties[] tanks = ((TileEntitySolarBoiler)base).getTankProperties();
                final ArrayList values3 = this.getHookValues(base);
                if (values3 != null) {
                    tag.func_74780_a("heat", (double)values3.get(0));
                    tag.func_74780_a("consumption", (double)values3.get(1));
                    tag.func_74780_a("outputmb", (double)(values3.get(1) * 100));
                }
                FluidInfo.addTank("tank", tag, tanks[0].getContents());
                FluidInfo.addTank("tank2", tag, tanks[1].getContents());
                return tag;
            }
            if (base instanceof TileEntityMachineIGenerator) {
                final TileEntityMachineIGenerator generator = (TileEntityMachineIGenerator)base;
                final double output2 = this.calcIGeneratorOutput(generator);
                tag.func_74757_a("active", output2 > 0.0);
                tag.func_74780_a("output", output2);
                tag.func_74772_a("energy", generator.getSPower());
                tag.func_74772_a("capacity", 1000000L);
                tag.func_74768_a("temp", generator.temperature + 300);
                tag.func_74768_a("speed", generator.torque);
                FluidInfo.addTank("tank", tag, generator.tanks[0]);
                FluidInfo.addTank("tank2", tag, generator.tanks[1]);
                FluidInfo.addTank("tank3", tag, generator.tanks[2]);
                return tag;
            }
            if (base instanceof TileEntityITER) {
                final TileEntityITER reactor = (TileEntityITER)base;
                tag.func_74772_a("energy", reactor.getPower());
                tag.func_74772_a("capacity", 10000000L);
                final int output3 = FusionRecipes.getSteamProduction(reactor.plasmaType) * 20;
                tag.func_74780_a("consumption", reactor.isOn ? ((double)(output3 * 10)) : 0.0);
                tag.func_74780_a("outputmb", reactor.isOn ? ((double)output3) : 0.0);
                FluidInfo.addTank("tank", tag, reactor.tanks[0]);
                FluidInfo.addTank("tank2", tag, reactor.tanks[1]);
                FluidInfo.addTank("tank3", tag, reactor.plasma);
                return tag;
            }
            if (base instanceof TileEntityMachinePlasmaHeater) {
                final TileEntityMachinePlasmaHeater heater = (TileEntityMachinePlasmaHeater)base;
                tag.func_74772_a("energy", heater.getPower());
                tag.func_74772_a("capacity", 100000000L);
                FluidInfo.addTank("tank", tag, heater.tanks[0]);
                FluidInfo.addTank("tank2", tag, heater.tanks[1]);
                FluidInfo.addTank("tank3", tag, heater.plasma);
                return tag;
            }
            if (base instanceof TileEntityMachineOrbus) {
                FluidInfo.addTank("tank", tag, ((TileEntityMachineOrbus)base).tank);
                return tag;
            }
            if (base instanceof TileEntityMachineFractionTower) {
                FluidInfo.addTank("tank", tag, ((TileEntityMachineFractionTower)base).tanks[0]);
                FluidInfo.addTank("tank2", tag, ((TileEntityMachineFractionTower)base).tanks[1]);
                FluidInfo.addTank("tank3", tag, ((TileEntityMachineFractionTower)base).tanks[2]);
                return tag;
            }
            if (base instanceof TileEntityMachineCrystallizer) {
                tag.func_74780_a("consumption", (double)((TileEntityMachineCrystallizer)base).getPowerRequired());
                tag.func_74772_a("energy", ((TileEntityMachineCrystallizer)base).getPower());
                final NBTTagCompound nbtTagCompound13 = tag;
                final String s13 = "capacity";
                final TileEntityMachineCrystallizer tileEntityMachineCrystallizer = (TileEntityMachineCrystallizer)base;
                nbtTagCompound13.func_74772_a(s13, 1000000L);
                FluidInfo.addTank("tank", tag, ((TileEntityMachineCrystallizer)base).tank);
                return tag;
            }
            if (base instanceof TileEntityTowerLarge) {
                final ArrayList values2 = this.getHookValues(base);
                if (values2 != null) {
                    tag.func_74780_a("consumption", (double)values2.get(0));
                    tag.func_74780_a("outputmb", (double)values2.get(0));
                }
                FluidInfo.addTank("tank", tag, ((TileEntityTowerLarge)base).tanks[0]);
                FluidInfo.addTank("tank2", tag, ((TileEntityTowerLarge)base).tanks[1]);
                return tag;
            }
            if (base instanceof TileEntityTowerSmall) {
                final ArrayList values2 = this.getHookValues(base);
                if (values2 != null) {
                    tag.func_74780_a("consumption", (double)values2.get(0));
                    tag.func_74780_a("outputmb", (double)values2.get(0));
                }
                FluidInfo.addTank("tank", tag, ((TileEntityTowerSmall)base).tanks[0]);
                FluidInfo.addTank("tank2", tag, ((TileEntityTowerSmall)base).tanks[1]);
                return tag;
            }
            if (base instanceof TileEntityChungus) {
                final TileEntityChungus engine = (TileEntityChungus)base;
                final ArrayList values3 = this.getHookValues((TileEntity)engine);
                if (values3 != null) {
                    tag.func_74757_a("active", values3.get(1) > 0);
                    tag.func_74780_a("consumption", (double)values3.get(0));
                    tag.func_74780_a("output", (double)values3.get(1));
                    tag.func_74780_a("outputmb", (double)values3.get(2));
                }
                tag.func_74772_a("energy", engine.getSPower());
                tag.func_74772_a("capacity", 100000000000L);
                FluidInfo.addTank("tank", tag, engine.tanks[0]);
                FluidInfo.addTank("tank2", tag, engine.tanks[1]);
                return tag;
            }
        }
        if (te instanceof TileEntityDummy) {
            final TileEntity base2 = te.func_145831_w().func_175625_s(((TileEntityDummy)te).target);
            if (base2 instanceof TileEntityMachineChemplant) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                tag2.func_74772_a("energy", ((TileEntityMachineChemplant)base2).getPower());
                final NBTTagCompound nbtTagCompound14 = tag2;
                final String s14 = "capacity";
                final TileEntityMachineChemplant tileEntityMachineChemplant = (TileEntityMachineChemplant)base2;
                nbtTagCompound14.func_74772_a(s14, 100000L);
                FluidInfo.addTank("tank", tag2, ((TileEntityMachineChemplant)base2).tanks[0]);
                FluidInfo.addTank("tank2", tag2, ((TileEntityMachineChemplant)base2).tanks[1]);
                FluidInfo.addTank("tank3", tag2, ((TileEntityMachineChemplant)base2).tanks[2]);
                FluidInfo.addTank("tank4", tag2, ((TileEntityMachineChemplant)base2).tanks[3]);
                return tag2;
            }
            if (base2 instanceof TileEntityMachineGasFlare) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                if (((TileEntityMachineGasFlare)te).tank.getFluidAmount() >= 10) {
                    tag2.func_74757_a("active", true);
                    tag2.func_74780_a("consumption", 10.0);
                    tag2.func_74780_a("output", 50.0);
                }
                else {
                    tag2.func_74757_a("active", false);
                    tag2.func_74780_a("consumption", 0.0);
                    tag2.func_74780_a("output", 0.0);
                }
                tag2.func_74772_a("energy", ((TileEntityMachineGasFlare)te).getSPower());
                final NBTTagCompound nbtTagCompound15 = tag2;
                final String s15 = "capacity";
                final TileEntityMachineGasFlare tileEntityMachineGasFlare = (TileEntityMachineGasFlare)te;
                nbtTagCompound15.func_74772_a(s15, 100000L);
                FluidInfo.addTank("tank", tag2, ((TileEntityMachineGasFlare)te).tank);
                return tag2;
            }
            if (base2 instanceof TileEntityMachineTurbofan) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                int nrg = 1250;
                int cnsp = 1;
                if (!((TileEntityMachineTurbofan)base2).inventory.getStackInSlot(2).func_190926_b()) {
                    if (((TileEntityMachineTurbofan)base2).inventory.getStackInSlot(2).func_77973_b() == ModItems.upgrade_afterburn_1) {
                        nrg *= 2;
                        cnsp *= (int)2.5;
                    }
                    if (((TileEntityMachineTurbofan)base2).inventory.getStackInSlot(2).func_77973_b() == ModItems.upgrade_afterburn_2) {
                        nrg *= 3;
                        cnsp *= 5;
                    }
                    if (((TileEntityMachineTurbofan)base2).inventory.getStackInSlot(2).func_77973_b() == ModItems.upgrade_afterburn_3) {
                        nrg *= 4;
                        cnsp *= (int)7.5;
                    }
                }
                if (((TileEntityMachineTurbofan)base2).tank.getFluidAmount() >= cnsp) {
                    tag2.func_74757_a("active", true);
                    tag2.func_74780_a("consumption", (double)cnsp);
                    tag2.func_74780_a("output", (double)nrg);
                }
                else {
                    tag2.func_74757_a("active", false);
                    tag2.func_74780_a("consumption", 0.0);
                    tag2.func_74780_a("output", 0.0);
                }
                tag2.func_74772_a("energy", ((TileEntityMachineTurbofan)base2).getSPower());
                final NBTTagCompound nbtTagCompound16 = tag2;
                final String s16 = "capacity";
                final TileEntityMachineTurbofan tileEntityMachineTurbofan = (TileEntityMachineTurbofan)base2;
                nbtTagCompound16.func_74772_a(s16, 150000L);
                FluidInfo.addTank("tank", tag2, ((TileEntityMachineTurbofan)base2).tank);
                return tag2;
            }
            if (base2 instanceof TileEntityMachineRadGen) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                tag2.func_74757_a("active", ((TileEntityMachineRadGen)base2).strength > 0);
                tag2.func_74780_a("output", (double)((TileEntityMachineRadGen)base2).strength);
                tag2.func_74772_a("energy", ((TileEntityMachineRadGen)base2).getSPower());
                final NBTTagCompound nbtTagCompound17 = tag2;
                final String s17 = "capacity";
                final TileEntityMachineRadGen tileEntityMachineRadGen = (TileEntityMachineRadGen)base2;
                nbtTagCompound17.func_74772_a(s17, 100000L);
                tag2.func_74768_a("fuel", ((TileEntityMachineRadGen)base2).fuel);
                return tag2;
            }
            if (base2 instanceof TileEntityAMSLimiter) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                tag2.func_74772_a("energy", ((TileEntityAMSLimiter)base2).getPower());
                final NBTTagCompound nbtTagCompound18 = tag2;
                final String s18 = "capacity";
                final TileEntityAMSLimiter tileEntityAMSLimiter = (TileEntityAMSLimiter)base2;
                nbtTagCompound18.func_74772_a(s18, 10000000L);
                tag2.func_74772_a("heat", (long)((TileEntityAMSLimiter)base2).heat);
                FluidInfo.addTank("tank", tag2, ((TileEntityAMSLimiter)base2).tank);
                return tag2;
            }
            if (base2 instanceof TileEntityAMSBase) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                final TileEntityAMSBase reactor2 = (TileEntityAMSBase)base2;
                final double output2 = (double)this.calcASMBaseOutput(reactor2);
                tag2.func_74757_a("active", output2 > 0.0);
                tag2.func_74780_a("output", output2);
                tag2.func_74772_a("energy", reactor2.getSPower());
                tag2.func_74772_a("capacity", 1000000000000000L);
                tag2.func_74772_a("heat", (long)reactor2.heat);
                FluidInfo.addTank("tank", tag2, reactor2.tanks[0]);
                FluidInfo.addTank("tank2", tag2, reactor2.tanks[1]);
                FluidInfo.addTank("tank3", tag2, reactor2.tanks[2]);
                FluidInfo.addTank("tank4", tag2, reactor2.tanks[3]);
                return tag2;
            }
            if (base2 instanceof TileEntityAMSEmitter) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                tag2.func_74772_a("energy", ((TileEntityAMSEmitter)base2).getPower());
                final NBTTagCompound nbtTagCompound19 = tag2;
                final String s19 = "capacity";
                final TileEntityAMSEmitter tileEntityAMSEmitter = (TileEntityAMSEmitter)base2;
                nbtTagCompound19.func_74772_a(s19, 100000000L);
                tag2.func_74772_a("heat", (long)((TileEntityAMSEmitter)base2).heat);
                FluidInfo.addTank("tank", tag2, ((TileEntityAMSEmitter)base2).tank);
                return tag2;
            }
            if (base2 instanceof TileEntityMachineOilWell) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                tag2.func_74772_a("energy", ((TileEntityMachineOilWell)base2).getPower());
                final NBTTagCompound nbtTagCompound20 = tag2;
                final String s20 = "capacity";
                final TileEntityMachineOilWell tileEntityMachineOilWell = (TileEntityMachineOilWell)base2;
                nbtTagCompound20.func_74772_a(s20, 100000L);
                FluidInfo.addTank("tank", tag2, ((TileEntityMachineOilWell)base2).tanks[0]);
                FluidInfo.addTank("tank2", tag2, ((TileEntityMachineOilWell)base2).tanks[1]);
                return tag2;
            }
            if (base2 instanceof TileEntityMachineAssembler) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                tag2.func_74772_a("energy", ((TileEntityMachineAssembler)base2).getPower());
                final NBTTagCompound nbtTagCompound21 = tag2;
                final String s21 = "capacity";
                final TileEntityMachineAssembler tileEntityMachineAssembler = (TileEntityMachineAssembler)base2;
                nbtTagCompound21.func_74772_a(s21, 100000L);
                return tag2;
            }
            if (base2 instanceof TileEntityMachinePumpjack) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                tag2.func_74772_a("energy", ((TileEntityMachinePumpjack)base2).getPower());
                final NBTTagCompound nbtTagCompound22 = tag2;
                final String s22 = "capacity";
                final TileEntityMachinePumpjack tileEntityMachinePumpjack = (TileEntityMachinePumpjack)base2;
                nbtTagCompound22.func_74772_a(s22, 100000L);
                FluidInfo.addTank("tank", tag2, ((TileEntityMachinePumpjack)base2).tanks[0]);
                FluidInfo.addTank("tank2", tag2, ((TileEntityMachinePumpjack)base2).tanks[1]);
                return tag2;
            }
            if (base2 instanceof TileEntityMachineRefinery) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                tag2.func_74772_a("energy", ((TileEntityMachineRefinery)base2).getPower());
                final NBTTagCompound nbtTagCompound23 = tag2;
                final String s23 = "capacity";
                final TileEntityMachineRefinery tileEntityMachineRefinery = (TileEntityMachineRefinery)base2;
                nbtTagCompound23.func_74772_a(s23, 1000L);
                FluidInfo.addTank("tank", tag2, ((TileEntityMachineRefinery)base2).tanks[0]);
                FluidInfo.addTank("tank2", tag2, ((TileEntityMachineRefinery)base2).tanks[1]);
                FluidInfo.addTank("tank3", tag2, ((TileEntityMachineRefinery)base2).tanks[2]);
                FluidInfo.addTank("tank4", tag2, ((TileEntityMachineRefinery)base2).tanks[3]);
                FluidInfo.addTank("tank5", tag2, ((TileEntityMachineRefinery)base2).tanks[4]);
                return tag2;
            }
            if (base2 instanceof TileEntityMachineFluidTank) {
                final NBTTagCompound tag2 = new NBTTagCompound();
                FluidInfo.addTank("tank", tag2, ((TileEntityMachineFluidTank)base2).tank);
                return tag2;
            }
        }
        if (te instanceof TileEntityMachineReactorSmall) {
            final TileEntityMachineReactorSmall reactor3 = (TileEntityMachineReactorSmall)te;
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74757_a("active", reactor3.hasCoreHeat());
            double water;
            final double steam = water = reactor3.hullHeat * 1.085 / 100000.0 * reactor3.tanks[2].getCapacity() / 50.0 * this.getSmallReactorConversion(reactor3);
            if (reactor3.tankTypes[2] == ModForgeFluids.steam) {
                water /= 100.0;
            }
            else if (reactor3.tankTypes[2] == ModForgeFluids.hotsteam) {
                water /= 10.0;
            }
            tag2.func_74780_a("consumption", (double)(int)Math.ceil(water));
            tag2.func_74780_a("outputmb", (double)(int)Math.floor(steam));
            tag2.func_74772_a("core", Math.round(reactor3.coreHeat * 2.0E-5 * 980.0 + 20.0));
            tag2.func_74772_a("hull", Math.round(reactor3.hullHeat * 1.0E-5 * 980.0 + 20.0));
            FluidInfo.addTank("tank", tag2, reactor3.tanks[0]);
            FluidInfo.addTank("tank2", tag2, reactor3.tanks[1]);
            FluidInfo.addTank("tank3", tag2, reactor3.tanks[2]);
            return tag2;
        }
        if (te instanceof TileEntityReactorHatch) {
            for (final EnumFacing side : EnumFacing.field_176754_o) {
                final TileEntity core = te.func_145831_w().func_175625_s(te.func_174877_v().func_177967_a(side, 2));
                if (core instanceof TileEntityMachineReactorLarge) {
                    final NBTTagCompound tag3 = new NBTTagCompound();
                    final TileEntityMachineReactorLarge reactor4 = (TileEntityMachineReactorLarge)core;
                    tag3.func_74757_a("active", reactor4.rods > 0 && reactor4.fuel > 0);
                    tag3.func_74772_a("core", Math.round(reactor4.coreHeat * 2.0E-5 * 980.0 + 20.0));
                    tag3.func_74772_a("hull", Math.round(reactor4.hullHeat * 1.0E-5 * 980.0 + 20.0));
                    String fuel = "";
                    switch (reactor4.type) {
                        case URANIUM: {
                            fuel = "Uranium";
                            break;
                        }
                        case MOX: {
                            fuel = "MOX";
                            break;
                        }
                        case PLUTONIUM: {
                            fuel = "Plutonium";
                            break;
                        }
                        case SCHRABIDIUM: {
                            fuel = "Schrabidium";
                            break;
                        }
                        case THORIUM: {
                            fuel = "Thorium";
                            break;
                        }
                        default: {
                            fuel = "ERROR";
                            break;
                        }
                    }
                    tag3.func_74778_a("level", reactor4.rods + "%");
                    tag3.func_74778_a("fuelText", fuel + ": " + reactor4.fuel / TileEntityMachineReactorLarge.fuelMult + "ng");
                    tag3.func_74778_a("depleted", fuel + ": " + reactor4.waste / TileEntityMachineReactorLarge.fuelMult + "ng");
                    double water2;
                    final double steam2 = water2 = reactor4.hullHeat * 1.085 / 100000.0 * 8000.0 / 50.0 * reactor4.size;
                    if (reactor4.tankTypes[2] == ModForgeFluids.steam) {
                        water2 /= 100.0;
                    }
                    else if (reactor4.tankTypes[2] == ModForgeFluids.hotsteam) {
                        water2 /= 10.0;
                    }
                    tag3.func_74780_a("consumption", (double)(int)Math.ceil(water2));
                    tag3.func_74780_a("outputmb", (double)(int)Math.floor(steam2));
                    FluidInfo.addTank("tank", tag3, reactor4.tanks[0]);
                    FluidInfo.addTank("tank2", tag3, reactor4.tanks[1]);
                    FluidInfo.addTank("tank3", tag3, reactor4.tanks[2]);
                    return tag3;
                }
            }
        }
        if (te instanceof TileEntityWatzHatch) {
            for (final EnumFacing side : EnumFacing.field_176754_o) {
                final TileEntity core = te.func_145831_w().func_175625_s(te.func_174877_v().func_177967_a(side, 3));
                if (core instanceof TileEntityWatzCore) {
                    final NBTTagCompound tag3 = new NBTTagCompound();
                    final TileEntityWatzCore reactor5 = (TileEntityWatzCore)core;
                    tag3.func_74757_a("active", reactor5.powerList > 0);
                    tag3.func_74772_a("energy", reactor5.getSPower());
                    tag3.func_74772_a("capacity", 100000000L);
                    tag3.func_74780_a("output", (double)reactor5.powerList);
                    tag3.func_74772_a("heat", (long)reactor5.heatList);
                    FluidInfo.addTank("tank", tag3, reactor5.tank);
                    return tag3;
                }
            }
        }
        if (te instanceof TileEntityFusionHatch) {
            for (final EnumFacing side : EnumFacing.field_176754_o) {
                final TileEntity core = te.func_145831_w().func_175625_s(te.func_174877_v().func_177967_a(side, 8));
                if (core instanceof TileEntityFusionMultiblock) {
                    final NBTTagCompound tag3 = new NBTTagCompound();
                    final TileEntityFusionMultiblock reactor6 = (TileEntityFusionMultiblock)core;
                    final boolean active = reactor6.isRunning();
                    tag3.func_74757_a("active", active);
                    tag3.func_74772_a("energy", reactor6.getSPower());
                    tag3.func_74772_a("capacity", 100000000L);
                    tag3.func_74780_a("consumption", active ? 20.0 : 0.0);
                    tag3.func_74780_a("output", active ? (reactor6.isCoatingValid(te.func_145831_w()) ? 200000.0 : 100000.0) : 0.0);
                    FluidInfo.addTank("tank", tag3, reactor6.tanks[0]);
                    FluidInfo.addTank("tank2", tag3, reactor6.tanks[1]);
                    FluidInfo.addTank("tank3", tag3, reactor6.tanks[2]);
                    return tag3;
                }
            }
        }
        if (te instanceof TileEntityRBMKBase) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74780_a("heatD", ((TileEntityRBMKBase)te).heat);
            if (te instanceof TileEntityRBMKBoiler) {
                final ArrayList values = this.getHookValues(te);
                if (values != null) {
                    tag.func_74780_a("consumption", (double)values.get(0));
                    tag.func_74780_a("outputmb", (double)values.get(1));
                }
                FluidInfo.addTank("tank", tag, ((TileEntityRBMKBoiler)te).feed);
                FluidInfo.addTank("tank2", tag, ((TileEntityRBMKBoiler)te).steam);
            }
            if (te instanceof TileEntityRBMKRod) {
                final TileEntityRBMKRod rod = (TileEntityRBMKRod)te;
                final ItemStack stack = rod.inventory.getStackInSlot(0);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemRBMKRod) {
                    tag.func_74780_a("fluxFast", rod.fluxFast);
                    tag.func_74780_a("fluxSlow", rod.fluxSlow);
                    tag.func_74780_a("depletion", (1.0 - ItemRBMKRod.getEnrichment(stack)) * 100000.0 / 1000.0);
                    tag.func_74780_a("xenon", ItemRBMKRod.getPoison(stack));
                    tag.func_74780_a("skin", ItemRBMKRod.getHullHeat(stack));
                    tag.func_74780_a("c_heat", ItemRBMKRod.getCoreHeat(stack));
                    tag.func_74780_a("melt", ((ItemRBMKRod)stack.func_77973_b()).meltingPoint);
                }
            }
            return tag;
        }
        if (te instanceof TileEntityCoreTitanium) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a("energy", ((TileEntityCoreTitanium)te).getPower());
            final NBTTagCompound nbtTagCompound24 = tag;
            final String s24 = "capacity";
            final TileEntityCoreTitanium tileEntityCoreTitanium = (TileEntityCoreTitanium)te;
            nbtTagCompound24.func_74772_a(s24, (long)TileEntityCoreTitanium.maxPower);
            return tag;
        }
        if (te instanceof TileEntityGeiger) {
            final NBTTagCompound tag = new NBTTagCompound();
            final RadiationSavedData data = RadiationSavedData.getData(te.func_145831_w());
            final double rads = (int)(data.getRadNumFromCoord(te.func_174877_v()) * 10.0f) / 10.0;
            final String chunkPrefix = ContaminationUtil.getPreffixFromRad(rads);
            tag.func_74778_a("chunkRad", chunkPrefix + rads + " RAD/s");
            return tag;
        }
        return null;
    }
    
    private double calcAmgenOutput(final World world, final Block block, final BlockPos pos) {
        long power = 0L;
        if (block == ModBlocks.machine_amgen) {
            final RadiationSavedData data = RadiationSavedData.getData(world);
            final float rad = data.getRadNumFromCoord(pos);
            power += (long)rad;
            RadiationSavedData.decrementRad(world, pos, 5.0f);
        }
        else if (block == ModBlocks.machine_geo) {
            Block b = world.func_180495_p(pos.func_177977_b()).func_177230_c();
            if (b == ModBlocks.geysir_water) {
                power += 75L;
            }
            else if (b == ModBlocks.geysir_chlorine) {
                power += 100L;
            }
            else if (b == ModBlocks.geysir_vapor) {
                power += 50L;
            }
            else if (b == ModBlocks.geysir_nether) {
                power += 500L;
            }
            else if (b == Blocks.field_150353_l) {
                power += 100L;
                if (world.field_73012_v.nextInt(1200) == 0) {
                    world.func_175656_a(pos.func_177977_b(), Blocks.field_150343_Z.func_176223_P());
                }
            }
            else if (b == Blocks.field_150356_k) {
                power += 25L;
                if (world.field_73012_v.nextInt(600) == 0) {
                    world.func_175656_a(pos.func_177977_b(), Blocks.field_150347_e.func_176223_P());
                }
            }
            b = world.func_180495_p(pos.func_177984_a()).func_177230_c();
            if (b == Blocks.field_150353_l) {
                power += 100L;
                if (world.field_73012_v.nextInt(1200) == 0) {
                    world.func_175656_a(pos.func_177984_a(), Blocks.field_150343_Z.func_176223_P());
                }
            }
            else if (b == Blocks.field_150356_k) {
                power += 25L;
                if (world.field_73012_v.nextInt(600) == 0) {
                    world.func_175656_a(pos.func_177984_a(), Blocks.field_150347_e.func_176223_P());
                }
            }
        }
        return (double)power;
    }
    
    private double calcIGeneratorOutput(final TileEntityMachineIGenerator te) {
        double output = 0.0;
        int rtg = 0;
        int temp = 0;
        for (int i = 3; i <= 5; ++i) {
            if (te.inventory.getStackInSlot(i).func_77973_b() == ModItems.thermo_element) {
                rtg += 15;
            }
        }
        for (int i = 0; i < te.pellets.length; ++i) {
            if (te.pellets[i] != null) {
                temp += te.pellets[i].heat;
            }
        }
        output += Math.min(te.temperature + temp, rtg) + te.torque * 0.025;
        return output;
    }
    
    private long calcASMBaseOutput(final TileEntityAMSBase te) {
        int booster = 0;
        if (te.mode == 2) {
            booster += this.getBooster(te.func_145831_w(), te.func_174877_v().func_177982_a(6, 0, 0), 4);
            booster += this.getBooster(te.func_145831_w(), te.func_174877_v().func_177982_a(-6, 0, 0), 5);
            booster += this.getBooster(te.func_145831_w(), te.func_174877_v().func_177982_a(0, 0, 6), 2);
            booster += this.getBooster(te.func_145831_w(), te.func_174877_v().func_177982_a(0, 0, -6), 3);
        }
        float powerMod = 1.0f;
        long powerBase = ItemAMSCore.getPowerBase(te.inventory.getStackInSlot(12));
        for (int j = 8; j < 12; ++j) {
            powerMod *= ItemCatalyst.getPowerMod(te.inventory.getStackInSlot(j));
        }
        powerBase *= te.efficiency;
        powerBase *= (long)Math.pow(1.25, booster);
        if (this.getFuelPower(te.tanks[2].getFluid()) > 0 && this.getFuelPower(te.tanks[3].getFluid()) > 0 && te.tanks[2].getFluidAmount() > 0 && te.tanks[3].getFluidAmount() > 0) {
            return (long)(powerBase * powerMod * this.gauss(1.0f, (float)((te.heat - 2500) / 5000)) / 1000.0f * this.getFuelPower(te.tanks[2].getFluid()) * this.getFuelPower(te.tanks[3].getFluid()));
        }
        return 0L;
    }
    
    private int getBooster(final World world, final BlockPos pos, final int meta) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityAMSLimiter && !((TileEntityAMSLimiter)te).locked && te.func_145832_p() == meta) {
            return 1;
        }
        return 0;
    }
    
    private int getFuelPower(final FluidStack type) {
        if (type == null) {
            return 0;
        }
        if (type.getFluid() == ModForgeFluids.deuterium) {
            return 50;
        }
        if (type.getFluid() == ModForgeFluids.tritium) {
            return 75;
        }
        return 0;
    }
    
    private float gauss(final float a, final float x) {
        final double amplifier = 0.1;
        return (float)(1.0 / Math.sqrt(a * 3.141592653589793) * Math.pow(2.718281828459045, -1.0 * Math.pow(x, 2.0) / amplifier));
    }
    
    private double getSmallReactorConversion(final TileEntityMachineReactorSmall te) {
        double conversion = 1.0;
        conversion *= this.getInteractionForBlock(te.func_145831_w(), te.func_174877_v().func_177982_a(1, 1, 0));
        conversion *= this.getInteractionForBlock(te.func_145831_w(), te.func_174877_v().func_177982_a(-1, 1, 0));
        conversion *= this.getInteractionForBlock(te.func_145831_w(), te.func_174877_v().func_177982_a(0, 1, 1));
        conversion *= this.getInteractionForBlock(te.func_145831_w(), te.func_174877_v().func_177982_a(0, 1, -1));
        return conversion;
    }
    
    private double getInteractionForBlock(final World world, final BlockPos pos) {
        final Block block = world.func_180495_p(pos).func_177230_c();
        final TileEntity te = world.func_175625_s(pos);
        double conversion = 1.0;
        if (block == Blocks.field_150353_l || block == Blocks.field_150356_k) {
            conversion *= 0.5;
        }
        else if (block == Blocks.field_150451_bX) {
            conversion *= 1.15;
        }
        else if (block == ModBlocks.block_beryllium) {
            conversion *= 1.05;
        }
        else if (block == ModBlocks.block_schrabidium) {
            conversion *= 1.25;
        }
        return conversion;
    }
    
    private Fluid getFluid(final FluidTank tank, final ItemStack stack) {
        Fluid fluid = null;
        if (tank.getFluid() != null) {
            fluid = tank.getFluid().getFluid();
        }
        if (fluid != null) {
            return fluid;
        }
        if (!stack.func_190926_b()) {
            if (stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                final IFluidHandlerItem handler = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                if (handler != null) {
                    fluid = FluidUtil.getFluidContained(stack).getFluid();
                }
            }
            else if (stack.func_77973_b() instanceof IItemFluidHandler) {
                final IItemFluidHandler handler2 = (IItemFluidHandler)stack.func_77973_b();
                final FluidStack contained = handler2.drain(stack, Integer.MAX_VALUE, false);
                fluid = contained.getFluid();
            }
            else if (stack.func_77942_o()) {
                final FluidStack contained2 = FluidStack.loadFluidStackFromNBT(stack.func_77978_p().func_74775_l("HbmFluidKey"));
                if (contained2 != null) {
                    fluid = contained2.getFluid();
                }
            }
        }
        return fluid;
    }
    
    @Override
    public ArrayList getHookValues(final TileEntity te) {
        final ArrayList values = HBMHooks.map.get(te);
        if (values == null) {
            HBMHooks.map.put(te, null);
        }
        return values;
    }
    
    @Override
    public void registerItems(final RegistryEvent.Register<Item> event) {
        ItemKitMain.register((Supplier<ItemKitBase>)ItemKitHBM::new);
        ItemCardMain.register((Supplier<ItemCardBase>)ItemCardHBM::new);
    }
    
    @Override
    public void loadOreInfo() {
        this.loadOre(1, 32, 30, 10, ModBlocks.gas_flammable);
        this.loadOre(1, 32, 30, 10, ModBlocks.gas_explosive);
        this.loadOre(25, 6, 30, 10, ModBlocks.ore_gneiss_iron);
        this.loadOre(10, 6, 30, 10, ModBlocks.ore_gneiss_gold);
        this.loadOre(WorldConfig.uraniumSpawn * 3, 6, 30, 10, ModBlocks.ore_gneiss_uranium);
        this.loadOre(WorldConfig.copperSpawn * 3, 6, 30, 10, ModBlocks.ore_gneiss_copper);
        this.loadOre(WorldConfig.asbestosSpawn * 3, 6, 30, 10, ModBlocks.ore_gneiss_asbestos);
        this.loadOre(WorldConfig.lithiumSpawn, 6, 30, 10, ModBlocks.ore_gneiss_lithium);
        this.loadOre(WorldConfig.rareSpawn, 6, 30, 10, ModBlocks.ore_gneiss_asbestos);
        this.loadOre(WorldConfig.gassshaleSpawn * 3, 10, 30, 10, ModBlocks.ore_gneiss_gas);
        this.loadOre(WorldConfig.uraniumSpawn, 5, 5, 20, ModBlocks.ore_uranium);
        this.loadOre(WorldConfig.thoriumSpawn, 5, 5, 25, ModBlocks.ore_thorium);
        this.loadOre(WorldConfig.titaniumSpawn, 6, 5, 30, ModBlocks.ore_titanium);
        this.loadOre(WorldConfig.sulfurSpawn, 8, 5, 30, ModBlocks.ore_sulfur);
        this.loadOre(WorldConfig.aluminiumSpawn, 6, 5, 40, ModBlocks.ore_aluminium);
        this.loadOre(WorldConfig.copperSpawn, 6, 5, 45, ModBlocks.ore_copper);
        this.loadOre(WorldConfig.fluoriteSpawn, 4, 5, 45, ModBlocks.ore_fluorite);
        this.loadOre(WorldConfig.niterSpawn, 6, 5, 30, ModBlocks.ore_niter);
        this.loadOre(WorldConfig.tungstenSpawn, 8, 5, 30, ModBlocks.ore_tungsten);
        this.loadOre(WorldConfig.leadSpawn, 9, 5, 30, ModBlocks.ore_lead);
        this.loadOre(WorldConfig.berylliumSpawn, 4, 5, 30, ModBlocks.ore_beryllium);
        this.loadOre(WorldConfig.rareSpawn, 5, 5, 20, ModBlocks.ore_rare);
        this.loadOre(WorldConfig.ligniteSpawn, 24, 35, 25, ModBlocks.ore_lignite);
        this.loadOre(WorldConfig.asbestosSpawn, 4, 16, 16, ModBlocks.ore_asbestos);
        this.loadOre(WorldConfig.cinnebarSpawn, 4, 8, 16, ModBlocks.ore_cinnebar);
        this.loadOre(WorldConfig.cobaltSpawn, 4, 4, 8, ModBlocks.ore_cobalt);
        this.loadOre(WorldConfig.ironClusterSpawn, 6, 5, 50, ModBlocks.cluster_iron);
        this.loadOre(WorldConfig.titaniumClusterSpawn, 6, 5, 30, ModBlocks.cluster_titanium);
        this.loadOre(WorldConfig.aluminiumClusterSpawn, 6, 5, 40, ModBlocks.cluster_aluminium);
        this.loadOre(1, 64, 32, 32, ModBlocks.ore_coal_oil);
    }
    
    private void loadOre(final int veinCount, final int amount, final int minHeight, final int variance, final Block block) {
        EnergyControl.oreHelper.put(OreHelper.getId(block, 0), new OreHelper(minHeight, minHeight + variance, amount, veinCount));
    }
}
