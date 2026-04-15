// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ability;

import noppes.npcs.api.event.NpcEvent;

public interface IAbilityDamaged extends IAbility
{
    void handleEvent(final NpcEvent.DamagedEvent p0);
}
