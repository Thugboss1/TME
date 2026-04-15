// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.cfg;

import net.minecraftforge.common.config.Property;
import com.zeitheron.hammercore.HammerCore;
import net.minecraftforge.common.config.Configuration;
import com.zeitheron.hammercore.cfg.fields.ModConfigPropertyBool;

@HCModConfigurations(modid = "hammercore")
public class HammerCoreConfigs implements IConfigReloadListener
{
    public static HammerCoreConfigs configInstance;
    @ModConfigPropertyBool(name = "Smooth Vanilla Guis", category = "Client", defaultValue = true, comment = "Replace vanilla furnace and brewing stand progress bars to use smooth rendering?")
    public static boolean client_smoothVanillaGuis;
    @ModConfigPropertyBool(name = "LAN UPnP", category = "Client", defaultValue = true, comment = "Should Hammer Core portforward your local world when you share with it to LAN?\nThis feature doesn't work on all clients, you are going to get a message in chat if it was successful/unsuccessful")
    public static boolean client_useUPnP;
    @ModConfigPropertyBool(name = "Custom Enchantment Colors for Vanilla Items", category = "Client", defaultValue = true, comment = "Should Hammer Core replace enchantment glint color with more matching colors for some vanilla items?")
    public static boolean client_customDefEnchCols;
    @ModConfigPropertyBool(name = "Always Spawn Dragon Egg", category = "Vanilla Improvements", defaultValue = true, comment = "Should Hammer Core force-spawn Ender Dragon Egg on Ender Dragon death?")
    public static boolean vanilla_alwaysSpawnDragonEggs;
    @ModConfigPropertyBool(name = "Register Connected Blocks", category = "Hammer Core", defaultValue = true, comment = "Should Hammer Core register connected blocks?")
    public static boolean hc_registerConnectedBlocks;
    public static int iwr_green;
    public static int iwr_red;
    public static Configuration cfg;
    
    public HammerCoreConfigs() {
        HammerCoreConfigs.configInstance = this;
    }
    
    @Override
    public void reloadCustom(final Configuration cfgs) {
        HammerCoreConfigs.cfg = cfgs;
        Property prop = cfgs.get("iWrench", "Green", "22FF22");
        prop.setComment("What is the color when the hovered block is wrenchable? (color encoded in hex form such as RRGGBB)");
        try {
            HammerCoreConfigs.iwr_green = Integer.parseInt(prop.getString(), 16);
        }
        catch (final Throwable err) {
            HammerCore.LOG.warn("Unable to parse green iWrench color! Setting to default!");
            prop.set("22FF22");
        }
        prop = cfgs.get("iWrench", "Red", "FF2222");
        prop.setComment("What is the color when the hovered block is NOT wrenchable? (color encoded in hex form such as RRGGBB)");
        try {
            HammerCoreConfigs.iwr_red = Integer.parseInt(prop.getString(), 16);
        }
        catch (final Throwable err) {
            HammerCore.LOG.warn("Unable to parse red iWrench color! Setting to default!");
            prop.set("FF2222");
        }
    }
    
    static {
        HammerCoreConfigs.client_smoothVanillaGuis = true;
        HammerCoreConfigs.client_useUPnP = true;
        HammerCoreConfigs.client_customDefEnchCols = true;
        HammerCoreConfigs.vanilla_alwaysSpawnDragonEggs = true;
        HammerCoreConfigs.hc_registerConnectedBlocks = true;
    }
}
