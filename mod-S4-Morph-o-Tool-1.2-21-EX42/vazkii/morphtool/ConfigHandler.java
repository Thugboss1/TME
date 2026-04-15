// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import java.util.HashMap;
import net.minecraftforge.common.config.Property;
import java.util.Arrays;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import java.io.File;
import java.util.Map;
import java.util.List;
import net.minecraftforge.common.config.Configuration;

public class ConfigHandler
{
    public static Configuration config;
    public static boolean allItems;
    public static boolean invertHandShift;
    public static List<String> whitelistedItems;
    public static List<String> whitelistedNames;
    public static List<String> blacklistedMods;
    public static Map<String, String> aliases;
    
    public static void init(final File configFile) {
        (ConfigHandler.config = new Configuration(configFile)).load();
        load();
        MinecraftForge.EVENT_BUS.register((Object)new ChangeListener());
    }
    
    public static void load() {
        ConfigHandler.allItems = loadPropBool("Allow all items to be added", false);
        ConfigHandler.invertHandShift = loadPropBool("Morph in the offhand instead of mainhand", false);
        ConfigHandler.whitelistedItems = loadPropStringList("Whitelisted Items", "botania:twigwand", "appliedenergistics2:network_tool", "immersiveengineering:tool", "buildersguides:mallet", "environmentaltech:tool_multiblock_assembler", "bloodmagic:ritual_reader", "draconicevolution:crystal_binder", "crossroads:omnimeter");
        ConfigHandler.whitelistedNames = loadPropStringList("Whitelisted Names", "wrench", "screwdriver", "hammer", "rotator", "configurator", "crowbar");
        ConfigHandler.blacklistedMods = loadPropStringList("Blacklisted Mods", "tconstruct", "intangible");
        ConfigHandler.aliases.clear();
        final List<String> aliasesList = loadPropStringList("Mod Aliases", "nautralpledge=botania", "thermalexpansion=thermalfoundation", "thermaldynamics=thermalfoundation", "thermalcultivation=thermalfoundation", "redstonearsenal=thermalfoundation", "rftoolsdim=rftools", "rftoolspower=rftools", "rftoolscontrol=rftools", "ae2stuff=appliedenergistics2", "animus=bloodmagic", "integrateddynamics=integratedtunnels", "mekanismgenerators=mekanism", "mekanismtools=mekanism", "deepresonance=rftools", "xnet=rftools", "buildcrafttransport=buildcraft", "buildcraftfactory=buildcraft", "buildcraftsilicon=buildcraft");
        for (final String s : aliasesList) {
            if (s.matches(".+?=.+")) {
                final String[] tokens = s.toLowerCase().split("=");
                ConfigHandler.aliases.put(tokens[0], tokens[1]);
            }
        }
        if (ConfigHandler.config.hasChanged()) {
            ConfigHandler.config.save();
        }
    }
    
    public static List<String> loadPropStringList(final String propName, final String... default_) {
        final Property prop = ConfigHandler.config.get("general", propName, default_);
        return Arrays.asList(prop.getStringList());
    }
    
    public static boolean loadPropBool(final String propName, final boolean default_) {
        final Property prop = ConfigHandler.config.get("general", propName, default_);
        return prop.getBoolean(default_);
    }
    
    static {
        ConfigHandler.aliases = new HashMap<String, String>();
    }
    
    public static class ChangeListener
    {
        @SubscribeEvent
        public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent eventArgs) {
            if (eventArgs.getModID().equals("morphtool")) {
                ConfigHandler.load();
            }
        }
    }
}
