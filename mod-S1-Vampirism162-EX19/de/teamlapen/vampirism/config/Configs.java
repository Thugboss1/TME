// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.config;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.entity.SundamageRegistry;
import de.teamlapen.vampirism.VampirismMod;
import java.io.File;
import net.minecraftforge.common.config.Configuration;
import javax.annotation.Nonnull;

public class Configs
{
    public static final String CATEGORY_GENERAL = "general";
    public static final String CATEGORY_GUI = "gui";
    public static final String CATEGORY_VILLAGE = "village_settings";
    public static final String CATEGORY_BALANCE = "balance";
    public static final String CATEGORY_DISABLE = "disabled";
    public static final String CATEGORY_WORLDGEN = "world_gen";
    private static final String TAG = "Configs";
    public static boolean realism_mode;
    public static boolean resetConfigurationInDev;
    public static int gui_level_offset_x;
    public static int gui_level_offset_y;
    public static boolean gui_skill_button_enable;
    public static boolean disable_fov_changes;
    public static boolean renderVampireForestFog;
    public static boolean renderVampireForestFogEnforce;
    public static int blood_vision_recompile_ticks;
    public static int coffin_sleep_percentage;
    public static boolean pvp_only_between_factions;
    public static boolean bat_mode_in_end;
    public static boolean unlock_all_skills;
    public static int sunscreen_beacon_distance;
    public static boolean autoCalculateEntityBlood;
    public static boolean sunscreen_beacon_mineable;
    public static boolean playerCanTurnPlayer;
    public static int village_size;
    public static int village_density;
    public static int village_min_dist;
    public static boolean village_modify;
    public static boolean disable_replaceVanillaNightVision;
    public static boolean disable_vampireForest;
    public static boolean disable_factionDisplayChat;
    public static boolean disable_versionCheck;
    public static boolean disable_advancedMobPlayerFaces;
    public static boolean updated_vampirism;
    public static boolean disable_vampireEyes;
    public static boolean disable_config_sync;
    public static boolean disable_screen_overlay;
    public static boolean disable_collectVersionStat;
    public static boolean disable_fang_infection;
    public static boolean disable_mob_bite_infection;
    public static boolean disable_hunter_camps;
    public static boolean disable_all_worldgen;
    public static boolean disable_halloween_special;
    @Nonnull
    public static int[] worldGenDimensions;
    public static boolean autoConvertGlasBottles;
    private static Configuration main_config;
    private static boolean overriddenByServer;
    
    public static void init(final File configDir, final boolean inDev) {
        final File mainConfigFile = new File(configDir, "vampirism.cfg");
        Configs.main_config = new Configuration(mainConfigFile, "1.6.2");
        loadConfiguration(false);
        if (Configs.updated_vampirism) {
            VampirismMod.log.i("Configs", "Vampirism seems to have been updated", new Object[0]);
        }
        VampirismMod.log.i("Configs", "Loaded configuration", new Object[0]);
    }
    
    private static void loadConfiguration(final boolean dontSave) {
        final ConfigCategory cat_village = Configs.main_config.getCategory("village_settings");
        cat_village.setComment("Here you can configure the village generation");
        final ConfigCategory cat_general = Configs.main_config.getCategory("general");
        cat_general.setComment("General settings");
        final ConfigCategory cat_disabled = Configs.main_config.getCategory("disabled");
        cat_disabled.setComment("You can disable some features here, but it is not recommend and might cause problems (e.g. you can't get certain items");
        final ConfigCategory cat_gui = Configs.main_config.getCategory("gui");
        cat_gui.setComment("Adjust some of Vampirism's gui elements");
        final ConfigCategory cat_world_gen = Configs.main_config.getCategory("world_gen");
        cat_world_gen.setComment("Adjust Vampirism's world generation features");
        Configs.realism_mode = Configs.main_config.getBoolean("vampire_realism_mode", "general", false, "Changes a few things and changes some default balance values to make it more 'realistic'. You have to reset the balance values and restart MC after changing this.");
        Configs.resetConfigurationInDev = Configs.main_config.getBoolean("reset_configuration_in_dev", "general", true, "Only relevant for developers");
        ((SundamageRegistry)VampirismAPI.sundamageRegistry()).setDefaultDimsSundamage(Configs.main_config.getBoolean("sundamage_default", "general", false, "Whether you should receive sundamge in unknown dimension or not"));
        ((SundamageRegistry)VampirismAPI.sundamageRegistry()).resetConfigurations();
        final String[] stringList;
        final String[] sundamageDims = stringList = Configs.main_config.getStringList("sundamage_dims", "general", new String[0], "Specify if individual dimensions should have sundamage. Use e.g. '5:1' to enable sundamage for dimension 5 or '5:0' to disable it");
        for (final String s : stringList) {
            if (!s.isEmpty()) {
                final String[] t = s.split(":");
                if (t.length != 2) {
                    VampirismMod.log.w("Configs", "Cannot understand sundamage dimension line '%s'. Missing separator", s);
                }
                else {
                    try {
                        final int dim = Integer.valueOf(t[0]);
                        final boolean type = Integer.valueOf(t[1]) != 0;
                        ((SundamageRegistry)VampirismAPI.sundamageRegistry()).specifyConfiguredSundamageForDim(dim, type);
                    }
                    catch (final NumberFormatException e) {
                        VampirismMod.log.w("Configs", "Cannot understand sundamage dimension line '%s'. Failed to convert numbers", s);
                    }
                }
            }
        }
        final String[] stringList2;
        final String[] sundamageDisabledBiomes = stringList2 = Configs.main_config.getStringList("sundamage_disabled_biomes", "general", new String[0], "Specifiy biomes in which players should not get sundamage. Use e.g. 'minecraft:mesa' to disable sundamage in Mesa biome. Use '/vampirism-test biome' to find out the current biome id");
        for (final String s2 : stringList2) {
            if (!s2.isEmpty()) {
                try {
                    final ResourceLocation res = new ResourceLocation(s2);
                    ((SundamageRegistry)VampirismAPI.sundamageRegistry()).addNoSundamageBiomeConfigured(res);
                }
                catch (final Exception e2) {
                    VampirismMod.log.e("Configs", e2, "Failed to parse no sundamage biome id %s", s2);
                }
            }
        }
        Configs.playerCanTurnPlayer = Configs.main_config.getBoolean("player_can_turn_player", "general", true, "If one player can bite infect a human player with sanguinare");
        Configs.renderVampireForestFog = Configs.main_config.getBoolean("vampire_forest_fog", "general", true, "");
        Configs.renderVampireForestFogEnforce = Configs.main_config.getBoolean("vampire_forest_fog_enforce", "general", true, "Prevents clients from disabling the fog client side");
        Configs.blood_vision_recompile_ticks = Configs.main_config.getInt("blood_vision_recompile", "general", 3, 1, 100, "Every n tick the blood vision entities are recompiled - Might have a performance impact");
        Configs.autoConvertGlasBottles = Configs.main_config.getBoolean("auto_convert_glas_bottles", "general", true, "If glas bottles should automatically be converted to blood bottles if needed");
        Configs.coffin_sleep_percentage = Configs.main_config.getInt("coffin_sleep_percantage", "general", 100, 1, 100, "Percentage of players that have to lay in a coffin to make it night. Be careful with values below 51 if e.g. Morpheus is installed");
        Configs.pvp_only_between_factions = Configs.main_config.getBoolean("pvp_only_between_factions", "general", false, "If PVP should only be allowed between factions. PVP has to be enabled in the server properties for this. Not guaranteed to always protect player from teammates");
        Configs.bat_mode_in_end = Configs.main_config.getBoolean("bat_mode_in_end", "general", false, "If vampires can convert to a bat in the end");
        Configs.unlock_all_skills = Configs.main_config.getBoolean("unlock_all_skills_at_max", "general", false, "CHEAT: If enabled, you will be able to unlock all skills at max level");
        Configs.sunscreen_beacon_distance = Configs.main_config.getInt("sunscreen_beacon_distance", "general", 32, 1, 40000, "Block radius, the sunscreen beacon affects");
        Configs.sunscreen_beacon_mineable = Configs.main_config.getBoolean("sunscreen_beacon_mineable", "general", false, "If the sunscreen beacon can be mined in survival");
        Configs.autoCalculateEntityBlood = Configs.main_config.getBoolean("auto_calculate_entity_blood", "general", true, "Calculate the blood level for unknown creatures based on their size");
        Configs.village_modify = Configs.main_config.getBoolean("village_modify_gen", "village_settings", true, "Whether to modify village generation chance or not");
        Configs.village_density = Configs.main_config.getInt("village_density", "village_settings", 18, 9, 1000, "Minecraft will try to generate 1 village per NxN chunk area. Vanilla: 32");
        Configs.village_min_dist = Configs.main_config.getInt("village_minimum_distance", "village_settings", 6, 1, 1000, "Village centers will be at least N chunks apart. Must be smaller than density. Vanilla: 8");
        Configs.village_size = Configs.main_config.getInt("village_size", "village_settings", 0, 0, 10, "A higher size increases the overall spawn weight of buildings.");
        Configs.gui_level_offset_x = Configs.main_config.getInt("level_offset_x", "gui", 0, -250, 250, "X-Offset of the level indicator from the center in pixels");
        Configs.gui_level_offset_y = Configs.main_config.getInt("level_offset_y", "gui", 47, 0, 270, "Y-Offset of the level indicator from the bottom in pixels");
        Configs.gui_skill_button_enable = Configs.main_config.getBoolean("skill_button_enable", "gui", true, "If the skill button in inventory should be rendered");
        Configs.worldGenDimensions = Configs.main_config.get("world_gen", "world_gen_dimensions", new int[0], "List of dimensions ids Vampirism tries to execute worldgen besides DIM0").getIntList();
        Configs.disable_replaceVanillaNightVision = Configs.main_config.getBoolean("disable_replace_night_vision", "disabled", false, "Disable replacing vanilla night vision, if disabled the potion is shown to the player all the time");
        Configs.disable_factionDisplayChat = Configs.main_config.getBoolean("disable_faction_display_chat", "disabled", false, "Do not display the player's current faction in chat");
        Configs.disable_vampireForest = Configs.main_config.getBoolean("disable_vampire_forest", "disabled", false, "Disable vampire forest generation");
        Configs.disable_versionCheck = Configs.main_config.getBoolean("disable_version_check", "disabled", false, "Disable vampirism's version check");
        Configs.disable_advancedMobPlayerFaces = Configs.main_config.getBoolean("disable_advanced_mob_player_face", "disabled", false, "Disable the rendering of other player faces for the advanced hunter and advanced vampire");
        Configs.disable_vampireEyes = Configs.main_config.getBoolean("disable_vampire_player_eyes", "disabled", false, "Disables the rendering of vampire eyes");
        Configs.disable_config_sync = Configs.main_config.getBoolean("disable_config_sync", "disabled", false, "Disable syncing config between server and client. (Note: Only a few settings are synced anyway)");
        Configs.disable_screen_overlay = Configs.main_config.getBoolean("disable_screen_overlay", "disabled", false, "Disable the colored overlay (sunindicator, disguise or rage)  if they cause problems.");
        Configs.disable_collectVersionStat = Configs.main_config.getBoolean("disable_collect_basic_version_stat", "disabled", false, "Disable sending Mod version, MC version and mod count on version check");
        Configs.disable_fang_infection = Configs.main_config.getBoolean("disable_fang_infection", "disabled", false, "Disable vampire fangs being useable to infect yourself");
        Configs.disable_mob_bite_infection = Configs.main_config.getBoolean("disable_mob_bite_infection", "disabled", false, "Prevent vampire mobs from infecting players when attacking");
        Configs.disable_hunter_camps = Configs.main_config.getBoolean("disable_hunter_camps", "disabled", false, "Disable the generation of hunter camps completely");
        Configs.disable_all_worldgen = Configs.main_config.getBoolean("disable_all_worldgen", "disabled", false, "Disable all world gen. Does not affect vampire Forest");
        Configs.disable_halloween_special = Configs.main_config.getBoolean("disable_halloween_special", "disabled", false, "Disable halloween special event");
        Configs.disable_fov_changes = Configs.main_config.getBoolean("disable_fov_change_disabled", "disabled", false, "Disable the FOV changes of the vampire speed buffs");
        Configs.updated_vampirism = !Configs.main_config.getDefinedConfigVersion().equals(Configs.main_config.getLoadedConfigVersion());
        if (!dontSave && (Configs.main_config.hasChanged() || Configs.updated_vampirism)) {
            Configs.main_config.save();
        }
    }
    
    public static void onConfigurationChanged() {
        VampirismMod.log.i("Configs", "Reloading changed configuration", new Object[0]);
        loadConfiguration(false);
    }
    
    public static Configuration getMainConfig() {
        return Configs.main_config;
    }
    
    @SideOnly(Side.CLIENT)
    public static void onDisconnectedFromServer() {
        if (Configs.overriddenByServer) {
            VampirismMod.log.d("Configs", "Disconnected from server -> Reloading config", new Object[0]);
            loadConfiguration(true);
            Configs.overriddenByServer = false;
        }
    }
    
    public static void writeToNBTServer(final NBTTagCompound nbt) {
        if (Configs.renderVampireForestFogEnforce) {
            nbt.func_74757_a("vampire_forest_fog", Configs.renderVampireForestFog);
        }
        nbt.func_74757_a("pvp_only_between_factions", Configs.pvp_only_between_factions);
    }
    
    @SideOnly(Side.CLIENT)
    public static void readFromNBTClient(final NBTTagCompound nbt) {
        Configs.overriddenByServer = true;
        if (nbt.func_74764_b("vampire_forest_fog")) {
            Configs.renderVampireForestFog = nbt.func_74767_n("vampire_forest_fog");
        }
        Configs.pvp_only_between_factions = nbt.func_74767_n("pvp_only_between_factions");
    }
    
    static {
        Configs.worldGenDimensions = new int[0];
        Configs.overriddenByServer = false;
    }
}
