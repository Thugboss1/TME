// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.proxy;

import cofh.thermalexpansion.block.storage.TileStrongbox;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import cofh.thermalexpansion.block.storage.TileCache;
import cofh.thermalexpansion.render.entity.RenderEntityMorb;
import cofh.thermalexpansion.entity.projectile.EntityMorb;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import cofh.thermalexpansion.render.entity.RenderEntityFlorb;
import cofh.thermalexpansion.entity.projectile.EntityFlorb;
import cofh.thermalexpansion.plugins.jei.machine.enchanter.EnchanterRecipeCategory;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraft.item.Item;
import cofh.thermalexpansion.init.TEItems;
import net.minecraft.client.Minecraft;
import cofh.thermalexpansion.render.RenderStrongbox;
import cofh.thermalexpansion.render.RenderCache;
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
        RenderCache.initialize();
        RenderStrongbox.initialize();
        Minecraft.func_71410_x().getItemColors().func_186730_a(TEItems.itemCapacitor::colorMultiplier, new Item[] { (Item)TEItems.itemCapacitor });
        Minecraft.func_71410_x().getItemColors().func_186730_a(TEItems.itemReservoir::colorMultiplier, new Item[] { (Item)TEItems.itemReservoir });
        Minecraft.func_71410_x().getItemColors().func_186730_a(TEItems.itemSatchel::colorMultiplier, new Item[] { (Item)TEItems.itemSatchel });
        Minecraft.func_71410_x().getItemColors().func_186730_a(TEItems.itemMorb::colorMultiplier, new Item[] { (Item)TEItems.itemMorb });
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
    }
    
    @Override
    public void onIdRemap() {
        if (Loader.isModLoaded("jei")) {
            Minecraft.func_71410_x().func_152344_a(EnchanterRecipeCategory::refresh);
        }
    }
    
    public void registerRenderInformation() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityFlorb.class, RenderEntityFlorb::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityMorb.class, RenderEntityMorb::new);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCache.class, (TileEntitySpecialRenderer)RenderCache.INSTANCE);
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileStrongbox.class, (TileEntitySpecialRenderer)RenderStrongbox.INSTANCE);
    }
    
    @Override
    public boolean addIModelRegister(final IModelRegister modelRegister) {
        return ProxyClient.modelList.add(modelRegister);
    }
    
    static {
        ProxyClient.modelList = new ArrayList<IModelRegister>();
    }
}
