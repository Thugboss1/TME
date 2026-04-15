// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import de.teamlapen.vampirism.api.world.IVampirismVillage;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAITarget;
import de.teamlapen.vampirism.api.entity.IVillageCaptureEntity;
import net.minecraft.entity.EntityCreature;

public class EntityAIDefendVillage<T extends EntityCreature & IVillageCaptureEntity> extends EntityAITarget
{
    private T creature;
    
    public EntityAIDefendVillage(final T creature) {
        super((EntityCreature)creature, false, false);
        this.creature = creature;
    }
    
    public boolean func_75250_a() {
        if (this.creature.isAttackingVillage()) {
            return false;
        }
        final IVampirismVillage village = this.creature.getCurrentFriendlyVillage();
        if (village == null) {
            return false;
        }
        final IFactionEntity aggressor = village.findNearestVillageAggressor((EntityLivingBase)this.creature);
        if (aggressor != null) {
            this.field_188509_g = aggressor.getRepresentingEntity();
            return this.func_75296_a(this.field_188509_g, false);
        }
        this.field_188509_g = null;
        return false;
    }
    
    public void func_75249_e() {
        this.creature.func_70624_b(this.field_188509_g);
    }
    
    protected double func_111175_f() {
        return super.func_111175_f() * 4.0;
    }
}
