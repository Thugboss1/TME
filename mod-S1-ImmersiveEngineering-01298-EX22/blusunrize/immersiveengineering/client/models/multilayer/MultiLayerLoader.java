// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models.multilayer;

import net.minecraftforge.client.model.IModel;
import javax.annotation.Nonnull;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ICustomModelLoader;

public class MultiLayerLoader implements ICustomModelLoader
{
    private static final ResourceLocation LOCATION;
    
    public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
    }
    
    public boolean accepts(@Nonnull final ResourceLocation modelLocation) {
        return MultiLayerLoader.LOCATION.equals((Object)modelLocation);
    }
    
    @Nonnull
    public IModel loadModel(@Nonnull final ResourceLocation modelLocation) throws Exception {
        return (IModel)MultiLayerModel.INSTANCE;
    }
    
    static {
        LOCATION = new ResourceLocation("immersiveengineering", "models/block/multilayer");
    }
}
