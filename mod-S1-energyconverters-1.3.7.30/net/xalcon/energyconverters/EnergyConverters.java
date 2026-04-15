// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters;

import org.apache.logging.log4j.LogManager;
import net.xalcon.energyconverters.common.init.ModTileEntities;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "energyconverters", version = "1.3.7.30", acceptedMinecraftVersions = "*")
public class EnergyConverters
{
    public static final String MOD_ID = "energyconverters";
    public static final String VERSION = "1.3.7.30";
    public static Logger Log;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ModTileEntities.init();
    }
    
    static {
        EnergyConverters.Log = LogManager.getLogger("energyconverters");
    }
}
