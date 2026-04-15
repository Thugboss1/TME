// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.world.World;

public enum EnumMoonPhase
{
    FULL, 
    WANING_GIBBOUS, 
    LAST_QUARTER, 
    WANING_CRESCENT, 
    NEW_MOON, 
    WAXING_CRESCENT, 
    FIRST_QUARTER, 
    WAXING_GIBBOUS;
    
    private static final EnumMoonPhase[] PHASES;
    
    static int phase(final World world) {
        return (int)((world.func_72820_D() / 24000L % 8L + 8L) % 8L);
    }
    
    public static EnumMoonPhase getMoonPhase(final World world) {
        return EnumMoonPhase.PHASES[phase(world) % EnumMoonPhase.PHASES.length];
    }
    
    static {
        PHASES = values();
    }
}
