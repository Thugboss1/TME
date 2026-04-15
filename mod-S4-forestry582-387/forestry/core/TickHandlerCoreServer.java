// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import net.minecraft.world.chunk.Chunk;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Random;
import java.util.List;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import forestry.modules.ModuleManager;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.config.Config;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntSet;
import com.google.common.collect.LinkedListMultimap;
import forestry.core.worldgen.WorldGenerator;

public class TickHandlerCoreServer
{
    private final WorldGenerator worldGenerator;
    private final LinkedListMultimap<Integer, ChunkCoords> chunkRegenList;
    private final IntSet checkForRetrogen;
    
    public TickHandlerCoreServer(final WorldGenerator worldGenerator) {
        this.chunkRegenList = (LinkedListMultimap<Integer, ChunkCoords>)LinkedListMultimap.create();
        this.checkForRetrogen = (IntSet)new IntArraySet();
        this.worldGenerator = worldGenerator;
    }
    
    @SubscribeEvent
    public void onWorldTick(final TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        if (Config.enableBackpackResupply) {
            for (final Object obj : event.world.field_73010_i) {
                final EntityPlayer player = (EntityPlayer)obj;
                for (final IResupplyHandler handler : ModuleManager.resupplyHandlers) {
                    handler.resupply(player);
                }
            }
        }
        if (Config.doRetrogen && event.world instanceof WorldServer) {
            final WorldServer world = (WorldServer)event.world;
            final int dimensionID = world.field_73011_w.getDimension();
            if (this.checkForRetrogen.contains(dimensionID)) {
                final List<ChunkCoords> chunkList = this.chunkRegenList.get((Object)dimensionID);
                final Iterator<ChunkCoords> iterator = chunkList.iterator();
                while (iterator.hasNext()) {
                    final ChunkCoords coords = iterator.next();
                    if (canDecorate(world, coords)) {
                        iterator.remove();
                        final Random random = getRetrogenRandom((World)world, coords);
                        this.worldGenerator.retroGen(random, coords.x, coords.z, (World)world);
                    }
                }
                this.checkForRetrogen.remove(dimensionID);
            }
        }
    }
    
    private static Random getRetrogenRandom(final World world, final ChunkCoords coords) {
        final long worldSeed = world.func_72905_C();
        final Random random = new Random(worldSeed);
        final long xSeed = random.nextLong() >> 3;
        final long zSeed = random.nextLong() >> 3;
        random.setSeed(xSeed * coords.x + zSeed * coords.z ^ worldSeed);
        return random;
    }
    
    private static boolean canDecorate(final WorldServer server, final ChunkCoords chunkCoords) {
        final ChunkProviderServer chunkProvider = server.func_72863_F();
        for (int x = 0; x <= 1; ++x) {
            for (int z = 0; z <= 1; ++z) {
                if (!chunkProvider.func_73149_a(chunkCoords.x + x, chunkCoords.z + z)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @SubscribeEvent
    public void chunkSaveEventHandler(final ChunkDataEvent.Save event) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (Config.doRetrogen) {
            tag.func_74757_a("retrogen", true);
        }
        event.getData().func_74782_a("forestry", (NBTBase)tag);
    }
    
    @SubscribeEvent
    public void chunkLoadEventHandler(final ChunkDataEvent.Load event) {
        if (Config.doRetrogen) {
            final NBTTagCompound eventData = event.getData();
            if (eventData.func_74764_b("forestry")) {
                final NBTTagCompound tag = (NBTTagCompound)eventData.func_74781_a("forestry");
                if (!tag.func_74764_b("retrogen") || Config.forceRetrogen) {
                    final ChunkCoords coords = new ChunkCoords(event.getChunk());
                    this.chunkRegenList.put((Object)coords.dimension, (Object)coords);
                    this.checkForRetrogen.add(coords.dimension);
                }
            }
        }
    }
    
    private static class ChunkCoords
    {
        public final int dimension;
        public final int x;
        public final int z;
        
        public ChunkCoords(final Chunk chunk) {
            this.dimension = chunk.func_177412_p().field_73011_w.getDimension();
            this.x = chunk.field_76635_g;
            this.z = chunk.field_76647_h;
        }
    }
}
