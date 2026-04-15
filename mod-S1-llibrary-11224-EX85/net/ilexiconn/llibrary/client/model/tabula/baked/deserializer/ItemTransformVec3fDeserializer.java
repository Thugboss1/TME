// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tabula.baked.deserializer;

import com.google.gson.JsonArray;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonParseException;
import com.google.gson.JsonObject;
import net.minecraft.util.math.MathHelper;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import org.lwjgl.util.vector.Vector3f;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import com.google.gson.JsonDeserializer;

@SideOnly(Side.CLIENT)
public class ItemTransformVec3fDeserializer implements JsonDeserializer<ItemTransformVec3f>
{
    private static final Vector3f ROTATION_DEFAULT;
    private static final Vector3f TRANSLATION_DEFAULT;
    private static final Vector3f SCALE_DEFAULT;
    
    public ItemTransformVec3f deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = element.getAsJsonObject();
        final Vector3f rotation = this.parseVector3f(object, "rotation", ItemTransformVec3fDeserializer.ROTATION_DEFAULT);
        final Vector3f translation = this.parseVector3f(object, "translation", ItemTransformVec3fDeserializer.TRANSLATION_DEFAULT);
        translation.scale(0.0625f);
        translation.x = MathHelper.func_76131_a(translation.x, -5.0f, 5.0f);
        translation.y = MathHelper.func_76131_a(translation.y, -5.0f, 5.0f);
        translation.z = MathHelper.func_76131_a(translation.z, -5.0f, 5.0f);
        final Vector3f scale = this.parseVector3f(object, "scale", ItemTransformVec3fDeserializer.SCALE_DEFAULT);
        scale.x = MathHelper.func_76131_a(scale.x, -4.0f, 4.0f);
        scale.y = MathHelper.func_76131_a(scale.y, -4.0f, 4.0f);
        scale.z = MathHelper.func_76131_a(scale.z, -4.0f, 4.0f);
        return new ItemTransformVec3f(rotation, translation, scale);
    }
    
    private Vector3f parseVector3f(final JsonObject object, final String key, final Vector3f defaultValue) {
        if (!object.has(key)) {
            return defaultValue;
        }
        final JsonArray jsonarray = JsonUtils.func_151214_t(object, key);
        if (jsonarray.size() != 3) {
            throw new JsonParseException("Expected 3 " + key + " values, found: " + jsonarray.size());
        }
        final float[] xyz = new float[3];
        for (int i = 0; i < xyz.length; ++i) {
            xyz[i] = JsonUtils.func_151220_d(jsonarray.get(i), key + "[" + i + "]");
        }
        return new Vector3f(xyz[0], xyz[1], xyz[2]);
    }
    
    static {
        ROTATION_DEFAULT = new Vector3f(0.0f, 0.0f, 0.0f);
        TRANSLATION_DEFAULT = new Vector3f(0.0f, 0.0f, 0.0f);
        SCALE_DEFAULT = new Vector3f(1.0f, 1.0f, 1.0f);
    }
}
