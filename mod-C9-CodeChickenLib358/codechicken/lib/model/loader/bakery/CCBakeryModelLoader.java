// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.loader.bakery;

import net.minecraftforge.client.model.IModel;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ICustomModelLoader;

public class CCBakeryModelLoader implements ICustomModelLoader
{
    public static final CCBakeryModelLoader INSTANCE;
    
    public void func_110549_a(final IResourceManager resourceManager) {
    }
    
    public boolean accepts(final ResourceLocation modelLocation) {
        final String path = modelLocation.func_110623_a();
        return modelLocation.func_110624_b().equals("ccl") && (path.equals("bakery") || path.equals("models/block/bakery") || path.equals("models/item/bakery"));
    }
    
    public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
        return (IModel)BakeryModel.INSTANCE;
    }
    
    static {
        INSTANCE = new CCBakeryModelLoader();
    }
}
