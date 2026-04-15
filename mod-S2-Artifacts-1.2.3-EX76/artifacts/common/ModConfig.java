// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common;

import net.minecraftforge.common.config.Config;

@Config(modid = "artifacts", name = "Artifacts", category = "")
public class ModConfig
{
    public static General general;
    public static Client client;
    
    static {
        ModConfig.general = new General();
        ModConfig.client = new Client();
    }
    
    public static class General
    {
        @Config.RangeDouble(min = 0.0)
        @Config.Comment({ "per-chunk chance an underground chest is attempted to generate, from y = 1 to y = 45", "setting this to 0 prevents underground chests from generating", "for values higher than 1, the amount of per-chunk attempts lies between floor(value) and ceil(value)" })
        public double undergroundChestChance;
        @Config.Comment({ "list of dimensions underground chests can spawn in (separated by commas)" })
        public String undergroundChestDimensions;
        @Config.RangeDouble(min = 0.0, max = 1.0)
        @Config.Comment({ "chance for a mimic to spawn instead of an underground chest", "setting this to 0 prevents underground mimics from generating" })
        public double undergroundChestMimicRatio;
        @Config.RangeDouble(min = 0.0)
        @Config.Comment({ "per-chunk chance an underwater shrine is attempted to generate, from y = 255 to y = 1, with at least 20 water blocks between the ocean surface and floor", "setting this to 0 prevents underwater shrines from generating", "for values higher than 1, the amount of per-chunk attempts lies between floor(value) and ceil(value)" })
        public double underwaterShrineChance;
        @Config.Comment({ "list of dimensions underwater shrines can spawn in (separated by commas)" })
        public String underwaterShrineDimensions;
        @Config.Comment({ "whether animals can drop everlasting food" })
        public boolean enableEverlastingFood;
        @Config.RangeInt(min = 0)
        @Config.Comment({ "Minimum amount of falling stars that spawn when struck while wearing a star cloak" })
        public int starCloakStarsMin;
        @Config.RangeInt(min = 0)
        @Config.Comment({ "Maximum amount of falling stars that spawn when struck while wearing a star cloak" })
        public int starCloakStarsMax;
        @Config.RangeInt(min = 0)
        @Config.Comment({ "Hallow star damage when striking an entity" })
        public int starCloakDamage;
        @Config.RangeInt(min = 1)
        @Config.Comment({ "Attack damage boost for power glove, mechanical glove & fire gauntlet" })
        public int attackDamageBoost;
        
        public General() {
            this.undergroundChestChance = 0.35;
            this.undergroundChestDimensions = "0";
            this.undergroundChestMimicRatio = 0.4;
            this.underwaterShrineChance = 0.001;
            this.underwaterShrineDimensions = "0";
            this.enableEverlastingFood = true;
            this.starCloakStarsMin = 3;
            this.starCloakStarsMax = 8;
            this.starCloakDamage = 4;
            this.attackDamageBoost = 3;
        }
    }
    
    public static class Client
    {
        @Config.Comment({ "tooltips are always shown when enabled" })
        public boolean alwaysShowTooltip;
        
        public Client() {
            this.alwaysShowTooltip = false;
        }
    }
}
