// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import java.util.Iterator;
import java.util.List;
import de.teamlapen.vampirism.entity.vampire.EntityAdvancedVampire;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.vampire.EntityBasicVampire;
import net.minecraft.entity.ai.EntityAIBase;

public class VampireAIFollowAdvanced extends EntityAIBase
{
    protected final EntityBasicVampire entity;
    protected final double speed;
    private final int DIST = 20;
    private int delayCounter;
    
    public VampireAIFollowAdvanced(final EntityBasicVampire entity, final double speed) {
        this.entity = entity;
        this.speed = speed;
        this.func_75248_a(3);
    }
    
    public boolean func_75253_b() {
        if (this.entity.getAdvancedLeader() == null) {
            return false;
        }
        final double d0 = this.entity.func_70068_e((Entity)this.entity.getAdvancedLeader());
        return d0 >= 20.0 && d0 <= 256.0;
    }
    
    public boolean func_75250_a() {
        EntityAdvancedVampire leader = this.entity.getAdvancedLeader();
        if (leader != null) {
            return leader.func_70089_S() && this.entity.func_70068_e((Entity)leader) > 20.0;
        }
        final List<EntityAdvancedVampire> list = this.entity.func_130014_f_().func_72872_a((Class)EntityAdvancedVampire.class, this.entity.func_174813_aQ().func_72314_b(8.0, 4.0, 8.0));
        double d0 = Double.MAX_VALUE;
        for (final EntityAdvancedVampire entity1 : list) {
            if (entity1.func_70089_S() && entity1.getFollowingCount() < entity1.getMaxFollowerCount()) {
                final double d2 = this.entity.func_70068_e((Entity)entity1);
                if (d2 > d0) {
                    continue;
                }
                d0 = d2;
                leader = entity1;
            }
        }
        if (leader == null) {
            return false;
        }
        this.entity.setAdvancedLeader(leader);
        leader.increaseFollowerCount();
        return this.entity.func_70068_e((Entity)leader) > 20.0;
    }
    
    public void func_75249_e() {
        this.delayCounter = 0;
    }
    
    public void func_75246_d() {
        final int delayCounter = this.delayCounter - 1;
        this.delayCounter = delayCounter;
        if (delayCounter <= 0 && this.entity.getAdvancedLeader() != null) {
            this.delayCounter = 10;
            this.entity.func_70661_as().func_75497_a((Entity)this.entity.getAdvancedLeader(), this.speed);
            this.entity.func_70671_ap().func_75650_a(this.entity.getAdvancedLeader().field_70165_t, this.entity.getAdvancedLeader().field_70163_u + this.entity.getAdvancedLeader().func_70047_e(), this.entity.getAdvancedLeader().field_70161_v, (float)this.entity.func_184649_cE(), (float)this.entity.func_70646_bf());
        }
    }
}
