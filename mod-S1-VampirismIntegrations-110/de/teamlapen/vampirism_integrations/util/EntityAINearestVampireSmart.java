// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.util;

import de.teamlapen.vampirism.api.world.IVampirismVillage;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.world.villages.VampirismVillageHelper;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;

public class EntityAINearestVampireSmart extends EntityAINearestAttackableTarget<EntityCreature>
{
    private boolean insideVampireVillage;
    
    public EntityAINearestVampireSmart(final EntityCreature creature, final boolean checkSight, final boolean onlyNearby) {
        super(creature, (Class)EntityCreature.class, 10, checkSight, onlyNearby, VampirismAPI.factionRegistry().getPredicate((IFaction)VReference.HUNTER_FACTION, false, true, false, false, (IFaction)VReference.VAMPIRE_FACTION));
    }
    
    public boolean func_75250_a() {
        if (this.field_75299_d.field_70173_aa % 32 == 0) {
            final IVampirismVillage v = (IVampirismVillage)VampirismVillageHelper.getNearestVillage((Entity)this.field_75299_d);
            this.insideVampireVillage = (v != null && v.getControllingFaction() == VReference.VAMPIRE_FACTION);
        }
        return !this.insideVampireVillage && super.func_75250_a();
    }
}
