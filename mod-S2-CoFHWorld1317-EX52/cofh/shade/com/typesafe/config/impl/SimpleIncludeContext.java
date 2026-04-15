// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import cofh.shade.com.typesafe.config.ConfigParseOptions;
import cofh.shade.com.typesafe.config.ConfigParseable;
import cofh.shade.com.typesafe.config.ConfigIncludeContext;

class SimpleIncludeContext implements ConfigIncludeContext
{
    private final Parseable parseable;
    
    SimpleIncludeContext(final Parseable parseable) {
        this.parseable = parseable;
    }
    
    SimpleIncludeContext withParseable(final Parseable parseable) {
        if (parseable == this.parseable) {
            return this;
        }
        return new SimpleIncludeContext(parseable);
    }
    
    @Override
    public ConfigParseable relativeTo(final String filename) {
        if (this.parseable != null) {
            return this.parseable.relativeTo(filename);
        }
        return null;
    }
    
    @Override
    public ConfigParseOptions parseOptions() {
        return SimpleIncluder.clearForInclude(this.parseable.options());
    }
}
