// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

import com.google.common.base.Optional;
import java.util.Collection;
import net.minecraft.block.properties.PropertyHelper;

public class BlockPropertyString extends PropertyHelper<String>
{
    private final String name;
    private final Collection<String> allowedValues;
    
    public BlockPropertyString(final String n, final Collection<String> v) {
        super(n, (Class)String.class);
        this.name = n;
        this.allowedValues = v;
    }
    
    public String func_177701_a() {
        return this.name;
    }
    
    public Collection<String> func_177700_c() {
        return this.allowedValues;
    }
    
    public Optional<String> func_185929_b(final String value) {
        return (Optional<String>)Optional.of((Object)value);
    }
    
    public String getName(final String value) {
        return value;
    }
}
