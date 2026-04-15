// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.hooks;

import java.util.HashMap;
import com.hbm.tileentity.machine.TileEntityMachineBoilerElectric;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import com.hbm.tileentity.machine.TileEntitySolarBoiler;
import com.hbm.tileentity.machine.TileEntityMachineBattery;
import com.hbm.tileentity.machine.TileEntityMachineLargeTurbine;
import com.hbm.tileentity.machine.TileEntityMachineTurbine;
import com.hbm.tileentity.machine.rbmk.RBMKDials;
import com.hbm.tileentity.machine.rbmk.TileEntityRBMKBoiler;
import com.hbm.tileentity.machine.TileEntityTowerSmall;
import com.hbm.tileentity.machine.TileEntityTowerLarge;
import com.zuxelus.hooklib.asm.Hook;
import com.hbm.inventory.MachineRecipes;
import com.hbm.tileentity.machine.TileEntityChungus;
import java.util.ArrayList;
import net.minecraft.tileentity.TileEntity;
import java.util.Map;

public class HBMHooks
{
    public static Map<TileEntity, ArrayList> map;
    
    @Hook
    public static void update(final TileEntityChungus te) {
        if (!HBMHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        final ArrayList<Integer> values = new ArrayList<Integer>();
        final Object[] outs = MachineRecipes.getTurbineOutput(te.types[0]);
        if (outs != null) {
            final int processMax = (int)Math.ceil(te.tanks[0].getFluidAmount() / (int)outs[2]);
            final int processSteam = te.tanks[0].getFluidAmount() / (int)outs[2];
            final int processWater = (te.tanks[1].getCapacity() - te.tanks[1].getFluidAmount()) / (int)outs[1];
            final int cycles = Math.min(processMax, Math.min(processSteam, processWater));
            values.add((int)outs[2] * cycles);
            values.add((int)outs[1] * cycles);
            values.add((int)outs[3] * cycles);
        }
        else {
            values.add(0);
            values.add(0);
            values.add(0);
        }
        HBMHooks.map.put((TileEntity)te, values);
    }
    
    @Hook
    public static void update(final TileEntityTowerLarge te) {
        if (!HBMHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        final int convert = Math.min(te.tanks[0].getFluidAmount(), te.tanks[1].getCapacity() - te.tanks[1].getFluidAmount());
        final ArrayList<Integer> values = new ArrayList<Integer>();
        values.add(convert);
        HBMHooks.map.put((TileEntity)te, values);
    }
    
    @Hook
    public static void update(final TileEntityTowerSmall te) {
        if (!HBMHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        final int convert = Math.min(te.tanks[0].getFluidAmount(), te.tanks[1].getCapacity() - te.tanks[1].getFluidAmount());
        final ArrayList<Integer> values = new ArrayList<Integer>();
        values.add(convert);
        HBMHooks.map.put((TileEntity)te, values);
    }
    
    @Hook
    public static void update(final TileEntityRBMKBoiler te) {
        if (!HBMHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        int consumption = 0;
        int output = 0;
        final double heatCap = te.getHeatFromSteam(te.steamType);
        final double heatProvided = te.heat - heatCap;
        if (heatProvided > 0.0) {
            final int waterUsed = (int)Math.floor(heatProvided / RBMKDials.getBoilerHeatConsumption(te.func_145831_w()));
            consumption = Math.min(waterUsed, te.feed.getFluidAmount());
            if (te.getFactorFromSteam(te.steamType) != 0.0) {
                output = (int)Math.floor(waterUsed * 100 / te.getFactorFromSteam(te.steamType));
            }
        }
        final ArrayList<Integer> values = new ArrayList<Integer>();
        values.add(consumption);
        values.add(output);
        HBMHooks.map.put((TileEntity)te, values);
    }
    
    @Hook
    public static void update(final TileEntityMachineTurbine te) {
        if (!HBMHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        int cycles = 0;
        final Object[] outs = MachineRecipes.getTurbineOutput((te.tanks[0].getFluid() == null) ? null : te.tanks[0].getFluid().getFluid());
        if (outs != null) {
            final int processMax = 1200;
            final int processSteam = te.tanks[0].getFluidAmount() / (int)outs[2];
            final int processWater = (te.tanks[1].getCapacity() - te.tanks[1].getFluidAmount()) / (int)outs[1];
            cycles = Math.min(processMax, Math.min(processSteam, processWater));
        }
        ArrayList<Integer> values = HBMHooks.map.get(te);
        if (values != null && values.size() > 0) {
            for (int i = 20; i > 0; --i) {
                values.set(i, values.get(i - 1));
            }
            values.set(0, cycles);
        }
        else {
            values = new ArrayList<Integer>();
            for (int i = 0; i < 21; ++i) {
                values.add(cycles);
            }
            HBMHooks.map.put((TileEntity)te, values);
        }
    }
    
    @Hook
    public static void update(final TileEntityMachineLargeTurbine te) {
        if (!HBMHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        final ArrayList<Integer> values = new ArrayList<Integer>();
        final Object[] outs = MachineRecipes.getTurbineOutput(te.types[0]);
        if (outs != null) {
            final int processMax = (int)Math.ceil(Math.ceil(te.tanks[0].getFluidAmount() / 10.0f) / (int)outs[2]);
            final int processSteam = te.tanks[0].getFluidAmount() / (int)outs[2];
            final int processWater = (te.tanks[1].getCapacity() - te.tanks[1].getFluidAmount()) / (int)outs[1];
            final int cycles = Math.min(processMax, Math.min(processSteam, processWater));
            values.add((int)outs[2] * cycles);
            values.add((int)outs[1] * cycles);
            values.add((int)outs[3] * cycles);
        }
        else {
            values.add(0);
            values.add(0);
            values.add(0);
        }
        HBMHooks.map.put((TileEntity)te, values);
    }
    
    @Hook
    public static void update(final TileEntityMachineBattery te) {
        if (!HBMHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        ArrayList<Long> values = HBMHooks.map.get(te);
        if (values != null && values.size() > 0) {
            for (int i = 20; i > 0; --i) {
                values.set(i, values.get(i - 1));
            }
            values.set(0, te.power);
        }
        else {
            values = new ArrayList<Long>();
            for (int i = 0; i < 21; ++i) {
                values.add(te.power);
            }
            HBMHooks.map.put((TileEntity)te, values);
        }
    }
    
    @Hook
    public static void update(final TileEntitySolarBoiler te) {
        if (!HBMHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        int water = 0;
        int steam = 0;
        final IFluidTankProperties[] tanks = te.getTankProperties();
        FluidStack stack = tanks[0].getContents();
        if (stack != null) {
            water = stack.amount;
        }
        stack = tanks[1].getContents();
        if (stack != null) {
            steam = stack.amount;
        }
        int process = te.heat / 10;
        process = Math.min(process, water);
        process = Math.min(process, (tanks[1].getCapacity() - steam) / 100);
        final ArrayList<Integer> values = new ArrayList<Integer>();
        values.add(te.heat);
        values.add(process);
        HBMHooks.map.put((TileEntity)te, values);
    }
    
    @Hook
    public static void update(final TileEntityMachineBoilerElectric te) {
        if (!HBMHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        final Object[] outs = (Object[])((te.tanks[0].getFluid() != null) ? MachineRecipes.getBoilerOutput(te.tanks[0].getFluid().getFluid()) : null);
        int heat = te.heat;
        if (heat > 2000) {
            heat -= 30;
        }
        if (te.power > 0L) {
            heat += (int)Math.min(te.power / 10000.0 * 300.0, 150.0);
        }
        else {
            heat -= 100;
        }
        if (heat > 80000) {
            heat = 80000;
        }
        int consumption = 0;
        int output = 0;
        if (outs != null) {
            for (int i = 0; i < heat / (int)outs[3]; ++i) {
                if (te.tanks[0].getFluidAmount() >= (int)outs[2] && te.tanks[1].getFluidAmount() + (int)outs[1] <= te.tanks[1].getCapacity()) {
                    consumption += (int)outs[2];
                    output += (int)outs[1];
                    if (i == 0) {
                        heat -= 35;
                    }
                    else {
                        heat -= 50;
                    }
                }
            }
        }
        final ArrayList<Integer> values = new ArrayList<Integer>();
        values.add(consumption);
        values.add(output);
        HBMHooks.map.put((TileEntity)te, values);
    }
    
    static {
        HBMHooks.map = new HashMap<TileEntity, ArrayList>();
    }
}
