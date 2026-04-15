// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import vazkii.botania.api.internal.IManaBurst;

public interface IManaCollector extends IManaReceiver
{
    void onClientDisplayTick();
    
    float getManaYieldMultiplier(final IManaBurst p0);
    
    int getMaxMana();
}
