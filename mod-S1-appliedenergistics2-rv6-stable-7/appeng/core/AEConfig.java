// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import appeng.util.Platform;
import appeng.items.materials.MaterialType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.common.config.Property;
import appeng.core.settings.TickRates;
import java.util.Arrays;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import appeng.api.config.SearchBoxMode;
import appeng.api.config.TerminalStyle;
import appeng.api.config.YesNo;
import appeng.api.config.Settings;
import com.google.common.collect.Sets;
import appeng.api.config.CondenserOutput;
import appeng.api.config.PowerMultiplier;
import net.minecraftforge.common.MinecraftForge;
import java.util.function.Function;
import java.util.stream.Stream;
import appeng.util.ConfigManager;
import java.util.Set;
import appeng.api.config.PowerUnits;
import java.io.File;
import appeng.core.features.AEFeature;
import java.util.EnumSet;
import appeng.api.util.IConfigManager;
import appeng.util.IConfigManagerHost;
import appeng.api.util.IConfigurableObject;
import net.minecraftforge.common.config.Configuration;

public final class AEConfig extends Configuration implements IConfigurableObject, IConfigManagerHost
{
    public static final String VERSION = "rv6-stable-7";
    public static final String CHANNEL = "stable";
    public static final String PACKET_CHANNEL = "AE";
    private static AEConfig instance;
    private static final String[] ORES_VANILLA;
    private static final String[] ORES_AE;
    private static final String[] ORES_COMMON;
    private static final String[] ORES_MISC;
    private static final double DEFAULT_IC2_EXCHANGE = 2.0;
    private static final double DEFAULT_RF_EXCHANGE = 0.5;
    private final IConfigManager settings;
    private final EnumSet<AEFeature> featureFlags;
    private final File configFile;
    private boolean updatable;
    private boolean removeCrashingItemsOnLoad;
    private int formationPlaneEntityLimit;
    private boolean enableEffects;
    private boolean useLargeFonts;
    private boolean useColoredCraftingStatus;
    private boolean disableColoredCableRecipesInJEI;
    private int craftingCalculationTimePerTick;
    private PowerUnits selectedPowerUnit;
    private final int[] craftByStacks;
    private final int[] priorityByStacks;
    private final int[] levelByStacks;
    private final int[] levelByMillibuckets;
    private int storageProviderID;
    private int storageDimensionID;
    private double spatialPowerExponent;
    private double spatialPowerMultiplier;
    private String[] grinderOres;
    private Set<String> grinderBlackList;
    private double oreDoublePercentage;
    private int wirelessTerminalBattery;
    private int entropyManipulatorBattery;
    private int matterCannonBattery;
    private int portableCellBattery;
    private int colorApplicatorBattery;
    private int chargedStaffBattery;
    private float spawnChargedChance;
    private int quartzOresPerCluster;
    private int quartzOresClusterAmount;
    private int chargedChange;
    private int minMeteoriteDistance;
    private int minMeteoriteDistanceSq;
    private double meteoriteClusterChance;
    private int meteoriteMaximumSpawnHeight;
    private int[] meteoriteDimensionWhitelist;
    private double wirelessBaseCost;
    private double wirelessCostMultiplier;
    private double wirelessTerminalDrainMultiplier;
    private double wirelessBaseRange;
    private double wirelessBoosterRangeMultiplier;
    private double wirelessBoosterExp;
    private double wirelessHighWirelessCount;
    public static final double TUNNEL_POWER_LOSS = 0.05;
    
    private AEConfig(final File configFile) {
        super(configFile);
        this.settings = new ConfigManager(this);
        this.featureFlags = EnumSet.noneOf(AEFeature.class);
        this.updatable = false;
        this.removeCrashingItemsOnLoad = false;
        this.formationPlaneEntityLimit = 128;
        this.enableEffects = true;
        this.useLargeFonts = false;
        this.disableColoredCableRecipesInJEI = true;
        this.craftingCalculationTimePerTick = 5;
        this.selectedPowerUnit = PowerUnits.AE;
        this.craftByStacks = new int[] { 1, 10, 100, 1000 };
        this.priorityByStacks = new int[] { 1, 10, 100, 1000 };
        this.levelByStacks = new int[] { 1, 10, 100, 1000 };
        this.levelByMillibuckets = new int[] { 10, 100, 1000, 10000 };
        this.storageProviderID = -1;
        this.storageDimensionID = -1;
        this.spatialPowerExponent = 1.35;
        this.spatialPowerMultiplier = 1250.0;
        this.grinderOres = Stream.of(new String[][] { AEConfig.ORES_VANILLA, AEConfig.ORES_AE, AEConfig.ORES_COMMON, AEConfig.ORES_MISC }).flatMap((Function<? super String[], ? extends Stream<?>>)Stream::of).toArray(String[]::new);
        this.oreDoublePercentage = 90.0;
        this.wirelessTerminalBattery = 1600000;
        this.entropyManipulatorBattery = 200000;
        this.matterCannonBattery = 200000;
        this.portableCellBattery = 20000;
        this.colorApplicatorBattery = 20000;
        this.chargedStaffBattery = 8000;
        this.spawnChargedChance = 0.92f;
        this.quartzOresPerCluster = 4;
        this.quartzOresClusterAmount = 15;
        this.chargedChange = 4;
        this.minMeteoriteDistance = 707;
        this.minMeteoriteDistanceSq = this.minMeteoriteDistance * this.minMeteoriteDistance;
        this.meteoriteClusterChance = 0.1;
        this.meteoriteMaximumSpawnHeight = 180;
        this.meteoriteDimensionWhitelist = new int[] { 0 };
        this.wirelessBaseCost = 8.0;
        this.wirelessCostMultiplier = 1.0;
        this.wirelessTerminalDrainMultiplier = 1.0;
        this.wirelessBaseRange = 16.0;
        this.wirelessBoosterRangeMultiplier = 1.0;
        this.wirelessBoosterExp = 1.5;
        this.wirelessHighWirelessCount = 64.0;
        this.configFile = configFile;
        MinecraftForge.EVENT_BUS.register((Object)this);
        PowerUnits.EU.conversionRatio = this.get("PowerRatios", "IC2", 2.0).getDouble(2.0);
        PowerUnits.RF.conversionRatio = this.get("PowerRatios", "ForgeEnergy", 0.5).getDouble(0.5);
        final double usageEffective = this.get("PowerRatios", "UsageMultiplier", 1.0).getDouble(1.0);
        PowerMultiplier.CONFIG.multiplier = Math.max(0.01, usageEffective);
        CondenserOutput.MATTER_BALLS.requiredPower = this.get("Condenser", "MatterBalls", 256).getInt(256);
        CondenserOutput.SINGULARITY.requiredPower = this.get("Condenser", "Singularity", 256000).getInt(256000);
        this.removeCrashingItemsOnLoad = this.get("general", "removeCrashingItemsOnLoad", false, "Will auto-remove items that crash when being loaded from storage. This will destroy those items instead of crashing the game!").getBoolean();
        this.setCategoryComment("GrindStone", "Creates recipe of the following pattern automatically: '1 oreTYPE => 2 dustTYPE' and '(1 ingotTYPE or 1 crystalTYPE or 1 gemTYPE) => 1 dustTYPE'");
        this.grinderOres = this.get("GrindStone", "grinderOres", this.grinderOres, "The list of types to handle. Specify without a prefix like ore or dust.").getStringList();
        this.grinderBlackList = Sets.newHashSet((Object[])this.get("GrindStone", "blacklist", new String[0], "Blacklists the exact oredict name from being handled by any recipe.").getStringList());
        this.oreDoublePercentage = this.get("GrindStone", "oreDoublePercentage", this.oreDoublePercentage, "Chance to actually get an output with stacksize > 1.").getDouble(this.oreDoublePercentage);
        this.settings.registerSetting(Settings.SEARCH_TOOLTIPS, YesNo.YES);
        this.settings.registerSetting(Settings.TERMINAL_STYLE, TerminalStyle.TALL);
        this.settings.registerSetting(Settings.SEARCH_MODE, SearchBoxMode.AUTOSEARCH);
        this.spawnChargedChance = (float)(1.0 - this.get("worldGen", "spawnChargedChance", 1.0 - this.spawnChargedChance).getDouble(1.0 - this.spawnChargedChance));
        this.minMeteoriteDistance = this.get("worldGen", "minMeteoriteDistance", this.minMeteoriteDistance).getInt(this.minMeteoriteDistance);
        this.meteoriteClusterChance = this.get("worldGen", "meteoriteClusterChance", this.meteoriteClusterChance).getDouble(this.meteoriteClusterChance);
        this.meteoriteMaximumSpawnHeight = this.get("worldGen", "meteoriteMaximumSpawnHeight", this.meteoriteMaximumSpawnHeight).getInt(this.meteoriteMaximumSpawnHeight);
        this.meteoriteDimensionWhitelist = this.get("worldGen", "meteoriteDimensionWhitelist", this.meteoriteDimensionWhitelist).getIntList();
        this.quartzOresPerCluster = this.get("worldGen", "quartzOresPerCluster", this.quartzOresPerCluster).getInt(this.quartzOresPerCluster);
        this.quartzOresClusterAmount = this.get("worldGen", "quartzOresClusterAmount", this.quartzOresClusterAmount).getInt(this.quartzOresClusterAmount);
        this.minMeteoriteDistanceSq = this.minMeteoriteDistance * this.minMeteoriteDistance;
        this.addCustomCategoryComment("wireless", "Range= wirelessBaseRange + wirelessBoosterRangeMultiplier * Math.pow( boosters, wirelessBoosterExp )\nPowerDrain= wirelessBaseCost + wirelessCostMultiplier * Math.pow( boosters, 1 + boosters / wirelessHighWirelessCount )");
        this.wirelessBaseCost = this.get("wireless", "wirelessBaseCost", this.wirelessBaseCost).getDouble(this.wirelessBaseCost);
        this.wirelessCostMultiplier = this.get("wireless", "wirelessCostMultiplier", this.wirelessCostMultiplier).getDouble(this.wirelessCostMultiplier);
        this.wirelessBaseRange = this.get("wireless", "wirelessBaseRange", this.wirelessBaseRange).getDouble(this.wirelessBaseRange);
        this.wirelessBoosterRangeMultiplier = this.get("wireless", "wirelessBoosterRangeMultiplier", this.wirelessBoosterRangeMultiplier).getDouble(this.wirelessBoosterRangeMultiplier);
        this.wirelessBoosterExp = this.get("wireless", "wirelessBoosterExp", this.wirelessBoosterExp).getDouble(this.wirelessBoosterExp);
        this.wirelessTerminalDrainMultiplier = this.get("wireless", "wirelessTerminalDrainMultiplier", this.wirelessTerminalDrainMultiplier).getDouble(this.wirelessTerminalDrainMultiplier);
        this.formationPlaneEntityLimit = this.get("automation", "formationPlaneEntityLimit", this.formationPlaneEntityLimit).getInt(this.formationPlaneEntityLimit);
        this.wirelessTerminalBattery = this.get("battery", "wirelessTerminal", this.wirelessTerminalBattery).getInt(this.wirelessTerminalBattery);
        this.chargedStaffBattery = this.get("battery", "chargedStaff", this.chargedStaffBattery).getInt(this.chargedStaffBattery);
        this.entropyManipulatorBattery = this.get("battery", "entropyManipulator", this.entropyManipulatorBattery).getInt(this.entropyManipulatorBattery);
        this.portableCellBattery = this.get("battery", "portableCell", this.portableCellBattery).getInt(this.portableCellBattery);
        this.colorApplicatorBattery = this.get("battery", "colorApplicator", this.colorApplicatorBattery).getInt(this.colorApplicatorBattery);
        this.matterCannonBattery = this.get("battery", "matterCannon", this.matterCannonBattery).getInt(this.matterCannonBattery);
        this.clientSync();
        this.addCustomCategoryComment("features", "Warning: Disabling a feature may disable other features depending on it.");
        for (final AEFeature feature : AEFeature.values()) {
            if (feature.isVisible()) {
                final Property option = this.get("Features." + feature.category(), feature.key(), feature.isEnabled(), feature.comment());
                if (option.getBoolean(feature.isEnabled())) {
                    this.featureFlags.add(feature);
                }
            }
            else {
                this.featureFlags.add(feature);
            }
        }
        final ModContainer imb = Loader.instance().getIndexedModList().get("ImmibisCore");
        if (imb != null) {
            final List<String> version = Arrays.asList("59.0.0", "59.0.1", "59.0.2");
            if (version.contains(imb.getVersion())) {
                this.featureFlags.remove(AEFeature.ALPHA_PASS);
            }
        }
        try {
            this.selectedPowerUnit = PowerUnits.valueOf(this.get("Client", "PowerUnit", this.selectedPowerUnit.name(), this.getListComment(this.selectedPowerUnit)).getString());
        }
        catch (final Throwable t) {
            this.selectedPowerUnit = PowerUnits.AE;
        }
        for (final TickRates tr : TickRates.values()) {
            tr.Load(this);
        }
        if (this.isFeatureEnabled(AEFeature.SPATIAL_IO)) {
            this.storageProviderID = this.get("spatialio", "storageProviderID", this.storageProviderID).getInt(this.storageProviderID);
            this.storageDimensionID = this.get("spatialio", "storageDimensionID", this.storageDimensionID).getInt(this.storageDimensionID);
            this.spatialPowerMultiplier = this.get("spatialio", "spatialPowerMultiplier", this.spatialPowerMultiplier).getDouble(this.spatialPowerMultiplier);
            this.spatialPowerExponent = this.get("spatialio", "spatialPowerExponent", this.spatialPowerExponent).getDouble(this.spatialPowerExponent);
        }
        if (this.isFeatureEnabled(AEFeature.CRAFTING_CPU)) {
            this.craftingCalculationTimePerTick = this.get("craftingCPU", "craftingCalculationTimePerTick", this.craftingCalculationTimePerTick).getInt(this.craftingCalculationTimePerTick);
        }
        this.updatable = true;
    }
    
    public static void init(final File configFile) {
        AEConfig.instance = new AEConfig(configFile);
    }
    
    public static AEConfig instance() {
        return AEConfig.instance;
    }
    
    private void clientSync() {
        this.disableColoredCableRecipesInJEI = this.get("Client", "disableColoredCableRecipesInJEI", true).getBoolean(true);
        this.enableEffects = this.get("Client", "enableEffects", true).getBoolean(true);
        this.useLargeFonts = this.get("Client", "useTerminalUseLargeFont", false).getBoolean(false);
        this.useColoredCraftingStatus = this.get("Client", "useColoredCraftingStatus", true).getBoolean(true);
        for (int btnNum = 0; btnNum < 4; ++btnNum) {
            final Property cmb = this.get("Client", "craftAmtButton" + (btnNum + 1), this.craftByStacks[btnNum]);
            final Property pmb = this.get("Client", "priorityAmtButton" + (btnNum + 1), this.priorityByStacks[btnNum]);
            final Property lmb = this.get("Client", "levelAmtButton" + (btnNum + 1), this.levelByStacks[btnNum]);
            final int buttonCap = (int)(Math.pow(10.0, btnNum + 1) - 1.0);
            this.craftByStacks[btnNum] = Math.abs(cmb.getInt(this.craftByStacks[btnNum]));
            this.priorityByStacks[btnNum] = Math.abs(pmb.getInt(this.priorityByStacks[btnNum]));
            this.levelByStacks[btnNum] = Math.abs(pmb.getInt(this.levelByStacks[btnNum]));
            cmb.setComment("Controls buttons on Crafting Screen : Capped at " + buttonCap);
            pmb.setComment("Controls buttons on Priority Screen : Capped at " + buttonCap);
            lmb.setComment("Controls buttons on Level Emitter Screen : Capped at " + buttonCap);
            this.craftByStacks[btnNum] = Math.min(this.craftByStacks[btnNum], buttonCap);
            this.priorityByStacks[btnNum] = Math.min(this.priorityByStacks[btnNum], buttonCap);
            this.levelByStacks[btnNum] = Math.min(this.levelByStacks[btnNum], buttonCap);
        }
        for (final Settings e : this.settings.getSettings()) {
            final String Category = "Client";
            Enum<?> value = this.settings.getSetting(e);
            final Property p = this.get("Client", e.name(), value.name(), this.getListComment(value));
            try {
                value = Enum.valueOf(value.getClass(), p.getString());
            }
            catch (final IllegalArgumentException er) {
                AELog.info("Invalid value '" + p.getString() + "' for " + e.name() + " using '" + value.name() + "' instead", new Object[0]);
            }
            this.settings.putSetting(e, value);
        }
    }
    
    private String getListComment(final Enum value) {
        String comment = null;
        if (value != null) {
            final EnumSet set = EnumSet.allOf(value.getClass());
            for (final Object Oeg : set) {
                final Enum eg = (Enum)Oeg;
                if (comment == null) {
                    comment = "Possible Values: " + eg.name();
                }
                else {
                    comment = comment + ", " + eg.name();
                }
            }
        }
        return comment;
    }
    
    public boolean isFeatureEnabled(final AEFeature f) {
        return this.featureFlags.contains(f);
    }
    
    public boolean areFeaturesEnabled(final Collection<AEFeature> features) {
        return this.featureFlags.containsAll(features);
    }
    
    public double wireless_getDrainRate(final double range) {
        return this.wirelessTerminalDrainMultiplier * range;
    }
    
    public double wireless_getMaxRange(final int boosters) {
        return this.wirelessBaseRange + this.wirelessBoosterRangeMultiplier * Math.pow(boosters, this.wirelessBoosterExp);
    }
    
    public double wireless_getPowerDrain(final int boosters) {
        return this.wirelessBaseCost + this.wirelessCostMultiplier * Math.pow(boosters, 1.0 + boosters / this.wirelessHighWirelessCount);
    }
    
    public Property get(final String category, final String key, final String defaultValue, final String comment, final Property.Type type) {
        final Property prop = super.get(category, key, defaultValue, comment, type);
        if (prop != null && !category.equals("Client")) {
            prop.setRequiresMcRestart(true);
        }
        return prop;
    }
    
    public void save() {
        if (this.isFeatureEnabled(AEFeature.SPATIAL_IO)) {
            this.get("spatialio", "storageProviderID", this.storageProviderID).set(this.storageProviderID);
            this.get("spatialio", "storageDimensionID", this.storageDimensionID).set(this.storageDimensionID);
        }
        this.get("Client", "PowerUnit", this.selectedPowerUnit.name(), this.getListComment(this.selectedPowerUnit)).set(this.selectedPowerUnit.name());
        if (this.hasChanged()) {
            super.save();
        }
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent eventArgs) {
        if (eventArgs.getModID().equals("appliedenergistics2")) {
            this.clientSync();
        }
    }
    
    public boolean disableColoredCableRecipesInJEI() {
        return this.disableColoredCableRecipesInJEI;
    }
    
    public String getFilePath() {
        return this.configFile.toString();
    }
    
    public boolean useAEVersion(final MaterialType mt) {
        if (this.isFeatureEnabled(AEFeature.WEBSITE_RECIPES)) {
            return true;
        }
        this.setCategoryComment("OreCamouflage", "AE2 Automatically uses alternative ores present in your instance of MC to blend better with its surroundings, if you prefer you can disable this selectively using these flags; Its important to note, that some if these items even if enabled may not be craftable in game because other items are overriding their recipes.");
        final Property p = this.get("OreCamouflage", mt.name(), true);
        p.setComment("OreDictionary Names: " + mt.getOreName());
        return !p.getBoolean(true);
    }
    
    public void updateSetting(final IConfigManager manager, final Enum setting, final Enum newValue) {
        for (final Settings e : this.settings.getSettings()) {
            if (e == setting) {
                final String Category = "Client";
                final Property p = this.get("Client", e.name(), this.settings.getSetting(e).name(), this.getListComment(newValue));
                p.set(newValue.name());
            }
        }
        if (this.updatable) {
            this.save();
        }
    }
    
    public int getFreeMaterial(final int varID) {
        return this.getFreeIDSLot(varID, "materials");
    }
    
    public int getFreeIDSLot(final int varID, final String category) {
        boolean alreadyUsed = false;
        int min = 0;
        for (final Property p : this.getCategory(category).getValues().values()) {
            final int thisInt = p.getInt();
            if (varID == thisInt) {
                alreadyUsed = true;
            }
            min = Math.max(min, thisInt + 1);
        }
        if (alreadyUsed) {
            if (min < 16383) {
                min = 16383;
            }
            return min;
        }
        return varID;
    }
    
    public int getFreePart(final int varID) {
        return this.getFreeIDSLot(varID, "parts");
    }
    
    public IConfigManager getConfigManager() {
        return this.settings;
    }
    
    public boolean useTerminalUseLargeFont() {
        return this.useLargeFonts;
    }
    
    public int craftItemsByStackAmounts(final int i) {
        return this.craftByStacks[i];
    }
    
    public int priorityByStacksAmounts(final int i) {
        return this.priorityByStacks[i];
    }
    
    public int levelByStackAmounts(final int i) {
        return this.levelByStacks[i];
    }
    
    public int levelByMillyBuckets(final int i) {
        return this.levelByMillibuckets[i];
    }
    
    public Enum getSetting(final String category, final Class<? extends Enum> class1, final Enum myDefault) {
        final String name = class1.getSimpleName();
        final Property p = this.get(category, name, myDefault.name());
        try {
            return (Enum)class1.getField(p.toString()).get(class1);
        }
        catch (final Throwable t) {
            return myDefault;
        }
    }
    
    public void setSetting(final String category, final Enum s) {
        final String name = s.getClass().getSimpleName();
        this.get(category, name, s.name()).set(s.name());
        this.save();
    }
    
    public PowerUnits selectedPowerUnit() {
        return this.selectedPowerUnit;
    }
    
    public void nextPowerUnit(final boolean backwards) {
        this.selectedPowerUnit = Platform.rotateEnum(this.selectedPowerUnit, backwards, Settings.POWER_UNITS.getPossibleValues());
        this.save();
    }
    
    public boolean isRemoveCrashingItemsOnLoad() {
        return this.removeCrashingItemsOnLoad;
    }
    
    public int getFormationPlaneEntityLimit() {
        return this.formationPlaneEntityLimit;
    }
    
    public boolean isEnableEffects() {
        return this.enableEffects;
    }
    
    public boolean isUseLargeFonts() {
        return this.useLargeFonts;
    }
    
    public boolean isUseColoredCraftingStatus() {
        return this.useColoredCraftingStatus;
    }
    
    public boolean isDisableColoredCableRecipesInJEI() {
        return this.disableColoredCableRecipesInJEI;
    }
    
    public int getCraftingCalculationTimePerTick() {
        return this.craftingCalculationTimePerTick;
    }
    
    public PowerUnits getSelectedPowerUnit() {
        return this.selectedPowerUnit;
    }
    
    public int[] getCraftByStacks() {
        return this.craftByStacks;
    }
    
    public int[] getPriorityByStacks() {
        return this.priorityByStacks;
    }
    
    public int[] getLevelByStacks() {
        return this.levelByStacks;
    }
    
    public int getStorageProviderID() {
        return this.storageProviderID;
    }
    
    public int getStorageDimensionID() {
        return this.storageDimensionID;
    }
    
    public double getSpatialPowerExponent() {
        return this.spatialPowerExponent;
    }
    
    public double getSpatialPowerMultiplier() {
        return this.spatialPowerMultiplier;
    }
    
    public String[] getGrinderOres() {
        return this.grinderOres;
    }
    
    public Set<String> getGrinderBlackList() {
        return this.grinderBlackList;
    }
    
    public double getOreDoublePercentage() {
        return this.oreDoublePercentage;
    }
    
    public int getWirelessTerminalBattery() {
        return this.wirelessTerminalBattery;
    }
    
    public int getEntropyManipulatorBattery() {
        return this.entropyManipulatorBattery;
    }
    
    public int getMatterCannonBattery() {
        return this.matterCannonBattery;
    }
    
    public int getPortableCellBattery() {
        return this.portableCellBattery;
    }
    
    public int getColorApplicatorBattery() {
        return this.colorApplicatorBattery;
    }
    
    public int getChargedStaffBattery() {
        return this.chargedStaffBattery;
    }
    
    public float getSpawnChargedChance() {
        return this.spawnChargedChance;
    }
    
    public int getQuartzOresPerCluster() {
        return this.quartzOresPerCluster;
    }
    
    public int getQuartzOresClusterAmount() {
        return this.quartzOresClusterAmount;
    }
    
    public int getChargedChange() {
        return this.chargedChange;
    }
    
    public int getMinMeteoriteDistance() {
        return this.minMeteoriteDistance;
    }
    
    public int getMinMeteoriteDistanceSq() {
        return this.minMeteoriteDistanceSq;
    }
    
    public double getMeteoriteClusterChance() {
        return this.meteoriteClusterChance;
    }
    
    public int getMeteoriteMaximumSpawnHeight() {
        return this.meteoriteMaximumSpawnHeight;
    }
    
    public int[] getMeteoriteDimensionWhitelist() {
        return this.meteoriteDimensionWhitelist;
    }
    
    public double getWirelessBaseCost() {
        return this.wirelessBaseCost;
    }
    
    public double getWirelessCostMultiplier() {
        return this.wirelessCostMultiplier;
    }
    
    public double getWirelessTerminalDrainMultiplier() {
        return this.wirelessTerminalDrainMultiplier;
    }
    
    public double getWirelessBaseRange() {
        return this.wirelessBaseRange;
    }
    
    public double getWirelessBoosterRangeMultiplier() {
        return this.wirelessBoosterRangeMultiplier;
    }
    
    public double getWirelessBoosterExp() {
        return this.wirelessBoosterExp;
    }
    
    public double getWirelessHighWirelessCount() {
        return this.wirelessHighWirelessCount;
    }
    
    void setStorageProviderID(final int id) {
        this.storageProviderID = id;
    }
    
    void setStorageDimensionID(final int id) {
        this.storageDimensionID = id;
    }
    
    static {
        ORES_VANILLA = new String[] { "Obsidian", "Ender", "EnderPearl", "Coal", "Iron", "Gold", "Charcoal", "NetherQuartz" };
        ORES_AE = new String[] { "CertusQuartz", "Wheat", "Fluix" };
        ORES_COMMON = new String[] { "Copper", "Tin", "Silver", "Lead", "Bronze" };
        ORES_MISC = new String[] { "Brass", "Platinum", "Nickel", "Invar", "Aluminium", "Electrum", "Osmium", "Zinc" };
    }
}
