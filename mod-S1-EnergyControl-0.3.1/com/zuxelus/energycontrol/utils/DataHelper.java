// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.utils;

import java.lang.reflect.Field;
import net.minecraft.tileentity.TileEntity;

public class DataHelper
{
    public static final String ACTIVE = "active";
    public static final String AMOUNT = "amount";
    public static final String CAPACITY = "capacity";
    public static final String CAPACITYHU = "capacityHU";
    public static final String CAPACITYKU = "capacityKU";
    public static final String CONSUMPTION = "consumption";
    public static final String CONSUMPTIONMB = "consumptionmB";
    public static final String DIFF = "diff";
    public static final String EFFICIENCY = "efficiency";
    public static final String ENERGY = "energy";
    public static final String ENERGYHU = "energyHU";
    public static final String ENERGYKU = "energyKU";
    public static final String EUTYPE = "euType";
    public static final String FUEL = "fuel";
    public static final String HEAT = "heat";
    public static final String MAXHEAT = "maxHeat";
    public static final String MULTIPLIER = "multiplier";
    public static final String OUTPUT = "output";
    public static final String OUTPUTHU = "outputHU";
    public static final String OUTPUTKU = "outputKU";
    public static final String OUTPUTMB = "outputmb";
    public static final String PRESSURE = "pressure";
    public static final String STATUS = "status";
    public static final String TANK = "tank";
    public static final String TANK2 = "tank2";
    public static final String TANK3 = "tank3";
    public static final String TANK4 = "tank4";
    public static final String TANK5 = "tank5";
    
    public static double getDouble(final Class obj, final String name, final TileEntity te) {
        try {
            final Field field = obj.getDeclaredField(name);
            field.setAccessible(true);
            return (double)field.get(te);
        }
        catch (final Throwable t) {
            return 0.0;
        }
    }
    
    public static float getFloat(final Class obj, final String name, final TileEntity te) {
        try {
            final Field field = obj.getDeclaredField(name);
            field.setAccessible(true);
            return (float)field.get(te);
        }
        catch (final Throwable t) {
            return 0.0f;
        }
    }
    
    public static int getInt(final Class obj, final String name, final TileEntity te) {
        try {
            final Field field = obj.getDeclaredField(name);
            field.setAccessible(true);
            return (int)field.get(te);
        }
        catch (final Throwable t) {
            return 0;
        }
    }
    
    public static short getShort(final Class obj, final String name, final TileEntity te) {
        try {
            final Field field = obj.getDeclaredField(name);
            field.setAccessible(true);
            return (short)field.get(te);
        }
        catch (final Throwable t) {
            return 0;
        }
    }
}
