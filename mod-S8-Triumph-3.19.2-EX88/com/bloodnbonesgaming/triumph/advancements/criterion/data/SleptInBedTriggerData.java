// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.data;

import com.bloodnbonesgaming.lib.util.script.ArgType;
import com.bloodnbonesgaming.lib.util.script.ScriptArgs;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.PositionTrigger;
import net.minecraft.advancements.Criterion;
import com.bloodnbonesgaming.triumph.config.data.LocationData;
import net.minecraft.util.ResourceLocation;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/criteria/triggers/minecraft/slept_in_bed", classExplaination = "These are the functions which can be called on a minecraft:slept_in_bed trigger.")
public class SleptInBedTriggerData extends CriterionTriggerData
{
    private static final ResourceLocation location;
    private final LocationData locationData;
    
    public SleptInBedTriggerData(final String criterionName, final String advancementName) {
        super(criterionName, advancementName);
        this.locationData = new LocationData();
    }
    
    @Override
    public Criterion buildCriterion() {
        return new Criterion((ICriterionInstance)new PositionTrigger.Instance(SleptInBedTriggerData.location, (LocationPredicate)this.locationData.buildLocationPredicate()));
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
    
    static {
        location = new ResourceLocation("minecraft:slept_in_bed");
    }
}
