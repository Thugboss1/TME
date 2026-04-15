// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import com.google.common.base.Optional;
import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.Iterator;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Locale;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import net.minecraft.block.properties.PropertyHelper;

public class PropertyEnumSimple<T extends Enum<T>> extends PropertyHelper<T>
{
    List<T> allowedValues;
    HashMap<String, T> nameToValue;
    EnumMap<T, String> propertyNames;
    
    public PropertyEnumSimple(final Class<T> valueClass) {
        this(valueClass, valueClass.getSimpleName().toLowerCase(Locale.ENGLISH));
    }
    
    public PropertyEnumSimple(final Class<T> valueClass, final String name) {
        super(name, (Class)valueClass);
        this.allowedValues = new ArrayList<T>();
        this.nameToValue = new HashMap<String, T>();
        Collections.sort(this.allowedValues = Lists.newArrayList((Object[])valueClass.getEnumConstants()));
        this.propertyNames = new EnumMap<T, String>(valueClass);
        for (final T t : this.allowedValues) {
            final String key = t.toString().toLowerCase();
            this.nameToValue.put(key, t);
            this.propertyNames.put(t, key);
        }
    }
    
    @Nonnull
    public Collection<T> func_177700_c() {
        return this.allowedValues;
    }
    
    @Nonnull
    public Optional<T> func_185929_b(@Nonnull final String value) {
        return (Optional<T>)Optional.fromNullable((Object)this.nameToValue.get(value));
    }
    
    @Nonnull
    public String getName(@Nonnull final T value) {
        return this.propertyNames.get(value);
    }
}
