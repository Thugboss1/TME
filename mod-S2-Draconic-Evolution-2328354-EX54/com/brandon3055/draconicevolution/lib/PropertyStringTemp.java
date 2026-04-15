// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import com.google.common.base.Optional;
import javax.annotation.Nonnull;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Collection;
import java.util.List;
import net.minecraft.block.properties.PropertyHelper;

public class PropertyStringTemp extends PropertyHelper<String>
{
    private final List<String> valuesSet;
    
    public PropertyStringTemp(final String name, final Collection<String> values) {
        super(name, (Class)String.class);
        this.valuesSet = new LinkedList<String>(values);
    }
    
    public PropertyStringTemp(final String name, final String... values) {
        super(name, (Class)String.class);
        Collections.addAll(this.valuesSet = new LinkedList<String>(), values);
    }
    
    public List<String> values() {
        return (List<String>)ImmutableList.copyOf((Collection)this.valuesSet);
    }
    
    @Nonnull
    public Collection<String> func_177700_c() {
        return (Collection<String>)ImmutableList.copyOf((Collection)this.valuesSet);
    }
    
    @Nonnull
    public Optional<String> func_185929_b(@Nonnull final String value) {
        if (this.valuesSet.contains(value)) {
            return (Optional<String>)Optional.of((Object)value);
        }
        return (Optional<String>)Optional.absent();
    }
    
    @Nonnull
    public String getName(@Nonnull final String value) {
        return value;
    }
    
    public int toMeta(final String value) {
        return this.valuesSet.indexOf(value);
    }
    
    public String fromMeta(final int meta) {
        return this.valuesSet.get(meta);
    }
}
