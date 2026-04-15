// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.fml.common.event.FMLModDisabledEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "worldeditcuife2", name = "WorldEdit CUI Forge Edition 2", version = "2.1.2-mf-1.12-14.21.1.2387", clientSideOnly = true, canBeDeactivated = true, updateJSON = "https://raw.githubusercontent.com/hexosse/WorldEditCUI-Forge-Edition-2/master/update.json")
public class WorldEditCuiFe2
{
    public static final String MOD_ID = "worldeditcuife2";
    public static final String MOD_NAME = "WorldEdit CUI Forge Edition 2";
    public static final String MOD_VERSION = "2.1.2-mf-1.12-14.21.1.2387";
    public static final String COMMON_PROXY = "com.github.hexomod.worldeditcuife2.CommonProxy";
    public static final String CLIENT_PROXY = "com.github.hexomod.worldeditcuife2.ClientProxy";
    @SidedProxy(clientSide = "com.github.hexomod.worldeditcuife2.ClientProxy", serverSide = "com.github.hexomod.worldeditcuife2.CommonProxy")
    public static CommonProxy proxy;
    @Mod.Instance("worldeditcuife2")
    public static WorldEditCuiFe2 instance;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        cB.d("Init : WorldEdit CUI Forge Edition 2-2.1.2-mf-1.12-14.21.1.2387");
        cB.d("Using : " + w.b() + "-" + w.c());
        cB.d("Using : " + D.a() + "-" + D.b());
        cB.d("Using : " + bc.a() + "-" + bc.c());
        cB.d("Using : " + bq.b() + "-" + bq.c());
        WorldEditCuiFe2.instance = this;
        WorldEditCuiFe2.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        WorldEditCuiFe2.proxy.init(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        WorldEditCuiFe2.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void onModDisabled(final FMLModDisabledEvent event) {
        b.l = false;
    }
    
    static {
        WorldEditCuiFe2.instance = null;
    }
}
