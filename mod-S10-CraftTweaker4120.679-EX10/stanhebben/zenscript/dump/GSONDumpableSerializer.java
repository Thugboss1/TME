// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.dump;

import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonSerializer;

public class GSONDumpableSerializer implements JsonSerializer<IDumpable>
{
    public static final GSONDumpableSerializer INSTANCE;
    
    public JsonElement serialize(final IDumpable src, final Type typeOfSrc, final JsonSerializationContext context) {
        return src.serialize(context);
    }
    
    static {
        INSTANCE = new GSONDumpableSerializer();
    }
}
