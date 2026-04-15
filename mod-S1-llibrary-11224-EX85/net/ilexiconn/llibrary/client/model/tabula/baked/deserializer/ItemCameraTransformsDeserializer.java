// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tabula.baked.deserializer;

import com.google.gson.JsonParseException;
import com.google.gson.JsonObject;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.gson.JsonDeserializer;

@SideOnly(Side.CLIENT)
public class ItemCameraTransformsDeserializer implements JsonDeserializer<ItemCameraTransforms>
{
    public ItemCameraTransforms deserialize(final JsonElement element, final Type type, final JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = element.getAsJsonObject();
        final ItemTransformVec3f thirdperson_righthand = this.getTransform(context, object, "thirdperson_righthand");
        ItemTransformVec3f thirdperson_lefthand = this.getTransform(context, object, "thirdperson_lefthand");
        if (thirdperson_lefthand == ItemTransformVec3f.field_178366_a) {
            thirdperson_lefthand = thirdperson_righthand;
        }
        final ItemTransformVec3f firstperson_righthand = this.getTransform(context, object, "firstperson_righthand");
        ItemTransformVec3f firstperson_lefthand = this.getTransform(context, object, "firstperson_lefthand");
        if (firstperson_lefthand == ItemTransformVec3f.field_178366_a) {
            firstperson_lefthand = firstperson_righthand;
        }
        final ItemTransformVec3f head = this.getTransform(context, object, "head");
        final ItemTransformVec3f gui = this.getTransform(context, object, "gui");
        final ItemTransformVec3f ground = this.getTransform(context, object, "ground");
        final ItemTransformVec3f fixed = this.getTransform(context, object, "fixed");
        return new ItemCameraTransforms(thirdperson_lefthand, thirdperson_righthand, firstperson_lefthand, firstperson_righthand, head, gui, ground, fixed);
    }
    
    private ItemTransformVec3f getTransform(final JsonDeserializationContext context, final JsonObject object, final String key) {
        return (ItemTransformVec3f)(object.has(key) ? context.deserialize(object.get(key), (Type)ItemTransformVec3f.class) : ItemTransformVec3f.field_178366_a);
    }
}
