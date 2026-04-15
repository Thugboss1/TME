// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import javax.annotation.Nullable;

public final class RankConfigValueInfo implements Comparable<RankConfigValueInfo>
{
    public final String node;
    public final ConfigValue defaultValue;
    public final ConfigValue defaultOPValue;
    
    public RankConfigValueInfo(final String s, final ConfigValue def, @Nullable final ConfigValue defOP) {
        this.node = s;
        this.defaultValue = def.copy();
        this.defaultOPValue = def.copy();
        if (defOP != null) {
            this.defaultOPValue.setValueFromOtherValue(defOP);
        }
    }
    
    @Override
    public String toString() {
        return this.node;
    }
    
    @Override
    public int hashCode() {
        return this.node.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof RankConfigValueInfo && this.node.equals(((RankConfigValueInfo)o).node));
    }
    
    @Override
    public int compareTo(final RankConfigValueInfo o) {
        return this.node.compareTo(o.node);
    }
}
