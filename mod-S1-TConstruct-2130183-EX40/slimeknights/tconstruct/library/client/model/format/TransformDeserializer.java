// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.model.format;

import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonParseException;
import com.google.gson.JsonObject;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonDeserializer;

public class TransformDeserializer implements JsonDeserializer<ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>>
{
    public static final TransformDeserializer INSTANCE;
    public static final Type TYPE;
    public static String tag;
    
    public ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject obj = json.getAsJsonObject();
        final JsonElement texElem = obj.get(TransformDeserializer.tag);
        if (texElem != null && texElem.isJsonObject()) {
            final ItemCameraTransforms itemCameraTransforms = (ItemCameraTransforms)context.deserialize((JsonElement)texElem.getAsJsonObject(), (Type)ItemCameraTransforms.class);
            return (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)PerspectiveMapWrapper.getTransforms(itemCameraTransforms);
        }
        return (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.of();
    }
    
    static {
        INSTANCE = new TransformDeserializer();
        TYPE = new TypeToken<ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>>() {}.getType();
    }
}
