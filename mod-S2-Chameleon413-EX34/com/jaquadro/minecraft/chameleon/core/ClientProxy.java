// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.core;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.registry.IRegistry;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import com.jaquadro.minecraft.chameleon.resources.ModelRegistry;
import com.jaquadro.minecraft.chameleon.resources.IconRegistry;
import com.jaquadro.minecraft.chameleon.Chameleon;

public class ClientProxy extends CommonProxy
{
    @Override
    public void preInitSidedResources() {
        Chameleon.instance.iconRegistry = new IconRegistry();
        Chameleon.instance.modelRegistry = new ModelRegistry();
    }
    
    @Override
    public void initSidedResources() {
    }
    
    @SubscribeEvent
    public void onPreTextureStitch(final TextureStitchEvent.Pre event) {
        Chameleon.instance.iconRegistry.loadIcons(event.getMap());
    }
    
    @SubscribeEvent
    public void onModelBakeEvent(final ModelBakeEvent event) {
        Chameleon.instance.modelRegistry.loadModels((IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry());
    }
}
