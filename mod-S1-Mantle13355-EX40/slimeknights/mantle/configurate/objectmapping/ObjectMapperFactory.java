// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.objectmapping;

public interface ObjectMapperFactory
{
     <T> ObjectMapper<T> getMapper(final Class<T> p0) throws ObjectMappingException;
}
