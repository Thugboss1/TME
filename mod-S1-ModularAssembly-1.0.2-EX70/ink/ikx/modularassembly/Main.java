// 
// Decompiled by Procyon v0.6.0
// 

package ink.ikx.modularassembly;

import net.minecraftforge.fml.common.Loader;
import ink.ikx.modularassembly.core.ModularMachineryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "modularassembly", name = "ModularAssembly", version = "1.0.2", dependencies = "required-after:forge@[14.23.5.2847,);required-after:modularmachinery@[1.11.0,);after:modularcontroller@[1.2.1,)", acceptedMinecraftVersions = "[1.12.2]")
public class Main
{
    public static final String MOD_ID = "modularassembly";
    public static final String MOD_NAME = "ModularAssembly";
    public static final String VERSION = "1.0.2";
    public static final String DEPENDENCIES = "required-after:forge@[14.23.5.2847,);required-after:modularmachinery@[1.11.0,);after:modularcontroller@[1.2.1,)";
    @Mod.Instance
    public static Main instance;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register((Object)ModularMachineryEvent.INSTANCE);
    }
    
    public boolean isMoCLoaded() {
        return Loader.isModLoaded("modularcontroller");
    }
}
