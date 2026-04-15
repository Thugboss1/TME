// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.triggers;

import binnie.core.machines.Machine;
import binnie.core.machines.power.IPoweredMachine;
import buildcraft.api.statements.ITriggerExternal;

public class TriggerPower
{
    private TriggerPower() {
    }
    
    public static TriggerData powerNone(final Object tile) {
        return new TriggerData((ITriggerExternal)BinnieTrigger.triggerPowerNone, getPercentage(tile) < 0.05000000074505806);
    }
    
    public static TriggerData powerLow(final Object tile) {
        return new TriggerData((ITriggerExternal)BinnieTrigger.triggerPowerLow, getPercentage(tile) < 0.3499999940395355);
    }
    
    public static TriggerData powerMedium(final Object tile) {
        final double percentage = getPercentage(tile);
        return new TriggerData((ITriggerExternal)BinnieTrigger.triggerPowerMedium, percentage >= 0.3499999940395355 && percentage <= 0.6499999761581421);
    }
    
    public static TriggerData powerHigh(final Object tile) {
        return new TriggerData((ITriggerExternal)BinnieTrigger.triggerPowerHigh, getPercentage(tile) > 0.6499999761581421);
    }
    
    public static TriggerData powerFull(final Object tile) {
        return new TriggerData((ITriggerExternal)BinnieTrigger.triggerPowerFull, getPercentage(tile) > 0.949999988079071);
    }
    
    private static double getPercentage(final Object tile) {
        final IPoweredMachine process = Machine.getInterface(IPoweredMachine.class, tile);
        if (process != null) {
            return process.getInterface().getEnergy() / (float)process.getInterface().getCapacity();
        }
        return 0.0;
    }
}
