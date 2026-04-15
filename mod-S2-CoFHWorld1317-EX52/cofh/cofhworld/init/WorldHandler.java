// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.init;

import net.minecraft.world.chunk.Chunk;
import java.util.LinkedList;
import java.util.ArrayList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import gnu.trove.set.hash.THashSet;
import net.minecraft.block.BlockFalling;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraftforge.event.terraingen.SaplingGrowTreeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import java.util.ArrayDeque;
import cofh.cofhworld.util.ChunkCoord;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import cofh.cofhworld.CoFHWorld;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.Iterator;
import net.minecraftforge.fml.common.ModAPIManager;
import java.util.HashMap;
import net.minecraftforge.fml.common.ModContainer;
import java.util.Map;
import cofh.cofhworld.util.LinkedHashList;
import net.minecraftforge.event.terraingen.OreGenEvent;
import java.util.Set;
import cofh.cofhworld.world.IFeatureGenerator;
import java.util.List;
import net.minecraftforge.fml.common.IWorldGenerator;

public class WorldHandler implements IWorldGenerator
{
    public static final WorldHandler INSTANCE;
    private static List<IFeatureGenerator> features;
    private static Set<String> featureNames;
    private static Set<OreGenEvent.GenerateMinable.EventType> standardGenEvents;
    private static LinkedHashList<ChunkReference> populatingChunks;
    private static List<Runnable> reloadCallbacks;
    private static long genHash;
    private static Map<String, ModContainer> apis;
    
    public static Map<String, ModContainer> getLoadedAPIs() {
        if (WorldHandler.apis == null) {
            WorldHandler.apis = new HashMap<String, ModContainer>();
            for (final ModContainer m : ModAPIManager.INSTANCE.getAPIList()) {
                WorldHandler.apis.put(m.getModId(), m);
            }
        }
        return WorldHandler.apis;
    }
    
    public static void register() {
        GameRegistry.registerWorldGenerator((IWorldGenerator)WorldHandler.INSTANCE, 0);
        GameRegistry.registerWorldGenerator((random, chunkX, chunkZ, world, chunkGenerator, chunkProvider) -> WorldHandler.populatingChunks.remove(new ChunkReference(world.field_73011_w.getDimension(), chunkX, chunkZ)), Integer.MAX_VALUE);
        MinecraftForge.EVENT_BUS.register((Object)WorldHandler.INSTANCE);
        MinecraftForge.ORE_GEN_BUS.register((Object)WorldHandler.INSTANCE);
    }
    
    public static void initialize() {
        if ((WorldProps.enableFlatBedrock & WorldProps.enableRetroactiveFlatBedrock) | WorldProps.enableRetroactiveGeneration) {
            MinecraftForge.EVENT_BUS.register((Object)WorldTickHandler.INSTANCE);
        }
    }
    
    private WorldHandler() {
    }
    
    public static void registerReloadCallback(final Runnable callback) {
        WorldHandler.reloadCallbacks.add(callback);
    }
    
    public static boolean reloadConfig() {
        return reloadConfig(true);
    }
    
    public static boolean reloadConfig(final boolean clear) {
        if (WorldProps.disableFeatureGeneration) {
            CoFHWorld.log.warn(" Feature Generation has been disabled via the Config file. This option should only be set if you have explicitly configured another mod to handle ore generation.");
            return false;
        }
        if (clear) {
            WorldHandler.features.clear();
            WorldHandler.featureNames.clear();
        }
        try {
            FeatureParser.processGenerationFiles();
            WorldHandler.reloadCallbacks.forEach(Runnable::run);
            return true;
        }
        catch (final Throwable t) {
            CoFHWorld.log.catching(t);
            return false;
        }
    }
    
    public static boolean registerFeature(final IFeatureGenerator feature) {
        final String featureName = feature.getFeatureName();
        if (featureName == null) {
            CoFHWorld.log.error("A feature attempted to register without providing a valid name... ignoring.");
            return false;
        }
        if (WorldHandler.featureNames.contains(featureName)) {
            CoFHWorld.log.debug("Feature " + featureName + " was attempting to register a second time... ignoring.");
            return false;
        }
        WorldHandler.featureNames.add(featureName);
        WorldHandler.features.add(feature);
        WorldHandler.genHash += featureName.hashCode();
        return true;
    }
    
    public static boolean removeFeature(final IFeatureGenerator feature) {
        final String featureName = feature.getFeatureName();
        if (featureName == null) {
            return false;
        }
        if (WorldHandler.featureNames.contains(featureName)) {
            WorldHandler.featureNames.remove(featureName);
            WorldHandler.features.remove(feature);
            WorldHandler.genHash -= featureName.hashCode();
        }
        return true;
    }
    
    public static IFeatureGenerator findFeature(final String name) {
        for (final IFeatureGenerator feature : WorldHandler.features) {
            if (feature.getFeatureName().equals(name)) {
                return feature;
            }
        }
        return null;
    }
    
    public static List<IFeatureGenerator> getFeatures() {
        return WorldHandler.features;
    }
    
    @SubscribeEvent
    public void handlePopulateChunkEvent(final PopulateChunkEvent.Pre event) {
        WorldHandler.populatingChunks.add(new ChunkReference(event.getWorld().field_73011_w.getDimension(), event.getChunkX(), event.getChunkZ()));
    }
    
    @SubscribeEvent
    public void populateChunkEvent(final PopulateChunkEvent.Post event) {
        final ChunkReference pos = WorldHandler.populatingChunks.get(new ChunkReference(event.getWorld().field_73011_w.getDimension(), event.getChunkX(), event.getChunkZ()));
        if (pos != null) {
            pos.hasVillage = event.isHasVillageGenerated();
        }
    }
    
    @SubscribeEvent
    public void handleChunkLoadEvent(final ChunkDataEvent.Load event) {
        final int dim = event.getWorld().field_73011_w.getDimension();
        boolean regen = false;
        final NBTTagCompound tag = (NBTTagCompound)event.getData().func_74781_a("cofhworld");
        if (tag != null && tag.func_74767_n("Populating")) {
            final ChunkReference chunk = new ChunkReference(dim, event.getChunk().field_76635_g, event.getChunk().field_76647_h);
            chunk.hasVillage = tag.func_74767_n("HasVillage");
            WorldHandler.populatingChunks.add(chunk);
            return;
        }
        NBTTagList list = null;
        final ChunkCoord cCoord = new ChunkCoord(event.getChunk());
        if (tag != null) {
            boolean genFeatures = false;
            final boolean bedrock = (WorldProps.enableRetroactiveFlatBedrock & WorldProps.enableFlatBedrock) && !tag.func_74764_b("Bedrock");
            if (WorldProps.enableRetroactiveGeneration) {
                genFeatures = (tag.func_74763_f("Hash") != WorldHandler.genHash);
                if (tag.func_74764_b("List")) {
                    list = tag.func_150295_c("List", 8);
                    genFeatures |= (list.func_74745_c() != WorldHandler.features.size());
                }
            }
            if (bedrock) {
                CoFHWorld.log.debug("Queuing RetroGen for flattening bedrock for the chunk at " + cCoord.toString() + ".");
                regen = true;
            }
            if (genFeatures) {
                CoFHWorld.log.debug("Queuing RetroGen for features for the chunk at " + cCoord.toString() + ".");
                regen = true;
            }
        }
        else {
            regen = ((WorldProps.enableRetroactiveFlatBedrock & WorldProps.enableFlatBedrock) | WorldProps.enableRetroactiveGeneration);
        }
        if (regen) {
            ArrayDeque<WorldTickHandler.RetroChunkCoord> chunks = (ArrayDeque<WorldTickHandler.RetroChunkCoord>)WorldTickHandler.chunksToGen.get(dim);
            if (chunks == null) {
                WorldTickHandler.chunksToGen.put(dim, (Object)new ArrayDeque(128));
                chunks = (ArrayDeque)WorldTickHandler.chunksToGen.get(dim);
            }
            if (chunks != null) {
                chunks.addLast(new WorldTickHandler.RetroChunkCoord(cCoord, list));
                WorldTickHandler.chunksToGen.put(dim, (Object)chunks);
            }
        }
    }
    
    @SubscribeEvent
    public void handleChunkSaveEvent(final ChunkDataEvent.Save event) {
        final NBTTagCompound genTag = event.getData().func_74775_l("cofhworld");
        final ChunkReference chunk = WorldHandler.populatingChunks.get(event.getChunk());
        if (chunk != null) {
            genTag.func_74757_a("Populating", true);
            genTag.func_74757_a("HasVillage", chunk.hasVillage);
            return;
        }
        if (WorldProps.enableFlatBedrock) {
            genTag.func_74757_a("Bedrock", true);
        }
        final NBTTagList featureList = new NBTTagList();
        for (int i = 0; i < WorldHandler.features.size(); ++i) {
            featureList.func_74742_a((NBTBase)new NBTTagString(WorldHandler.features.get(i).getFeatureName()));
        }
        genTag.func_74782_a("List", (NBTBase)featureList);
        genTag.func_74772_a("Hash", WorldHandler.genHash);
        event.getData().func_74782_a("cofhworld", (NBTBase)genTag);
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true)
    public void handleOreGenEvent(final OreGenEvent.GenerateMinable event) {
        if (!WorldProps.replaceStandardGeneration) {
            return;
        }
        if (WorldHandler.standardGenEvents.contains(event.getType())) {
            event.setResult(Event.Result.DENY);
        }
    }
    
    @SubscribeEvent
    public void handleSaplingGrowTreeEvent(final SaplingGrowTreeEvent event) {
        if (WorldProps.chanceTreeGrowth >= 100) {
            return;
        }
        if (event.getWorld().field_73012_v.nextInt(100) >= WorldProps.chanceTreeGrowth) {
            event.setResult(Event.Result.DENY);
        }
    }
    
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkGenerator chunkGenerator, final IChunkProvider chunkProvider) {
        this.generateWorld(random, chunkX, chunkZ, world, true);
    }
    
    public void generateWorld(final Random random, final int chunkX, final int chunkZ, final World world, final boolean newGen) {
        this.replaceBedrock(random, chunkX, chunkZ, world, newGen | WorldProps.forceFullRegeneration);
        if (!newGen & !WorldProps.enableRetroactiveGeneration) {
            return;
        }
        ChunkReference pos = new ChunkReference(world.field_73011_w.getDimension(), chunkX, chunkZ);
        pos = WorldHandler.populatingChunks.get(pos);
        final boolean hasVillage = pos != null && pos.hasVillage;
        for (final IFeatureGenerator feature : WorldHandler.features) {
            BlockFalling.field_149832_M = true;
            feature.generateFeature(random, chunkX, chunkZ, world, hasVillage, newGen | WorldProps.forceFullRegeneration);
        }
        BlockFalling.field_149832_M = false;
        if (!newGen) {
            world.func_72964_e(chunkX, chunkZ).func_76630_e();
        }
    }
    
    public void generateWorld(final Random random, final WorldTickHandler.RetroChunkCoord chunk, final World world, final boolean newGen) {
        final int chunkX = chunk.coord.chunkX;
        final int chunkZ = chunk.coord.chunkZ;
        if ((newGen | WorldProps.enableRetroactiveGeneration) & WorldProps.forceFullRegeneration) {
            this.generateWorld(random, chunkX, chunkZ, world, newGen);
            return;
        }
        this.replaceBedrock(random, chunkX, chunkZ, world, newGen | WorldProps.forceFullRegeneration);
        if (!newGen & !WorldProps.enableRetroactiveGeneration) {
            return;
        }
        final THashSet<String> genned = chunk.generatedFeatures;
        ChunkReference pos = new ChunkReference(world.field_73011_w.getDimension(), chunkX, chunkZ);
        pos = WorldHandler.populatingChunks.get(pos);
        final boolean hasVillage = pos != null && pos.hasVillage;
        for (final IFeatureGenerator feature : WorldHandler.features) {
            if (genned.contains((Object)feature.getFeatureName())) {
                continue;
            }
            BlockFalling.field_149832_M = true;
            feature.generateFeature(random, chunkX, chunkZ, world, hasVillage, newGen | WorldProps.forceFullRegeneration);
        }
        BlockFalling.field_149832_M = false;
        if (!newGen) {
            world.func_72964_e(chunkX, chunkZ).func_76630_e();
        }
    }
    
    public void replaceBedrock(final Random random, final int chunkX, final int chunkZ, final World world, final boolean newGen) {
        if (!WorldProps.enableFlatBedrock | (!newGen & !WorldProps.enableRetroactiveFlatBedrock)) {
            return;
        }
        final int offsetX = chunkX * 16 + 8;
        final int offsetZ = chunkZ * 16 + 8;
        boolean isVoidAge = !world.func_180495_p(new BlockPos(offsetX, 0, offsetZ)).func_177230_c().func_149667_c(Blocks.field_150357_h);
        isVoidAge |= !world.func_180495_p(new BlockPos(offsetX + 4, 0, offsetZ + 4)).func_177230_c().func_149667_c(Blocks.field_150357_h);
        isVoidAge |= !world.func_180495_p(new BlockPos(offsetX + 8, 0, offsetZ + 8)).func_177230_c().func_149667_c(Blocks.field_150357_h);
        isVoidAge |= !world.func_180495_p(new BlockPos(offsetX + 12, 0, offsetZ + 12)).func_177230_c().func_149667_c(Blocks.field_150357_h);
        if (isVoidAge) {
            return;
        }
        IBlockState filler = world.func_180494_b(new BlockPos(offsetX, 0, offsetZ)).field_76753_B;
        final int meta = 0;
        switch (world.field_73011_w.getDimension()) {
            case -1: {
                filler = Blocks.field_150424_aL.func_176223_P();
                break;
            }
            case 0: {
                filler = Blocks.field_150348_b.func_176223_P();
                break;
            }
            case 1: {
                filler = Blocks.field_150377_bs.func_176223_P();
                break;
            }
        }
        for (int blockX = 0; blockX < 16; ++blockX) {
            for (int blockZ = 0; blockZ < 16; ++blockZ) {
                for (int blockY = 5; blockY > WorldProps.numBedrockLayers - 1; --blockY) {
                    final BlockPos pos = new BlockPos(offsetX + blockX, blockY, offsetZ + blockZ);
                    final IBlockState state = world.func_180495_p(pos);
                    if (state.func_177230_c().func_149667_c(Blocks.field_150357_h)) {
                        world.func_180501_a(pos, filler, 2);
                    }
                }
                for (int blockY = WorldProps.numBedrockLayers - 1; blockY > 0; --blockY) {
                    final BlockPos pos = new BlockPos(offsetX + blockX, blockY, offsetZ + blockZ);
                    final IBlockState state = world.func_180495_p(pos);
                    if (!state.func_177230_c().func_149667_c(Blocks.field_150357_h)) {
                        world.func_180501_a(pos, Blocks.field_150357_h.func_176223_P(), 2);
                    }
                }
            }
        }
        final int worldHeight = world.func_72940_L();
        if (world.func_180495_p(new BlockPos(offsetX, worldHeight - 1, offsetZ)).func_177230_c().func_149667_c(Blocks.field_150357_h)) {
            for (int blockX2 = 0; blockX2 < 16; ++blockX2) {
                for (int blockZ2 = 0; blockZ2 < 16; ++blockZ2) {
                    for (int blockY2 = worldHeight - 2; blockY2 > worldHeight - 6; --blockY2) {
                        final BlockPos pos2 = new BlockPos(offsetX + blockX2, blockY2, offsetZ + blockZ2);
                        final IBlockState state2 = world.func_180495_p(pos2);
                        if (state2.func_177230_c().func_149667_c(Blocks.field_150357_h)) {
                            world.func_180501_a(pos2, filler, 2);
                        }
                    }
                    for (int blockY2 = worldHeight - WorldProps.numBedrockLayers; blockY2 < worldHeight - 1; ++blockY2) {
                        final BlockPos pos2 = new BlockPos(offsetX + blockX2, blockY2, offsetZ + blockZ2);
                        final IBlockState state2 = world.func_180495_p(pos2);
                        if (!state2.func_177230_c().func_149667_c(Blocks.field_150357_h)) {
                            world.func_180501_a(pos2, Blocks.field_150357_h.func_176223_P(), 2);
                        }
                    }
                }
            }
        }
    }
    
    static {
        INSTANCE = new WorldHandler();
        WorldHandler.features = new ArrayList<IFeatureGenerator>();
        WorldHandler.featureNames = (Set<String>)new THashSet();
        WorldHandler.standardGenEvents = (Set<OreGenEvent.GenerateMinable.EventType>)new THashSet();
        WorldHandler.populatingChunks = new LinkedHashList<ChunkReference>();
        WorldHandler.reloadCallbacks = new LinkedList<Runnable>();
        WorldHandler.genHash = 0L;
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.ANDESITE);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.COAL);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.DIAMOND);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.DIORITE);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.DIRT);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.EMERALD);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.GOLD);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.GRANITE);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.GRAVEL);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.IRON);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.LAPIS);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.REDSTONE);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.QUARTZ);
        WorldHandler.standardGenEvents.add(OreGenEvent.GenerateMinable.EventType.SILVERFISH);
    }
    
    private static class ChunkReference
    {
        public final int dimension;
        public final int xPos;
        public final int zPos;
        public boolean hasVillage;
        
        public ChunkReference(final int dim, final int x, final int z) {
            this.dimension = dim;
            this.xPos = x;
            this.zPos = z;
        }
        
        @Override
        public int hashCode() {
            return this.xPos * 43 + this.zPos * 3 + this.dimension;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o != null && o.getClass() == this.getClass()) {
                final ChunkReference other = (ChunkReference)o;
                return other.dimension == this.dimension && other.xPos == this.xPos && other.zPos == this.zPos;
            }
            if (o instanceof Chunk) {
                final Chunk other2 = (Chunk)o;
                return this.xPos == other2.field_76635_g && this.zPos == other2.field_76647_h && this.dimension == other2.func_177412_p().field_73011_w.getDimension();
            }
            return false;
        }
    }
}
