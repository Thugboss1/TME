// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config;

import mekanism.common.config.options.FloatOption;
import mekanism.common.config.options.IntOption;
import mekanism.common.config.options.DoubleOption;
import mekanism.common.util.FieldsAreNonnullByDefault;

@FieldsAreNonnullByDefault
public class ToolsConfig extends BaseConfig
{
    public final DoubleOption armorSpawnRate;
    public final ArmorBalance armorOBSIDIAN;
    public final ArmorBalance armorLAZULI;
    public final ArmorBalance armorOSMIUM;
    public final ArmorBalance armorBRONZE;
    public final ArmorBalance armorGLOWSTONE;
    public final ArmorBalance armorSTEEL;
    public final ToolBalance toolOBSIDIAN;
    public final ToolBalance toolOBSIDIAN2;
    public final ToolBalance toolLAZULI;
    public final ToolBalance toolLAZULI2;
    public final ToolBalance toolOSMIUM;
    public final ToolBalance toolOSMIUM2;
    public final ToolBalance toolBRONZE;
    public final ToolBalance toolBRONZE2;
    public final ToolBalance toolGLOWSTONE;
    public final ToolBalance toolGLOWSTONE2;
    public final ToolBalance toolSTEEL;
    public final ToolBalance toolSTEEL2;
    
    public ToolsConfig() {
        this.armorSpawnRate = new DoubleOption(this, "tools.general", "MobArmorSpawnRate", 0.03, "The chance that Mekanism Armor can spawn on mobs.", 0.0, 1.0);
        this.armorOBSIDIAN = new ArmorBalance((BaseConfig)this, "obsidian", 50, 5, 8, 12, 5, 40, 4.0f);
        this.armorLAZULI = new ArmorBalance((BaseConfig)this, "lapis", 13, 2, 6, 5, 2, 8, 0.0f);
        this.armorOSMIUM = new ArmorBalance((BaseConfig)this, "osmium", 30, 3, 6, 5, 3, 12, 1.0f);
        this.armorBRONZE = new ArmorBalance((BaseConfig)this, "bronze", 35, 2, 5, 6, 3, 10, 0.0f);
        this.armorGLOWSTONE = new ArmorBalance((BaseConfig)this, "glowstone", 18, 3, 6, 7, 3, 18, 0.0f);
        this.armorSTEEL = new ArmorBalance((BaseConfig)this, "steel", 40, 3, 6, 7, 3, 10, 1.0f);
        this.toolOBSIDIAN = new ToolBalance((BaseConfig)this, "obsidian", "regular", 3, 2500, 20.0f, 10, 40, 12.0f, -2.0f);
        this.toolOBSIDIAN2 = new ToolBalance(this, "obsidian", "paxel", 3, 3000, 25.0f, 10, 50);
        this.toolLAZULI = new ToolBalance((BaseConfig)this, "lapis", "regular", 2, 200, 5.0f, 2, 8, 8.0f, -3.1f);
        this.toolLAZULI2 = new ToolBalance(this, "lapis", "paxel", 2, 250, 6.0f, 4, 10);
        this.toolOSMIUM = new ToolBalance((BaseConfig)this, "osmium", "regular", 2, 500, 10.0f, 4, 12, 8.0f, -3.0f);
        this.toolOSMIUM2 = new ToolBalance(this, "osmium", "paxel", 3, 700, 12.0f, 5, 16);
        this.toolBRONZE = new ToolBalance((BaseConfig)this, "bronze", "regular", 2, 800, 14.0f, 6, 10, 8.0f, -3.1f);
        this.toolBRONZE2 = new ToolBalance(this, "bronze", "paxel", 3, 1100, 16.0f, 10, 14);
        this.toolGLOWSTONE = new ToolBalance((BaseConfig)this, "glowstone", "regular", 2, 300, 14.0f, 5, 18, 8.0f, -3.1f);
        this.toolGLOWSTONE2 = new ToolBalance(this, "glowstone", "paxel", 2, 450, 18.0f, 5, 22);
        this.toolSTEEL = new ToolBalance((BaseConfig)this, "steel", "regular", 3, 850, 14.0f, 4, 10, 8.0f, -3.0f);
        this.toolSTEEL2 = new ToolBalance(this, "steel", "paxel", 3, 1250, 18.0f, 8, 14);
    }
    
    @FieldsAreNonnullByDefault
    public static class ArmorBalance
    {
        public final IntOption durability;
        public final IntOption feetProtection;
        public final IntOption legsProtection;
        public final IntOption chestProtection;
        public final IntOption headProtection;
        public final IntOption enchantability;
        public final FloatOption toughness;
        
        private ArmorBalance(final BaseConfig owner, final String toolKey, final int durabilityDefault, final int feetProtectionDefault, final int legsProtectionDefault, final int chestProtectionDefault, final int headProtectionDefault, final int enchantabilityDefault, final float toughnessDefault) {
            final String category = "tools.armor-balance." + toolKey;
            final String protectionCategory = category + ".protection";
            this.durability = new IntOption(owner, category, "durability", durabilityDefault, "Base durability of " + toolKey + " armor.");
            final String protectionComment = "Protection value of " + toolKey;
            this.feetProtection = new IntOption(owner, protectionCategory, "feet", feetProtectionDefault, protectionComment + " boots.");
            this.legsProtection = new IntOption(owner, protectionCategory, "legs", legsProtectionDefault, protectionComment + " leggings.");
            this.chestProtection = new IntOption(owner, protectionCategory, "chest", chestProtectionDefault, protectionComment + " chestplates.");
            this.headProtection = new IntOption(owner, protectionCategory, "head", headProtectionDefault, protectionComment + " helmets.");
            this.enchantability = new IntOption(owner, category, "enchantability", enchantabilityDefault, "Natural enchantability factor of " + toolKey + " armor.");
            this.toughness = new FloatOption(owner, category, "toughness", toughnessDefault, "Base armor toughness value of " + toolKey + " armor.");
            this.durability.setRequiresGameRestart(true);
            this.feetProtection.setRequiresGameRestart(true);
            this.legsProtection.setRequiresGameRestart(true);
            this.chestProtection.setRequiresGameRestart(true);
            this.headProtection.setRequiresGameRestart(true);
            this.enchantability.setRequiresGameRestart(true);
            this.toughness.setRequiresGameRestart(true);
        }
    }
    
    @FieldsAreNonnullByDefault
    public static class ToolBalance
    {
        public final IntOption harvestLevel;
        public final IntOption maxUses;
        public final FloatOption efficiency;
        public final IntOption damage;
        public final IntOption enchantability;
        public final FloatOption axeAttackDamage;
        public final FloatOption axeAttackSpeed;
        
        private ToolBalance(final BaseConfig owner, final String toolKey, final String variant, final int harvestLevelDefault, final int maxUsesDefault, final float efficiencyDefault, final int damageDefault, final int enchantabilityDefault, final float axeAttackDamageDefault, final float axeAttackSpeedDefault) {
            final String category = "tools.tool-balance." + toolKey + "." + variant;
            this.harvestLevel = new IntOption(owner, category, "harvestLevel", harvestLevelDefault, "Harvest level of " + toolKey + " tools.");
            this.maxUses = new IntOption(owner, category, "maxUses", maxUsesDefault, "Maximum durability of " + toolKey + " tools.");
            this.efficiency = new FloatOption(owner, category, "efficiency", efficiencyDefault, "Base speed of " + toolKey + ".");
            this.damage = new IntOption(owner, category, "damage", damageDefault, "Base attack damage of " + toolKey + ".");
            this.enchantability = new IntOption(owner, category, "enchantability", enchantabilityDefault, "Natural enchantability factor of " + toolKey + ".");
            if (variant.equals("regular")) {
                this.axeAttackDamage = new FloatOption(owner, category, "axeAttackDamage", axeAttackDamageDefault, "Base attack damage of a " + toolKey + " axe.");
                this.axeAttackSpeed = new FloatOption(owner, category, "axeAttackSpeed", axeAttackSpeedDefault, "Base attack speed of a " + toolKey + " axe.");
            }
            else {
                this.axeAttackDamage = new FloatOption(BaseConfig.NULL_OWNER, "", "");
                this.axeAttackSpeed = new FloatOption(BaseConfig.NULL_OWNER, "", "");
            }
            this.harvestLevel.setRequiresGameRestart(true);
            this.maxUses.setRequiresGameRestart(true);
            this.efficiency.setRequiresGameRestart(true);
            this.damage.setRequiresGameRestart(true);
            this.enchantability.setRequiresGameRestart(true);
            this.axeAttackDamage.setRequiresGameRestart(true);
            this.axeAttackSpeed.setRequiresGameRestart(true);
        }
        
        public ToolBalance(final BaseConfig owner, final String toolKey, final String variant, final int harvestLevelDefault, final int maxUsesDefault, final float efficiencyDefault, final int damageDefault, final int enchantabilityDefault) {
            this(owner, toolKey, variant, harvestLevelDefault, maxUsesDefault, efficiencyDefault, damageDefault, enchantabilityDefault, 0.0f, 0.0f);
            if (!variant.equals("paxel")) {
                throw new IllegalStateException("Wrong constructor, only paxel can use this");
            }
        }
    }
}
