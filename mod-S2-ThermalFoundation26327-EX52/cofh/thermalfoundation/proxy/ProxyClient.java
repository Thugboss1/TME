// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.proxy;

import cofh.core.render.entity.RenderEntityAsIcon;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import cofh.thermalfoundation.entity.projectile.EntityBasalzBolt;
import cofh.thermalfoundation.entity.projectile.EntityBlitzBolt;
import cofh.thermalfoundation.entity.projectile.EntityBlizzBolt;
import cofh.thermalfoundation.render.entity.RenderEntityBlizz;
import cofh.thermalfoundation.entity.monster.EntityBlizz;
import cofh.thermalfoundation.render.entity.RenderEntityBlitz;
import cofh.thermalfoundation.entity.monster.EntityBlitz;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import cofh.thermalfoundation.render.entity.RenderEntityBasalz;
import cofh.thermalfoundation.entity.monster.EntityBasalz;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraft.item.Item;
import cofh.thermalfoundation.init.TFItems;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import cofh.core.render.IModelRegister;
import java.util.ArrayList;

public class ProxyClient extends Proxy
{
    private static ArrayList<IModelRegister> modelList;
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        MinecraftForge.EVENT_BUS.register((Object)EventHandlerClient.INSTANCE);
        for (final IModelRegister register : ProxyClient.modelList) {
            register.registerModels();
        }
        this.registerRenderInformation();
    }
    
    @Override
    public void initialize(final FMLInitializationEvent event) {
        super.initialize(event);
        Minecraft.func_71410_x().getItemColors().func_186730_a(TFItems.itemDye::colorMultiplier, new Item[] { (Item)TFItems.itemDye });
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
    }
    
    public void registerRenderInformation() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBasalz.class, RenderEntityBasalz::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBlitz.class, RenderEntityBlitz::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBlizz.class, RenderEntityBlizz::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBlizzBolt.class, manager -> new RenderEntityAsIcon(manager).setIcon("thermalfoundation:items/material/dust_blizz"));
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBlitzBolt.class, manager -> new RenderEntityAsIcon(manager).setIcon("thermalfoundation:items/material/dust_blitz"));
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBasalzBolt.class, manager -> new RenderEntityAsIcon(manager).setIcon("thermalfoundation:items/material/dust_basalz"));
    }
    
    @Override
    public boolean addIModelRegister(final IModelRegister modelRegister) {
        return ProxyClient.modelList.add(modelRegister);
    }
    
    static {
        ProxyClient.modelList = new ArrayList<IModelRegister>();
    }
}
