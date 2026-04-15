// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import net.minecraftforge.common.property.IUnlistedProperty;

public class PropertyUnlisted<T> implements IUnlistedProperty<T>
{
    protected String name;
    protected Class<T> type;
    
    protected PropertyUnlisted(final String name, final Class<T> type) {
        this.name = name;
        this.type = type;
    }
    
    public static <T> PropertyUnlisted<T> create(final String name, final Class<T> type) {
        return new PropertyUnlisted<T>(name, type);
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isValid(final T value) {
        return true;
    }
    
    public Class<T> getType() {
        return this.type;
    }
    
    public String valueToString(final T value) {
        return (value != null) ? value.toString() : "null";
    }
}
