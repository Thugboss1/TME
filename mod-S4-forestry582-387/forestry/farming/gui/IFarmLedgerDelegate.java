// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.gui;

public interface IFarmLedgerDelegate
{
    float getHydrationModifier();
    
    float getHydrationTempModifier();
    
    float getHydrationHumidModifier();
    
    float getHydrationRainfallModifier();
    
    double getDrought();
}
