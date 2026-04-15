// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.config;

public enum Weather
{
    CLEAR, 
    RAIN, 
    THUNDER;
    
    public static Weather getWeather(final amu world, final float partialTicks) {
        final float thunderStrength = world.h(partialTicks);
        if (thunderStrength > 0.5f) {
            return Weather.THUNDER;
        }
        final float rainStrength = world.j(partialTicks);
        if (rainStrength > 0.5f) {
            return Weather.RAIN;
        }
        return Weather.CLEAR;
    }
}
