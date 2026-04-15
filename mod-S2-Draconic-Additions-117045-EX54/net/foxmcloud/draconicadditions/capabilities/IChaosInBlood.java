// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.capabilities;

public interface IChaosInBlood
{
    float getChaos();
    
    float getLastChaos();
    
    boolean hasChaos();
    
    boolean hadChaosLastUpdate();
    
    float addChaos(final float p0);
    
    float removeChaos(final float p0);
    
    void setChaos(final float p0);
}
