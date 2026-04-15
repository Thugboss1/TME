// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client;

import java.util.LinkedList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.util.registry.IRegistry;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;

public class ModelUtil
{
    private static List<Pair<ModelResourceLocation, IBakedModel>> registerModels;
    private static List<IModelBakeCallback> modelBakeCallbacks;
    
    public static void registerCallback(final IModelBakeCallback callback) {
        ModelUtil.modelBakeCallbacks.add(callback);
    }
    
    public static void register(final ModelResourceLocation location, final IBakedModel model) {
        ModelUtil.registerModels.add((Pair<ModelResourceLocation, IBakedModel>)Pair.of((Object)location, (Object)model));
    }
    
    @SubscribeEvent
    public void onModelBake(final ModelBakeEvent event) {
        for (final Pair<ModelResourceLocation, IBakedModel> pair : ModelUtil.registerModels) {
            event.getModelRegistry().func_82595_a(pair.getKey(), pair.getValue());
        }
        for (final IModelBakeCallback callback : ModelUtil.modelBakeCallbacks) {
            callback.onModelBake((IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry());
        }
    }
    
    static {
        ModelUtil.registerModels = new LinkedList<Pair<ModelResourceLocation, IBakedModel>>();
        ModelUtil.modelBakeCallbacks = new LinkedList<IModelBakeCallback>();
    }
    
    public interface IModelBakeCallback
    {
        void onModelBake(final IRegistry<ModelResourceLocation, IBakedModel> p0);
    }
}
