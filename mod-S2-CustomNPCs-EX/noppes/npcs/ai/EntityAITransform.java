// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import noppes.npcs.constants.AiMutex;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAITransform extends EntityAIBase
{
    private EntityNPCInterface npc;
    
    public EntityAITransform(final EntityNPCInterface npc) {
        this.npc = npc;
        this.func_75248_a((int)AiMutex.PASSIVE);
    }
    
    public boolean func_75250_a() {
        return !this.npc.isKilled() && !this.npc.isAttacking() && !this.npc.transform.editingModus && ((this.npc.field_70170_p.func_72820_D() % 24000L < 12000L) ? this.npc.transform.isActive : (!this.npc.transform.isActive));
    }
    
    public void func_75249_e() {
        this.npc.transform.transform(!this.npc.transform.isActive);
    }
}
