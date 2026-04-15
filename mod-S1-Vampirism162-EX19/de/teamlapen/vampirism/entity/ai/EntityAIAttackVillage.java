// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import java.util.List;
import java.util.Comparator;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAITarget;
import de.teamlapen.vampirism.api.entity.IVillageCaptureEntity;
import de.teamlapen.vampirism.entity.EntityVampirism;

public class EntityAIAttackVillage<T extends EntityVampirism & IVillageCaptureEntity> extends EntityAITarget
{
    private final T attacker;
    private final EntityAINearestAttackableTarget.Sorter sorter;
    private EntityLivingBase targetEntity;
    
    public EntityAIAttackVillage(final T creature) {
        super((EntityCreature)creature, false, false);
        this.attacker = creature;
        this.sorter = new EntityAINearestAttackableTarget.Sorter((Entity)creature);
    }
    
    public boolean func_75250_a() {
        if (!this.attacker.isAttackingVillage()) {
            return false;
        }
        final List<EntityLivingBase> list = this.attacker.field_70170_p.func_175647_a((Class)EntityLivingBase.class, this.attacker.getTargetVillageArea(), Predicates.and((Predicate)VampirismAPI.factionRegistry().getPredicate(this.attacker.getFaction(), false), entity -> this.func_75296_a(entity, false)));
        if (list.isEmpty()) {
            return false;
        }
        list.sort((Comparator<? super EntityLivingBase>)this.sorter);
        this.targetEntity = list.get(0);
        return true;
    }
    
    public void func_75249_e() {
        this.attacker.func_70624_b(this.targetEntity);
        super.func_75249_e();
    }
    
    protected double func_111175_f() {
        return super.func_111175_f() * 4.0;
    }
}
