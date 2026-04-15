// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import com.bloodnbonesgaming.lib.util.script.ArgType;
import com.bloodnbonesgaming.lib.util.script.ScriptArgs;
import com.bloodnbonesgaming.triumph.Triumph;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.world.DimensionType;
import net.minecraft.world.biome.Biome;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/dataObjects/LocationData", classExplaination = "These are the functions which can be called on an LocationData object.")
public class LocationData
{
    private Biome biome;
    private String feature;
    private DimensionType dimensionType;
    private Integer dimID;
    private String worldType;
    private String generatorOptions;
    private MinMaxBoundsData x;
    private MinMaxBoundsData y;
    private MinMaxBoundsData z;
    
    public LocationData() {
        this.x = new MinMaxBoundsData();
        this.y = new MinMaxBoundsData();
        this.z = new MinMaxBoundsData();
    }
    
    public LocationPredicateExtended buildLocationPredicate() {
        final MinMaxBounds x = this.x.buildBounds();
        final MinMaxBounds y = this.y.buildBounds();
        final MinMaxBounds z = this.z.buildBounds();
        if (x == MinMaxBounds.field_192516_a && y == MinMaxBounds.field_192516_a && z == MinMaxBounds.field_192516_a && this.biome == null && this.feature == null && this.dimensionType == null && this.dimID == null && this.worldType == null && this.generatorOptions == null) {
            return LocationPredicateExtended.ANY;
        }
        return new LocationPredicateExtended(x, y, z, this.biome, this.feature, this.dimensionType, this.dimID, this.worldType, this.generatorOptions);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max X coordinates.")
    public void setXMinMax(final float min, final float max) {
        this.x.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min X coordinate.")
    public void setXMin(final float min) {
        this.x.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max X coordinate.")
    public void setXMax(final float max) {
        this.x.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max Y coordinates.")
    public void setYMinMax(final float min, final float max) {
        this.y.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min Y coordinate.")
    public void setYMin(final float min) {
        this.y.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max Y coordinate.")
    public void setYMax(final float max) {
        this.y.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max Z coordinates.")
    public void setZMinMax(final float min, final float max) {
        this.z.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min Z coordinate.")
    public void setZMin(final float min) {
        this.z.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max Z coordinate.")
    public void setZMax(final float max) {
        this.z.setMax(max);
    }
    
    @ScriptArgs(args = { ArgType.NON_NULL_BIOME_ID })
    @ScriptMethodDocumentation(usage = "biome id", notes = "Sets the biome id. Can be an int or String.")
    public void setBiome(final int id) {
        final Biome biome = Biome.func_185357_a(id);
        if (biome != null) {
            this.biome = biome;
        }
        else {
            Triumph.instance.getLog().error((Object)(id + " is not a registered biome!"));
        }
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "feature id", notes = "Sets the feature id. Used for things like structures.")
    public void setFeature(final String feature) {
        this.feature = feature;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "dimension type", notes = "Sets the dimension type. Vanilla options are \"overworld\", \"the_nether\", \"the_end\"")
    public void setDimensionType(final String type) {
        final DimensionType dType = DimensionType.func_193417_a(type);
        if (dType != null) {
            this.dimensionType = dType;
        }
        else {
            Triumph.instance.getLog().error((Object)(type + " is not a valid dimension type!"));
        }
    }
    
    @ScriptMethodDocumentation(args = "int", usage = "dimension id", notes = "Sets the dimension id.")
    public void setDimID(final int dimID) {
        this.dimID = dimID;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "WorldType id", notes = "Sets the WorldType id.")
    public void setWorldType(final String worldType) {
        this.worldType = worldType;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "generator string", notes = "Sets the generator options string.")
    public void setGeneratorOptions(final String generatorOptions) {
        this.generatorOptions = generatorOptions;
    }
}
