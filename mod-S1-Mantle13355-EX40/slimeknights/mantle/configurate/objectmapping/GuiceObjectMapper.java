// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.objectmapping;

import com.google.inject.ConfigurationException;
import com.google.inject.Key;
import com.google.inject.Injector;

class GuiceObjectMapper<T> extends ObjectMapper<T>
{
    private final Injector injector;
    private final Key<T> typeKey;
    
    protected GuiceObjectMapper(final Injector injector, final Class<T> clazz) throws ObjectMappingException {
        super(clazz);
        this.injector = injector;
        this.typeKey = (Key<T>)Key.get((Class)clazz);
    }
    
    @Override
    public boolean canCreateInstances() {
        try {
            this.injector.getProvider((Key)this.typeKey);
            return true;
        }
        catch (final ConfigurationException ex) {
            return false;
        }
    }
    
    @Override
    protected T constructObject() throws ObjectMappingException {
        return (T)this.injector.getInstance((Key)this.typeKey);
    }
}
