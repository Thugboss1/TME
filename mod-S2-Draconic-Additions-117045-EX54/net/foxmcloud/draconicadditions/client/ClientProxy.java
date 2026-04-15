// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client;

import net.foxmcloud.draconicadditions.client.keybinding.KeyBindings;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.foxmcloud.draconicadditions.client.render.entity.RenderChaosHeart;
import net.foxmcloud.draconicadditions.entity.EntityChaosHeart;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.foxmcloud.draconicadditions.client.render.entity.RenderPlug;
import net.foxmcloud.draconicadditions.entity.EntityPlug;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import codechicken.lib.util.ResourceUtils;
import net.foxmcloud.draconicadditions.utils.DATextures;
import codechicken.lib.texture.TextureUtils;
import net.foxmcloud.draconicadditions.client.model.DAArmorModelHelper;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.foxmcloud.draconicadditions.client.keybinding.KeyInputHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.foxmcloud.draconicadditions.CommonProxy;

public class ClientProxy extends CommonProxy
{
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        MinecraftForge.EVENT_BUS.register((Object)new KeyInputHandler());
        OBJLoader.INSTANCE.addDomain("draconicadditions");
        TextureUtils.addIconRegister((TextureUtils.IIconRegister)new DAArmorModelHelper());
        TextureUtils.addIconRegister((TextureUtils.IIconRegister)new DATextures());
        ResourceUtils.registerReloadListener((IResourceManagerReloadListener)new DATextures());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityPlug.class, RenderPlug::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityChaosHeart.class, RenderChaosHeart::new);
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
        KeyBindings.init();
    }
}
