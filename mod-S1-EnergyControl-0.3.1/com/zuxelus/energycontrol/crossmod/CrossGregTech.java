// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.lang.reflect.Field;
import gregtech.api.metatileentity.MetaTileEntity;
import gregtech.api.metatileentity.SteamMetaTileEntity;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.FluidTank;
import gregtech.common.metatileentities.steam.boiler.SteamBoiler;
import java.util.ArrayList;
import gregtech.api.metatileentity.MetaTileEntityHolder;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class CrossGregTech extends CrossModBase
{
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("euType", "EU");
        return null;
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        if (te instanceof MetaTileEntityHolder) {
            final List<FluidInfo> result = new ArrayList<FluidInfo>();
            final MetaTileEntity base = ((MetaTileEntityHolder)te).getMetaTileEntity();
            try {
                if (base instanceof SteamBoiler) {
                    Field field = SteamBoiler.class.getDeclaredField("waterFluidTank");
                    field.setAccessible(true);
                    result.add(new FluidInfo((IFluidTank)field.get(base)));
                    field = SteamBoiler.class.getDeclaredField("steamFluidTank");
                    field.setAccessible(true);
                    result.add(new FluidInfo((IFluidTank)field.get(base)));
                    return result;
                }
                if (base instanceof SteamMetaTileEntity) {
                    final Field field = SteamMetaTileEntity.class.getDeclaredField("steamFluidTank");
                    field.setAccessible(true);
                    result.add(new FluidInfo((IFluidTank)field.get(base)));
                    return result;
                }
            }
            catch (final Throwable t) {}
        }
        return null;
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof MetaTileEntityHolder) {
            final NBTTagCompound tag = new NBTTagCompound();
            final MetaTileEntity base = ((MetaTileEntityHolder)te).getMetaTileEntity();
            try {
                if (base instanceof SteamBoiler) {
                    final SteamBoiler boiler = (SteamBoiler)base;
                    Field field = SteamBoiler.class.getDeclaredField("currentTemperature");
                    field.setAccessible(true);
                    final int currentTemperature = (int)field.get(base);
                    field = SteamBoiler.class.getDeclaredField("baseSteamOutput");
                    field.setAccessible(true);
                    final int baseSteamOutput = (int)field.get(base);
                    double consumption = 0.0;
                    double output = 0.0;
                    if (currentTemperature >= 100) {
                        final int rate = (boiler.getMaxTemperate() == 1000) ? 10 : 25;
                        output = baseSteamOutput * currentTemperature / boiler.getMaxTemperate() * 1.0 / rate * 20.0;
                        consumption = 1.0 / rate * 20.0;
                    }
                    tag.func_74780_a("consumption", consumption);
                    tag.func_74780_a("outputmb", output);
                    tag.func_74768_a("heat", currentTemperature);
                    field = SteamBoiler.class.getDeclaredField("fuelBurnTimeLeft");
                    field.setAccessible(true);
                    final int fuelBurnTimeLeft = (int)field.get(base);
                    final double rate2 = (boiler.getMaxTemperate() == 1000) ? 6.0 : 12.0;
                    tag.func_74780_a("burnTime", Math.ceil(fuelBurnTimeLeft * rate2 / 20.0));
                    field = SteamBoiler.class.getDeclaredField("waterFluidTank");
                    field.setAccessible(true);
                    FluidInfo.addTank("tank", tag, (FluidTank)field.get(base));
                    field = SteamBoiler.class.getDeclaredField("steamFluidTank");
                    field.setAccessible(true);
                    FluidInfo.addTank("tank2", tag, (FluidTank)field.get(base));
                    return tag;
                }
                if (base instanceof SteamMetaTileEntity) {
                    final Field field2 = SteamMetaTileEntity.class.getDeclaredField("steamFluidTank");
                    field2.setAccessible(true);
                    FluidInfo.addTank("tank", tag, (FluidTank)field2.get(base));
                    return tag;
                }
            }
            catch (final Throwable t) {}
        }
        return null;
    }
}
