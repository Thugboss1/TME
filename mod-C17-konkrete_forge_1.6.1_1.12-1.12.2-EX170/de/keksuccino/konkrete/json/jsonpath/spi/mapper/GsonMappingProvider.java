// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.spi.mapper;

import com.google.gson.reflect.TypeToken;
import de.keksuccino.konkrete.json.jsonpath.TypeRef;
import com.google.gson.JsonElement;
import de.keksuccino.konkrete.json.jsonpath.Configuration;
import de.keksuccino.konkrete.json.jsonpath.JsonPathException;
import com.google.gson.Gson;
import java.util.concurrent.Callable;

public class GsonMappingProvider implements MappingProvider
{
    private final Callable<Gson> factory;
    
    public GsonMappingProvider(final Gson gson) {
        this(new Callable<Gson>() {
            @Override
            public Gson call() {
                return gson;
            }
        });
    }
    
    public GsonMappingProvider(final Callable<Gson> factory) {
        this.factory = factory;
    }
    
    public GsonMappingProvider() {
        try {
            Class.forName("com.google.gson.Gson");
            this.factory = new Callable<Gson>() {
                @Override
                public Gson call() {
                    return new Gson();
                }
            };
        }
        catch (final ClassNotFoundException e) {
            throw new JsonPathException("Gson not found on path", e);
        }
    }
    
    @Override
    public <T> T map(final Object source, final Class<T> targetType, final Configuration configuration) {
        if (source == null) {
            return null;
        }
        try {
            return (T)this.factory.call().getAdapter((Class)targetType).fromJsonTree((JsonElement)source);
        }
        catch (final Exception e) {
            throw new MappingException(e);
        }
    }
    
    @Override
    public <T> T map(final Object source, final TypeRef<T> targetType, final Configuration configuration) {
        if (source == null) {
            return null;
        }
        try {
            return (T)this.factory.call().getAdapter(TypeToken.get(targetType.getType())).fromJsonTree((JsonElement)source);
        }
        catch (final Exception e) {
            throw new MappingException(e);
        }
    }
}
