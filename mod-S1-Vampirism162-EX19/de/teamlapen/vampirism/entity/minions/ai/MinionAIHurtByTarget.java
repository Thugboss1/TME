// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.minions.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.util.MinionHelper;
import de.teamlapen.vampirism.api.entity.minions.IMinion;
import net.minecraft.entity.ai.EntityAIHurtByTarget;

public class MinionAIHurtByTarget extends EntityAIHurtByTarget
{
    final IMinion minion;
    
    public MinionAIHurtByTarget(final IMinion minion, final boolean p_i1660_2_) {
        super(MinionHelper.entity(minion), p_i1660_2_, new Class[0]);
        this.minion = minion;
    }
    
    protected boolean func_75296_a(final EntityLivingBase target, final boolean p_75296_2_) {
        return !MinionHelper.isLordSafe(this.minion, (Entity)target) && super.func_75296_a(target, p_75296_2_);
    }
}
