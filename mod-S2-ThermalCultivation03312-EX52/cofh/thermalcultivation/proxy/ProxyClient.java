// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.proxy;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraft.item.Item;
import cofh.thermalcultivation.init.TCItems;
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
        Minecraft.func_71410_x().getItemColors().func_186730_a(TCItems.itemWateringCan::colorMultiplier, new Item[] { (Item)TCItems.itemWateringCan });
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
