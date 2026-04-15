// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ability;

import noppes.npcs.constants.EnumAbilityType;
import noppes.npcs.entity.EntityNPCInterface;

public class AbilityTeleport extends AbstractAbility implements IAbilityUpdate
{
    public AbilityTeleport(final EntityNPCInterface entity) {
        super(entity);
    }
    
    @Override
    public boolean isActive() {
        return false;
    }
    
    @Override
    public void update() {
    }
    
    @Override
    public boolean isType(final EnumAbilityType type) {
        return type == EnumAbilityType.UPDATE;
    }
}
