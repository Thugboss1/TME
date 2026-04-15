// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod.opencomputers;

import net.minecraftforge.fml.common.Loader;
import li.cil.oc.api.driver.DriverBlock;
import li.cil.oc.api.Driver;

public class DriverLoader
{
    public static void registerItems() {
        Driver.add((DriverBlock)new DriverAdvancedInfoPanel());
        Driver.add((DriverBlock)new DriverAverageCounter());
        Driver.add((DriverBlock)new DriverEnergyCounter());
        Driver.add((DriverBlock)new DriverHowlerAlarm());
        Driver.add((DriverBlock)new DriverInfoPanel());
        Driver.add((DriverBlock)new DriverThermalMonitor());
        if (Loader.isModLoaded("ic2")) {
            Driver.add((DriverBlock)new DriverAFSU());
        }
    }
}
