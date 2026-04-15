// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite;

import com.chocohead.gravisuite.items.ItemVajra;
import com.chocohead.gravisuite.renders.GravisuiteOverlay;
import net.minecraftforge.common.config.Configuration;
import java.io.File;

final class Config
{
    private static final String HUD = "HUD settings";
    private static final String CRAFTING = "Recipe settings";
    static boolean canCraftAdvJetpack;
    static boolean canCraftAdvNano;
    static boolean canCraftGravi;
    static boolean canCraftAdvLappack;
    static boolean canCraftUltiLappack;
    static boolean canCraftAdvDrill;
    static boolean canCraftAdvChainsaw;
    static boolean canCraftGraviTool;
    static boolean canCraftVajra;
    static boolean shouldReplaceQuantum;
    
    static void loadConfig(final File configFile, final boolean client) {
        Gravisuite.log.info("Loading GS Config from " + configFile.getAbsolutePath());
        final Configuration config = new Configuration(configFile);
        try {
            config.load();
            if (client) {
                GravisuiteOverlay.hudEnabled = config.get("HUD settings", "enableHud", true).getBoolean(true);
                GravisuiteOverlay.hudPos = getHudPosition(config);
            }
            Config.canCraftAdvJetpack = !config.get("Recipe settings", "Disable Advanced Jetpack recipe", false).getBoolean(false);
            Config.canCraftAdvNano = !config.get("Recipe settings", "Disable Advanced NanoChestPlate recipe", false).getBoolean(false);
            Config.shouldReplaceQuantum = config.get("Recipe settings", "Change the Quantumsuit BodyArmour recipe", true).getBoolean(true);
            Config.canCraftGravi = !config.get("Recipe settings", "Disable GraviChestPlate recipe", false).getBoolean(false);
            Config.canCraftAdvLappack = !config.get("Recipe settings", "Disable AdvancedLappack recipe", false).getBoolean(false);
            Config.canCraftUltiLappack = !config.get("Recipe settings", "Disable UltimateLappack recipe", false).getBoolean(false);
            Config.canCraftAdvDrill = !config.get("Recipe settings", "Disable Advanced Dimond Drill recipe", false).getBoolean(false);
            Config.canCraftAdvChainsaw = !config.get("Recipe settings", "Disable Advanced Chainsaw recipe", false).getBoolean(false);
            Config.canCraftGraviTool = !config.get("Recipe settings", "Disable GraviTool recipe", false).getBoolean(false);
            Config.canCraftVajra = !config.get("Recipe settings", "Disable Vajra recipe", false).getBoolean(false);
            ItemVajra.accurateEnabled = !config.get("Vajra settings", "Disable Vajra accurate mode", false).getBoolean(false);
        }
        catch (final Exception e) {
            Gravisuite.log.fatal("Fatal error reading config file.", (Throwable)e);
            throw new RuntimeException(e);
        }
        finally {
            if (config.hasChanged()) {
                config.save();
            }
        }
    }
    
    private static byte getHudPosition(final Configuration config) {
        return (byte)((config.get("HUD settings", "hudPosition", 1).getInt(1) - 1) % 4 + 1);
    }
}
