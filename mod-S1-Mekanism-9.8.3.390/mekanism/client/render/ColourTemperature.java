// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import mekanism.common.ColourRGBA;

public class ColourTemperature extends ColourRGBA
{
    public static Int2ObjectMap<ColourTemperature> cache;
    public double temp;
    
    public ColourTemperature(final double r, final double g, final double b, final double a, final double t) {
        super(r, g, b, a);
        this.temp = t;
    }
    
    public static ColourTemperature fromTemperature(final double temperature, final ColourRGBA baseColour) {
        if (temperature < 0.0) {
            double alphaBlend = -temperature / 300.0;
            if (alphaBlend < 0.0) {
                alphaBlend = 0.0;
            }
            if (alphaBlend > 1.0) {
                alphaBlend = 1.0;
            }
            return new ColourTemperature(1.0, 1.0, 1.0, alphaBlend, temperature).blendOnto(baseColour);
        }
        double absTemp = temperature + 300.0;
        absTemp /= 100.0;
        if (ColourTemperature.cache.containsKey((int)absTemp)) {
            return ((ColourTemperature)ColourTemperature.cache.get((int)absTemp)).blendOnto(baseColour);
        }
        double effectiveTemp = absTemp;
        if (effectiveTemp < 10.0) {
            effectiveTemp = 10.0;
        }
        if (effectiveTemp > 400.0) {
            effectiveTemp = 400.0;
        }
        double red;
        if (effectiveTemp <= 66.0) {
            red = 1.0;
        }
        else {
            double tmpCalc = effectiveTemp - 60.0;
            tmpCalc = 329.698727446 * Math.pow(tmpCalc, -0.1332047592);
            red = tmpCalc / 255.0;
        }
        double green;
        if (effectiveTemp <= 66.0) {
            double tmpCalc = effectiveTemp;
            tmpCalc = 99.4708025861 * Math.log(tmpCalc) - 161.1195681661;
            green = tmpCalc / 255.0;
        }
        else {
            double tmpCalc = effectiveTemp - 60.0;
            tmpCalc = 288.1221695283 * Math.pow(tmpCalc, -0.0755148492);
            green = tmpCalc / 255.0;
        }
        double blue;
        if (effectiveTemp >= 66.0) {
            blue = 1.0;
        }
        else if (effectiveTemp <= 19.0) {
            blue = 0.0;
        }
        else {
            double tmpCalc = effectiveTemp - 10.0;
            tmpCalc = 138.5177312231 * Math.log(tmpCalc) - 305.0447927307;
            blue = tmpCalc / 255.0;
        }
        double alpha = temperature / 1000.0;
        red = Math.min(Math.max(red, 0.0), 1.0);
        green = Math.min(Math.max(green, 0.0), 1.0);
        blue = Math.min(Math.max(blue, 0.0), 1.0);
        alpha = Math.min(Math.max(alpha, 0.0), 1.0);
        final ColourTemperature colourTemperature = new ColourTemperature(red, green, blue, alpha, temperature);
        ColourTemperature.cache.put((int)absTemp, (Object)colourTemperature);
        return colourTemperature.blendOnto(baseColour);
    }
    
    public ColourTemperature blendOnto(final ColourRGBA baseColour) {
        final double sR = (this.valR & 0xFF) / 255.0;
        final double sG = (this.valG & 0xFF) / 255.0;
        final double sB = (this.valB & 0xFF) / 255.0;
        final double sA = (this.valA & 0xFF) / 255.0;
        final double dR = (baseColour.valR & 0xFF) / 255.0;
        final double dG = (baseColour.valG & 0xFF) / 255.0;
        final double dB = (baseColour.valB & 0xFF) / 255.0;
        final double dA = (baseColour.valA & 0xFF) / 255.0;
        final double rR = sR * sA + dR * (1.0 - sA);
        final double rG = sG * sA + dG * (1.0 - sA);
        final double rB = sB * sA + dB * (1.0 - sA);
        final double rA = dA * 1.0 + sA * (1.0 - dA);
        return new ColourTemperature(rR, rG, rB, rA, this.temp);
    }
    
    static {
        ColourTemperature.cache = (Int2ObjectMap<ColourTemperature>)new Int2ObjectOpenHashMap();
    }
}
