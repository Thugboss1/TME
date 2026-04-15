// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.chunkloading;

import com.google.common.collect.ListMultimap;
import com.rwtema.extrautils2.utils.helpers.DescribeHelper;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import java.util.List;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import com.google.common.collect.Multimap;
import gnu.trove.list.array.TIntArrayList;
import net.minecraftforge.common.DimensionManager;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.util.math.ChunkPos;
import com.google.common.collect.ImmutableSetMultimap;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.ExtraUtils2;
import com.mojang.authlib.GameProfile;
import java.util.HashMap;
import java.util.WeakHashMap;
import com.rwtema.extrautils2.tile.TileChunkLoader;
import net.minecraft.world.World;
import com.google.common.collect.HashMultimap;
import net.minecraftforge.common.ForgeChunkManager;

public class XUChunkLoaderManager implements ForgeChunkManager.LoadingCallback, ForgeChunkManager.PlayerOrderedLoadingCallback
{
    public static final HashMultimap<World, TileChunkLoader> chunkLoaders;
    public static XUChunkLoaderManager instance;
    public static boolean dirty;
    private static WeakHashMap<World, Void> worldsLoaded;
    private static HashMap<World, HashMap<GameProfile, ForgeChunkManager.Ticket>> playerTickets;
    
    public static void init() {
        ForgeChunkManager.setForcedChunkLoadingCallback((Object)ExtraUtils2.instance, (ForgeChunkManager.LoadingCallback)XUChunkLoaderManager.instance);
        MinecraftForge.EVENT_BUS.register((Object)XUChunkLoaderManager.instance);
    }
    
    public static void register(final TileChunkLoader loader) {
        synchronized (XUChunkLoaderManager.chunkLoaders) {
            final GameProfile profile = loader.getProfile();
            final World world = loader.world();
            if (profile != null && ForgeChunkManager.getPersistentChunksFor(world) != ImmutableSetMultimap.of()) {
                final ForgeChunkManager.Ticket playerTicket = XUChunkLoaderManager.instance.getPlayerTicket(profile, world);
                if (playerTicket != null) {
                    ForgeChunkManager.forceChunk(playerTicket, new ChunkPos(loader.func_174877_v().func_177958_n() >> 4, loader.func_174877_v().func_177952_p() >> 4));
                }
            }
            XUChunkLoaderManager.chunkLoaders.put((Object)world, (Object)loader);
            XUChunkLoaderManager.dirty = true;
        }
    }
    
    public static void unregister(final TileChunkLoader loader) {
        synchronized (XUChunkLoaderManager.chunkLoaders) {
            XUChunkLoaderManager.chunkLoaders.remove((Object)loader.world(), (Object)loader);
            XUChunkLoaderManager.dirty = true;
        }
    }
    
    public static void clear() {
        XUChunkLoaderManager.chunkLoaders.clear();
        XUChunkLoaderManager.playerTickets.clear();
        ChunkLoaderLoginTimes.instance.loaded = false;
    }
    
    @SubscribeEvent
    public void serverTick(final TickEvent.ServerTickEvent event) {
        if (XUChunkLoaderManager.dirty) {
            this.reloadChunkLoaders();
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void worldLoad(final WorldEvent.Load event) {
        if (!XUChunkLoaderManager.worldsLoaded.containsKey(event.getWorld())) {
            XUChunkLoaderManager.worldsLoaded.put(event.getWorld(), null);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void worldLoad(final WorldEvent.Unload event) {
        if (!XUChunkLoaderManager.worldsLoaded.containsKey(event.getWorld())) {
            XUChunkLoaderManager.worldsLoaded.remove(event.getWorld());
        }
    }
    
    @SubscribeEvent
    public void onWorldUnload(final WorldEvent.Unload event) {
        XUChunkLoaderManager.playerTickets.remove(event.getWorld());
        XUChunkLoaderManager.chunkLoaders.removeAll((Object)event.getWorld());
    }
    
    public void reloadChunkLoaders() {
        synchronized (XUChunkLoaderManager.chunkLoaders) {
            XUChunkLoaderManager.dirty = false;
            final HashMultimap<World, ChunkPos> worldChunks = (HashMultimap<World, ChunkPos>)HashMultimap.create();
            final Multimap<ForgeChunkManager.Ticket, ChunkPos> toUnload = (Multimap<ForgeChunkManager.Ticket, ChunkPos>)HashMultimap.create();
            final Multimap<ForgeChunkManager.Ticket, ChunkPos> loaded = (Multimap<ForgeChunkManager.Ticket, ChunkPos>)HashMultimap.create();
            final Multimap<ForgeChunkManager.Ticket, ChunkPos> toAdd = (Multimap<ForgeChunkManager.Ticket, ChunkPos>)HashMultimap.create();
            for (final HashMap<GameProfile, ForgeChunkManager.Ticket> map : XUChunkLoaderManager.playerTickets.values()) {
                for (final ForgeChunkManager.Ticket ticket : map.values()) {
                    final ImmutableSet<ChunkPos> chunkList = (ImmutableSet<ChunkPos>)ticket.getChunkList();
                    for (final ChunkPos pair : chunkList) {
                        ticket.world.func_180495_p(CompatHelper.getCenterBlock(pair, 20));
                    }
                    worldChunks.putAll((Object)ticket.world, (Iterable)chunkList);
                    toUnload.putAll((Object)ticket, (Iterable)chunkList);
                    loaded.putAll((Object)ticket, (Iterable)chunkList);
                }
            }
            final Iterator<TileChunkLoader> iterator = XUChunkLoaderManager.chunkLoaders.values().iterator();
            while (iterator.hasNext()) {
                final TileChunkLoader chunkLoader = iterator.next();
                if (chunkLoader.func_145837_r()) {
                    XUChunkLoaderManager.dirty = true;
                    iterator.remove();
                }
                if (!chunkLoader.isLoaded()) {
                    XUChunkLoaderManager.dirty = true;
                }
                else {
                    final World world = chunkLoader.world();
                    if (world == null || DimensionManager.getWorld(world.field_73011_w.getDimension()) != world || !XUChunkLoaderManager.worldsLoaded.containsKey(world)) {
                        XUChunkLoaderManager.dirty = true;
                    }
                    else {
                        final GameProfile profile = chunkLoader.getProfile();
                        if (!chunkLoader.active || profile == null || !ChunkLoaderLoginTimes.instance.isValid(profile)) {
                            continue;
                        }
                        final ForgeChunkManager.Ticket ticket2 = this.getPlayerTicket(profile, world);
                        if (ticket2 == null) {
                            continue;
                        }
                        for (final ChunkPos coordIntPair : chunkLoader.getChunkCoords()) {
                            worldChunks.remove((Object)world, (Object)coordIntPair);
                            toUnload.remove((Object)ticket2, (Object)coordIntPair);
                            if (!loaded.containsEntry((Object)ticket2, (Object)coordIntPair)) {
                                toAdd.put((Object)ticket2, (Object)coordIntPair);
                            }
                        }
                    }
                }
            }
            for (final HashMap<GameProfile, ForgeChunkManager.Ticket> map : XUChunkLoaderManager.playerTickets.values()) {
                final Iterator<ForgeChunkManager.Ticket> iterator2 = map.values().iterator();
                while (iterator2.hasNext()) {
                    final ForgeChunkManager.Ticket ticket = iterator2.next();
                    for (final ChunkPos pair2 : toUnload.get((Object)ticket)) {
                        ForgeChunkManager.unforceChunk(ticket, pair2);
                    }
                    for (final ChunkPos pair2 : toAdd.get((Object)ticket)) {
                        ForgeChunkManager.forceChunk(ticket, pair2);
                    }
                    if (ticket.getChunkList().isEmpty()) {
                        ForgeChunkManager.releaseTicket(ticket);
                        iterator2.remove();
                    }
                    else {
                        final TIntArrayList x = new TIntArrayList();
                        final TIntArrayList z = new TIntArrayList();
                        for (final ChunkPos ChunkPos : ticket.getChunkList()) {
                            x.add(ChunkPos.field_77276_a);
                            z.add(ChunkPos.field_77275_b);
                        }
                        ticket.getModData().func_74783_a("x", x.toArray());
                        ticket.getModData().func_74783_a("z", z.toArray());
                    }
                }
            }
        }
    }
    
    public ForgeChunkManager.Ticket getPlayerTicket(final GameProfile profile, final World world) {
        final HashMap<GameProfile, ForgeChunkManager.Ticket> gameProfileTicketHashMap = XUChunkLoaderManager.playerTickets.computeIfAbsent(world, k -> new HashMap());
        ForgeChunkManager.Ticket ticket = gameProfileTicketHashMap.get(profile);
        if (ticket == null) {
            ticket = ForgeChunkManager.requestPlayerTicket((Object)ExtraUtils2.instance, profile.getName(), world, ForgeChunkManager.Type.NORMAL);
            final NBTTagCompound tag = ticket.getModData();
            tag.func_74778_a("Name", profile.getName());
            final UUID id = profile.getId();
            if (id != null) {
                tag.func_74772_a("UUIDL", id.getLeastSignificantBits());
                tag.func_74772_a("UUIDU", id.getMostSignificantBits());
            }
            gameProfileTicketHashMap.put(profile, ticket);
        }
        return ticket;
    }
    
    public void ticketsLoaded(final List<ForgeChunkManager.Ticket> tickets, final World world) {
        XUChunkLoaderManager.dirty = true;
        final HashMap<GameProfile, ForgeChunkManager.Ticket> cache = new HashMap<GameProfile, ForgeChunkManager.Ticket>();
        XUChunkLoaderManager.playerTickets.put(world, cache);
        for (final ForgeChunkManager.Ticket ticket : tickets) {
            final NBTTagCompound modData = ticket.getModData();
            final GameProfile profile = NBTHelper.profileFromNBT(modData);
            cache.put(profile, ticket);
            final int[] x = modData.func_74759_k("x");
            final int[] z = modData.func_74759_k("z");
            if (x.length == z.length) {
                for (int i = 0; i < x.length; ++i) {
                    ForgeChunkManager.forceChunk(ticket, new ChunkPos(x[i], z[i]));
                    world.func_72964_e(x[i], z[i]);
                }
            }
        }
    }
    
    public void getDebug(final List<String> info) {
        DescribeHelper.addDescription(info, "Chunk Loaders", XUChunkLoaderManager.chunkLoaders);
        DescribeHelper.addDescription(info, "Player Tickets", XUChunkLoaderManager.playerTickets);
    }
    
    public ListMultimap<String, ForgeChunkManager.Ticket> playerTicketsLoaded(final ListMultimap<String, ForgeChunkManager.Ticket> tickets, final World world) {
        return tickets;
    }
    
    static {
        chunkLoaders = HashMultimap.create();
        XUChunkLoaderManager.instance = new XUChunkLoaderManager();
        XUChunkLoaderManager.dirty = false;
        XUChunkLoaderManager.worldsLoaded = new WeakHashMap<World, Void>();
        XUChunkLoaderManager.playerTickets = new HashMap<World, HashMap<GameProfile, ForgeChunkManager.Ticket>>();
    }
}
