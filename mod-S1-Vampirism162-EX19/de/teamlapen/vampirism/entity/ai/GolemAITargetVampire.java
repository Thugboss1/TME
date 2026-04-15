// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import net.minecraft.village.Village;
import de.teamlapen.vampirism.world.villages.VampirismVillage;
import com.google.common.base.Predicate;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;

public class GolemAITargetVampire extends EntityAINearestAttackableTarget<EntityLivingBase>
{
    private final EntityIronGolem golem;
    
    public GolemAITargetVampire(final EntityIronGolem creature) {
        super((EntityCreature)creature, (Class)EntityLivingBase.class, 4, false, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(VReference.HUNTER_FACTION, true, true, false, false, VReference.VAMPIRE_FACTION));
        this.golem = creature;
    }
    
    public boolean func_75250_a() {
        final Village v = this.golem.func_70852_n();
        if (v == null) {
            return false;
        }
        final VampirismVillage vv = VampirismVillage.get(v);
        return vv != null && !VReference.VAMPIRE_FACTION.equals(vv.getControllingFaction()) && super.func_75250_a();
    }
}
