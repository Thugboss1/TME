// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.worldgen;

import binnie.extrabees.utils.config.ConfigurationMain;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.core.EnumTemperature;
import forestry.api.genetics.EnumTolerance;
import forestry.api.genetics.AlleleManager;
import forestry.api.core.EnumHumidity;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.world.biome.Biome;
import net.minecraft.block.properties.IProperty;
import binnie.extrabees.blocks.BlockExtraBeeHives;
import binnie.extrabees.modules.ModuleCore;
import net.minecraft.block.state.IBlockState;
import binnie.extrabees.genetics.ExtraBeeDefinition;
import forestry.api.apiculture.hives.IHiveGen;
import forestry.api.apiculture.IBeeGenome;
import binnie.extrabees.blocks.type.EnumHiveType;
import forestry.api.apiculture.hives.IHiveDescription;

public enum BinnieHiveDescription implements IHiveDescription
{
    WATER(EnumHiveType.WATER, ConfigurationMain.getWaterHiveRate(), ExtraBeeDefinition.WATER, (IHiveGen)new WorldGenHiveWater()), 
    MARBLE(EnumHiveType.MARBLE, ConfigurationMain.getMarbleHiveRate() * 10.0f, ExtraBeeDefinition.MARBLE, (IHiveGen)new WorldGenHiveMarble()), 
    ROCK(EnumHiveType.ROCK, ConfigurationMain.getRockHiveRate() * 3.0f, ExtraBeeDefinition.ROCK, (IHiveGen)new WorldGenHiveRock()), 
    NETHER(EnumHiveType.NETHER, ConfigurationMain.getNetherHiveRate() * 3.0f, ExtraBeeDefinition.BASALT, (IHiveGen)new WorldGenHiveNether());
    
    private final EnumHiveType hiveType;
    private final float genChance;
    private final IBeeGenome genome;
    private final IHiveGen hiveGen;
    
    private BinnieHiveDescription(final EnumHiveType hiveType, final float genChance, final ExtraBeeDefinition beeDefinition, final IHiveGen hiveGen) {
        this.hiveType = hiveType;
        this.genChance = genChance;
        this.genome = beeDefinition.getGenome();
        this.hiveGen = hiveGen;
    }
    
    public IHiveGen getHiveGen() {
        return this.hiveGen;
    }
    
    public IBlockState getBlockState() {
        return ModuleCore.hive.func_176223_P().func_177226_a((IProperty)BlockExtraBeeHives.HIVE_TYPE, (Comparable)this.hiveType);
    }
    
    public boolean isGoodBiome(final Biome biome) {
        return this.hiveType != EnumHiveType.NETHER || BiomeDictionary.hasType(biome, BiomeDictionary.Type.NETHER);
    }
    
    public boolean isGoodHumidity(final EnumHumidity humidity) {
        final EnumHumidity idealHumidity = this.genome.getPrimary().getHumidity();
        final EnumTolerance humidityTolerance = this.genome.getToleranceHumid();
        return AlleleManager.climateHelper.isWithinLimits(humidity, idealHumidity, humidityTolerance);
    }
    
    public boolean isGoodTemperature(final EnumTemperature temperature) {
        final EnumTemperature idealTemperature = this.genome.getPrimary().getTemperature();
        final EnumTolerance temperatureTolerance = this.genome.getToleranceTemp();
        return AlleleManager.climateHelper.isWithinLimits(temperature, idealTemperature, temperatureTolerance);
    }
    
    public float getGenChance() {
        return this.genChance;
    }
    
    public String getName() {
        return this.hiveType.func_176610_l();
    }
    
    public void postGen(final World world, final Random random, final BlockPos pos) {
    }
}
