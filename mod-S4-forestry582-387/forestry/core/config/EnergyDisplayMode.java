// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.config;

import java.util.Locale;
import java.text.NumberFormat;
import net.minecraftforge.client.MinecraftForgeClient;

public enum EnergyDisplayMode
{
    RF("RF", 1.0f), 
    FE("FE", 1.0f), 
    MJ("MJ", 0.1f), 
    TESLA("T", 1.0f);
    
    private final String energyName;
    private final float factor;
    
    private EnergyDisplayMode(final String energyName, final float factor) {
        this.energyName = energyName;
        this.factor = factor;
    }
    
    public String formatRate(final int energy) {
        final String amountString = this.formatEnergyNum(energy);
        return String.format("%s %s/t", amountString, this.energyName);
    }
    
    public String formatEnergyValue(final int energy) {
        final String amountString = this.formatEnergyNum(energy);
        return String.format("%s %s", amountString, this.energyName);
    }
    
    private String formatEnergyNum(final int energy) {
        final Locale locale = MinecraftForgeClient.getLocale();
        final NumberFormat numberFormat = NumberFormat.getIntegerInstance(locale);
        final float amount = energy * this.factor;
        return numberFormat.format(amount);
    }
}
