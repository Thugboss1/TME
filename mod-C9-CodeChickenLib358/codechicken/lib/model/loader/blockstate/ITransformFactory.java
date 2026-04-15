// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.loader.blockstate;

import java.util.Map;
import codechicken.lib.render.CCModelState;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.HashMap;
import net.minecraftforge.common.model.IModelState;
import com.google.gson.JsonObject;

public interface ITransformFactory
{
    IModelState getModelState(final JsonObject p0);
    
    public interface IStandardTransformFactory extends ITransformFactory
    {
        default IModelState getModelState(final JsonObject object) {
            final Map<ItemCameraTransforms.TransformType, TRSRTransformation> map = new HashMap<ItemCameraTransforms.TransformType, TRSRTransformation>();
            final TRSRTransformation thirdRh = load(this, object, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, "thirdperson_righthand");
            TRSRTransformation thirdLh = load(this, object, ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, "thirdperson_lefthand");
            if (thirdLh == TRSRTransformation.identity()) {
                thirdLh = thirdRh;
            }
            map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, thirdRh);
            map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, thirdLh);
            final TRSRTransformation firstRh = load(this, object, ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, "firstperson_righthand");
            TRSRTransformation firstLh = load(this, object, ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, "firstperson_lefthand");
            if (firstLh == TRSRTransformation.identity()) {
                firstLh = firstRh;
            }
            map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, firstRh);
            map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, firstLh);
            final TRSRTransformation head = load(this, object, ItemCameraTransforms.TransformType.HEAD, "firstperson_lefthand");
            final TRSRTransformation gui = load(this, object, ItemCameraTransforms.TransformType.GUI, "firstperson_lefthand");
            final TRSRTransformation ground = load(this, object, ItemCameraTransforms.TransformType.GROUND, "firstperson_lefthand");
            final TRSRTransformation fixed = load(this, object, ItemCameraTransforms.TransformType.FIXED, "firstperson_lefthand");
            map.put(ItemCameraTransforms.TransformType.HEAD, head);
            map.put(ItemCameraTransforms.TransformType.GUI, gui);
            map.put(ItemCameraTransforms.TransformType.GROUND, ground);
            map.put(ItemCameraTransforms.TransformType.FIXED, fixed);
            return (IModelState)new CCModelState(map);
        }
        
        TRSRTransformation getTransform(final ItemCameraTransforms.TransformType p0, final JsonObject p1);
        
        default TRSRTransformation load(final IStandardTransformFactory me, final JsonObject object, final ItemCameraTransforms.TransformType type, final String name) {
            if (object.has(name)) {
                return me.getTransform(type, object.getAsJsonObject(name));
            }
            return TRSRTransformation.identity();
        }
    }
}
