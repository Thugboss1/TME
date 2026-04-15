// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.model.format;

import com.google.common.reflect.TypeToken;
import com.google.gson.JsonParseException;
import java.util.Iterator;
import java.util.Map;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonDeserializer;

public class PredicateDeserializer implements JsonDeserializer<ImmutableMap<ResourceLocation, Float>>
{
    public static final PredicateDeserializer INSTANCE;
    public static final Type TYPE;
    
    public ImmutableMap<ResourceLocation, Float> deserialize(final JsonElement json, final Type type, final JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        final ImmutableMap.Builder<ResourceLocation, Float> builder = (ImmutableMap.Builder<ResourceLocation, Float>)ImmutableMap.builder();
        for (final Map.Entry<String, JsonElement> entry : json.getAsJsonObject().getAsJsonObject("predicate").entrySet()) {
            builder.put((Object)new ResourceLocation((String)entry.getKey()), (Object)entry.getValue().getAsFloat());
        }
        return (ImmutableMap<ResourceLocation, Float>)builder.build();
    }
    
    static {
        INSTANCE = new PredicateDeserializer();
        TYPE = new TypeToken<ImmutableMap<ResourceLocation, Float>>() {}.getType();
    }
}
