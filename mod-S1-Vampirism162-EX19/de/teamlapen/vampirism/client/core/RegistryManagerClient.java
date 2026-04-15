// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.core;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.IInitListener;

@SideOnly(Side.CLIENT)
public class RegistryManagerClient implements IInitListener
{
    @Override
    public void onInitStep(final Step step, final FMLStateEvent event) {
        switch (step) {
            case INIT: {
                ModBlocksRender.registerColors();
                ModItemsRender.registerColors();
                break;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onRegisterModels(final ModelRegistryEvent event) {
        ModBlocksRender.register();
        ModItemsRender.register();
        ModEntitiesRender.registerEntityRenderer();
    }
}
