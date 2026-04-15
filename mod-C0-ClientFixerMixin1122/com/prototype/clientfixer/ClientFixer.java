// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.clientfixer;

import com.prototype.clientfixer.handler.EventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "clientfixermixin", name = "ClientFixerMixin", version = "1.0", clientSideOnly = true)
public class ClientFixer
{
    public static final String MOD_ID = "clientfixermixin";
    public static final String MOD_NAME = "ClientFixerMixin";
    public static final String MOD_VERSION = "1.0";
    public static int max;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        event.getModLog().info("Initialization Client Fixer Mixin Mod");
        final Configuration configuration = new Configuration(new File(event.getModConfigurationDirectory(), "client-fixer-mixin.cfg"));
        configuration.load();
        ClientFixer.max = configuration.getInt("max-packet-size", "general", 2097152, 0, Integer.MAX_VALUE, "Max packet size for read");
        final boolean disableRecipeBook = configuration.getBoolean("disable-recipe-book", "general", true, "Disable recipe book");
        if (disableRecipeBook) {
            MinecraftForge.EVENT_BUS.register((Object)new EventHandler());
        }
        if (configuration.hasChanged()) {
            configuration.save();
        }
    }
    
    static {
        ClientFixer.max = 2097152;
    }
}
