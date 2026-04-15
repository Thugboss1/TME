// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections.client;

import pl.asie.foamfix.ProxyClient;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.ResourceLocation;

public class ModelVanillaLoaderInject
{
    public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
        final IModel model = this.loadModel_foamfix_old(modelLocation);
        if (model != null && ProxyClient.bakingStage >= 1) {
            model.getDependencies();
            model.getTextures();
        }
        return model;
    }
    
    public IModel loadModel_foamfix_old(final ResourceLocation modelLocation) throws Exception {
        return null;
    }
}
