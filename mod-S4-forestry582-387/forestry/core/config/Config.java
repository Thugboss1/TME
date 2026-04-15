// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.config;

import java.util.HashSet;
import java.util.Properties;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Iterator;
import net.minecraftforge.common.config.Property;
import forestry.factory.ModuleFactory;
import java.util.Collection;
import java.util.Arrays;
import forestry.apiculture.HiveConfig;
import forestry.core.utils.Translator;
import forestry.core.utils.Log;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import java.io.File;
import forestry.Forestry;
import net.minecraftforge.fml.relauncher.Side;
import forestry.core.fluids.Fluids;
import com.google.common.collect.LinkedListMultimap;
import java.util.ArrayList;
import forestry.mail.gui.GuiMailboxInfo;
import java.util.Set;
import javax.annotation.Nullable;

public class Config
{
    public static final String CATEGORY_COMMON = "common";
    public static final String CATEGORY_FLUIDS = "fluids";
    public static final String CATEGORY_FARM = "farm";
    @Nullable
    public static LocalizedConfiguration configCommon;
    @Nullable
    public static LocalizedConfiguration configFluid;
    @Nullable
    public static String gameMode;
    private static final Set<String> disabledStructures;
    private static final Set<String> disabledFluids;
    private static final Set<String> disabledBlocks;
    public static boolean isDebug;
    public static boolean enableParticleFX;
    public static int humusDegradeDelimiter;
    public static int habitatformerRange;
    public static float habitatformerAreaCostModifier;
    public static float habitatformerAreaSpeedModifier;
    public static boolean pollinateVanillaTrees;
    public static int analyzerEnergyPerWork;
    public static float researchMutationBoostMultiplier;
    public static float maxResearchMutationBoostPercent;
    public static boolean generateApatiteOre;
    public static boolean generateCopperOre;
    public static boolean generateTinOre;
    public static Set<Integer> blacklistedOreDims;
    public static Set<Integer> whitelistedOreDims;
    private static float generateBeehivesAmount;
    public static boolean generateBeehivesDebug;
    public static boolean logHivePlacement;
    public static boolean enableVillagers;
    public static boolean doRetrogen;
    public static boolean forceRetrogen;
    public static boolean enableBackpackResupply;
    private static boolean craftingBronzeEnabled;
    public static int farmSize;
    public static float fertilizerModifier;
    public static boolean squareFarms;
    private static boolean enableExUtilEnderLily;
    private static boolean enableExUtilRedOrchid;
    private static boolean enableMagicalCropsSupport;
    public static int planterExtend;
    public static boolean ringFarms;
    public static int ringSize;
    public static boolean spawnWithBook;
    public static boolean mailAlertEnabled;
    public static GuiMailboxInfo.XPosition mailAlertXPosition;
    public static GuiMailboxInfo.YPosition mailAlertYPosition;
    public static boolean craftingStampsEnabled;
    public static final ArrayList<String> collectorStamps;
    public static boolean CapsuleFluidPickup;
    public static boolean nonConsumableCapsules;
    public static int guiTabSpeed;
    public static boolean enableHints;
    public static final LinkedListMultimap<String, String> hints;
    public static boolean enableEnergyStat;
    public static boolean enableRF;
    public static boolean enableMJ;
    public static boolean enableTesla;
    public static EnergyDisplayMode energyDisplayMode;
    public static int charcoalAmountBase;
    public static int charcoalWallCheckRange;
    
    public static boolean isStructureEnabled(final String uid) {
        return !Config.disabledStructures.contains(uid);
    }
    
    public static boolean isFluidEnabled(final Fluids fluidDefinition) {
        return !Config.disabledFluids.contains(fluidDefinition.getTag());
    }
    
    public static boolean isBlockEnabled(final String tag) {
        return !Config.disabledBlocks.contains(tag);
    }
    
    public static boolean isCraftingBronzeEnabled() {
        return Config.craftingBronzeEnabled;
    }
    
    public static double getBeehivesAmount() {
        return Config.generateBeehivesAmount;
    }
    
    public static boolean isExUtilEnderLilyEnabled() {
        return Config.enableExUtilEnderLily;
    }
    
    public static boolean isExUtilRedOrchidEnabled() {
        return Config.enableExUtilRedOrchid;
    }
    
    public static boolean isMagicalCropsSupportEnabled() {
        return Config.enableMagicalCropsSupport;
    }
    
    public static void blacklistOreDim(final int dimID) {
        Config.blacklistedOreDims.add(dimID);
    }
    
    public static void whitelistOreDim(final int dimID) {
        Config.whitelistedOreDims.add(dimID);
    }
    
    public static boolean isValidOreDim(final int dimID) {
        return (Config.blacklistedOreDims.isEmpty() || !Config.blacklistedOreDims.contains(dimID)) && (Config.whitelistedOreDims.isEmpty() || Config.whitelistedOreDims.contains(dimID));
    }
    
    public static void load(final Side side) {
        final File configCommonFile = new File(Forestry.instance.getConfigFolder(), "common.cfg");
        Config.configCommon = new LocalizedConfiguration(configCommonFile, "1.3.0");
        loadConfigCommon(side);
        final File configFluidsFile = new File(Forestry.instance.getConfigFolder(), "fluids.cfg");
        Config.configFluid = new LocalizedConfiguration(configFluidsFile, "1.0.0");
        loadConfigFluids();
        loadHints();
    }
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (!event.getModID().equals("forestry")) {
            return;
        }
        loadConfigCommon(FMLCommonHandler.instance().getSide());
        loadConfigFluids();
    }
    
    private static void loadConfigCommon(final Side side) {
        final String[] gameModes = { "EASY", "NORMAL", "HARD", "OP" };
        Config.gameMode = Config.configCommon.getStringLocalized("difficulty", "game.mode", "EASY", gameModes);
        final boolean recreate = Config.configCommon.getBooleanLocalized("difficulty", "recreate.definitions", false);
        if (recreate) {
            Log.info("Recreating all gamemode definitions from the defaults. This may be caused by an upgrade", new Object[0]);
            final String recreateDefinitionsComment = Translator.translateToLocal("for.config.difficulty.recreate.definitions.comment");
            final Property property = Config.configCommon.get("difficulty", "recreate.definitions", true, recreateDefinitionsComment);
            property.set(false);
        }
        for (final String gameMode : gameModes) {
            final File modeFile = new File(Forestry.instance.getConfigFolder(), String.format("gamemodes/%s.cfg", gameMode));
            if (!modeFile.exists() || recreate) {
                copyFileToFS(modeFile, String.format("/config/forestry/gamemodes/%s.cfg", gameMode));
            }
        }
        Config.doRetrogen = Config.configCommon.getBooleanLocalized("world.generate.retrogen", "normal", Config.doRetrogen);
        Config.forceRetrogen = Config.configCommon.getBooleanLocalized("world.generate.retrogen", "forced", Config.forceRetrogen);
        if (Config.forceRetrogen) {
            final Property property2 = Config.configCommon.get("world.generate.retrogen", "forced", false);
            property2.set(false);
            Log.info("Enabled force retrogen.", new Object[0]);
            Config.doRetrogen = true;
        }
        else if (Config.doRetrogen) {
            Log.info("Enabled retrogen.", new Object[0]);
        }
        Config.generateBeehivesAmount = Config.configCommon.getFloatLocalized("world.generate.beehives", "amount", Config.generateBeehivesAmount, 0.0f, 10.0f);
        Config.generateBeehivesDebug = Config.configCommon.getBooleanLocalized("world.generate.beehives", "debug", Config.generateBeehivesDebug);
        HiveConfig.parse(Config.configCommon);
        Config.generateApatiteOre = Config.configCommon.getBooleanLocalized("world.generate.ore", "apatite", Config.generateApatiteOre);
        Config.generateCopperOre = Config.configCommon.getBooleanLocalized("world.generate.ore", "copper", Config.generateCopperOre);
        Config.generateTinOre = Config.configCommon.getBooleanLocalized("world.generate.ore", "tin", Config.generateTinOre);
        for (final int dimId : Config.configCommon.get("world.generate.ore", "dimBlacklist", new int[0]).getIntList()) {
            Config.blacklistedOreDims.add(dimId);
        }
        for (final int dimId : Config.configCommon.get("world.generate.ore", "dimWhitelist", new int[0]).getIntList()) {
            Config.whitelistedOreDims.add(dimId);
        }
        Config.enableVillagers = Config.configCommon.getBooleanLocalized("world.generate", "villagers", Config.enableVillagers);
        Config.craftingBronzeEnabled = Config.configCommon.getBooleanLocalized("crafting", "bronze", Config.craftingBronzeEnabled);
        Config.craftingStampsEnabled = Config.configCommon.getBooleanLocalized("crafting.stamps", "enabled", true);
        final String[] allStamps = { "1n", "2n", "5n", "10n", "20n", "50n", "100n" };
        final String[] defaultCollectors = { "20n", "50n", "100n" };
        final String[] stamps = Config.configCommon.getStringListLocalized("crafting.stamps", "disabled", defaultCollectors, allStamps);
        try {
            Config.collectorStamps.addAll(Arrays.asList(stamps));
        }
        catch (final RuntimeException ex) {
            Log.warning("Failed to read config for 'crafting.stamps.disabled', setting to default.", new Object[0]);
            final Property property3 = Config.configCommon.get("crafting.stamps", "disabled", defaultCollectors);
            property3.setToDefault();
            Config.collectorStamps.addAll(Arrays.asList(defaultCollectors));
        }
        Config.pollinateVanillaTrees = Config.configCommon.getBooleanLocalized("genetics", "pollinate.vanilla.trees", Config.pollinateVanillaTrees);
        Config.analyzerEnergyPerWork = Config.configCommon.getIntLocalized("genetics", "analyzerblock.energy.use", 20320, 0, 100000);
        Config.researchMutationBoostMultiplier = Config.configCommon.getFloatLocalized("genetics.research.boost", "multiplier", Config.researchMutationBoostMultiplier, 1.0f, 1000.0f);
        Config.maxResearchMutationBoostPercent = Config.configCommon.getFloatLocalized("genetics.research.boost", "max.percent", Config.maxResearchMutationBoostPercent, 0.0f, 100.0f);
        Config.enableBackpackResupply = Config.configCommon.getBooleanLocalized("performance", "backpacks.resupply", Config.enableBackpackResupply);
        Config.humusDegradeDelimiter = Config.configCommon.getIntLocalized("tweaks.humus", "degradeDelimiter", Config.humusDegradeDelimiter, 1, 10);
        if (side == Side.CLIENT) {
            Config.mailAlertEnabled = Config.configCommon.getBooleanLocalized("tweaks.gui.mail.alert", "enabled", Config.mailAlertEnabled);
            Config.mailAlertXPosition = Config.configCommon.getEnumLocalized("tweaks.gui.mail.alert", "xPosition", Config.mailAlertXPosition, GuiMailboxInfo.XPosition.values());
            Config.mailAlertYPosition = Config.configCommon.getEnumLocalized("tweaks.gui.mail.alert", "yPosition", Config.mailAlertYPosition, GuiMailboxInfo.YPosition.values());
            Config.guiTabSpeed = Config.configCommon.getIntLocalized("tweaks.gui.tabs", "speed", Config.guiTabSpeed, 1, 50);
            Config.enableHints = Config.configCommon.getBooleanLocalized("tweaks.gui.tabs", "hints", Config.enableHints);
            Config.enableEnergyStat = Config.configCommon.getBooleanLocalized("tweaks.gui.tabs", "energy", Config.enableEnergyStat);
            Config.enableParticleFX = Config.configCommon.getBooleanLocalized("performance", "particleFX", Config.enableParticleFX);
        }
        Config.farmSize = Config.configCommon.getIntLocalized("tweaks.farms", "size", Config.farmSize, 1, 3);
        Config.fertilizerModifier = Config.configCommon.getFloatLocalized("tweaks.farms", "fertilizer", Config.fertilizerModifier, 0.1f, 5.0f);
        Config.squareFarms = Config.configCommon.getBooleanLocalized("tweaks.farms", "square", Config.squareFarms);
        Config.enableExUtilEnderLily = Config.configCommon.getBooleanLocalized("tweaks.farms", "enderlily", Config.enableExUtilEnderLily);
        Config.enableExUtilRedOrchid = Config.configCommon.getBooleanLocalized("tweaks.farms", "redorchid", Config.enableExUtilRedOrchid);
        Config.enableMagicalCropsSupport = Config.configCommon.getBooleanLocalized("tweaks.farms", "magicalcrops", Config.enableMagicalCropsSupport);
        Config.planterExtend = Config.configCommon.getIntLocalized("tweaks.cultivation", "extend", Config.planterExtend, 1, 15);
        Config.ringFarms = Config.configCommon.getBooleanLocalized("tweaks.cultivation", "ring", Config.ringFarms);
        Config.ringSize = Config.configCommon.getIntLocalized("tweaks.cultivation", "ring_size", Config.ringSize, 1, 8);
        Config.CapsuleFluidPickup = Config.configCommon.getBooleanLocalized("tweaks.capsule", "capsulePickup", Config.CapsuleFluidPickup);
        Config.nonConsumableCapsules = Config.configCommon.getBooleanLocalized("tweaks.capsule", "capsuleReuseable", Config.nonConsumableCapsules);
        Config.habitatformerRange = Config.configCommon.getIntLocalized("tweaks.habitatformer", "range", Config.habitatformerRange, 1, 100);
        Config.habitatformerAreaCostModifier = Config.configCommon.getFloatLocalized("tweaks.habitatformer.area", "resources", Config.habitatformerAreaCostModifier, 0.0f, 5.0f);
        Config.habitatformerAreaSpeedModifier = Config.configCommon.getFloatLocalized("tweaks.habitatformer.area", "speed", Config.habitatformerAreaSpeedModifier, 0.0f, 5.0f);
        Config.charcoalAmountBase = Config.configCommon.getIntLocalized("tweaks.charcoal", "amount.base", Config.charcoalAmountBase, 0, 63);
        Config.charcoalWallCheckRange = Config.configCommon.getIntLocalized("tweaks.charcoal", "check.range", Config.charcoalWallCheckRange, 1, 32);
        final String[] availableStructures = { "alveary3x3", "farm3x3", "farm3x4", "farm3x5", "farm4x4", "farm5x5" };
        String[] disabledStructureArray = Config.disabledStructures.toArray(new String[Config.disabledStructures.size()]);
        disabledStructureArray = Config.configCommon.getStringListLocalized("structures", "disabled", disabledStructureArray, availableStructures);
        Config.disabledStructures.addAll(Arrays.asList(disabledStructureArray));
        for (final String str : Config.disabledStructures) {
            Log.debug("Disabled structure '{}'.", str);
        }
        Config.isDebug = Config.configCommon.getBooleanLocalized("debug", "enabled", Config.isDebug);
        Config.spawnWithBook = Config.configCommon.getBooleanLocalized("tweaks.book", "spawn", Config.spawnWithBook);
        Config.enableRF = Config.configCommon.getBooleanLocalized("power.types", "rf", true);
        Config.enableMJ = Config.configCommon.getBooleanLocalized("power.types", "mj", true);
        Config.enableTesla = Config.configCommon.getBooleanLocalized("power.types", "tesla", true);
        Config.energyDisplayMode = Config.configCommon.getEnumLocalized("power.display", "mode", EnergyDisplayMode.RF, EnergyDisplayMode.values());
        ModuleFactory.loadMachineConfig(Config.configCommon);
        Config.configCommon.save();
    }
    
    private static void loadConfigFluids() {
        for (final Fluids fluid : Fluids.values()) {
            final String fluidName = Translator.translateToLocal("fluid." + fluid.getTag());
            boolean enabledFluid = !Config.disabledFluids.contains(fluid.getTag());
            final String enableFluidComment = Translator.translateToLocalFormatted("for.config.fluids.enable.format", fluidName);
            enabledFluid = Config.configFluid.getBoolean("enableFluid", fluid.getTag(), enabledFluid, enableFluidComment);
            if (!enabledFluid) {
                Config.disabledFluids.add(fluid.getTag());
            }
            boolean enabledFluidBlock = !Config.disabledBlocks.contains(fluid.getTag());
            final String enableFluidBlockComment = Translator.translateToLocalFormatted("for.config.fluid.blocks.enable.format", fluidName);
            enabledFluidBlock = Config.configFluid.getBoolean("enableFluidBlock", fluid.getTag(), enabledFluidBlock, enableFluidBlockComment);
            if (!enabledFluidBlock) {
                Config.disabledBlocks.add(fluid.getTag());
            }
        }
        Config.configFluid.save();
    }
    
    private static void copyFileToFS(final File destination, final String resourcePath) {
        final InputStream stream = Config.class.getResourceAsStream(resourcePath);
        final byte[] buffer = new byte[4096];
        try {
            if (destination.getParentFile() != null) {
                destination.getParentFile().mkdirs();
            }
            if (!destination.exists() && !destination.createNewFile()) {
                return;
            }
            final OutputStream outstream = new FileOutputStream(destination);
            int readBytes;
            while ((readBytes = stream.read(buffer)) > 0) {
                outstream.write(buffer, 0, readBytes);
            }
        }
        catch (final FileNotFoundException e) {
            Log.error("File not found.", e);
        }
        catch (final IOException e2) {
            Log.error("Failed to copy file.", e2);
        }
    }
    
    private static void loadHints() {
        final Properties prop = new Properties();
        try {
            final InputStream hintStream = Config.class.getResourceAsStream("/config/forestry/hints.properties");
            prop.load(hintStream);
        }
        catch (final IOException | NullPointerException e) {
            Log.error("Failed to load hints file.", e);
        }
        for (final String key : prop.stringPropertyNames()) {
            final String[] hints;
            final String[] parsedHints = hints = parseHints(prop.getProperty(key));
            for (final String parsedHint : hints) {
                Config.hints.put((Object)key, (Object)parsedHint);
            }
        }
    }
    
    private static String[] parseHints(final String list) {
        if (list.isEmpty()) {
            return new String[0];
        }
        return list.split("[;]+");
    }
    
    static {
        disabledStructures = new HashSet<String>();
        disabledFluids = new HashSet<String>();
        disabledBlocks = new HashSet<String>();
        Config.isDebug = false;
        Config.enableParticleFX = true;
        Config.humusDegradeDelimiter = 3;
        Config.habitatformerRange = 10;
        Config.habitatformerAreaCostModifier = 0.5f;
        Config.habitatformerAreaSpeedModifier = 0.5f;
        Config.pollinateVanillaTrees = true;
        Config.analyzerEnergyPerWork = 20320;
        Config.researchMutationBoostMultiplier = 1.5f;
        Config.maxResearchMutationBoostPercent = 5.0f;
        Config.generateApatiteOre = true;
        Config.generateCopperOre = true;
        Config.generateTinOre = true;
        Config.blacklistedOreDims = new HashSet<Integer>();
        Config.whitelistedOreDims = new HashSet<Integer>();
        Config.generateBeehivesAmount = 1.0f;
        Config.generateBeehivesDebug = false;
        Config.logHivePlacement = false;
        Config.enableVillagers = true;
        Config.doRetrogen = false;
        Config.forceRetrogen = false;
        Config.enableBackpackResupply = true;
        Config.craftingBronzeEnabled = true;
        Config.farmSize = 2;
        Config.fertilizerModifier = 1.0f;
        Config.squareFarms = false;
        Config.enableExUtilEnderLily = true;
        Config.enableExUtilRedOrchid = true;
        Config.enableMagicalCropsSupport = true;
        Config.planterExtend = 4;
        Config.ringFarms = true;
        Config.ringSize = 4;
        Config.spawnWithBook = true;
        Config.mailAlertEnabled = true;
        Config.mailAlertXPosition = GuiMailboxInfo.XPosition.LEFT;
        Config.mailAlertYPosition = GuiMailboxInfo.YPosition.TOP;
        Config.craftingStampsEnabled = true;
        collectorStamps = new ArrayList<String>();
        Config.CapsuleFluidPickup = false;
        Config.nonConsumableCapsules = false;
        Config.guiTabSpeed = 8;
        Config.enableHints = true;
        hints = LinkedListMultimap.create();
        Config.enableEnergyStat = true;
        Config.enableRF = true;
        Config.enableMJ = true;
        Config.enableTesla = true;
        Config.energyDisplayMode = EnergyDisplayMode.RF;
        Config.charcoalAmountBase = 8;
        Config.charcoalWallCheckRange = 16;
    }
}
