// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome;

import biomesoplenty.api.generation.IGenerationManager;
import net.minecraft.util.math.BlockPos;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.biome.BiomeOwner;
import java.util.List;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraft.entity.EnumCreatureType;
import java.util.Locale;
import biomesoplenty.api.config.IBOPWorldSettings;
import biomesoplenty.common.init.ModBiomes;
import java.util.HashMap;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.util.ResourceLocation;
import biomesoplenty.api.enums.BOPClimates;
import java.util.Map;
import biomesoplenty.common.world.GenerationManager;
import biomesoplenty.api.biome.IExtendedBiome;
import net.minecraft.world.biome.Biome;

public abstract class BOPBiome extends Biome implements IExtendedBiome
{
    protected GenerationManager generationManager;
    protected Map<BOPClimates, Integer> weightMap;
    public int skyColor;
    public int fogColor;
    public float fogDensity;
    public boolean hasBiomeEssence;
    public final ResourceLocation location;
    public IConfigObj conf;
    
    private BOPBiome(final ResourceLocation idLoc, final PropsBuilder defaultBuilder, final IConfigObj conf) {
        super((Biome.BiomeProperties)configureBiomeProps(idLoc, defaultBuilder, conf));
        this.generationManager = new GenerationManager();
        this.weightMap = new HashMap<BOPClimates, Integer>();
        this.skyColor = -1;
        this.fogColor = -1;
        this.fogDensity = 1.0f;
        this.hasBiomeEssence = true;
        this.location = idLoc;
        this.conf = conf;
        this.field_76760_I.field_76832_z = -999;
        this.field_76760_I.field_76802_A = -999;
        this.field_76760_I.field_76803_B = -999;
        this.field_76760_I.field_76801_G = -999;
        this.field_76760_I.field_76805_H = -999;
    }
    
    protected BOPBiome(final String idName, final PropsBuilder defaultBuilder) {
        this(new ResourceLocation("biomesoplenty", idName), defaultBuilder, ModBiomes.readConfigFile(idName));
    }
    
    public static BiomeProps configureBiomeProps(final ResourceLocation idLoc, final PropsBuilder defaultBuilder, final IConfigObj conf) {
        if (conf.isEmpty()) {
            return defaultBuilder.build();
        }
        defaultBuilder.withTemperature(conf.getFloat("temperature", defaultBuilder.temperature));
        defaultBuilder.withRainfall(conf.getFloat("rainfall", defaultBuilder.rainfall));
        defaultBuilder.withWaterColor(conf.getInt("waterColor", defaultBuilder.waterColor));
        final Boolean enableRain = conf.getBool("enableRain", defaultBuilder.enableRain);
        if (enableRain != null && !enableRain) {
            defaultBuilder.withRainDisabled();
        }
        final Boolean enableSnow = conf.getBool("enableSnow", defaultBuilder.enableSnow);
        if (enableSnow != null && enableSnow) {
            defaultBuilder.withSnowEnabled();
        }
        defaultBuilder.withBaseBiome(conf.getString("baseBiome", defaultBuilder.baseBiomeRegName));
        defaultBuilder.withGuiColour(conf.getInt("guiColour", defaultBuilder.guiColour));
        return defaultBuilder.build();
    }
    
    public void applySettings(final IBOPWorldSettings settings) {
    }
    
    public void configure(final IConfigObj conf) {
        this.field_76752_A = conf.getBlockState("topBlock", this.field_76752_A);
        this.field_76753_B = conf.getBlockState("fillerBlock", this.field_76753_B);
        this.skyColor = conf.getInt("skyColor", this.skyColor);
        this.fogColor = conf.getInt("fogColor", this.fogColor);
        this.fogDensity = conf.getFloat("fogDensity", this.fogDensity);
        this.hasBiomeEssence = conf.getBool("hasBiomeEssence", this.hasBiomeEssence);
        final IConfigObj confWeights = conf.getObject("weights");
        for (final BOPClimates climate : BOPClimates.values()) {
            final Integer weight = confWeights.getInt(climate.name().toLowerCase(Locale.ENGLISH), this.weightMap.get(climate));
            if (weight != null) {
                if (weight < 1) {
                    this.weightMap.remove(climate);
                }
                else {
                    this.weightMap.put(climate, weight);
                }
            }
        }
        final IConfigObj confGenerators = conf.getObject("generators");
        this.generationManager.configure(confGenerators);
        final ArrayList<IConfigObj> confEntities = conf.getObjectArray("entities");
        if (confEntities != null) {
            for (final IConfigObj confEntity : confEntities) {
                final String entityName = confEntity.getString("name");
                final EnumCreatureType creatureType = confEntity.getEnum("creatureType", EnumCreatureType.class);
                if (entityName != null) {
                    if (creatureType == null) {
                        continue;
                    }
                    final Class<? extends Entity> entityClazz = ((EntityEntry)ForgeRegistries.ENTITIES.getValue(new ResourceLocation(entityName))).getEntityClass();
                    Class<? extends EntityLiving> livingClazz = null;
                    if (!entityClazz.isAssignableFrom(EntityLiving.class)) {
                        confEntity.addMessage("Entity " + entityName + " is not of type EntityLiving");
                    }
                    else {
                        livingClazz = (Class<? extends EntityLiving>)entityClazz;
                        if (livingClazz == null) {
                            confEntity.addMessage("No entity registered called " + entityName);
                        }
                        else if (!creatureType.func_75598_a().isAssignableFrom(livingClazz)) {
                            confEntity.addMessage("Entity " + entityName + " is not of type " + creatureType);
                        }
                        else {
                            final List<Biome.SpawnListEntry> spawns = this.func_76747_a(creatureType);
                            final Integer weight2 = confEntity.getInt("weight");
                            if (weight2 != null && weight2 < 1) {
                                final Iterator<Biome.SpawnListEntry> spawnIterator = spawns.iterator();
                                while (spawnIterator.hasNext()) {
                                    final Biome.SpawnListEntry entry = spawnIterator.next();
                                    if (entry.field_76300_b == livingClazz) {
                                        spawnIterator.remove();
                                    }
                                }
                            }
                            else {
                                boolean foundIt = false;
                                for (final Biome.SpawnListEntry entry2 : spawns) {
                                    if (entry2.field_76300_b == entityClazz) {
                                        entry2.field_76292_a = confEntity.getInt("weight", entry2.field_76292_a);
                                        entry2.field_76301_c = confEntity.getInt("minGroupCount", entry2.field_76301_c);
                                        entry2.field_76299_d = confEntity.getInt("maxGroupCount", entry2.field_76299_d);
                                        foundIt = true;
                                    }
                                }
                                if (foundIt) {
                                    continue;
                                }
                                final Biome.SpawnListEntry entry = new Biome.SpawnListEntry((Class)livingClazz, (int)confEntity.getInt("weight", 10), (int)confEntity.getInt("minGroupCount", 4), (int)confEntity.getInt("maxGroupCount", 4));
                                spawns.add(entry);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public BiomeOwner getBiomeOwner() {
        return BiomeOwner.BIOMESOPLENTY;
    }
    
    public void addGenerator(final String name, final GeneratorStage stage, final IGenerator generator) {
        this.generationManager.addGenerator(name, stage, generator);
    }
    
    public IGenerator getGenerator(final String name) {
        return this.generationManager.getGenerator(name);
    }
    
    public void removeGenerator(final String name) {
        this.generationManager.removeGenerator(name);
    }
    
    public GenerationManager getGenerationManager() {
        return this.generationManager;
    }
    
    public Map<BOPClimates, Integer> getWeightMap() {
        return this.weightMap;
    }
    
    public void addWeight(final BOPClimates climate, final int weight) {
        this.weightMap.put(climate, weight);
    }
    
    public void clearWeights() {
        this.weightMap.clear();
    }
    
    public boolean hasBiomeEssence() {
        return this.hasBiomeEssence;
    }
    
    public int getFogColor(final BlockPos pos) {
        return this.fogColor;
    }
    
    public float getFogDensity(final BlockPos pos) {
        return this.fogDensity;
    }
    
    public int func_76731_a(final float temperature) {
        return (this.skyColor == -1) ? super.func_76731_a(temperature) : this.skyColor;
    }
    
    public Biome getBaseBiome() {
        return this;
    }
    
    public ResourceLocation getResourceLocation() {
        return this.location;
    }
    
    public static class PropsBuilder
    {
        private final String biomeName;
        private int guiColour;
        private float baseHeight;
        private float heightVariation;
        private float temperature;
        private float rainfall;
        private int waterColor;
        private boolean enableSnow;
        private boolean enableRain;
        private String baseBiomeRegName;
        
        public PropsBuilder(final String name) {
            this.guiColour = 16777215;
            this.baseHeight = 0.1f;
            this.heightVariation = 0.2f;
            this.temperature = 0.5f;
            this.rainfall = 0.5f;
            this.waterColor = 16777215;
            this.enableSnow = false;
            this.enableRain = true;
            this.biomeName = name;
        }
        
        public PropsBuilder withGuiColour(final Integer colour) {
            if (colour != null) {
                this.guiColour = colour;
            }
            return this;
        }
        
        public PropsBuilder withTemperature(final Float temperature) {
            if (temperature != null) {
                this.temperature = temperature;
            }
            return this;
        }
        
        public PropsBuilder withRainfall(final Float rainfall) {
            if (rainfall != null) {
                this.rainfall = rainfall;
            }
            return this;
        }
        
        public PropsBuilder withBaseHeight(final Float baseHeight) {
            if (baseHeight != null) {
                this.baseHeight = baseHeight;
            }
            return this;
        }
        
        public PropsBuilder withHeightVariation(final Float heightVariation) {
            if (heightVariation != null) {
                this.heightVariation = heightVariation;
            }
            return this;
        }
        
        public PropsBuilder withRainDisabled() {
            this.enableRain = false;
            return this;
        }
        
        public PropsBuilder withSnowEnabled() {
            this.enableSnow = true;
            return this;
        }
        
        public PropsBuilder withWaterColor(final Integer waterColor) {
            if (waterColor != null) {
                this.waterColor = waterColor;
            }
            return this;
        }
        
        public PropsBuilder withBaseBiome(final String name) {
            if (name != null) {
                this.baseBiomeRegName = name;
            }
            return this;
        }
        
        public BiomeProps build() {
            return new BiomeProps(this.biomeName, this.temperature, this.rainfall, this.baseHeight, this.heightVariation, this.enableRain, this.enableSnow, this.waterColor, this.baseBiomeRegName, this.guiColour);
        }
    }
    
    public static class BiomeProps extends Biome.BiomeProperties
    {
        private int guiColour;
        
        private BiomeProps(final String name, final float temperature, final float rainfall, final float baseHeight, final float heightVariation, final boolean enableRain, final boolean enableSnow, final int waterColor, final String baseBiomeRegName, final int guiColour) {
            super(name);
            this.guiColour = 16777215;
            this.func_185410_a(temperature);
            this.func_185395_b(rainfall);
            this.func_185398_c(baseHeight);
            this.func_185400_d(heightVariation);
            if (!enableRain) {
                this.func_185396_a();
            }
            if (enableSnow) {
                this.func_185411_b();
            }
            this.func_185402_a(waterColor);
            this.func_185399_a(baseBiomeRegName);
            this.guiColour = guiColour;
        }
    }
}
