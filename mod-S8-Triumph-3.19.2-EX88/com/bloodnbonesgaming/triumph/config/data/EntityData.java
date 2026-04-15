// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.script.ArgType;
import com.bloodnbonesgaming.lib.util.script.ScriptArgs;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import com.bloodnbonesgaming.triumph.Triumph;
import net.minecraft.entity.EntityList;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.NBTPredicate;
import net.minecraft.advancements.critereon.MobEffectsPredicate;
import net.minecraft.advancements.critereon.DistancePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.util.ResourceLocation;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/dataObjects/EntityData", classExplaination = "These are the functions which can be called on an EntityData object.")
public class EntityData
{
    protected ResourceLocation entityType;
    protected final DistanceData distance;
    protected final LocationData locationData;
    protected ScoreBoardPredicate scoreboard;
    protected String name;
    
    public EntityData() {
        this.distance = new DistanceData();
        this.locationData = new LocationData();
        this.scoreboard = ScoreBoardPredicate.ANY;
        this.name = null;
    }
    
    public EntityPredicate buildPredicate() throws Exception {
        final DistancePredicate distance = this.distance.buildDistancePredicate();
        final LocationPredicateExtended location = this.locationData.buildLocationPredicate();
        if (this.entityType == null && distance == DistancePredicate.field_193423_a && location == LocationPredicateExtended.ANY && this.scoreboard == ScoreBoardPredicate.ANY && this.name == null) {
            return EntityPredicateExtended.ANY;
        }
        return new EntityPredicateExtended(this.entityType, distance, this.locationData.buildLocationPredicate(), MobEffectsPredicate.field_193473_a, NBTPredicate.field_193479_a, this.scoreboard, this.name);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "entity type", notes = "Sets the entity type.")
    public void setType(final String type) {
        final ResourceLocation location = new ResourceLocation(type);
        if (EntityList.func_180125_b(location)) {
            this.entityType = location;
        }
        else {
            Triumph.instance.getLog().error((Object)(type + " is not a valid Entity type."));
        }
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the DistanceData object so functions can be called on it.")
    public DistanceData getDistanceData() {
        return this.distance;
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the LocationData object so functions can be called on it.")
    public LocationData getLocationData() {
        return this.locationData;
    }
    
    @ScriptArgs(args = { ArgType.NON_NULL_BIOME_ID })
    @ScriptMethodDocumentation(usage = "biome id", notes = "Sets the biome id. Can be an int or String.")
    public void setBiome(final int id) {
        this.locationData.setBiome(id);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "feature id", notes = "Sets the feature id. Used for things like structures.")
    public void setFeature(final String feature) {
        this.locationData.setFeature(feature);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "dimension type", notes = "Sets the dimension type. Vanilla options are \"overworld\", \"the_nether\", \"the_end\"")
    public void setDimensionType(final String type) {
        this.locationData.setDimensionType(type);
    }
    
    @ScriptMethodDocumentation(args = "int", usage = "dimension id", notes = "Sets the dimension id.")
    public void setDimID(final int dimID) {
        this.locationData.setDimID(dimID);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "WorldType id", notes = "Sets the WorldType id.")
    public void setWorldType(final String worldType) {
        this.locationData.setWorldType(worldType);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "generator string", notes = "Sets the generator options string.")
    public void setGeneratorOptions(final String generatorOptions) {
        this.locationData.setGeneratorOptions(generatorOptions);
    }
    
    @ScriptMethodDocumentation(args = "String, Float, Float", usage = "score name, min score, max score", notes = "Sets a required scoreboard score.")
    public void setScoreboard(final String name, final Float minScore, final Float maxScore) {
        this.scoreboard = new ScoreBoardPredicate(name, new MinMaxBounds(minScore, maxScore));
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "name", notes = "Sets the required name for the entity.")
    public void setName(final String name) {
        this.name = name;
    }
}
