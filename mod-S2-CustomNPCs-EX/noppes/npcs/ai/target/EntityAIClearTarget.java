// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai.target;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIClearTarget extends EntityAIBase
{
    private EntityNPCInterface npc;
    private EntityLivingBase target;
    
    public EntityAIClearTarget(final EntityNPCInterface npc) {
        this.npc = npc;
    }
    
    public boolean func_75250_a() {
        this.target = this.npc.func_70638_az();
        return this.target != null && ((this.npc.getOwner() != null && !this.npc.isInRange((Entity)this.npc.getOwner(), this.npc.stats.aggroRange * 2)) || this.npc.combatHandler.checkTarget());
    }
    
    public void func_75249_e() {
        this.npc.func_70624_b(null);
        if (this.target == this.npc.func_70643_av()) {
            this.npc.func_70604_c((EntityLivingBase)null);
        }
        super.func_75249_e();
    }
    
    public void func_75251_c() {
        this.npc.func_70661_as().func_75499_g();
    }
}
