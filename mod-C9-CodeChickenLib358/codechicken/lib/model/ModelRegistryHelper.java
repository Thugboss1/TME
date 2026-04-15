// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model;

import java.util.LinkedList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.util.registry.IRegistry;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.model.ModelLoader;
import codechicken.lib.render.item.IItemRenderer;
import net.minecraft.item.Item;
import org.apache.commons.lang3.tuple.ImmutablePair;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;

public class ModelRegistryHelper
{
    private static List<Pair<ModelResourceLocation, IBakedModel>> registerModels;
    private static List<IModelBakeCallbackPre> modelBakePreCallbacks;
    private static List<IModelBakeCallback> modelBakeCallbacks;
    
    public static void registerPreBakeCallback(final IModelBakeCallbackPre callback) {
        ModelRegistryHelper.modelBakePreCallbacks.add(callback);
    }
    
    public static void registerCallback(final IModelBakeCallback callback) {
        ModelRegistryHelper.modelBakeCallbacks.add(callback);
    }
    
    public static void register(final ModelResourceLocation location, final IBakedModel model) {
        ModelRegistryHelper.registerModels.add((Pair<ModelResourceLocation, IBakedModel>)new ImmutablePair((Object)location, (Object)model));
    }
    
    public static void registerItemRenderer(final Item item, final IItemRenderer renderer) {
        final ModelResourceLocation modelLoc = new ModelResourceLocation(item.getRegistryName(), "inventory");
        register(modelLoc, (IBakedModel)renderer);
        ModelLoader.setCustomMeshDefinition(item, stack -> modelLoc);
    }
    
    @SubscribeEvent
    public void onModelBake(final ModelBakeEvent event) {
        for (final IModelBakeCallbackPre callback : ModelRegistryHelper.modelBakePreCallbacks) {
            callback.onModelBakePre((IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry());
        }
        for (final Pair<ModelResourceLocation, IBakedModel> pair : ModelRegistryHelper.registerModels) {
            event.getModelRegistry().func_82595_a(pair.getKey(), pair.getValue());
        }
        for (final IModelBakeCallback callback2 : ModelRegistryHelper.modelBakeCallbacks) {
            callback2.onModelBake((IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry());
        }
    }
    
    static {
        ModelRegistryHelper.registerModels = new LinkedList<Pair<ModelResourceLocation, IBakedModel>>();
        ModelRegistryHelper.modelBakePreCallbacks = new LinkedList<IModelBakeCallbackPre>();
        ModelRegistryHelper.modelBakeCallbacks = new LinkedList<IModelBakeCallback>();
    }
    
    public interface IModelBakeCallback
    {
        void onModelBake(final IRegistry<ModelResourceLocation, IBakedModel> p0);
    }
    
    public interface IModelBakeCallbackPre
    {
        void onModelBakePre(final IRegistry<ModelResourceLocation, IBakedModel> p0);
    }
}
