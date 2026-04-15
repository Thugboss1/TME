// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.objectmapping;

import com.google.common.reflect.TypeToken;

public class InvalidTypeException extends ObjectMappingException
{
    public InvalidTypeException(final TypeToken<?> received) {
        super("Invalid type presented to serializer: " + received);
    }
}
