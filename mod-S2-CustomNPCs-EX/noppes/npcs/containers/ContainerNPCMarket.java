// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.roles.RoleMarket;

public class ContainerNPCMarket<ROLE extends RoleMarket> extends ContainerNpcInterface
{
    public final EntityNPCInterface npc;
    public final ROLE role;
    
    public ContainerNPCMarket(final EntityNPCInterface npc, final EntityPlayer player) {
        super(player);
        this.npc = npc;
        this.role = (ROLE)npc.roleInterface;
    }
    
    public EntityNPCInterface getNpc() {
        return this.npc;
    }
    
    public ROLE getRole() {
        return this.role;
    }
}
