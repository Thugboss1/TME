// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.objectmapping;

import java.util.concurrent.ExecutionException;
import com.google.common.base.Preconditions;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.LoadingCache;

public class DefaultObjectMapperFactory implements ObjectMapperFactory
{
    private static final ObjectMapperFactory INSTANCE;
    private final LoadingCache<Class<?>, ObjectMapper<?>> mapperCache;
    
    public DefaultObjectMapperFactory() {
        this.mapperCache = (LoadingCache<Class<?>, ObjectMapper<?>>)CacheBuilder.newBuilder().weakKeys().maximumSize(500L).build((CacheLoader)new CacheLoader<Class<?>, ObjectMapper<?>>() {
            public ObjectMapper<?> load(final Class<?> key) throws Exception {
                return new ObjectMapper<Object>(key);
            }
        });
    }
    
    @Override
    public <T> ObjectMapper<T> getMapper(final Class<T> type) throws ObjectMappingException {
        Preconditions.checkNotNull((Object)type, (Object)"type");
        try {
            return (ObjectMapper)this.mapperCache.get((Object)type);
        }
        catch (final ExecutionException e) {
            if (e.getCause() instanceof ObjectMappingException) {
                throw (ObjectMappingException)e.getCause();
            }
            throw new ObjectMappingException(e);
        }
    }
    
    public static ObjectMapperFactory getInstance() {
        return DefaultObjectMapperFactory.INSTANCE;
    }
    
    static {
        INSTANCE = new DefaultObjectMapperFactory();
    }
}
