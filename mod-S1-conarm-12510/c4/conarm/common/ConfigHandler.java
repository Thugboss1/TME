// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common;

import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import net.minecraft.entity.player.EntityPlayerMP;
import c4.conarm.integrations.tinkertoolleveling.ConfigSyncLevelingPacket;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.config.Config;

@Config(modid = "conarm")
public class ConfigHandler
{
    @Config.Name("Spawn With Book")
    @Config.Comment({ "Set to true to give an Armory Book to players who enter a world for the first time" })
    public static boolean spawnWithBook;
    @Config.Name("Compact GUI")
    @Config.Comment({ "Set to true to disable the armor preview panel in the Armor Station/Forge GUI" })
    public static boolean compactView;
    @Config.Name("Bouncy Trait Uses Durability")
    @Config.Comment({ "Set to true to have the Bouncy trait use durability for each bounce" })
    public static boolean bounceDurability;
    public static final Leveling leveling;
    
    static {
        ConfigHandler.spawnWithBook = true;
        ConfigHandler.compactView = false;
        ConfigHandler.bounceDurability = true;
        leveling = new Leveling();
    }
    
    public static class Leveling
    {
        @Config.Name("Starting Modifier Amount")
        @Config.Comment({ "Reduces the amount of modifiers a newly built armor gets if the value is lower than the regular amount of modifiers the armor would have." })
        @Config.RequiresWorldRestart
        public int newArmorMinModifiers;
        @Config.Name("Maximum Levels")
        @Config.Comment({ "Maximum achievable levels. If set to 0 or lower there is no upper limit." })
        @Config.RequiresWorldRestart
        public int maximumLevels;
        @Config.Name("Base XP Requirement")
        @Config.Comment({ "Base XP needed for armor" })
        @Config.RequiresWorldRestart
        public int baseXP;
        @Config.Name("Leveling Multiplier")
        @Config.Comment({ "How much to multiply the experience needed for each level" })
        @Config.RequiresWorldRestart
        public float levelMultiplier;
        @Config.Name("XP Gain Cap")
        @Config.Comment({ "Maximum amount of XP that a single hit can give" })
        @Config.RequiresWorldRestart
        public int xpGainCap;
        @Config.Name("Damage to XP Multiplier")
        @Config.Comment({ "Multiplier to calculate xp from damage (e.g 0.25 means 25% of damage will be given as XP)" })
        @Config.RequiresWorldRestart
        public float damageToXP;
        
        public Leveling() {
            this.newArmorMinModifiers = 3;
            this.maximumLevels = -1;
            this.baseXP = 100;
            this.levelMultiplier = 2.0f;
            this.xpGainCap = 100;
            this.damageToXP = 0.25f;
        }
    }
    
    @Mod.EventBusSubscriber(modid = "conarm")
    private static class ConfigEventHandler
    {
        @SubscribeEvent
        public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent evt) {
            if (evt.getModID().equals("conarm")) {
                ConfigManager.sync("conarm", Config.Type.INSTANCE);
            }
        }
        
        @SubscribeEvent
        public static void playerLoggedIn(final PlayerEvent.PlayerLoggedInEvent evt) {
            final ConfigSyncLevelingPacket sync = new ConfigSyncLevelingPacket(ConfigHandler.leveling.newArmorMinModifiers, ConfigHandler.leveling.maximumLevels, ConfigHandler.leveling.baseXP, ConfigHandler.leveling.levelMultiplier, ConfigHandler.leveling.xpGainCap, ConfigHandler.leveling.damageToXP);
            TinkerNetwork.sendTo((AbstractPacket)sync, (EntityPlayerMP)evt.player);
        }
    }
}
