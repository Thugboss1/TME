// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.proxy;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.model.IBakedModel;
import forestry.core.models.ModelEntry;
import forestry.lepidopterology.render.ModelButterflyItem;
import forestry.core.models.ModelManager;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import forestry.lepidopterology.render.RenderButterflyEntity;
import forestry.lepidopterology.entities.EntityButterfly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyLepidopterologyClient extends ProxyLepidopterology
{
    @Override
    public void preInitializeRendering() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityButterfly.class, (IRenderFactory)new RenderButterflyEntity.Factory());
        final ModelManager modelManager = ModelManager.getInstance();
        final ModelResourceLocation butterflyGE = modelManager.getModelLocation("butterflyGE");
        final ModelEntry modelEntry = new ModelEntry(butterflyGE, (IBakedModel)new ModelButterflyItem());
        modelManager.registerCustomModel(modelEntry);
    }
}
