// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.config.Config;

@Config(modid = "bloodarsenal", name = "bloodarsenal/bloodarsenal", category = "")
@Mod.EventBusSubscriber(modid = "bloodarsenal")
public class ConfigHandler
{
    @Config.Comment({ "Blacklist options for various features" })
    public static ConfigBlacklist blacklist;
    @Config.Comment({ "Value modifiers for various features" })
    public static ConfigValues values;
    @Config.Comment({ "Toggles for all rituals" })
    public static ConfigRituals rituals;
    @Config.Comment({ "Miscellaneous options" })
    public static ConfigMisc misc;
    @Config.Comment({ "Options for different mod compatibilities" })
    public static ConfigCompat compat;
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("bloodarsenal")) {
            ConfigManager.sync(event.getModID(), Config.Type.INSTANCE);
        }
    }
    
    static {
        ConfigHandler.blacklist = new ConfigBlacklist();
        ConfigHandler.values = new ConfigValues();
        ConfigHandler.rituals = new ConfigRituals();
        ConfigHandler.misc = new ConfigMisc();
        ConfigHandler.compat = new ConfigCompat();
    }
    
    public static class ConfigBlacklist
    {
        @Config.Comment({ "Blacklists the loading of listed items.", "Use the registry name of the item. Vanilla items do not require the modid." })
        public String[] itemBlacklist;
        @Config.Comment({ "Blacklists the loading of listed blocks.", "Use the registry name of the block. Vanilla blocks do not require the modid." })
        public String[] blockBlacklist;
        
        public ConfigBlacklist() {
            this.itemBlacklist = new String[0];
            this.blockBlacklist = new String[0];
        }
    }
    
    public static class ConfigValues
    {
        @Config.Comment({ "Amount of damage the Glass Shards block deals when an entity touches it" })
        @Config.RangeDouble(min = 0.0, max = 1000.0)
        public double glassShardsDamage;
        @Config.Comment({ "The multiplier (per item) of LP drained when the Altare Aenigmatica moves an item to the altar" })
        @Config.RangeInt(min = 0, max = 1000)
        public int altareAenigmaticaMoveMultiplier;
        @Config.Comment({ "Amount of energy the Blood Capacitor can store" })
        @Config.RangeInt(min = 0, max = 1000000000)
        public int bloodCapacitorStorage;
        @Config.Comment({ "Amount of energy the Blood Capacitor can transfer per tick" })
        @Config.RangeInt(min = 0, max = 1000000)
        public int bloodCapacitorTransfer;
        @Config.Comment({ "Amount of LP the Glass Sacrificial Dagger (approximately) gives per use" })
        @Config.RangeInt(min = 0, max = 10000)
        public int glassSacrificialDaggerLP;
        @Config.Comment({ "Amount of damage the Glass Sacrificial Dagger deals per use" })
        @Config.RangeInt(min = 1, max = 10000)
        public double glassSacrificialDaggerHealth;
        @Config.Comment({ "The multiplier of LP for the Glass Dagger of Sacrifice" })
        @Config.RangeDouble(min = 1.0, max = 1000.0)
        public double glassDaggerOfSacrificeLPMultiplier;
        @Config.Comment({ "Amount of ticks for a repair to occur for Blood Infused Wooden Tools" })
        @Config.RangeInt(min = 0, max = 1000)
        public int bloodInfusedWoodenToolsRepairUpdate;
        @Config.Comment({ "Amount of LP required for a repair for Blood Infused Wooden Tools" })
        @Config.RangeInt(min = 0, max = 1000)
        public int bloodInfusedWoodenToolsRepairCost;
        @Config.Comment({ "Amount of ticks for a repair to occur for Blood Infused Iron Tools" })
        @Config.RangeInt(min = 0, max = 1000)
        public int bloodInfusedIronToolsRepairUpdate;
        @Config.Comment({ "Amount of LP required for a repair for Blood Infused Iron Tools" })
        @Config.RangeInt(min = 0, max = 1000)
        public int bloodInfusedIronToolsRepairCost;
        @Config.Comment({ "Amount of LP required per usage of the Bound Igniter" })
        @Config.RangeInt(min = 0, max = 10000)
        public int boundIgniterCost;
        @Config.Comment({ "Amount of LP required per usage of the Bound Shears" })
        @Config.RangeInt(min = 0, max = 10000)
        public int boundShearsCost;
        @Config.Comment({ "Amount of LP per update for the Sigil of Swimming" })
        @Config.RangeInt(min = 0, max = 10000)
        public int sigilSwimmingCost;
        @Config.Comment({ "Amount of LP required to open the Ender Sigil" })
        @Config.RangeInt(min = 0, max = 10000)
        public int sigilEnderOpenCost;
        @Config.Comment({ "Multiplier of LP for teleporting with the Ender Sigil" })
        @Config.RangeDouble(min = 0.0, max = 10000.0)
        public double sigilEnderTeleportMultiplier;
        @Config.Comment({ "Time (in ticks) of the delay before teleportation for the Ender Sigil" })
        @Config.RangeInt(min = 0, max = 60)
        public int sigilEnderTeleportationDelay;
        @Config.Comment({ "Time (in ticks) of the cooldown after teleportation for the Ender Sigil" })
        @Config.RangeInt(min = 0, max = 200)
        public int sigilEnderTeleportationCooldown;
        @Config.Comment({ "Multiplier of LP (per lightning bolt) for zapping things with the Lightning Sigil" })
        @Config.RangeDouble(min = 0.0, max = 10000.0)
        public double sigilLightningMultiplier;
        @Config.Comment({ "Amount of LP per update for the Sigil of Divinity" })
        @Config.RangeInt(min = 0)
        public int sigilDivinityCost;
        @Config.Comment({ "Amount of LP per usage for the Sigil of Sentience" })
        @Config.RangeInt(min = 0, max = 10000)
        public int sigilSentienceBaseCost;
        @Config.Comment({ "Fraction of the damage that is converted to health for the Vampire Ring: health = (damageDealt * vampireRingSyphon)" })
        @Config.RangeDouble(min = 0.0, max = 100.0)
        public double vampireRingMultiplier;
        @Config.Comment({ "Multiplier of LP for the Sacrifice Amulet: LP = (damageDone * sacrificeAmuletMultiplier" })
        @Config.RangeDouble(min = 0.0, max = 100.0)
        public double sacrificeAmuletMultiplier;
        @Config.Comment({ "Multiplier of LP for the Self Sacrifice Amulet: LP = (damageDone * sacrificeAmuletMultiplier" })
        @Config.RangeDouble(min = 0.0, max = 100.0)
        public double selfSacrificeAmuletMultiplier;
        
        public ConfigValues() {
            this.glassShardsDamage = 2.0;
            this.altareAenigmaticaMoveMultiplier = 50;
            this.bloodCapacitorStorage = 10000000;
            this.bloodCapacitorTransfer = 10000;
            this.glassSacrificialDaggerLP = 5 * WayofTime.bloodmagic.ConfigHandler.values.sacrificialDaggerConversion;
            this.glassSacrificialDaggerHealth = 2.0;
            this.glassDaggerOfSacrificeLPMultiplier = 2.0;
            this.bloodInfusedWoodenToolsRepairUpdate = 100;
            this.bloodInfusedWoodenToolsRepairCost = 20;
            this.bloodInfusedIronToolsRepairUpdate = 40;
            this.bloodInfusedIronToolsRepairCost = 50;
            this.boundIgniterCost = 200;
            this.boundShearsCost = 300;
            this.sigilSwimmingCost = 100;
            this.sigilEnderOpenCost = 500;
            this.sigilEnderTeleportMultiplier = 200.0;
            this.sigilEnderTeleportationDelay = 10;
            this.sigilEnderTeleportationCooldown = 40;
            this.sigilLightningMultiplier = 800.0;
            this.sigilDivinityCost = 100000;
            this.sigilSentienceBaseCost = 1000;
            this.vampireRingMultiplier = 0.5;
            this.sacrificeAmuletMultiplier = 20.0;
            this.selfSacrificeAmuletMultiplier = 20.0;
        }
    }
    
    public static class ConfigRituals
    {
        public boolean infusionRitual;
        public boolean purificationRitual;
        public boolean bloodBurnerRitual;
        @Config.Comment({ "Activation cost of the Infusion de Sanguine (infusionRitual)" })
        @Config.RangeInt(min = 0, max = 100000)
        public int infusionRitualActivationCost;
        @Config.Comment({ "Refresh cost of the Infusion de Sanguine (infusionRitual)" })
        @Config.RangeInt(min = 0, max = 100000)
        public int infusionRitualRefreshCost;
        @Config.Comment({ "Activation cost of the Ritual of Purification (purificationRitual)" })
        @Config.RangeInt(min = 0, max = 100000)
        public int purificationtRitualActivationCost;
        @Config.Comment({ "Refresh cost of the Ritual of Purification (purificationRitual)" })
        @Config.RangeInt(min = 0, max = 100000)
        public int purificationRitualRefreshCost;
        @Config.Comment({ "Minimum amount of Life Essence (in mB) required to start the Ritual of Purification" })
        @Config.RangeInt(min = 0, max = 100000)
        public int purificationRitualMinLP;
        @Config.Comment({ "Amount of Life Essence (in mB) per mB of Refined Life Essence" })
        @Config.RangeInt(min = 1, max = 10000)
        public int refinedLifeEssenceConversion;
        @Config.Comment({ "Activation cost of the Blood Burner Rites (blood_burner)" })
        @Config.RangeInt(min = 0, max = 100000)
        public int bloodBurnerRitualActivationCost;
        @Config.Comment({ "Refresh cost of the Blood Burner Rites (blood_burner)" })
        @Config.RangeInt(min = 0, max = 100000)
        public int bloodBurnerRitualRefreshCost;
        @Config.Comment({ "Network drain of the Blood Burner Rites (multiplied by the rate of RF generated)" })
        @Config.RangeInt(min = 0, max = 100000)
        public int bloodBurnerRitualNetworkCost;
        public ConfigImperfectRituals imperfect;
        
        public ConfigRituals() {
            this.infusionRitual = true;
            this.purificationRitual = true;
            this.bloodBurnerRitual = true;
            this.infusionRitualActivationCost = 10000;
            this.infusionRitualRefreshCost = 100;
            this.purificationtRitualActivationCost = 10000;
            this.purificationRitualRefreshCost = 20;
            this.purificationRitualMinLP = 10000;
            this.refinedLifeEssenceConversion = 10;
            this.bloodBurnerRitualActivationCost = 10000;
            this.bloodBurnerRitualRefreshCost = 200;
            this.bloodBurnerRitualNetworkCost = 1000;
            this.imperfect = new ConfigImperfectRituals();
        }
    }
    
    public static class ConfigImperfectRituals
    {
        public boolean imperfectLightning;
        public boolean imperfectEnchantReset;
        public boolean imperfectIce;
        public boolean imperfectSnow;
        @Config.Comment({ "Activation cost of the Imperfect Lightning Ritual" })
        @Config.RangeInt(min = 0, max = 100000)
        public int imperfectLightningActivationCost;
        @Config.Comment({ "Activation cost of the Enchant Reset Ritual" })
        @Config.RangeInt(min = 0, max = 100000)
        public int imperfectEnchantResetActivationCost;
        @Config.Comment({ "Activation cost of the Imperfect Lightning Ritual" })
        @Config.RangeInt(min = 0, max = 100000)
        public int imperfectIceActivationCost;
        @Config.Comment({ "Activation cost of the Imperfect Lightning Ritual" })
        @Config.RangeInt(min = 0, max = 100000)
        public int imperfectSnowActivationCost;
        
        public ConfigImperfectRituals() {
            this.imperfectLightning = true;
            this.imperfectEnchantReset = true;
            this.imperfectIce = true;
            this.imperfectSnow = true;
            this.imperfectLightningActivationCost = 5000;
            this.imperfectEnchantResetActivationCost = 5000;
            this.imperfectIceActivationCost = 500;
            this.imperfectSnowActivationCost = 500;
        }
    }
    
    public static class ConfigMisc
    {
        @Config.Comment({ "Should be set to false when another mod adds in its own Ore-Dict glass shards" })
        public boolean doGlassShardsDrop;
        @Config.Comment({ "Should glass/bleeding cause less drops" })
        public boolean glassDeathLessDrops;
        @Config.Comment({ "The max range for anything that uses raytracing (Ender Sigil, Lightning Sigil, etc.)" })
        @Config.RangeDouble(min = 1.0, max = 256.0)
        public double rayTraceRange;
        
        public ConfigMisc() {
            this.doGlassShardsDrop = true;
            this.glassDeathLessDrops = true;
            this.rayTraceRange = 64.0;
        }
    }
    
    public static class ConfigCompat
    {
        public boolean tconstructCompatEnabled;
        
        public ConfigCompat() {
            this.tconstructCompatEnabled = true;
        }
    }
}
