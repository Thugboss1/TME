// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei;

import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thaumicjei", name = "ThaumicJEI", version = "1.6.0", dependencies = "required-after:jei@[1.12.2-4.15.0.275,);required-after:thaumcraft@[6.1.BETA20,);", clientSideOnly = true, acceptedMinecraftVersions = "[1.12.2]")
public class ThaumicJEI
{
    public static final String MOD_ID = "thaumicjei";
    public static final String MOD_NAME = "ThaumicJEI";
    public static final String VERSION = "1.6.0";
    public static Logger LOGGER;
    @Mod.Instance("thaumicjei")
    public static ThaumicJEI INSTANCE;
    
    @Mod.EventHandler
    public void onPre(final FMLPreInitializationEvent event) {
        ThaumicJEI.LOGGER = event.getModLog();
    }
}
