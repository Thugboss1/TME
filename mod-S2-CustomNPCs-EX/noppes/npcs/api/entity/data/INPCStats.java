// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data;

public interface INPCStats
{
    int getMaxHealth();
    
    void setMaxHealth(final int p0);
    
    float getResistance(final int p0);
    
    void setResistance(final int p0, final float p1);
    
    int getCombatRegen();
    
    void setCombatRegen(final int p0);
    
    int getHealthRegen();
    
    void setHealthRegen(final int p0);
    
    INPCMelee getMelee();
    
    INPCRanged getRanged();
    
    boolean getImmune(final int p0);
    
    void setImmune(final int p0, final boolean p1);
    
    void setCreatureType(final int p0);
    
    int getCreatureType();
    
    int getRespawnType();
    
    void setRespawnType(final int p0);
    
    int getRespawnTime();
    
    void setRespawnTime(final int p0);
    
    boolean getHideDeadBody();
    
    void setHideDeadBody(final boolean p0);
    
    int getAggroRange();
    
    void setAggroRange(final int p0);
}
