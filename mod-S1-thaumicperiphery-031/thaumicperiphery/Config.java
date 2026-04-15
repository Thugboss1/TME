// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery;

import java.util.ArrayList;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.common.config.Configuration;
import thaumicperiphery.proxy.CommonProxy;
import java.util.List;

public class Config
{
    public static final String CATEGORY_TWEAKS = "tweaks";
    public static final String CATEGORY_COMPAT = "compat";
    private static final List<String> PROPERTY_ORDER_TWEAKS;
    private static final List<String> PROPERTY_ORDER_COMPAT;
    public static boolean tcBaubleRenderer;
    public static boolean copperBrassRecipe;
    public static boolean emberCaster;
    public static boolean manaCaster;
    
    public static void readConfig() {
        final Configuration cfg = CommonProxy.config;
        try {
            cfg.load();
            initGeneralConfig(cfg);
        }
        catch (final Exception ex) {}
        finally {
            if (cfg.hasChanged()) {
                cfg.save();
            }
        }
    }
    
    private static void initGeneralConfig(final Configuration cfg) {
        cfg.addCustomCategoryComment("tweaks", "Tweaks to existing Thaumcraft features");
        cfg.addCustomCategoryComment("compat", "Mod compatability options");
        Config.tcBaubleRenderer = cfg.getBoolean("Thaumcraft Bauble Renderer", "tweaks", true, "Adds renderers to Thaumcraft's belts and amulets");
        Config.copperBrassRecipe = cfg.getBoolean("Copper Brass Recipe", "tweaks", true, "Replaces iron with copper in the crucible recipe for alchemical brass");
        Config.emberCaster = (cfg.getBoolean("Ember Caster", "compat", true, "Enables the caster's gauntlet that uses ember instead of vis") && Loader.isModLoaded("embers"));
        Config.manaCaster = (cfg.getBoolean("Mana Caster", "compat", true, "Enables the caster's gauntlet that uses mana (from Botania) instead of vis") && Loader.isModLoaded("botania"));
        Config.PROPERTY_ORDER_TWEAKS.add("Thaumcraft Bauble Renderer");
        Config.PROPERTY_ORDER_TWEAKS.add("Copper Brass Recipe");
        Config.PROPERTY_ORDER_COMPAT.add("Ember Caster");
        Config.PROPERTY_ORDER_COMPAT.add("Mana Caster");
        cfg.setCategoryPropertyOrder("tweaks", (List)Config.PROPERTY_ORDER_TWEAKS);
        cfg.setCategoryPropertyOrder("compat", (List)Config.PROPERTY_ORDER_COMPAT);
    }
    
    static {
        PROPERTY_ORDER_TWEAKS = new ArrayList<String>();
        PROPERTY_ORDER_COMPAT = new ArrayList<String>();
    }
}
