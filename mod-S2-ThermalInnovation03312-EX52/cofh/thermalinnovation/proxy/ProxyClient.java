// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalinnovation.proxy;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraft.item.Item;
import cofh.thermalinnovation.init.TIItems;
import net.minecraft.client.Minecraft;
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
    }
    
    @Override
    public void initialize(final FMLInitializationEvent event) {
        super.initialize(event);
        Minecraft.func_71410_x().getItemColors().func_186730_a(TIItems.itemDrill::colorMultiplier, new Item[] { (Item)TIItems.itemDrill });
        Minecraft.func_71410_x().getItemColors().func_186730_a(TIItems.itemSaw::colorMultiplier, new Item[] { (Item)TIItems.itemSaw });
        Minecraft.func_71410_x().getItemColors().func_186730_a(TIItems.itemMagnet::colorMultiplier, new Item[] { (Item)TIItems.itemMagnet });
        Minecraft.func_71410_x().getItemColors().func_186730_a(TIItems.itemInjector::colorMultiplier, new Item[] { (Item)TIItems.itemInjector });
        Minecraft.func_71410_x().getItemColors().func_186730_a(TIItems.itemQuiver::colorMultiplier, new Item[] { (Item)TIItems.itemQuiver });
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
    }
    
    @Override
    public boolean addIModelRegister(final IModelRegister modelRegister) {
        return ProxyClient.modelList.add(modelRegister);
    }
    
    static {
        ProxyClient.modelList = new ArrayList<IModelRegister>();
    }
}
