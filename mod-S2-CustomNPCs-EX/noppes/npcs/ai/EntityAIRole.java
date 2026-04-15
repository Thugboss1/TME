// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIRole extends EntityAIBase
{
    private EntityNPCInterface npc;
    
    public EntityAIRole(final EntityNPCInterface npc) {
        this.npc = npc;
    }
    
    public boolean func_75250_a() {
        return !this.npc.isKilled() && this.npc.roleInterface != null && this.npc.roleInterface.aiShouldExecute();
    }
    
    public void func_75249_e() {
        this.npc.roleInterface.aiStartExecuting();
    }
    
    public boolean func_75253_b() {
        return !this.npc.isKilled() && this.npc.roleInterface != null && this.npc.roleInterface.aiContinueExecute();
    }
    
    public void func_75246_d() {
        if (this.npc.roleInterface != null) {
            this.npc.roleInterface.aiUpdateTask();
        }
    }
}
