// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ArgType;
import com.bloodnbonesgaming.lib.util.script.ScriptArgs;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.NetherTravelTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.DistanceData;
import com.bloodnbonesgaming.triumph.config.data.LocationData;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/nether_travel", classExplaination = "These are the functions which can be called on a minecraft:nether_travel criteria trigger.")
public class NetherTravelTriggerData extends CriterionTriggerData
{
    private final LocationData entered;
    private final LocationData exited;
    private final DistanceData distance;
    
    public NetherTravelTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.entered = new LocationData();
        this.exited = new LocationData();
        this.distance = new DistanceData();
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new NetherTravelTrigger.Instance((LocationPredicate)this.entered.buildLocationPredicate(), (LocationPredicate)this.exited.buildLocationPredicate(), this.distance.buildDistancePredicate()));
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the LocationData object for the entered location so functions can be called on it.")
    public LocationData getEnteredData() {
        return this.entered;
    }
    
    @ScriptArgs(args = { ArgType.NON_NULL_BIOME_ID })
    @ScriptMethodDocumentation(usage = "biome id", notes = "Sets the biome id for the entered location. Can be an int or String.")
    public void setEnteredBiome(final int id) {
        this.entered.setBiome(id);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "feature id", notes = "Sets the feature id for the entered location. Used for things like structures.")
    public void setEnteredFeature(final String feature) {
        this.entered.setFeature(feature);
    }
    
    @ScriptMethodDocumentation(args = "int", usage = "dimension id", notes = "Sets the dimension id.")
    public void setEnteredDimID(final int dimID) {
        this.entered.setDimID(dimID);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "WorldType id", notes = "Sets the WorldType id.")
    public void setEnteredWorldType(final String worldType) {
        this.entered.setWorldType(worldType);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "generator string", notes = "Sets the generator options string.")
    public void setEnteredGeneratorOptions(final String generatorOptions) {
        this.entered.setGeneratorOptions(generatorOptions);
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the LocationData object for the exited location so functions can be called on it.")
    public LocationData getExitedData() {
        return this.exited;
    }
    
    @ScriptArgs(args = { ArgType.NON_NULL_BIOME_ID })
    @ScriptMethodDocumentation(usage = "biome id", notes = "Sets the biome id for the exited location. Can be an int or String.")
    public void setExitedBiome(final int id) {
        this.exited.setBiome(id);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "feature id", notes = "Sets the feature id for the exited location. Used for things like structures.")
    public void setExitedFeature(final String feature) {
        this.exited.setFeature(feature);
    }
    
    @ScriptMethodDocumentation(args = "int", usage = "dimension id", notes = "Sets the dimension id.")
    public void setExitedDimID(final int dimID) {
        this.exited.setDimID(dimID);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "WorldType id", notes = "Sets the WorldType id.")
    public void setExitedWorldType(final String worldType) {
        this.exited.setWorldType(worldType);
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "generator string", notes = "Sets the generator options string.")
    public void setExitedGeneratorOptions(final String generatorOptions) {
        this.exited.setGeneratorOptions(generatorOptions);
    }
    
    @ScriptMethodDocumentation(usage = "", notes = "Returns the DistanceData object so functions can be called on it.")
    public DistanceData getDistanceData() {
        return this.distance;
    }
}
