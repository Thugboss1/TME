// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Arrays;

public class ItemOverrideProperty
{
    private nf location;
    private float[] values;
    
    public ItemOverrideProperty(final nf location, final float[] values) {
        this.location = location;
        Arrays.sort(this.values = values.clone());
    }
    
    public Integer getValueIndex(final aip stack, final amu world, final vp entity) {
        final ain item = stack.c();
        final aiq itemPropertyGetter = item.a(this.location);
        if (itemPropertyGetter == null) {
            return null;
        }
        final float val = itemPropertyGetter.a(stack, world, entity);
        final int index = Arrays.binarySearch(this.values, val);
        return index;
    }
    
    public nf getLocation() {
        return this.location;
    }
    
    public float[] getValues() {
        return this.values;
    }
    
    @Override
    public String toString() {
        return "location: " + this.location + ", values: [" + Config.arrayToString(this.values) + "]";
    }
}
