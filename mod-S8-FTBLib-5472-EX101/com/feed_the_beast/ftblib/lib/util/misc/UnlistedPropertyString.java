// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import java.util.function.Predicate;
import net.minecraftforge.common.property.IUnlistedProperty;

public class UnlistedPropertyString implements IUnlistedProperty<String>
{
    private final String name;
    private final Predicate<String> validator;
    
    public static UnlistedPropertyString create(final String name, final Predicate<String> validator) {
        return new UnlistedPropertyString(name, validator);
    }
    
    private UnlistedPropertyString(final String n, final Predicate<String> v) {
        this.name = n;
        this.validator = v;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isValid(final String value) {
        return this.validator.test(value);
    }
    
    public Class<String> getType() {
        return String.class;
    }
    
    public String valueToString(final String value) {
        return value;
    }
}
