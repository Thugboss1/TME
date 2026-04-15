// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal;

import de.keksuccino.konkrete.json.jsonpath.spi.mapper.GsonMappingProvider;
import java.util.EnumSet;
import de.keksuccino.konkrete.json.jsonpath.Option;
import java.util.Set;
import de.keksuccino.konkrete.json.jsonpath.spi.json.GsonJsonProvider;
import de.keksuccino.konkrete.json.jsonpath.spi.json.JsonProvider;
import de.keksuccino.konkrete.json.jsonpath.spi.mapper.MappingProvider;
import de.keksuccino.konkrete.json.jsonpath.Configuration;

public final class DefaultsImpl implements Configuration.Defaults
{
    public static final DefaultsImpl INSTANCE;
    private final MappingProvider mappingProvider;
    
    @Override
    public JsonProvider jsonProvider() {
        return new GsonJsonProvider();
    }
    
    @Override
    public Set<Option> options() {
        return EnumSet.noneOf(Option.class);
    }
    
    @Override
    public MappingProvider mappingProvider() {
        return this.mappingProvider;
    }
    
    private DefaultsImpl() {
        this.mappingProvider = new GsonMappingProvider();
    }
    
    static {
        INSTANCE = new DefaultsImpl();
    }
}
