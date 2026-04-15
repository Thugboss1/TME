// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.dump;

import com.google.gson.JsonNull;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;

public interface IDumpable
{
    default JsonElement serialize(final JsonSerializationContext context) {
        return (JsonElement)JsonNull.INSTANCE;
    }
}
