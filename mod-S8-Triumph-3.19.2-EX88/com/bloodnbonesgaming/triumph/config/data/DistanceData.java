// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.advancements.critereon.DistancePredicate;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/dataObjects/DistanceData", classExplaination = "These are the functions which can be called on a DistanceData object.")
public class DistanceData
{
    private MinMaxBoundsData x;
    private MinMaxBoundsData y;
    private MinMaxBoundsData z;
    private MinMaxBoundsData horizontal;
    private MinMaxBoundsData absolute;
    
    public DistanceData() {
        this.x = new MinMaxBoundsData();
        this.y = new MinMaxBoundsData();
        this.z = new MinMaxBoundsData();
        this.horizontal = new MinMaxBoundsData();
        this.absolute = new MinMaxBoundsData();
    }
    
    public DistancePredicate buildDistancePredicate() {
        final MinMaxBounds x = this.x.buildBounds();
        final MinMaxBounds y = this.y.buildBounds();
        final MinMaxBounds z = this.z.buildBounds();
        final MinMaxBounds horizontal = this.horizontal.buildBounds();
        final MinMaxBounds absolute = this.absolute.buildBounds();
        if (x == MinMaxBounds.field_192516_a && y == MinMaxBounds.field_192516_a && z == MinMaxBounds.field_192516_a && horizontal == MinMaxBounds.field_192516_a && absolute == MinMaxBounds.field_192516_a) {
            return DistancePredicate.field_193423_a;
        }
        return new DistancePredicate(x, y, z, horizontal, absolute);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max distances on the X axis.")
    public void setXMinMax(final float min, final float max) {
        this.x.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min distance on the X axis.")
    public void setXMin(final float min) {
        this.x.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max distance on the X axis.")
    public void setXMax(final float max) {
        this.x.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max distances on the Y axis.")
    public void setYMinMax(final float min, final float max) {
        this.y.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min distance on the Y axis.")
    public void setYMin(final float min) {
        this.y.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max distance on the Y axis.")
    public void setYMax(final float max) {
        this.y.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max distances on the Z axis.")
    public void setZMinMax(final float min, final float max) {
        this.z.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min distance on the Z axis.")
    public void setZMin(final float min) {
        this.z.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max distance on the Z axis.")
    public void setZMax(final float max) {
        this.z.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max distances on the horizontal axis.")
    public void setHorizontalMinMax(final float min, final float max) {
        this.horizontal.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min distance on the horizontal axis.")
    public void setHorizontalMin(final float min) {
        this.horizontal.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max distance on the horizontal axis.")
    public void setHorizontalMax(final float max) {
        this.horizontal.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max distances for all directions combined.")
    public void setAbsoluteMinMax(final float min, final float max) {
        this.absolute.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min distance for all directions combined.")
    public void setAbsoluteMin(final float min) {
        this.absolute.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max distance for all directions combined.")
    public void setAbsoluteMax(final float max) {
        this.absolute.setMax(max);
    }
}
