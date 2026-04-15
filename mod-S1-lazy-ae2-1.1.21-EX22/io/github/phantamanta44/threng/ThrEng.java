// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import io.github.phantamanta44.libnine.util.L9CreativeTab;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.threng.item.ThrEngItems;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;
import io.github.phantamanta44.libnine.Virtue;

@Mod(modid = "threng", version = "1.1.21", useMetadata = true, acceptedMinecraftVersions = "[1.12.2]")
public class ThrEng extends Virtue
{
    @Mod.Instance("threng")
    public static ThrEng INSTANCE;
    @SidedProxy(clientSide = "io.github.phantamanta44.threng.client.ClientProxy", serverSide = "io.github.phantamanta44.threng.CommonProxy")
    public static CommonProxy PROXY;
    public static Logger LOGGER;
    
    public ThrEng() {
        super("threng", (CreativeTabs)new L9CreativeTab("threng", () -> new ItemStack((Item)ThrEngItems.MATERIAL)));
    }
    
    @Mod.EventHandler
    public void onPreInit(final FMLPreInitializationEvent event) {
        ThrEng.LOGGER = event.getModLog();
        ThrEng.PROXY.onPreInit(event);
    }
    
    @Mod.EventHandler
    public void onInit(final FMLInitializationEvent event) {
        ThrEng.PROXY.onInit(event);
    }
    
    @Mod.EventHandler
    public void onPostInit(final FMLPostInitializationEvent event) {
        ThrEng.PROXY.onPostInit(event);
    }
}
