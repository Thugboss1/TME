// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.model;

import net.minecraft.client.resources.IResourceManager;
import java.util.Iterator;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.ResourceLocation;
import java.util.ArrayList;
import net.minecraftforge.client.model.ICustomModelLoader;

public class TAModelLoader implements ICustomModelLoader
{
    private ArrayList<ICustomModelLoader> loaders;
    
    public TAModelLoader() {
        this.loaders = new ArrayList<ICustomModelLoader>();
    }
    
    public void registerLoader(final ICustomModelLoader loader) {
        this.loaders.add(loader);
    }
    
    public boolean accepts(final ResourceLocation modelLocation) {
        return modelLocation.func_110624_b().equals("ta_special");
    }
    
    public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
        for (final ICustomModelLoader loader : this.loaders) {
            if (loader.accepts(modelLocation)) {
                return loader.loadModel(modelLocation);
            }
        }
        throw new Exception("Model had the ta_special namespace, but no loaders were able to load it: " + modelLocation.toString());
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        for (final ICustomModelLoader loader : this.loaders) {
            loader.func_110549_a(resourceManager);
        }
    }
}
