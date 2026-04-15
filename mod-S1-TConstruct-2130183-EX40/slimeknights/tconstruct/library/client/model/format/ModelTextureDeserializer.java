// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.model.format;

import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.Map;
import com.google.gson.JsonDeserializer;

public class ModelTextureDeserializer implements JsonDeserializer<Map<String, String>>
{
    public static final ModelTextureDeserializer INSTANCE;
    public static final Type TYPE;
    private static final Gson GSON;
    
    public Map<String, String> deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject obj = json.getAsJsonObject();
        final JsonElement texElem = obj.get("textures");
        if (texElem == null) {
            throw new JsonParseException("Missing textures entry in json");
        }
        return (Map)ModelTextureDeserializer.GSON.fromJson(texElem, ModelTextureDeserializer.TYPE);
    }
    
    static {
        INSTANCE = new ModelTextureDeserializer();
        TYPE = new TypeToken<Map<String, String>>() {}.getType();
        GSON = new Gson();
    }
}
