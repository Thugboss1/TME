// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.objectmapping.serialize;

import slimeknights.mantle.configurate.objectmapping.ObjectMappingException;
import slimeknights.mantle.configurate.ConfigurationNode;
import com.google.common.reflect.TypeToken;

public interface TypeSerializer<T>
{
    T deserialize(final TypeToken<?> p0, final ConfigurationNode p1) throws ObjectMappingException;
    
    void serialize(final TypeToken<?> p0, final T p1, final ConfigurationNode p2) throws ObjectMappingException;
}
