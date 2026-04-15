// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.distribution;

import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import java.util.Collection;
import cofh.cofhworld.data.biome.BiomeInfo;
import gnu.trove.set.hash.THashSet;
import java.util.Set;
import cofh.cofhworld.data.biome.BiomeInfoSet;
import cofh.cofhworld.world.IConfigurableFeatureGenerator;
import cofh.cofhworld.world.IFeatureGenerator;

public abstract class Distribution implements IFeatureGenerator, IConfigurableFeatureGenerator
{
    public final String name;
    protected GenRestriction biomeRestriction;
    protected GenRestriction dimensionRestriction;
    public final boolean regen;
    protected boolean withVillage;
    protected int rarity;
    protected final BiomeInfoSet biomes;
    protected final Set<Integer> dimensions;
    
    public Distribution(final String name, final boolean regen) {
        this.biomeRestriction = GenRestriction.NONE;
        this.dimensionRestriction = GenRestriction.NONE;
        this.withVillage = true;
        this.biomes = new BiomeInfoSet(1);
        this.dimensions = (Set<Integer>)new THashSet();
        this.name = name;
        this.regen = regen;
    }
    
    @Override
    public Distribution setWithVillage(final boolean inVillage) {
        this.withVillage = inVillage;
        return this;
    }
    
    @Override
    public Distribution setRarity(final int rarity) {
        this.rarity = rarity;
        return this;
    }
    
    @Override
    public Distribution addBiome(final BiomeInfo biome) {
        this.biomes.add(biome);
        return this;
    }
    
    @Override
    public Distribution addBiomes(final BiomeInfoSet biomes) {
        this.biomes.addAll(biomes);
        return this;
    }
    
    @Override
    public Distribution addDimension(final int dimID) {
        this.dimensions.add(dimID);
        return this;
    }
    
    @Override
    public Distribution setBiomeRestriction(final GenRestriction restriction) {
        this.biomeRestriction = restriction;
        return this;
    }
    
    @Override
    public Distribution setDimensionRestriction(final GenRestriction restriction) {
        this.dimensionRestriction = restriction;
        return this;
    }
    
    protected boolean canGenerateInBiome(final World world, final int x, final int z, final Random rand) {
        if (this.biomeRestriction != GenRestriction.NONE) {
            final Biome biome = world.func_180494_b(new BlockPos(x, 0, z));
            return this.biomeRestriction == GenRestriction.WHITELIST == this.biomes.contains(biome, rand);
        }
        return true;
    }
    
    @Override
    public final String getFeatureName() {
        return this.name;
    }
    
    @Override
    public boolean generateFeature(final Random random, final int chunkX, final int chunkZ, final World world, final boolean hasVillage, final boolean newGen) {
        return (newGen || this.regen) && (!hasVillage || this.withVillage) && (this.dimensionRestriction == GenRestriction.NONE || this.dimensionRestriction == GenRestriction.BLACKLIST != this.dimensions.contains(world.field_73011_w.getDimension())) && (this.rarity <= 1 || random.nextInt(this.rarity) == 0) && this.generateFeature(random, chunkX * 16 + 8, chunkZ * 16 + 8, world);
    }
    
    @Override
    public abstract boolean generateFeature(final Random p0, final int p1, final int p2, final World p3);
}
