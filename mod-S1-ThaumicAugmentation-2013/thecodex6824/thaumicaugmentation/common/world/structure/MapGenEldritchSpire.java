// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.structure;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.util.Rotation;
import thecodex6824.thaumicaugmentation.api.ward.WardHelper;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import java.util.UUID;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import thecodex6824.thaumicaugmentation.api.world.TABiomes;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchGuardian;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.world.gen.structure.StructureStart;
import javax.annotation.Nullable;
import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import java.util.List;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thecodex6824.thaumicaugmentation.common.world.ITAChunkGenerator;
import net.minecraft.world.biome.Biome;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.gen.structure.MapGenStructure;

public class MapGenEldritchSpire extends MapGenStructure
{
    protected static final ImmutableList<Biome.SpawnListEntry> MONSTER_SPAWNS;
    protected static final ImmutableList<Biome> BIOMES;
    protected ITAChunkGenerator generator;
    
    public MapGenEldritchSpire(final ITAChunkGenerator chunkGenerator) {
        this.generator = chunkGenerator;
    }
    
    protected boolean func_75047_a(final int chunkX, final int chunkZ) {
        final int dist = TAConfig.spireSpacing.getValue();
        int x = chunkX;
        int z = chunkZ;
        if (x < 0) {
            x -= dist;
        }
        if (z < 0) {
            z -= dist;
        }
        int randX = x / dist;
        int randZ = z / dist;
        final Random random = this.field_75039_c.func_72843_D(randX, randZ, 10387319);
        randX *= dist;
        randZ *= dist;
        randX += (random.nextInt(dist / 2 - 1) + random.nextInt(dist / 2 - 1)) / 2;
        randZ += (random.nextInt(dist / 2 - 1) + random.nextInt(dist / 2 - 1)) / 2;
        return chunkX == randX && chunkZ == randZ && this.field_75039_c.field_73011_w.func_177499_m().func_76940_a(chunkX * 16 + 8, chunkZ * 16 + 8, 32, (List)MapGenEldritchSpire.BIOMES);
    }
    
    @Nullable
    public BlockPos func_180706_b(final World world, final BlockPos pos, final boolean findUnexplored) {
        this.field_75039_c = world;
        final BiomeProvider p = world.func_72959_q();
        if (p.func_190944_c() && !MapGenEldritchSpire.BIOMES.contains((Object)p.func_190943_d())) {
            return null;
        }
        return func_191069_a(world, (MapGenStructure)this, pos, (int)TAConfig.spireSpacing.getValue(), (int)TAConfig.spireMinDist.getValue(), 10387319, true, 100, findUnexplored);
    }
    
    public String func_143025_a() {
        return "EldritchSpire";
    }
    
    protected StructureStart func_75049_b(final int chunkX, final int chunkZ) {
        return new Start(this.field_75039_c, this.generator, this.field_75038_b, chunkX, chunkZ);
    }
    
    @Nullable
    public StructureStart func_175797_c(final BlockPos pos) {
        return super.func_175797_c(pos);
    }
    
    public List<Biome.SpawnListEntry> getSpawnableCreatures(final EnumCreatureType type, final BlockPos pos) {
        if (type == EnumCreatureType.MONSTER && ThreadLocalRandom.current().nextBoolean()) {
            return (List<Biome.SpawnListEntry>)MapGenEldritchSpire.MONSTER_SPAWNS;
        }
        return (List<Biome.SpawnListEntry>)ImmutableList.of();
    }
    
    static {
        MONSTER_SPAWNS = ImmutableList.of((Object)new Biome.SpawnListEntry((Class)EntityTAEldritchGuardian.class, 1, 1, 2));
        BIOMES = ImmutableList.of((Object)TABiomes.EMPTINESS, (Object)TABiomes.EMPTINESS_HIGHLANDS);
        MapGenStructureIO.func_143034_b((Class)Start.class, "EldritchSpire");
        EldritchSpireComponentPlacer.register();
    }
    
    public static class Start extends StructureStart
    {
        protected boolean valid;
        protected UUID ward;
        
        public Start() {
            this.ward = IWardStorageServer.NIL_UUID;
        }
        
        public Start(final World world, final ITAChunkGenerator generator, final Random random, final int chunkX, final int chunkZ) {
            super(chunkX, chunkZ);
            this.ward = WardHelper.generateSafeUUID(random);
            final Rotation rot = Rotation.values()[random.nextInt(Rotation.values().length)];
            final ChunkPrimer primer = new ChunkPrimer();
            generator.populatePrimerWithHeightmap(chunkX, chunkZ, primer);
            int x = 5;
            int z = 5;
            if (rot == Rotation.CLOCKWISE_90) {
                x = -5;
            }
            else if (rot == Rotation.CLOCKWISE_180) {
                x = -5;
                z = -5;
            }
            else if (rot == Rotation.COUNTERCLOCKWISE_90) {
                z = -5;
            }
            final int height1 = primer.func_186138_a(7, 7);
            final int height2 = primer.func_186138_a(7, 7 + z);
            final int height3 = primer.func_186138_a(7 + x, 7);
            final int height4 = primer.func_186138_a(7 + x, 7 + z);
            final int minHeight = Math.min(Math.min(height1, height2), Math.min(height3, height4));
            if (minHeight >= 2) {
                final BlockPos pos = new BlockPos(chunkX * 16 + 8, minHeight + 1, chunkZ * 16 + 8);
                final List<EldritchSpireComponent> pieces = new ArrayList<EldritchSpireComponent>();
                EldritchSpireComponentPlacer.generate(world, generator, world.func_72860_G().func_186340_h(), pos, rot, random, pieces, this.ward);
                this.field_75075_a.addAll(pieces);
                this.func_75072_c();
                this.valid = true;
            }
        }
        
        public void func_75068_a(final World world, final Random rand, final StructureBoundingBox structurebb) {
            super.func_75068_a(world, rand, structurebb);
            for (final StructureComponent component : this.field_75075_a) {
                if (component instanceof EldritchSpireComponent) {
                    ((EldritchSpireComponent)component).onPostGeneration(world, structurebb);
                }
            }
        }
        
        public boolean func_75069_d() {
            return this.valid;
        }
        
        public UUID getWard() {
            return this.ward;
        }
        
        public void func_143022_a(final NBTTagCompound tagCompound) {
            super.func_143022_a(tagCompound);
            tagCompound.func_74757_a("valid", this.valid);
            tagCompound.func_186854_a("ward", this.ward);
        }
        
        public void func_143017_b(final NBTTagCompound tagCompound) {
            super.func_143017_b(tagCompound);
            this.valid = tagCompound.func_74767_n("valid");
            this.ward = tagCompound.func_186857_a("ward");
            if (this.ward == null) {
                this.ward = IWardStorageServer.NIL_UUID;
            }
        }
    }
}
