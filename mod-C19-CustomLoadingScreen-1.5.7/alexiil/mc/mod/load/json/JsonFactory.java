// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import net.minecraft.util.ResourceLocation;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonArray;
import java.lang.reflect.Type;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.baked.BakedFactory;

public abstract class JsonFactory extends JsonConfigurable<JsonFactory, BakedFactory>
{
    public final JsonRenderingPart[] toCreate;
    
    public JsonFactory(final JsonRenderingPart[] toCreate) {
        this.toCreate = toCreate;
    }
    
    public JsonFactory(final JsonFactory parent, final JsonObject obj, final JsonDeserializationContext context) {
        final JsonElement elem = obj.get("to_create");
        JsonRenderingPart[] arr;
        if (elem instanceof JsonObject) {
            arr = new JsonRenderingPart[] { (JsonRenderingPart)context.deserialize(elem, (Type)JsonRenderingPart.class) };
        }
        else {
            if (!(elem instanceof JsonArray)) {
                throw new JsonSyntaxException("Expected to_create as an object or an array, got " + elem + "!");
            }
            final JsonArray jArray = (JsonArray)elem;
            arr = new JsonRenderingPart[jArray.size()];
            for (int i = 0; i < arr.length; ++i) {
                arr[i] = (JsonRenderingPart)context.deserialize(jArray.get(i), (Type)JsonRenderingPart.class);
            }
        }
        this.toCreate = JsonConfigurable.consolidateArray((JsonRenderingPart[])((parent == null) ? null : parent.toCreate), arr);
    }
    
    @Override
    public void setLocation(ResourceLocation location) {
        super.setLocation(location);
        location = this.resourceLocation;
        for (final JsonRenderingPart part : this.toCreate) {
            part.setLocation(location);
        }
    }
}
