// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.entity.mob.EntityDemonBase;
import net.minecraft.entity.ai.EntityAITarget;

public class EntityAIOwnerHurtByTarget extends EntityAITarget
{
    EntityDemonBase theDefendingTameable;
    EntityLivingBase theOwnerAttacker;
    private int timestamp;
    
    public EntityAIOwnerHurtByTarget(final EntityDemonBase theDefendingTameableIn) {
        super((EntityCreature)theDefendingTameableIn, false);
        this.theDefendingTameable = theDefendingTameableIn;
        this.func_75248_a(1);
    }
    
    public boolean func_75250_a() {
        if (!this.theDefendingTameable.isTamed()) {
            return false;
        }
        final EntityLivingBase owner = this.theDefendingTameable.getOwner();
        if (owner == null) {
            return false;
        }
        this.theOwnerAttacker = owner.func_70643_av();
        final int i = owner.func_142015_aE();
        return i != this.timestamp && this.func_75296_a(this.theOwnerAttacker, false) && this.theDefendingTameable.shouldAttackEntity(this.theOwnerAttacker, owner);
    }
    
    public void func_75249_e() {
        this.field_75299_d.func_70624_b(this.theOwnerAttacker);
        final EntityLivingBase owner = this.theDefendingTameable.getOwner();
        if (owner != null) {
            this.timestamp = owner.func_142015_aE();
        }
        super.func_75249_e();
    }
}
