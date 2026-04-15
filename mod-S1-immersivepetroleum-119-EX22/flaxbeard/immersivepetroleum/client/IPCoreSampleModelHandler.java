// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import flaxbeard.immersivepetroleum.client.model.ModelCoresampleExtended;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.client.event.ModelBakeEvent;

public class IPCoreSampleModelHandler
{
    public static IPCoreSampleModelHandler instance;
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onModelBakeEvent(final ModelBakeEvent event) {
        final ModelResourceLocation mLoc = new ModelResourceLocation(new ResourceLocation("immersiveengineering", IEContent.itemCoresample.itemName), "inventory");
        event.getModelRegistry().func_82595_a((Object)mLoc, (Object)new ModelCoresampleExtended());
    }
    
    static {
        IPCoreSampleModelHandler.instance = new IPCoreSampleModelHandler();
    }
}
