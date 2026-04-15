// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import java.util.Collection;
import biomesoplenty.common.util.biome.BiomeUtils;
import biomesoplenty.api.biome.BOPBiomes;
import com.google.common.base.Optional;
import net.minecraft.init.Biomes;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import net.minecraft.util.math.MathHelper;
import java.util.Map;
import net.minecraft.entity.monster.EntityWitch;
import com.google.common.collect.Lists;
import net.minecraft.world.biome.Biome;
import java.util.List;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;

public class BOPMapGenScatteredFeature extends MapGenScatteredFeature
{
    private static final List<Biome> JUNGLE_BIOMES;
    private static final List<Biome> SWAMP_BIOMES;
    private static final List<Biome> DESERT_BIOMES;
    private static final List<Biome> ICE_BIOMES;
    private final List<Biome.SpawnListEntry> scatteredFeatureSpawnList;
    private int maxDistanceBetweenScatteredFeatures;
    private final int minDistanceBetweenScatteredFeatures;
    
    public BOPMapGenScatteredFeature() {
        this.scatteredFeatureSpawnList = Lists.newArrayList();
        this.maxDistanceBetweenScatteredFeatures = 32;
        this.minDistanceBetweenScatteredFeatures = 8;
        this.scatteredFeatureSpawnList.add(new Biome.SpawnListEntry((Class)EntityWitch.class, 1, 1, 1));
    }
    
    public BOPMapGenScatteredFeature(final Map<String, String> p_i2061_1_) {
        this();
        for (final Map.Entry<String, String> entry : p_i2061_1_.entrySet()) {
            if (entry.getKey().equals("distance")) {
                this.maxDistanceBetweenScatteredFeatures = MathHelper.func_82714_a((String)entry.getValue(), this.maxDistanceBetweenScatteredFeatures, 9);
            }
        }
    }
    
    public String func_143025_a() {
        return "Temple";
    }
    
    protected boolean func_75047_a(int chunkX, int chunkZ) {
        final int i = chunkX;
        final int j = chunkZ;
        if (chunkX < 0) {
            chunkX -= this.maxDistanceBetweenScatteredFeatures - 1;
        }
        if (chunkZ < 0) {
            chunkZ -= this.maxDistanceBetweenScatteredFeatures - 1;
        }
        int k = chunkX / this.maxDistanceBetweenScatteredFeatures;
        int l = chunkZ / this.maxDistanceBetweenScatteredFeatures;
        final Random random = this.field_75039_c.func_72843_D(k, l, 14357617);
        k *= this.maxDistanceBetweenScatteredFeatures;
        l *= this.maxDistanceBetweenScatteredFeatures;
        k += random.nextInt(this.maxDistanceBetweenScatteredFeatures - 8);
        l += random.nextInt(this.maxDistanceBetweenScatteredFeatures - 8);
        if (i == k && j == l) {
            final Biome biome = this.field_75039_c.func_72959_q().func_180631_a(new BlockPos(i * 16 + 8, 0, j * 16 + 8));
            return biome != null && (BOPMapGenScatteredFeature.JUNGLE_BIOMES.contains(biome) || BOPMapGenScatteredFeature.SWAMP_BIOMES.contains(biome) || BOPMapGenScatteredFeature.DESERT_BIOMES.contains(biome) || BOPMapGenScatteredFeature.ICE_BIOMES.contains(biome));
        }
        return false;
    }
    
    public BlockPos func_180706_b(final World worldIn, final BlockPos pos, final boolean findUnexplored) {
        this.field_75039_c = worldIn;
        return func_191069_a(worldIn, (MapGenStructure)this, pos, this.maxDistanceBetweenScatteredFeatures, 8, 14357617, false, 100, findUnexplored);
    }
    
    protected StructureStart func_75049_b(final int chunkX, final int chunkZ) {
        return new Start(this.field_75039_c, this.field_75038_b, chunkX, chunkZ);
    }
    
    public boolean func_175798_a(final BlockPos p_175798_1_) {
        final StructureStart structurestart = this.func_175797_c(p_175798_1_);
        if (structurestart != null && structurestart instanceof Start && !structurestart.func_186161_c().isEmpty()) {
            final StructureComponent structurecomponent = structurestart.func_186161_c().get(0);
            return structurecomponent instanceof ComponentScatteredFeaturePieces.SwampHut;
        }
        return false;
    }
    
    public List<Biome.SpawnListEntry> func_82667_a() {
        return this.scatteredFeatureSpawnList;
    }
    
    static {
        JUNGLE_BIOMES = Lists.newArrayList((Object[])new Biome[] { Biomes.field_76782_w, Biomes.field_76792_x });
        SWAMP_BIOMES = Lists.newArrayList((Object[])new Biome[] { Biomes.field_76780_h });
        DESERT_BIOMES = Lists.newArrayList((Object[])new Biome[] { Biomes.field_76769_d, Biomes.field_76786_s });
        ICE_BIOMES = Lists.newArrayList((Object[])new Biome[] { Biomes.field_76774_n, Biomes.field_150584_S });
        BOPMapGenScatteredFeature.JUNGLE_BIOMES.addAll(BiomeUtils.filterPresentBiomes(BOPBiomes.bamboo_forest, BOPBiomes.eucalyptus_forest, BOPBiomes.overgrown_cliffs, BOPBiomes.rainforest, BOPBiomes.sacred_springs, BOPBiomes.tropical_rainforest));
        BOPMapGenScatteredFeature.SWAMP_BIOMES.addAll(BiomeUtils.filterPresentBiomes(BOPBiomes.bayou, BOPBiomes.bog, BOPBiomes.dead_swamp, BOPBiomes.fen, BOPBiomes.lush_swamp, BOPBiomes.moor, BOPBiomes.ominous_woods, BOPBiomes.quagmire, BOPBiomes.wetland));
        BOPMapGenScatteredFeature.DESERT_BIOMES.addAll(BiomeUtils.filterPresentBiomes(BOPBiomes.lush_desert, BOPBiomes.outback, BOPBiomes.oasis, BOPBiomes.xeric_shrubland));
        BOPMapGenScatteredFeature.ICE_BIOMES.addAll(BiomeUtils.filterPresentBiomes(BOPBiomes.alps, BOPBiomes.cold_desert, BOPBiomes.snowy_coniferous_forest, BOPBiomes.snowy_forest));
    }
    
    public static class Start extends StructureStart
    {
        public Start() {
        }
        
        public Start(final World worldIn, final Random random, final int chunkX, final int chunkZ) {
            this(worldIn, random, chunkX, chunkZ, worldIn.func_180494_b(new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8)));
        }
        
        public Start(final World worldIn, final Random random, final int chunkX, final int chunkZ, final Biome biome) {
            super(chunkX, chunkZ);
            if (BOPMapGenScatteredFeature.JUNGLE_BIOMES.contains(biome)) {
                final ComponentScatteredFeaturePieces.JunglePyramid componentscatteredfeaturepieces$junglepyramid = new ComponentScatteredFeaturePieces.JunglePyramid(random, chunkX * 16, chunkZ * 16);
                this.field_75075_a.add(componentscatteredfeaturepieces$junglepyramid);
            }
            else if (BOPMapGenScatteredFeature.SWAMP_BIOMES.contains(biome)) {
                final ComponentScatteredFeaturePieces.SwampHut componentscatteredfeaturepieces$swamphut = new ComponentScatteredFeaturePieces.SwampHut(random, chunkX * 16, chunkZ * 16);
                this.field_75075_a.add(componentscatteredfeaturepieces$swamphut);
            }
            else if (BOPMapGenScatteredFeature.DESERT_BIOMES.contains(biome)) {
                final ComponentScatteredFeaturePieces.DesertPyramid componentscatteredfeaturepieces$desertpyramid = new ComponentScatteredFeaturePieces.DesertPyramid(random, chunkX * 16, chunkZ * 16);
                this.field_75075_a.add(componentscatteredfeaturepieces$desertpyramid);
            }
            else if (BOPMapGenScatteredFeature.ICE_BIOMES.contains(biome)) {
                final ComponentScatteredFeaturePieces.Igloo componentscatteredfeaturepieces$igloo = new ComponentScatteredFeaturePieces.Igloo(random, chunkX * 16, chunkZ * 16);
                this.field_75075_a.add(componentscatteredfeaturepieces$igloo);
            }
            this.func_75072_c();
        }
    }
}
