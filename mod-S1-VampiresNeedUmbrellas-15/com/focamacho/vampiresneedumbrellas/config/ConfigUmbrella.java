// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.config;

import java.io.File;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.common.config.Configuration;

public class ConfigUmbrella
{
    public static Configuration config;
    public static ConfigUmbrella instance;
    public static boolean overrideSunscreen;
    public static int ironUmbrellaDurability;
    public static int goldUmbrellaDurability;
    public static int diamondUmbrellaDurability;
    public static boolean umbrellaMainHand;
    public static boolean umbrellaOffHand;
    public static int umbrellaProtectionTime;
    public static boolean umbrellaAnvil;
    public static boolean umbrellaBauble;
    public static boolean creativeUmbrella;
    public static boolean creativeUmbrellaConfigs;
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent eventArgs) {
        if (eventArgs.getModID().equals("vampiresneedumbrellas")) {
            syncConfig();
        }
    }
    
    public static void init(final File file) {
        ConfigUmbrella.config = new Configuration(file);
        syncConfig();
    }
    
    public static void syncConfig() {
        String category = "Umbrellas Durability";
        ConfigUmbrella.ironUmbrellaDurability = ConfigUmbrella.config.getInt("ironUmbrellaDurability", category, 600, -1, 432000, "The durability in seconds of the Iron Umbrella when in the sun. Set to -1 if you want it to be unbreakable");
        ConfigUmbrella.goldUmbrellaDurability = ConfigUmbrella.config.getInt("goldUmbrellaDurability", category, 2400, -1, 432000, "The durability in seconds of the Gold Umbrella when in the sun. Set to -1 if you want it to be unbreakable");
        ConfigUmbrella.diamondUmbrellaDurability = ConfigUmbrella.config.getInt("diamondUmbrellaDurability", category, 9600, -1, 432000, "The durability in seconds of the Diamond Umbrella when in the sun. Set to -1 if you want it to be unbreakable");
        category = "Vampirism Override";
        ConfigUmbrella.overrideSunscreen = ConfigUmbrella.config.getBoolean("overrideSunscreen", category, true, "Override the Vampirism Sunscreen effect with a new one that does not shows the effect in the inventory");
        category = "Umbrellas Mechanics";
        ConfigUmbrella.umbrellaMainHand = ConfigUmbrella.config.getBoolean("umbrellaMainHand", category, true, "Set to false if you don't want the umbrella to work in the main-hand");
        ConfigUmbrella.umbrellaOffHand = ConfigUmbrella.config.getBoolean("umbrellaOffHand", category, true, "Set to false if you don't want the umbrella to work in the off-hand");
        ConfigUmbrella.umbrellaProtectionTime = ConfigUmbrella.config.getInt("umbrellaProtectionTime", category, 1, 1, 10, "The time in seconds of protection that the umbrella gives you.\nExample: If set to 10, you'll receive a \"Sunscreen Effect\" of 10 seconds and consume 10 from the durability of the Umbrella.\nIt's useful if you want to make things for vampires a bit harder, a example for that is: Set the config \"umbrellaOffHand\" to false and\nthis Protection Time to 1, so vampires will only be able to use the umbrella in their main hand\nand will have less than 1 second of protection if they take it out of their hand, forcing them to always use the umbrella in the sun.");
        ConfigUmbrella.umbrellaAnvil = ConfigUmbrella.config.getBoolean("umbrellaAnvil", category, false, "Set to false if you don't want the umbrella to be enchanted using anvils.");
        ConfigUmbrella.umbrellaBauble = ConfigUmbrella.config.getBoolean("umbrellaBauble", category, false, "Set to false if you don't want the umbrella to be used in the baubles slots");
        category = "Others";
        ConfigUmbrella.creativeUmbrella = ConfigUmbrella.config.getBoolean("creativeUmbrella", category, true, "Enable/disable the Creative Umbrella.");
        ConfigUmbrella.creativeUmbrellaConfigs = ConfigUmbrella.config.getBoolean("creativeUmbrellaConfigs", category, false, "If true, the Creative Umbrella will respect the \"umbrellaMainHand\" and \"umbrellaOffHand\" configs.\nIf false, the Creative Umbrella will always works in main-hand and off-hand");
        if (ConfigUmbrella.config.hasChanged()) {
            ConfigUmbrella.config.save();
        }
    }
}
