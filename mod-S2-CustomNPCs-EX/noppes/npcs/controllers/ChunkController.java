// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import java.util.Iterator;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import java.util.List;
import noppes.npcs.CustomNpcs;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.Entity;
import java.util.HashMap;
import net.minecraftforge.common.ForgeChunkManager;

public class ChunkController implements ForgeChunkManager.LoadingCallback
{
    public static ChunkController instance;
    private HashMap<Entity, ForgeChunkManager.Ticket> tickets;
    
    public ChunkController() {
        this.tickets = new HashMap<Entity, ForgeChunkManager.Ticket>();
        ChunkController.instance = this;
    }
    
    public void clear() {
        this.tickets = new HashMap<Entity, ForgeChunkManager.Ticket>();
    }
    
    public ForgeChunkManager.Ticket getTicket(final EntityNPCInterface npc) {
        ForgeChunkManager.Ticket ticket = this.tickets.get(npc);
        if (ticket != null) {
            return ticket;
        }
        if (this.size() >= CustomNpcs.ChuckLoaders) {
            return null;
        }
        ticket = ForgeChunkManager.requestTicket((Object)CustomNpcs.instance, npc.field_70170_p, ForgeChunkManager.Type.ENTITY);
        if (ticket == null) {
            return null;
        }
        ticket.bindEntity((Entity)npc);
        ticket.setChunkListDepth(6);
        this.tickets.put((Entity)npc, ticket);
        return null;
    }
    
    public void deleteNPC(final EntityNPCInterface npc) {
        final ForgeChunkManager.Ticket ticket = this.tickets.get(npc);
        if (ticket != null) {
            this.tickets.remove(npc);
            ForgeChunkManager.releaseTicket(ticket);
        }
    }
    
    public void ticketsLoaded(final List<ForgeChunkManager.Ticket> tickets, final World world) {
        for (final ForgeChunkManager.Ticket ticket : tickets) {
            if (!(ticket.getEntity() instanceof EntityNPCInterface)) {
                continue;
            }
            final EntityNPCInterface npc = (EntityNPCInterface)ticket.getEntity();
            if (npc.advanced.job != 8 || tickets.contains(npc)) {
                continue;
            }
            this.tickets.put((Entity)npc, ticket);
            final double x = npc.field_70165_t / 16.0;
            final double z = npc.field_70161_v / 16.0;
            ForgeChunkManager.forceChunk(ticket, new ChunkPos(MathHelper.func_76128_c(x), MathHelper.func_76128_c(z)));
            ForgeChunkManager.forceChunk(ticket, new ChunkPos(MathHelper.func_76143_f(x), MathHelper.func_76143_f(z)));
            ForgeChunkManager.forceChunk(ticket, new ChunkPos(MathHelper.func_76128_c(x), MathHelper.func_76143_f(z)));
            ForgeChunkManager.forceChunk(ticket, new ChunkPos(MathHelper.func_76143_f(x), MathHelper.func_76128_c(z)));
        }
    }
    
    public int size() {
        return this.tickets.size();
    }
    
    public void unload(final int toRemove) {
        final Iterator<Entity> ite = this.tickets.keySet().iterator();
        int i = 0;
        while (ite.hasNext()) {
            if (i >= toRemove) {
                return;
            }
            final Entity entity = ite.next();
            ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)this.tickets.get(entity));
            ite.remove();
            ++i;
        }
    }
}
