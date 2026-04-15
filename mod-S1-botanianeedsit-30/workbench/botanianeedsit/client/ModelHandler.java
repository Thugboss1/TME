// 
// Decompiled by Procyon v0.6.0
// 

package workbench.botanianeedsit.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botanianeedsit", value = { Side.CLIENT })
public class ModelHandler
{
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent event) {
        Item.field_150901_e.forEach(item -> {
            if (item instanceof IModelRegister) {
                ((IModelRegister)item).registerModels();
            }
            return;
        });
        Block.field_149771_c.forEach(block -> {
            if (block instanceof IModelRegister) {
                ((IModelRegister)block).registerModels();
            }
        });
    }
    
    public interface IModelRegister
    {
        void registerModels();
    }
}
