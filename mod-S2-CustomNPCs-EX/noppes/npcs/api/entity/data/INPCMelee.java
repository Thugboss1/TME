// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data;

public interface INPCMelee
{
    int getStrength();
    
    void setStrength(final int p0);
    
    int getDelay();
    
    void setDelay(final int p0);
    
    int getRange();
    
    void setRange(final int p0);
    
    int getKnockback();
    
    void setKnockback(final int p0);
    
    int getEffectType();
    
    int getEffectTime();
    
    int getEffectStrength();
    
    void setEffect(final int p0, final int p1, final int p2);
}
