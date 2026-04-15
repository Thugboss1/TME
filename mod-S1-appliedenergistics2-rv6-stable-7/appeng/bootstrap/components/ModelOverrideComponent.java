// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.client.model.IModel;
import java.util.Set;
import net.minecraft.util.registry.IRegistry;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import com.google.common.collect.Sets;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.relauncher.Side;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.function.BiFunction;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

public class ModelOverrideComponent implements IPreInitComponent
{
    private static final ModelResourceLocation MODEL_MISSING;
    private final Map<String, BiFunction<ModelResourceLocation, IBakedModel, IBakedModel>> customizer;
    
    public ModelOverrideComponent() {
        this.customizer = new HashMap<String, BiFunction<ModelResourceLocation, IBakedModel, IBakedModel>>();
    }
    
    public void addOverride(final String resourcePath, final BiFunction<ModelResourceLocation, IBakedModel, IBakedModel> customizer) {
        this.customizer.put(resourcePath, customizer);
    }
    
    @Override
    public void preInitialize(final Side side) {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onModelBakeEvent(final ModelBakeEvent event) {
        final IRegistry<ModelResourceLocation, IBakedModel> modelRegistry = (IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
        final Set<ModelResourceLocation> keys = Sets.newHashSet((Iterable)modelRegistry.func_148742_b());
        final IModel missingModel = ModelLoaderRegistry.getMissingModel();
        for (final ModelResourceLocation location : keys) {
            if (!location.func_110624_b().equals("appliedenergistics2")) {
                continue;
            }
            final IBakedModel orgModel = (IBakedModel)modelRegistry.func_82594_a((Object)location);
            if (orgModel == missingModel) {
                continue;
            }
            final BiFunction<ModelResourceLocation, IBakedModel, IBakedModel> customizer = this.customizer.get(location.func_110623_a());
            if (customizer == null) {
                continue;
            }
            final IBakedModel newModel = customizer.apply(location, orgModel);
            if (newModel == orgModel) {
                continue;
            }
            modelRegistry.func_82595_a((Object)location, (Object)newModel);
        }
    }
    
    static {
        MODEL_MISSING = new ModelResourceLocation("builtin/missing", "missing");
    }
}
