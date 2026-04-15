// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders;

import net.minecraftforge.fluids.FluidRegistry;
import com.verdantartifice.thaumicwonders.common.misc.CreativeTabTW;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import com.verdantartifice.thaumicwonders.proxy.IProxyTW;
import org.apache.logging.log4j.Logger;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thaumicwonders", name = "Thaumic Wonders", version = "1.8.2", dependencies = "required-after:thaumcraft", updateJSON = "https://pastebin.com/raw/7QELk9HJ", acceptedMinecraftVersions = "[1.12.2]")
public class ThaumicWonders
{
    public static final String MODID = "thaumicwonders";
    public static final String NAME = "Thaumic Wonders";
    public static final String VERSION = "1.8.2";
    public static final String DEPENDENCIES = "required-after:thaumcraft";
    public static final String UPDATE_URL = "https://pastebin.com/raw/7QELk9HJ";
    public static final CreativeTabs CREATIVE_TAB;
    public static Logger LOGGER;
    @Mod.Instance("thaumicwonders")
    public static ThaumicWonders INSTANCE;
    @SidedProxy(clientSide = "com.verdantartifice.thaumicwonders.proxy.ClientProxy", serverSide = "com.verdantartifice.thaumicwonders.proxy.ServerProxy")
    public static IProxyTW proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ThaumicWonders.LOGGER = event.getModLog();
        ThaumicWonders.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        ThaumicWonders.proxy.init(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ThaumicWonders.proxy.postInit(event);
    }
    
    static {
        CREATIVE_TAB = new CreativeTabTW(CreativeTabs.getNextID(), "thaumicwonders");
        FluidRegistry.enableUniversalBucket();
    }
}
