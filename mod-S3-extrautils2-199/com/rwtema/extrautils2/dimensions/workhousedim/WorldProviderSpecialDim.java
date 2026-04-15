// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions.workhousedim;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.backend.save.SaveModule;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.world.DimensionType;
import java.util.Arrays;
import com.rwtema.extrautils2.utils.helpers.NullHelper;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraft.world.WorldServer;
import com.google.common.base.Throwables;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.utils.XURandom;
import com.rwtema.extrautils2.compatibility.SpecialDimCompat;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.utils.helpers.CollectionHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import java.util.ArrayList;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.backend.save.SaveManager;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.WorldProvider;
import java.util.List;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.nbt.NBTTagLong;
import java.util.Set;
import net.minecraft.util.math.ChunkPos;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import com.rwtema.extrautils2.dimensions.XUWorldProvider;

public class WorldProviderSpecialDim extends XUWorldProvider
{
    public static final int DIST_BETWEEN_CHUNKS = 6;
    public static final NBTSerializable.NBTCollection<ChunkPos, Set<ChunkPos>, NBTTagLong> diggingChunks;
    static final Set<BiomeDictionary.Type> blacklist;
    public static Biome biome;
    public static boolean isEnd;
    public static boolean isNether;
    public static Long seedOverride;
    public static boolean ALLOW_SPECIAL_DIMS;
    static List<Biome> suitableBiomes;
    static WorldProvider tempWorldHolder;
    static IBlockState BORDER_STATE;
    private ChunkProviderSpecialDim chunkProviderSpecialDim;
    
    public WorldProviderSpecialDim() {
        super(XU2Entries.specialdim);
        this.field_76576_e = true;
        SaveManager.saveModules.add(new DigLocationsSaveModule());
        MinecraftForge.EVENT_BUS.register((Object)WorldProviderSpecialDim.class);
    }
    
    @Nonnull
    private static List<Biome> buildBiomesList() {
        final ArrayList<Biome> biomes = new ArrayList<Biome>();
    Label_0015:
        for (final Biome biome : Biome.field_185377_q) {
            for (final BiomeDictionary.Type type : CompatHelper.getTypesForBiome(biome)) {
                if (WorldProviderSpecialDim.blacklist.contains(type)) {
                    continue Label_0015;
                }
            }
            biomes.add(biome);
        }
        return biomes;
    }
    
    @SubscribeEvent
    public static void preventTeleportation(final EntityTravelToDimensionEvent event) {
    }
    
    @SubscribeEvent
    public static void onJoin(final EntityJoinWorldEvent event) {
        if (isSpecialDim(event.getWorld()) && event.getEntity() instanceof EntityLiving) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public static void preventSpawn(final LivingSpawnEvent.CheckSpawn event) {
        if (isSpecialDim(event.getWorld())) {
            event.setResult(Event.Result.DENY);
        }
    }
    
    @SubscribeEvent
    public static void preventSpawn(final LivingSpawnEvent.SpecialSpawn event) {
        if (isSpecialDim(event.getWorld())) {
            event.setCanceled(true);
        }
    }
    
    private static boolean isSpecialDim(final World world) {
        return world.field_73011_w instanceof WorldProviderSpecialDim && world.field_73011_w.getDimension() == XU2Entries.specialdim.id;
    }
    
    private static void resetChunkBlocks(final World world, final int x, final int z) {
        final Chunk chunk = world.func_72964_e(x, z);
        final ClassInheritanceMultiMap[] func_177429_s;
        final ClassInheritanceMultiMap<Entity>[] entityLists = (ClassInheritanceMultiMap<Entity>[])(func_177429_s = chunk.func_177429_s());
        for (final ClassInheritanceMultiMap<Entity> entityList : func_177429_s) {
            for (final Entity entity : entityList) {
                if (!(entity instanceof EntityPlayer)) {
                    entity.func_70106_y();
                }
            }
        }
        for (final TileEntity tileEntity : CollectionHelper.wrapConcurrentErrorReport((Iterable<TileEntity>)chunk.func_177434_r().values())) {
            world.func_147457_a(tileEntity);
        }
        chunk.func_177434_r().clear();
        final WorldProviderSpecialDim provider = (WorldProviderSpecialDim)getWorld().field_73011_w;
        chunk.func_76602_a(provider.chunkProviderSpecialDim.func_185932_a(x, z).func_76587_i());
        for (final ExtendedBlockStorage extendedBlockStorage : chunk.func_76587_i()) {
            if (extendedBlockStorage != null && extendedBlockStorage.func_76661_k() == null) {
                extendedBlockStorage.func_76659_c(new NibbleArray());
            }
        }
        chunk.func_177446_d(true);
        chunk.func_76630_e();
    }
    
    public static void releaseChunk(final ChunkPos pos) {
        synchronized (WorldProviderSpecialDim.diggingChunks) {
            WorldProviderSpecialDim.diggingChunks.collection.remove(pos);
            final ChunkPos chunkPos = adjustChunkRef(pos);
            for (int dx = -2; dx <= 2; ++dx) {
                for (int dz = -2; dz <= 2; ++dz) {
                    resetChunkBlocks((World)getWorld(), chunkPos.field_77276_a + dx, chunkPos.field_77275_b + dz);
                }
            }
        }
    }
    
    public static ChunkPos prepareNewChunk(final Biome targetBiome) {
        synchronized (WorldProviderSpecialDim.diggingChunks) {
            ChunkPos pos = new ChunkPos(0, 0);
            int i = 0;
            int n = 1;
            boolean z = false;
            Dir d = Dir.RIGHT;
            while (WorldProviderSpecialDim.diggingChunks.collection.contains(pos)) {
                pos = new ChunkPos(pos.field_77276_a + d.dx, pos.field_77275_b + d.dz);
                if (++i == n) {
                    i = 0;
                    if (z) {
                        ++n;
                    }
                    z = !z;
                    d = d.getNext();
                }
            }
            WorldProviderSpecialDim.diggingChunks.collection.add(pos);
            final WorldServer world = getWorld();
            final WorldProvider provider = world.field_73011_w;
            final ChunkPos chunkPos = adjustChunkRef(pos);
            final ChunkProviderServer chunkProvider = world.func_72863_F();
            Object generator = chunkProvider.field_186029_c;
            try {
                WorldProviderSpecialDim.isNether = (WorldProviderSpecialDim.isEnd = false);
                if (WorldProviderSpecialDim.ALLOW_SPECIAL_DIMS && targetBiome != null) {
                    if (CompatHelper.isBiomeOfType(targetBiome, BiomeDictionary.Type.END)) {
                        generator = SpecialDimCompat.getEndGenerator(targetBiome, world);
                        WorldProviderSpecialDim.isEnd = true;
                    }
                    else if (CompatHelper.isBiomeOfType(targetBiome, BiomeDictionary.Type.NETHER)) {
                        WorldProviderSpecialDim.isNether = true;
                        generator = SpecialDimCompat.getNetherGen(targetBiome, world);
                    }
                }
                WorldProviderSpecialDim.seedOverride = XURandom.rand.nextLong();
                if (targetBiome == null) {
                    if (WorldProviderSpecialDim.suitableBiomes == null) {
                        WorldProviderSpecialDim.suitableBiomes = buildBiomesList();
                    }
                    WorldProviderSpecialDim.biome = XURandom.getRandomElement(WorldProviderSpecialDim.suitableBiomes);
                }
                else {
                    WorldProviderSpecialDim.biome = targetBiome;
                }
                if (WorldProviderSpecialDim.isNether || WorldProviderSpecialDim.isEnd) {
                    for (int dx = -2; dx <= 2; ++dx) {
                        for (int dz = -2; dz <= 2; ++dz) {
                            final Chunk chunk = chunkProvider.func_186025_d(chunkPos.field_77276_a + dx, chunkPos.field_77275_b + dz);
                            final BlockPos.PooledMutableBlockPos blockPos = BlockPos.PooledMutableBlockPos.func_185346_s();
                            if (WorldProviderSpecialDim.isEnd) {
                                final IBlockState end_stone = Blocks.field_150377_bs.func_176223_P();
                                for (int ddx = 0; ddx < 16; ++ddx) {
                                    for (int ddz = 0; ddz < 16; ++ddz) {
                                        for (int ddy = 39; ddy < 60; ++ddy) {
                                            blockPos.func_181079_c(ddx, ddy, ddz);
                                            chunk.func_177436_a((BlockPos)blockPos, end_stone);
                                        }
                                    }
                                }
                            }
                            else if (WorldProviderSpecialDim.isNether) {
                                final IBlockState lava = Blocks.field_150353_l.func_176223_P();
                                final IBlockState bedrock = Blocks.field_150357_h.func_176223_P();
                                final IBlockState netherrack = Blocks.field_150424_aL.func_176223_P();
                                final IBlockState soulsand = Blocks.field_150425_aM.func_176223_P();
                                for (int ddx2 = 0; ddx2 < 16; ++ddx2) {
                                    for (int ddz2 = 0; ddz2 < 16; ++ddz2) {
                                        blockPos.func_181079_c(ddx2, 0, ddz2);
                                        chunk.func_177436_a((BlockPos)blockPos, bedrock);
                                        for (int dy = 1; dy < 20; ++dy) {
                                            chunk.func_177436_a((BlockPos)blockPos, netherrack);
                                        }
                                        IBlockState lava2;
                                        if (ddx2 == 0 || ddx2 == 15 || ddz2 == 0 || ddz2 == 15) {
                                            lava2 = lava;
                                        }
                                        else {
                                            lava2 = netherrack;
                                        }
                                        for (int dy2 = 20; dy2 < 30; ++dy2) {
                                            blockPos.func_181079_c(ddx2, dy2, ddz2);
                                            chunk.func_177436_a((BlockPos)blockPos, lava2);
                                        }
                                        blockPos.func_181079_c(ddx2, 60, ddz2);
                                        chunk.func_177436_a((BlockPos)blockPos, netherrack);
                                        blockPos.func_181079_c(ddx2, 61, ddz2);
                                        chunk.func_177436_a((BlockPos)blockPos, soulsand);
                                        for (int dy2 = 90; dy2 < 255; ++dy2) {
                                            blockPos.func_181079_c(ddx2, dy2, ddz2);
                                            chunk.func_177436_a((BlockPos)blockPos, netherrack);
                                        }
                                        blockPos.func_181079_c(ddx2, 255, ddz2);
                                        chunk.func_177436_a((BlockPos)blockPos, bedrock);
                                    }
                                }
                            }
                        }
                    }
                }
                generate(chunkPos.field_77276_a, chunkPos.field_77275_b, chunkProvider, generator);
                generate(chunkPos.field_77276_a, chunkPos.field_77275_b - 1, chunkProvider, generator);
                generate(chunkPos.field_77276_a - 1, chunkPos.field_77275_b, chunkProvider, generator);
                generate(chunkPos.field_77276_a - 1, chunkPos.field_77275_b - 1, chunkProvider, generator);
                if (WorldProviderSpecialDim.isEnd || WorldProviderSpecialDim.isNether) {
                    final int x0 = (chunkPos.field_77276_a - 1 << 4) - 1;
                    final int x2 = (chunkPos.field_77276_a - 1 << 4) + 32;
                    final int z2 = (chunkPos.field_77275_b - 1 << 4) - 1;
                    final int z3 = (chunkPos.field_77275_b - 1 << 4) + 32;
                    addBorderColumnLine((World)world, x0, x0, z2, z3 - 1);
                    addBorderColumnLine((World)world, x2, x2, z2, z3 - 1);
                    addBorderColumnLine((World)world, x0, x2, z2, z2);
                    addBorderColumnLine((World)world, x0, x2, z3, z3);
                }
            }
            catch (final Exception e) {
                if (WorldProviderSpecialDim.isEnd) {
                    throw new RuntimeException("Error while simulating End dimension with Quantum Quarry", e);
                }
                if (WorldProviderSpecialDim.isNether) {
                    throw new RuntimeException("Error while simulating Nether dimension with Quantum Quarry", e);
                }
                throw Throwables.propagate((Throwable)e);
            }
            finally {
                WorldProviderSpecialDim.seedOverride = null;
                WorldProviderSpecialDim.biome = null;
                if (WorldProviderSpecialDim.isEnd) {
                    SpecialDimCompat.clearEndData(world, provider);
                }
                if (WorldProviderSpecialDim.isNether) {
                    SpecialDimCompat.clearNetherData(world, provider);
                }
            }
            return pos;
        }
    }
    
    public static void addBorderColumn(final World world, final BlockPos.MutableBlockPos pos) {
        final Chunk chunk = world.func_175726_f((BlockPos)pos);
        for (int i = 0; i < 256; ++i) {
            pos.func_185336_p(i);
            chunk.func_177436_a((BlockPos)pos, WorldProviderSpecialDim.BORDER_STATE);
        }
    }
    
    public static void addBorderColumnLine(final World world, final int x0, final int x1, final int z0, final int z1) {
        for (final BlockPos.MutableBlockPos pos : BlockPos.MutableBlockPos.func_177975_b(new BlockPos(x0, 0, z0), new BlockPos(x1, 0, z1))) {
            addBorderColumn(world, pos);
            pos.func_185336_p(0);
        }
    }
    
    private static void generate(final int x, final int z, final ChunkProviderServer chunkProvider, final Object generator) {
        final Chunk chunk = chunkProvider.func_186025_d(x, z);
        for (final ExtendedBlockStorage extendedBlockStorage : chunk.func_76587_i()) {
            if (extendedBlockStorage != null && NullHelper.nullable(extendedBlockStorage.func_76661_k()) == null) {
                extendedBlockStorage.func_76659_c(new NibbleArray());
            }
            if (extendedBlockStorage != null && NullHelper.nullable(extendedBlockStorage.func_76671_l()) == null) {
                extendedBlockStorage.func_76666_d(new NibbleArray());
            }
        }
        final int idForBiome = Biome.func_185362_a(WorldProviderSpecialDim.biome);
        Arrays.fill(chunk.func_76605_m(), (byte)idForBiome);
        chunk.func_177446_d(true);
        SpecialDimCompat.populate(chunk, generator);
        chunk.func_76630_e();
        chunk.func_177446_d(true);
        for (final ExtendedBlockStorage extendedBlockStorage2 : chunk.func_76587_i()) {
            if (extendedBlockStorage2 != null) {
                if (NullHelper.nullable(extendedBlockStorage2.func_76661_k()) == null) {
                    extendedBlockStorage2.func_76659_c(new NibbleArray());
                }
                if (NullHelper.nullable(extendedBlockStorage2.func_76671_l()) == null) {
                    extendedBlockStorage2.func_76666_d(new NibbleArray());
                }
            }
        }
    }
    
    public static WorldServer getWorld() {
        return DimensionManager.getWorld(((DimensionType)XU2Entries.specialdim.value).func_186068_a());
    }
    
    public static ChunkPos adjustChunkRef(final ChunkPos pos) {
        return new ChunkPos(pos.field_77276_a * 6, pos.field_77275_b * 6);
    }
    
    public boolean func_76567_e() {
        return false;
    }
    
    @Nonnull
    public ChunkProviderSpecialDim createChunkGenerator() {
        return this.chunkProviderSpecialDim = new ChunkProviderSpecialDim(this.field_76579_a);
    }
    
    @Nonnull
    public Biome getBiomeForCoords(@Nonnull final BlockPos pos) {
        if (WorldProviderSpecialDim.biome != null) {
            return WorldProviderSpecialDim.biome;
        }
        return super.getBiomeForCoords(pos);
    }
    
    public long getSeed() {
        final Long seedOverride = WorldProviderSpecialDim.seedOverride;
        if (seedOverride != null) {
            return seedOverride;
        }
        return super.getSeed();
    }
    
    static {
        diggingChunks = new NBTSerializable.NBTCollection<ChunkPos, Set<ChunkPos>, NBTTagLong>((Set<ChunkPos>)new HashSet<ChunkPos>(), chunkPos -> new NBTTagLong((long)chunkPos.field_77276_a << 32 | ((long)chunkPos.field_77275_b & 0xFFFFFFFFL)), nbtTagLong -> {
            final long c = nbtTagLong.func_150291_c();
            return new ChunkPos((int)(c >> 32), (int)c);
        });
        blacklist = (Set)ImmutableSet.of((Object)BiomeDictionary.Type.NETHER, (Object)BiomeDictionary.Type.END);
        WorldProviderSpecialDim.biome = null;
        WorldProviderSpecialDim.isEnd = false;
        WorldProviderSpecialDim.isNether = false;
        WorldProviderSpecialDim.seedOverride = null;
        WorldProviderSpecialDim.suitableBiomes = null;
        WorldProviderSpecialDim.BORDER_STATE = Blocks.field_150357_h.func_176223_P();
    }
    
    enum Dir
    {
        RIGHT(1, 0), 
        UP(0, 1), 
        LEFT(-1, 0), 
        DOWN(0, -1);
        
        final int dx;
        final int dz;
        Dir next;
        
        private Dir(final int dx, final int dz) {
            this.dx = dx;
            this.dz = dz;
        }
        
        public Dir getNext() {
            if (this.next == null) {
                this.next = values()[(this.ordinal() + 1) % 4];
            }
            return this.next;
        }
    }
    
    private static class DigLocationsSaveModule extends SaveModule
    {
        public DigLocationsSaveModule() {
            super("special_dim_dig_s");
        }
        
        @Override
        public void readFromNBT(final NBTTagCompound nbt) {
            synchronized (WorldProviderSpecialDim.diggingChunks) {
                WorldProviderSpecialDim.diggingChunks.deserializeNBT(nbt.func_150295_c("s", 4));
            }
        }
        
        @Override
        public void writeToNBT(final NBTTagCompound nbt) {
            synchronized (WorldProviderSpecialDim.diggingChunks) {
                nbt.func_74782_a("s", (NBTBase)WorldProviderSpecialDim.diggingChunks.serializeNBT());
            }
        }
        
        @Override
        public void reset() {
            WorldProviderSpecialDim.diggingChunks.collection.clear();
        }
    }
}
