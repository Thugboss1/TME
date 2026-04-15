// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import java.util.Iterator;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.client.model.IModel;
import java.util.Map;
import net.minecraftforge.client.model.ICustomModelLoader;

public class BuiltInModelLoader implements ICustomModelLoader
{
    private final Map<String, IModel> builtInModels;
    
    public BuiltInModelLoader(final Map<String, IModel> builtInModels) {
        this.builtInModels = (Map<String, IModel>)ImmutableMap.copyOf((Map)builtInModels);
    }
    
    public boolean accepts(final ResourceLocation modelLocation) {
        return modelLocation.func_110624_b().equals("appliedenergistics2") && this.builtInModels.containsKey(modelLocation.func_110623_a());
    }
    
    public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
        return this.builtInModels.get(modelLocation.func_110623_a());
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        for (final IModel model : this.builtInModels.values()) {
            if (model instanceof IResourceManagerReloadListener) {
                ((IResourceManagerReloadListener)model).func_110549_a(resourceManager);
            }
        }
    }
}
