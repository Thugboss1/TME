// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import net.optifine.util.ArrayUtils;
import net.optifine.reflect.Reflector;
import net.optifine.config.Matches;
import net.optifine.util.MathUtils;
import net.optifine.config.RangeInt;
import net.optifine.config.ConnectedParser;
import java.util.Properties;
import net.optifine.config.Weather;
import net.optifine.config.VillagerProfession;
import net.optifine.config.NbtTagValue;
import net.optifine.config.RangeListInt;

public class RandomEntityRule
{
    private String pathProps;
    private nf baseResLoc;
    private int index;
    private int[] textures;
    private nf[] resourceLocations;
    private int[] weights;
    private anh[] biomes;
    private RangeListInt heights;
    private RangeListInt healthRange;
    private boolean healthPercent;
    private NbtTagValue nbtName;
    public int[] sumWeights;
    public int sumAllWeights;
    private VillagerProfession[] professions;
    private ahs[] collarColors;
    private Boolean baby;
    private RangeListInt moonPhases;
    private RangeListInt dayTimes;
    private Weather[] weatherList;
    
    public RandomEntityRule(final Properties props, final String pathProps, final nf baseResLoc, final int index, final String valTextures, final ConnectedParser cp) {
        this.pathProps = null;
        this.baseResLoc = null;
        this.textures = null;
        this.resourceLocations = null;
        this.weights = null;
        this.biomes = null;
        this.heights = null;
        this.healthRange = null;
        this.healthPercent = false;
        this.nbtName = null;
        this.sumWeights = null;
        this.sumAllWeights = 1;
        this.professions = null;
        this.collarColors = null;
        this.baby = null;
        this.moonPhases = null;
        this.dayTimes = null;
        this.weatherList = null;
        this.pathProps = pathProps;
        this.baseResLoc = baseResLoc;
        this.index = index;
        this.textures = cp.parseIntList(valTextures);
        this.weights = cp.parseIntList(props.getProperty("weights." + index));
        this.biomes = cp.parseBiomes(props.getProperty("biomes." + index));
        this.heights = cp.parseRangeListInt(props.getProperty("heights." + index));
        if (this.heights == null) {
            this.heights = this.parseMinMaxHeight(props, index);
        }
        String healthStr = props.getProperty("health." + index);
        if (healthStr != null) {
            this.healthPercent = healthStr.contains("%");
            healthStr = healthStr.replace("%", "");
            this.healthRange = cp.parseRangeListInt(healthStr);
        }
        this.nbtName = cp.parseNbtTagValue("name", props.getProperty("name." + index));
        this.professions = cp.parseProfessions(props.getProperty("professions." + index));
        this.collarColors = cp.parseDyeColors(props.getProperty("collarColors." + index), "collar color", ConnectedParser.DYE_COLORS_INVALID);
        this.baby = cp.parseBooleanObject(props.getProperty("baby." + index));
        this.moonPhases = cp.parseRangeListInt(props.getProperty("moonPhase." + index));
        this.dayTimes = cp.parseRangeListInt(props.getProperty("dayTime." + index));
        this.weatherList = cp.parseWeather(props.getProperty("weather." + index), "weather." + index, null);
    }
    
    private RangeListInt parseMinMaxHeight(final Properties props, final int index) {
        final String minHeightStr = props.getProperty("minHeight." + index);
        final String maxHeightStr = props.getProperty("maxHeight." + index);
        if (minHeightStr == null && maxHeightStr == null) {
            return null;
        }
        int minHeight = 0;
        if (minHeightStr != null) {
            minHeight = Config.parseInt(minHeightStr, -1);
            if (minHeight < 0) {
                Config.warn("Invalid minHeight: " + minHeightStr);
                return null;
            }
        }
        int maxHeight = 256;
        if (maxHeightStr != null) {
            maxHeight = Config.parseInt(maxHeightStr, -1);
            if (maxHeight < 0) {
                Config.warn("Invalid maxHeight: " + maxHeightStr);
                return null;
            }
        }
        if (maxHeight < 0) {
            Config.warn("Invalid minHeight, maxHeight: " + minHeightStr + ", " + maxHeightStr);
            return null;
        }
        final RangeListInt list = new RangeListInt();
        list.addRange(new RangeInt(minHeight, maxHeight));
        return list;
    }
    
    public boolean isValid(final String path) {
        if (this.textures == null || this.textures.length == 0) {
            Config.warn("Invalid skins for rule: " + this.index);
            return false;
        }
        if (this.resourceLocations != null) {
            return true;
        }
        this.resourceLocations = new nf[this.textures.length];
        final boolean mcpatcher = this.pathProps.startsWith("mcpatcher/mob/");
        final nf locMcp = RandomEntities.getLocationRandom(this.baseResLoc, mcpatcher);
        if (locMcp == null) {
            Config.warn("Invalid path: " + this.baseResLoc.a());
            return false;
        }
        for (int i = 0; i < this.resourceLocations.length; ++i) {
            final int index = this.textures[i];
            if (index <= 1) {
                this.resourceLocations[i] = this.baseResLoc;
            }
            else {
                final nf locNew = RandomEntities.getLocationIndexed(locMcp, index);
                if (locNew == null) {
                    Config.warn("Invalid path: " + this.baseResLoc.a());
                    return false;
                }
                if (!Config.hasResource(locNew)) {
                    Config.warn("Texture not found: " + locNew.a());
                    return false;
                }
                this.resourceLocations[i] = locNew;
            }
        }
        if (this.weights != null) {
            if (this.weights.length > this.resourceLocations.length) {
                Config.warn("More weights defined than skins, trimming weights: " + path);
                final int[] weights2 = new int[this.resourceLocations.length];
                System.arraycopy(this.weights, 0, weights2, 0, weights2.length);
                this.weights = weights2;
            }
            if (this.weights.length < this.resourceLocations.length) {
                Config.warn("Less weights defined than skins, expanding weights: " + path);
                final int[] weights2 = new int[this.resourceLocations.length];
                System.arraycopy(this.weights, 0, weights2, 0, this.weights.length);
                final int avgWeight = MathUtils.getAverage(this.weights);
                for (int j = this.weights.length; j < weights2.length; ++j) {
                    weights2[j] = avgWeight;
                }
                this.weights = weights2;
            }
            this.sumWeights = new int[this.weights.length];
            int sum = 0;
            for (int k = 0; k < this.weights.length; ++k) {
                if (this.weights[k] < 0) {
                    Config.warn("Invalid weight: " + this.weights[k]);
                    return false;
                }
                sum += this.weights[k];
                this.sumWeights[k] = sum;
            }
            this.sumAllWeights = sum;
            if (this.sumAllWeights <= 0) {
                Config.warn("Invalid sum of all weights: " + sum);
                this.sumAllWeights = 1;
            }
        }
        if (this.professions == ConnectedParser.PROFESSIONS_INVALID) {
            Config.warn("Invalid professions or careers: " + path);
            return false;
        }
        if (this.collarColors == ConnectedParser.DYE_COLORS_INVALID) {
            Config.warn("Invalid collar colors: " + path);
            return false;
        }
        return true;
    }
    
    public boolean matches(final IRandomEntity randomEntity) {
        if (this.biomes != null && !Matches.biome(randomEntity.getSpawnBiome(), this.biomes)) {
            return false;
        }
        if (this.heights != null) {
            final et pos = randomEntity.getSpawnPosition();
            if (pos != null && !this.heights.isInRange(pos.q())) {
                return false;
            }
        }
        if (this.healthRange != null) {
            int health = randomEntity.getHealth();
            if (this.healthPercent) {
                final int healthMax = randomEntity.getMaxHealth();
                if (healthMax > 0) {
                    health = (int)(health * 100 / (double)healthMax);
                }
            }
            if (!this.healthRange.isInRange(health)) {
                return false;
            }
        }
        if (this.nbtName != null) {
            final String name = randomEntity.getName();
            if (!this.nbtName.matchesValue(name)) {
                return false;
            }
        }
        if (this.professions != null && randomEntity instanceof RandomEntity) {
            final RandomEntity rme = (RandomEntity)randomEntity;
            final vg entity = rme.getEntity();
            if (entity instanceof ady) {
                final ady entityVillager = (ady)entity;
                final int profInt = entityVillager.dl();
                final int careerInt = Reflector.getFieldValueInt(entityVillager, Reflector.EntityVillager_careerId, -1);
                if (profInt < 0 || careerInt < 0) {
                    return false;
                }
                boolean matchProfession = false;
                for (int i = 0; i < this.professions.length; ++i) {
                    final VillagerProfession prof = this.professions[i];
                    if (prof.matches(profInt, careerInt)) {
                        matchProfession = true;
                        break;
                    }
                }
                if (!matchProfession) {
                    return false;
                }
            }
        }
        if (this.collarColors != null && randomEntity instanceof RandomEntity) {
            final RandomEntity rme = (RandomEntity)randomEntity;
            final vg entity = rme.getEntity();
            if (entity instanceof aam) {
                final aam entityWolf = (aam)entity;
                if (!entityWolf.dl()) {
                    return false;
                }
                final ahs col = entityWolf.dw();
                if (!Config.equalsOne(col, this.collarColors)) {
                    return false;
                }
            }
        }
        if (this.baby != null && randomEntity instanceof RandomEntity) {
            final RandomEntity rme = (RandomEntity)randomEntity;
            final vg entity = rme.getEntity();
            if (entity instanceof vq) {
                final vq livingEntity = (vq)entity;
                if (livingEntity.l_() != this.baby) {
                    return false;
                }
            }
        }
        if (this.moonPhases != null) {
            final amu world = (amu)Config.getMinecraft().f;
            if (world != null) {
                final int moonPhase = world.F();
                if (!this.moonPhases.isInRange(moonPhase)) {
                    return false;
                }
            }
        }
        if (this.dayTimes != null) {
            final amu world = (amu)Config.getMinecraft().f;
            if (world != null) {
                final int dayTime = (int)world.V().f();
                if (!this.dayTimes.isInRange(dayTime)) {
                    return false;
                }
            }
        }
        if (this.weatherList != null) {
            final amu world = (amu)Config.getMinecraft().f;
            if (world != null) {
                final Weather weather = Weather.getWeather(world, 0.0f);
                if (!ArrayUtils.contains(this.weatherList, weather)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public nf getTextureLocation(final nf loc, final int randomId) {
        if (this.resourceLocations == null || this.resourceLocations.length == 0) {
            return loc;
        }
        int index = 0;
        if (this.weights == null) {
            index = randomId % this.resourceLocations.length;
        }
        else {
            final int randWeight = randomId % this.sumAllWeights;
            for (int i = 0; i < this.sumWeights.length; ++i) {
                if (this.sumWeights[i] > randWeight) {
                    index = i;
                    break;
                }
            }
        }
        return this.resourceLocations[index];
    }
}
