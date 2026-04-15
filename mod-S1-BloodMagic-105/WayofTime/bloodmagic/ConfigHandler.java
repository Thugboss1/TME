// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import WayofTime.bloodmagic.meteor.MeteorConfigHandler;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.config.Config;

@Config(modid = "bloodmagic", name = "bloodmagic/bloodmagic", category = "")
@Mod.EventBusSubscriber(modid = "bloodmagic")
public class ConfigHandler
{
    @Config.Comment({ "General settings" })
    public static ConfigGeneral general;
    @Config.Comment({ "Blacklist options for various features" })
    public static ConfigBlacklist blacklist;
    @Config.Comment({ "Value modifiers for various features" })
    public static ConfigValues values;
    @Config.Comment({ "Settings that only pertain to the client" })
    public static ConfigClient client;
    @Config.Comment({ "Compatibility settings" })
    public static ConfigCompat compat;
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("bloodmagic")) {
            ConfigManager.sync(event.getModID(), Config.Type.INSTANCE);
            BloodMagic.RITUAL_MANAGER.syncConfig();
            MeteorConfigHandler.handleMeteors(false);
        }
    }
    
    static {
        ConfigHandler.general = new ConfigGeneral();
        ConfigHandler.blacklist = new ConfigBlacklist();
        ConfigHandler.values = new ConfigValues();
        ConfigHandler.client = new ConfigClient();
        ConfigHandler.compat = new ConfigCompat();
    }
    
    public static class ConfigGeneral
    {
        @Config.Comment({ "Enables extra information to be printed to the log.", "Warning: May drastically increase log size." })
        public boolean enableDebugLogging;
        @Config.Comment({ "Enables extra information to be printed to the log." })
        public boolean enableAPILogging;
        @Config.Comment({ "Enables extra information to be printed to the log.", "Warning: May drastically increase log size." })
        public boolean enableVerboseAPILogging;
        @Config.Comment({ "Enables tier 6 related registrations. This is for pack makers." })
        @Config.RequiresMcRestart
        public boolean enableTierSixEvenThoughThereIsNoContent;
        
        public ConfigGeneral() {
            this.enableDebugLogging = false;
            this.enableAPILogging = false;
            this.enableVerboseAPILogging = false;
            this.enableTierSixEvenThoughThereIsNoContent = false;
        }
    }
    
    public static class ConfigBlacklist
    {
        @Config.Comment({ "Stops listed blocks and entities from being teleposed.", "Use the registry name of the block or entity. Vanilla objects do not require the modid.", "If a block is specified, you can list the variants to only blacklist a given state." })
        public String[] teleposer;
        @Config.Comment({ "Stops listed blocks from being transposed.", "Use the registry name of the block. Vanilla blocks do not require the modid." })
        public String[] transposer;
        @Config.Comment({ "Stops the listed entities from being used in the Well of Suffering.", "Use the registry name of the entity. Vanilla entities do not require the modid." })
        public String[] wellOfSuffering;
        
        public ConfigBlacklist() {
            this.teleposer = new String[] { "bedrock", "mob_spawner" };
            this.transposer = new String[] { "bedrock", "mob_spawner" };
            this.wellOfSuffering = new String[0];
        }
    }
    
    public static class ConfigValues
    {
        @Config.Comment({ "Declares the amount of LP gained per HP sacrificed for the given entity.", "Setting the value to 0 will blacklist it.", "Use the registry name of the entity followed by a ';' and then the value you want.", "Vanilla entities do not require the modid." })
        public String[] sacrificialValues;
        @Config.Comment({ "Amount of LP the Coat of Arms should provide for each damage dealt." })
        @Config.RangeInt(min = 0, max = 100)
        public int coatOfArmsConversion;
        @Config.Comment({ "Amount of LP the Sacrificial Dagger should provide for each damage dealt." })
        @Config.RangeInt(min = 0, max = 10000)
        public int sacrificialDaggerConversion;
        @Config.Comment({ "Will rewrite any default meteor types with new versions.", "Disable this if you want any of your changes to stay, or do not want default meteor types regenerated." })
        public boolean shouldResyncMeteors;
        @Config.Comment({ "Should mobs that die through the Well of Suffering Ritual drop items?" })
        public boolean wellOfSufferingDrops;
        
        public ConfigValues() {
            this.sacrificialValues = new String[] { "villager;100", "slime;15", "enderman;10", "cow;100", "chicken;100", "horse;100", "sheep;100", "wolf;100", "ocelot;100", "pig;100", "rabbit;100" };
            this.coatOfArmsConversion = 20;
            this.sacrificialDaggerConversion = 100;
            this.shouldResyncMeteors = true;
            this.wellOfSufferingDrops = true;
        }
    }
    
    public static class ConfigClient
    {
        @Config.Comment({ "Always render the beams between routing nodes.", "If disabled, the beams will only render while the Node Router is held." })
        public boolean alwaysRenderRoutingLines;
        @Config.Comment({ "Completely hide spectral blocks from view.", "If disabled, a transparent block will be displayed." })
        public boolean invisibleSpectralBlocks;
        @Config.Comment({ "When cycling through slots, the Sigil of Holding will skip over empty slots and move to the next occupied one.", "If disabled, it will behave identically to the default hotbar." })
        public boolean sigilHoldingSkipsEmptySlots;
        
        public ConfigClient() {
            this.alwaysRenderRoutingLines = false;
            this.invisibleSpectralBlocks = true;
            this.sigilHoldingSkipsEmptySlots = false;
        }
    }
    
    public static class ConfigCompat
    {
        @Config.Comment({ "The display mode to use when looking at a Blood Altar.", "ALWAYS - Always display information.", "SIGIL_HELD - Only display information when a Divination or Seers sigil is held in either hand.", "SIGIL_CONTAINED - Only display information when a Divination or Seers sigil is somewhere in the inventory." })
        public AltarDisplayMode wailaAltarDisplayMode;
        
        public ConfigCompat() {
            this.wailaAltarDisplayMode = AltarDisplayMode.SIGIL_HELD;
        }
        
        public enum AltarDisplayMode
        {
            ALWAYS, 
            SIGIL_HELD, 
            SIGIL_CONTAINED;
        }
    }
}
