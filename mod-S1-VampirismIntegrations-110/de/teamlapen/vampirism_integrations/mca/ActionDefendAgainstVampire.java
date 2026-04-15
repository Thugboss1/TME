// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca;

import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAITarget;
import com.google.common.base.Predicates;
import net.minecraft.entity.monster.IMob;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.Entity;
import mca.actions.ActionSleep;
import mca.entity.EntityVillagerMCA;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import mca.actions.AbstractAction;

class ActionDefendAgainstVampire extends AbstractAction
{
    private static final int TARGET_SEARCH_INTERVAL = 20;
    private final EntityAngryVillagerMCA actorVampirism;
    @Nullable
    private EntityLivingBase target;
    private int timeUntilTargetSearch;
    
    public ActionDefendAgainstVampire(final EntityAngryVillagerMCA actor) {
        super((EntityVillagerMCA)actor);
        this.actorVampirism = actor;
    }
    
    public void onUpdateServer() {
        if (((ActionSleep)this.actor.getBehavior((Class)ActionSleep.class)).getIsSleeping()) {
            return;
        }
        if (this.actor instanceof EntityAngryVillagerMCA) {
            if (this.target == null) {
                if (this.timeUntilTargetSearch <= 0) {
                    this.tryAssignTarget();
                    this.timeUntilTargetSearch = 20;
                }
                else {
                    --this.timeUntilTargetSearch;
                }
            }
            else {
                final double distanceToTarget = this.actor.func_70068_e((Entity)this.target);
                if (this.target.field_70128_L || distanceToTarget >= 15.0) {
                    this.reset();
                    return;
                }
                if (distanceToTarget <= 2.0) {
                    this.actorVampirism.func_70652_k((Entity)this.target);
                }
                else if (distanceToTarget > 2.0 && this.actor.func_70661_as().func_75500_f()) {
                    this.actor.func_70661_as().func_75497_a((Entity)this.target, 0.6000000238418579);
                }
            }
        }
    }
    
    public void reset() {
        this.target = null;
    }
    
    private void tryAssignTarget() {
        final List<Entity> possibleTargets = this.actor.func_130014_f_().func_175674_a((Entity)this.actor, this.actor.func_174813_aQ().func_72314_b(15.0, 5.0, 15.0), Predicates.or(VampirismAPI.factionRegistry().getPredicate((IFaction)VReference.HUNTER_FACTION, true, true, false, false, (IFaction)VReference.VAMPIRE_FACTION), IMob.field_175450_e));
        double closestDistance = 100.0;
        for (final Entity entity : possibleTargets) {
            if (entity instanceof EntityLivingBase && EntityAITarget.func_179445_a((EntityLiving)this.actor, (EntityLivingBase)entity, false, true) && !this.actor.attributes.getSpouseUUID().equals(entity.func_110124_au())) {
                final double distance = entity.func_70068_e((Entity)this.actor);
                if (distance >= closestDistance) {
                    continue;
                }
                closestDistance = distance;
                this.target = (EntityLivingBase)entity;
            }
        }
    }
}
