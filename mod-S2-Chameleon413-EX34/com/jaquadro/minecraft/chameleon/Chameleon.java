// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon;

import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import com.jaquadro.minecraft.chameleon.core.CommonProxy;
import com.jaquadro.minecraft.chameleon.resources.ModelRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.jaquadro.minecraft.chameleon.resources.IconRegistry;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "chameleon", name = "Chameleon", version = "1.12-4.1.3", dependencies = "required-after:forge@[14.21.0.2362,);", acceptedMinecraftVersions = "[1.12,1.13)")
public class Chameleon
{
    public static final String MOD_ID = "chameleon";
    public static final String MOD_NAME = "Chameleon";
    public static final String MOD_VERSION = "1.12-4.1.3";
    public static final String SOURCE_PATH = "com.jaquadro.minecraft.chameleon.";
    public static Logger log;
    @SideOnly(Side.CLIENT)
    public IconRegistry iconRegistry;
    @SideOnly(Side.CLIENT)
    public ModelRegistry modelRegistry;
    @Mod.Instance("chameleon")
    public static Chameleon instance;
    @SidedProxy(clientSide = "com.jaquadro.minecraft.chameleon.core.ClientProxy", serverSide = "com.jaquadro.minecraft.chameleon.core.CommonProxy")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        Chameleon.log = event.getModLog();
        MinecraftForge.EVENT_BUS.register((Object)Chameleon.proxy);
        Chameleon.proxy.preInitSidedResources();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        Chameleon.proxy.initSidedResources();
    }
}
