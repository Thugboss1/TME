// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.objectmapping;

import java.util.concurrent.ExecutionException;
import com.google.common.base.Preconditions;
import javax.inject.Inject;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import com.google.inject.Injector;
import com.google.common.cache.LoadingCache;
import javax.inject.Singleton;

@Singleton
public final class GuiceObjectMapperFactory implements ObjectMapperFactory
{
    private final LoadingCache<Class<?>, ObjectMapper<?>> cache;
    private final Injector injector;
    
    @Inject
    protected GuiceObjectMapperFactory(final Injector baseInjector) {
        this.cache = (LoadingCache<Class<?>, ObjectMapper<?>>)CacheBuilder.newBuilder().weakKeys().maximumSize(512L).build((CacheLoader)new CacheLoader<Class<?>, ObjectMapper<?>>() {
            public ObjectMapper<?> load(final Class<?> key) throws Exception {
                return new GuiceObjectMapper<Object>(GuiceObjectMapperFactory.this.injector, key);
            }
        });
        this.injector = baseInjector;
    }
    
    @Override
    public <T> ObjectMapper<T> getMapper(final Class<T> type) throws ObjectMappingException {
        Preconditions.checkNotNull((Object)type, (Object)"type");
        try {
            return (ObjectMapper)this.cache.get((Object)type);
        }
        catch (final ExecutionException e) {
            if (e.getCause() instanceof ObjectMappingException) {
                throw (ObjectMappingException)e.getCause();
            }
            throw new RuntimeException(e);
        }
    }
}
