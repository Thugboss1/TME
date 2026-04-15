// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import java.util.HashMap;
import net.minecraft.world.World;
import java.util.List;
import java.util.Iterator;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraftforge.common.MinecraftForge;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.util.math.ChunkPos;
import java.util.ArrayList;
import java.util.Map;
import net.minecraftforge.common.ForgeChunkManager;

public class DragonChunkLoader implements ForgeChunkManager.LoadingCallback
{
    public static DragonChunkLoader instance;
    public static Map<EntityChaosGuardian, ForgeChunkManager.Ticket> ticketList;
    public static Map<EntityChaosGuardian, ArrayList<ChunkPos>> chunkList;
    public static boolean hasReportedIssue;
    
    public static void init() {
        if (!DEConfig.chaosGuardianLoading) {
            return;
        }
        DragonChunkLoader.instance = new DragonChunkLoader();
        MinecraftForge.EVENT_BUS.register((Object)DragonChunkLoader.instance);
        ForgeChunkManager.setForcedChunkLoadingCallback((Object)DraconicEvolution.instance, (ForgeChunkManager.LoadingCallback)DragonChunkLoader.instance);
    }
    
    public static void updateLoaded(final EntityChaosGuardian guardian) {
        if (!DEConfig.chaosGuardianLoading) {
            return;
        }
        final ArrayList<ChunkPos> dragonChunks = new ArrayList<ChunkPos>();
        for (int xx = (int)guardian.field_70165_t / 16 - 2; xx <= (int)guardian.field_70165_t / 16 + 2; ++xx) {
            for (int zz = (int)guardian.field_70161_v / 16 - 2; zz <= (int)guardian.field_70161_v / 16 + 2; ++zz) {
                dragonChunks.add(new ChunkPos(xx, zz));
            }
        }
        if (DragonChunkLoader.chunkList.containsKey(guardian) && dragonChunks.hashCode() == DragonChunkLoader.chunkList.get(guardian).hashCode()) {
            return;
        }
        if (DragonChunkLoader.ticketList.containsKey(guardian)) {
            final ForgeChunkManager.Ticket ticket = DragonChunkLoader.ticketList.get(guardian);
            ForgeChunkManager.releaseTicket(ticket);
        }
        final ForgeChunkManager.Ticket ticket = ForgeChunkManager.requestTicket((Object)DraconicEvolution.instance, guardian.field_70170_p, ForgeChunkManager.Type.ENTITY);
        if (ticket != null) {
            ticket.bindEntity((Entity)guardian);
            ticket.setChunkListDepth(25);
            DragonChunkLoader.ticketList.put(guardian, ticket);
            for (final ChunkPos pos : dragonChunks) {
                ForgeChunkManager.forceChunk(ticket, pos);
            }
            DragonChunkLoader.chunkList.put(guardian, dragonChunks);
            return;
        }
        if (!DragonChunkLoader.hasReportedIssue) {
            LogHelper.error((Object)"##########################################################################################");
            LogHelper.error((Object)"Could not get ticket for dragon");
            LogHelper.error((Object)"Fore some reason forge has denied DE's request for a loader ticket for the chaos guardian");
            LogHelper.error((Object)"This means the chaos guardian may not behave as indented");
            LogHelper.error((Object)"This error will not show again.");
            LogHelper.error((Object)"##########################################################################################");
            DragonChunkLoader.hasReportedIssue = true;
        }
    }
    
    public static void stopLoading(final EntityChaosGuardian guardian) {
        if (!DEConfig.chaosGuardianLoading) {
            return;
        }
        if (!DragonChunkLoader.ticketList.containsKey(guardian)) {
            return;
        }
        final ForgeChunkManager.Ticket ticket = DragonChunkLoader.ticketList.get(guardian);
        ForgeChunkManager.releaseTicket(ticket);
        DragonChunkLoader.ticketList.remove(guardian);
    }
    
    public void ticketsLoaded(final List<ForgeChunkManager.Ticket> tickets, final World world) {
        if (!DEConfig.chaosGuardianLoading) {
            return;
        }
        if (!tickets.isEmpty()) {
            for (final ForgeChunkManager.Ticket ticket : tickets) {
                ForgeChunkManager.releaseTicket(ticket);
            }
        }
    }
    
    static {
        DragonChunkLoader.ticketList = new HashMap<EntityChaosGuardian, ForgeChunkManager.Ticket>();
        DragonChunkLoader.chunkList = new HashMap<EntityChaosGuardian, ArrayList<ChunkPos>>();
        DragonChunkLoader.hasReportedIssue = false;
    }
}
