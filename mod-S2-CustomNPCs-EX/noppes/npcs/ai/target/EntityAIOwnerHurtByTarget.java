// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai.target;

import noppes.npcs.constants.AiMutex;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAITarget;

public class EntityAIOwnerHurtByTarget extends EntityAITarget
{
    EntityNPCInterface npc;
    EntityLivingBase theOwnerAttacker;
    private int timer;
    
    public EntityAIOwnerHurtByTarget(final EntityNPCInterface npc) {
        super((EntityCreature)npc, false);
        this.npc = npc;
        this.func_75248_a((int)AiMutex.PASSIVE);
    }
    
    public boolean func_75250_a() {
        if (!this.npc.isFollower() || this.npc.roleInterface == null || !this.npc.roleInterface.defendOwner()) {
            return false;
        }
        final EntityLivingBase entitylivingbase = this.npc.getOwner();
        if (entitylivingbase == null) {
            return false;
        }
        this.theOwnerAttacker = entitylivingbase.func_70643_av();
        final int i = entitylivingbase.func_142015_aE();
        return i != this.timer && this.func_75296_a(this.theOwnerAttacker, false);
    }
    
    public void func_75249_e() {
        this.field_75299_d.func_70624_b(this.theOwnerAttacker);
        final EntityLivingBase entitylivingbase = this.npc.getOwner();
        if (entitylivingbase != null) {
            this.timer = entitylivingbase.func_142015_aE();
        }
        super.func_75249_e();
    }
}
