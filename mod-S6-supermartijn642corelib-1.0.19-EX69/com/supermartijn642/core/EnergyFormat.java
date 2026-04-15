// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core;

import net.minecraft.client.resources.LanguageManager;
import java.text.NumberFormat;
import java.util.Locale;

public class EnergyFormat
{
    private static EnergyType type;
    
    public static void cycleEnergyType(final boolean forward) {
        EnergyFormat.type = EnergyType.values()[(EnergyFormat.type.ordinal() + (forward ? 1 : (EnergyType.values().length - 1))) % EnergyType.values().length];
    }
    
    public static String formatEnergy(final int energy) {
        return EnergyFormat.type.convertEnergy(energy);
    }
    
    public static String formatUnit() {
        return EnergyFormat.type.getUnit();
    }
    
    public static String formatUnitPerTick() {
        return EnergyFormat.type.unit + "/t";
    }
    
    static {
        EnergyFormat.type = EnergyType.RF;
    }
    
    private enum EnergyType
    {
        FE("FE"), 
        RF("RF");
        
        private final String unit;
        
        private EnergyType(final String unit) {
            this.unit = unit;
        }
        
        public String getUnit() {
            return this.unit;
        }
        
        public String convertEnergy(final int energy) {
            final LanguageManager manager = ClientUtils.getMinecraft().func_135016_M();
            final Locale locale = (manager == null || manager.func_135041_c() == null) ? Locale.getDefault() : manager.func_135041_c().getJavaLocale();
            return NumberFormat.getNumberInstance(locale).format(energy);
        }
    }
}
