// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.proxy;

import cofh.core.render.entity.RenderArrowCore;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import cofh.redstonearsenal.entity.projectile.EntityArrowFlux;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import cofh.core.render.IModelRegister;
import java.util.ArrayList;

public class ProxyClient extends Proxy
{
    private static ArrayList<IModelRegister> modelList;
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        for (final IModelRegister register : ProxyClient.modelList) {
            register.registerModels();
        }
        this.registerRenderInformation();
    }
    
    @Override
    public void initialize(final FMLInitializationEvent event) {
        super.initialize(event);
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
    }
    
    public void registerRenderInformation() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityArrowFlux.class, manager -> new RenderArrowCore(manager, new ResourceLocation("redstonearsenal", "textures/entity/arrow_flux.png")));
    }
    
    @Override
    public boolean addIModelRegister(final IModelRegister modelRegister) {
        return ProxyClient.modelList.add(modelRegister);
    }
    
    static {
        ProxyClient.modelList = new ArrayList<IModelRegister>();
    }
}
