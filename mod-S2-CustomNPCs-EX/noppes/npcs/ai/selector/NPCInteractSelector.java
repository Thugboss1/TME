// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai.selector;

import noppes.npcs.entity.EntityNPCInterface;
import com.google.common.base.Predicate;

public class NPCInteractSelector implements Predicate
{
    private EntityNPCInterface npc;
    
    public NPCInteractSelector(final EntityNPCInterface npc) {
        this.npc = npc;
    }
    
    public boolean isEntityApplicable(final EntityNPCInterface entity) {
        return entity != this.npc && this.npc.func_70089_S() && !entity.isAttacking() && !this.npc.getFaction().isAggressiveToNpc(entity) && this.npc.ais.stopAndInteract;
    }
    
    public boolean apply(final Object ob) {
        return ob instanceof EntityNPCInterface && this.isEntityApplicable((EntityNPCInterface)ob);
    }
}
