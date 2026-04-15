// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import vazkii.botania.api.internal.IManaBurst;

public interface IManaSpreader extends IManaBlock, IPingable, IDirectioned
{
    void setCanShoot(final boolean p0);
    
    int getBurstParticleTick();
    
    void setBurstParticleTick(final int p0);
    
    int getLastBurstDeathTick();
    
    void setLastBurstDeathTick(final int p0);
    
    IManaBurst runBurstSimulation();
}
