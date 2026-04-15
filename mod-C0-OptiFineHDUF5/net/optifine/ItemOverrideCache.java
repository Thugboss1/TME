// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Iterator;
import java.util.Collection;
import com.google.common.primitives.Floats;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.LinkedHashMap;
import net.optifine.reflect.Reflector;
import java.util.List;
import java.util.HashMap;
import net.optifine.util.CompoundKey;
import java.util.Map;

public class ItemOverrideCache
{
    private ItemOverrideProperty[] itemOverrideProperties;
    private Map<CompoundKey, nf> mapValueModels;
    public static final nf LOCATION_NULL;
    
    public ItemOverrideCache(final ItemOverrideProperty[] itemOverrideProperties) {
        this.mapValueModels = new HashMap<CompoundKey, nf>();
        this.itemOverrideProperties = itemOverrideProperties;
    }
    
    public nf getModelLocation(final aip stack, final amu world, final vp entity) {
        final CompoundKey valueKey = this.getValueKey(stack, world, entity);
        if (valueKey == null) {
            return null;
        }
        return this.mapValueModels.get(valueKey);
    }
    
    public void putModelLocation(final aip stack, final amu world, final vp entity, final nf location) {
        final CompoundKey valueKey = this.getValueKey(stack, world, entity);
        if (valueKey == null) {
            return;
        }
        this.mapValueModels.put(valueKey, location);
    }
    
    private CompoundKey getValueKey(final aip stack, final amu world, final vp entity) {
        final Integer[] indexes = new Integer[this.itemOverrideProperties.length];
        for (int i = 0; i < indexes.length; ++i) {
            final Integer index = this.itemOverrideProperties[i].getValueIndex(stack, world, entity);
            if (index == null) {
                return null;
            }
            indexes[i] = index;
        }
        return new CompoundKey(indexes);
    }
    
    public static ItemOverrideCache make(final List<bvz> overrides) {
        if (overrides.isEmpty()) {
            return null;
        }
        if (!Reflector.ItemOverride_mapResourceValues.exists()) {
            return null;
        }
        final Map<nf, Set<Float>> propertyValues = new LinkedHashMap<nf, Set<Float>>();
        for (final bvz itemOverride : overrides) {
            final Map<nf, Float> mapResourceValues = (Map<nf, Float>)Reflector.getFieldValue(itemOverride, Reflector.ItemOverride_mapResourceValues);
            final Set<nf> setLocs = mapResourceValues.keySet();
            for (final nf loc : setLocs) {
                final Float val = mapResourceValues.get(loc);
                if (val == null) {
                    continue;
                }
                Set<Float> setValues = propertyValues.get(loc);
                if (setValues == null) {
                    setValues = new HashSet<Float>();
                    propertyValues.put(loc, setValues);
                }
                setValues.add(val);
            }
        }
        final List<ItemOverrideProperty> listProps = new ArrayList<ItemOverrideProperty>();
        final Set<nf> setPropertyLocations = propertyValues.keySet();
        for (final nf loc2 : setPropertyLocations) {
            final Set<Float> setValues2 = propertyValues.get(loc2);
            final float[] values = Floats.toArray((Collection)setValues2);
            final ItemOverrideProperty prop = new ItemOverrideProperty(loc2, values);
            listProps.add(prop);
        }
        final ItemOverrideProperty[] props = listProps.toArray(new ItemOverrideProperty[listProps.size()]);
        final ItemOverrideCache cache = new ItemOverrideCache(props);
        logCache(props, overrides);
        return cache;
    }
    
    private static void logCache(final ItemOverrideProperty[] props, final List<bvz> overrides) {
        final StringBuffer sb = new StringBuffer();
        for (int i = 0; i < props.length; ++i) {
            final ItemOverrideProperty prop = props[i];
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("" + prop.getLocation() + "=" + prop.getValues().length);
        }
        if (overrides.size() > 0) {
            sb.append(" -> " + overrides.get(0).a() + " ...");
        }
        Config.dbg("ItemOverrideCache: " + sb.toString());
    }
    
    @Override
    public String toString() {
        return "properties: " + this.itemOverrideProperties.length + ", models: " + this.mapValueModels.size();
    }
    
    static {
        LOCATION_NULL = new nf("");
    }
}
