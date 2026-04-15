// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.entity.mob.EntityDemonBase;
import net.minecraft.entity.ai.EntityAITarget;

public class EntityAIOwnerHurtTarget extends EntityAITarget
{
    EntityDemonBase theEntityDemonBase;
    EntityLivingBase theTarget;
    private int timestamp;
    
    public EntityAIOwnerHurtTarget(final EntityDemonBase theEntityDemonBaseIn) {
        super((EntityCreature)theEntityDemonBaseIn, false);
        this.theEntityDemonBase = theEntityDemonBaseIn;
        this.func_75248_a(1);
    }
    
    public boolean func_75250_a() {
        if (!this.theEntityDemonBase.isTamed()) {
            return false;
        }
        final EntityLivingBase entitylivingbase = this.theEntityDemonBase.getOwner();
        if (entitylivingbase == null) {
            return false;
        }
        this.theTarget = entitylivingbase.func_110144_aD();
        final int i = entitylivingbase.func_142013_aG();
        return i != this.timestamp && this.func_75296_a(this.theTarget, false) && this.theEntityDemonBase.shouldAttackEntity(this.theTarget, entitylivingbase);
    }
    
    public void func_75249_e() {
        this.field_75299_d.func_70624_b(this.theTarget);
        final EntityLivingBase entitylivingbase = this.theEntityDemonBase.getOwner();
        if (entitylivingbase != null) {
            this.timestamp = entitylivingbase.func_142013_aG();
        }
        super.func_75249_e();
    }
}
