// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.serial;

import alexiil.mc.mod.load.json.subtypes.JsonRenderPanorama;
import alexiil.mc.mod.load.json.subtypes.JsonRenderSlideshow;
import alexiil.mc.mod.load.json.subtypes.JsonRenderImage;
import alexiil.mc.mod.load.json.subtypes.JsonRenderText;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import com.google.gson.JsonObject;
import alexiil.mc.mod.load.json.ConfigManager;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import alexiil.mc.mod.load.json.JsonRender;

public enum ImageDeserialiser implements IThrowingDeserialiser<JsonRender>
{
    INSTANCE;
    
    private static final JsonPrimitive BUILTIN_TEXT;
    private static final JsonPrimitive BUILTIN_IMAGE;
    private static final JsonPrimitive BUILTIN_SLIDESHOW;
    private static final JsonPrimitive BUILTIN_PANORAMA;
    
    @Override
    public JsonRender deserialize0(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws InvalidExpressionException {
        if (json.isJsonObject()) {
            final JsonObject obj = json.getAsJsonObject();
            if (obj.has("parent")) {
                final JsonRender render = deserialise0(context, obj);
                render.setSource((JsonElement)obj);
                return render;
            }
            throw new JsonSyntaxException("Expected either a builtin parent, or a known existing parent!");
        }
        else {
            if (!json.isJsonPrimitive()) {
                throw new JsonSyntaxException("Expected an object or a string, found " + json);
            }
            final JsonPrimitive prim = json.getAsJsonPrimitive();
            if (prim.isString()) {
                return ConfigManager.getAsImage(prim.getAsString());
            }
            throw new JsonSyntaxException("Expected an object or a string, found " + prim);
        }
    }
    
    private static JsonRender deserialise0(final JsonDeserializationContext context, final JsonObject obj) {
        final JsonElement pe = obj.get("parent");
        if (ImageDeserialiser.BUILTIN_TEXT.equals((Object)pe)) {
            return new JsonRenderText(null, obj, context);
        }
        if (ImageDeserialiser.BUILTIN_IMAGE.equals((Object)pe)) {
            return new JsonRenderImage(null, obj, context);
        }
        if (ImageDeserialiser.BUILTIN_SLIDESHOW.equals((Object)pe)) {
            return new JsonRenderSlideshow(null, obj, context);
        }
        if (ImageDeserialiser.BUILTIN_PANORAMA.equals((Object)pe)) {
            return new JsonRenderPanorama(null, obj, context);
        }
        final JsonRender parent = (JsonRender)context.deserialize(pe, (Type)JsonRender.class);
        if (parent instanceof JsonRenderText) {
            return new JsonRenderText((JsonRenderText)parent, obj, context);
        }
        if (parent instanceof JsonRenderSlideshow) {
            return new JsonRenderSlideshow((JsonRenderSlideshow)parent, obj, context);
        }
        if (parent instanceof JsonRenderImage) {
            return new JsonRenderImage((JsonRenderImage)parent, obj, context);
        }
        if (parent instanceof JsonRenderPanorama) {
            return new JsonRenderPanorama((JsonRenderPanorama)parent, obj, context);
        }
        throw new IllegalStateException("Unknown JsonRender " + parent.getClass());
    }
    
    static {
        BUILTIN_TEXT = new JsonPrimitive("builtin/text");
        BUILTIN_IMAGE = new JsonPrimitive("builtin/image");
        BUILTIN_SLIDESHOW = new JsonPrimitive("builtin/slideshow");
        BUILTIN_PANORAMA = new JsonPrimitive("builtin/panorama");
    }
}
