// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.init;

import cofh.thermalfoundation.network.PacketTFBase;
import cofh.core.network.PacketBase;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.core.util.Loader;
import java.io.File;
import cofh.core.init.CoreProps;
import net.minecraft.world.World;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.CoreUtils;
import cofh.CoFHCore;
import cofh.core.util.TimeTracker;
import cofh.thermalfoundation.item.tome.ItemTomeLexicon;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermalfoundation.block.BlockOre;
import cofh.core.gui.CreativeTabCore;
import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;

public class TFProps
{
    public static final String EXPERIENCE_TIMER = "thermalfoundation.experience_timer";
    public static final String LEXICON_TIMER = "thermalfoundation.lexicon_timer";
    public static final String LEXICON_DATA = "thermalfoundation.lexicon_data";
    public static boolean dropSulfurFireImmuneMobs;
    public static boolean enablePyrotheumCrafting;
    public static boolean enablePetrotheumCrafting;
    public static boolean enableCryotheumCrafting;
    public static boolean enableAlternateGears;
    public static boolean enableBasicGears;
    public static boolean enableHorseArmorCrafting;
    public static boolean enableSaddleCrafting;
    public static int fuelCokeFuel;
    public static int globRosinFuel;
    public static int globTarFuel;
    public static int dustPyrotheumFuel;
    public static boolean disableBasicItems;
    public static boolean disableUpgradeItems;
    public static boolean disableAllTools;
    public static boolean disableAllArmor;
    public static boolean disableVanillaTools;
    public static boolean disableAllBows;
    public static boolean disableAllFishingRods;
    public static boolean disableAllShears;
    public static boolean disableAllShields;
    public static boolean showDisabledEquipment;
    public static boolean showCreativeItems;
    public static boolean showEmptyItems;
    public static boolean showFullItems;
    public static boolean useUnifiedTabs;
    public static ArrayList<ItemStack> blockList;
    public static ArrayList<ItemStack> itemList;
    public static ArrayList<ItemStack> utilList;
    public static ArrayList<ItemStack> toolList;
    public static ArrayList<ItemStack> miscList;
    public static boolean renderStarfieldCage;
    
    private TFProps() {
    }
    
    public static void preInit() {
        configCommon();
        configClient();
        addWorldGeneration();
    }
    
    private static void configCommon() {
        String category = "General";
        String comment = "If TRUE, Fire-Immune mobs have a chance to drop Sulfur.";
        TFProps.dropSulfurFireImmuneMobs = ThermalFoundation.CONFIG.getConfiguration().getBoolean("FireImmuneMobsDropSulfur", category, TFProps.dropSulfurFireImmuneMobs, comment);
        comment = "If TRUE, recipes for Basic Craftable Items (Gears, Parts) are disabled. Only enable this option if you understand the consequences.";
        TFProps.disableBasicItems = ThermalFoundation.CONFIG.getConfiguration().getBoolean("DisableBasicItemRecipes", category, TFProps.disableBasicItems, comment);
        comment = "If TRUE, recipes for Upgrade Items (Kits) are disabled. Only enable this option if you understand the consequences.";
        TFProps.disableUpgradeItems = ThermalFoundation.CONFIG.getConfiguration().getBoolean("DisableUpgradeItemRecipes", category, TFProps.disableUpgradeItems, comment);
        comment = "If TRUE, non-Basic Gears will require an additional Iron Ingot to craft";
        TFProps.enableAlternateGears = ThermalFoundation.CONFIG.getConfiguration().getBoolean("AlternateGears", category, TFProps.enableAlternateGears, comment);
        comment = "If TRUE, Basic (Wood and Stone) Gears will be craftable.";
        TFProps.enableBasicGears = ThermalFoundation.CONFIG.getConfiguration().getBoolean("BasicGears", category, TFProps.enableBasicGears, comment);
        comment = "If TRUE, Pyrotheum Dust can be used to smelt Ores into Ingots.";
        TFProps.enablePyrotheumCrafting = ThermalFoundation.CONFIG.getConfiguration().getBoolean("EnablePyrotheumCrafting", category, TFProps.enablePyrotheumCrafting, comment);
        comment = "If TRUE, Petrotheum Dust can be used to break Ores into Dusts and Gems.";
        TFProps.enablePetrotheumCrafting = ThermalFoundation.CONFIG.getConfiguration().getBoolean("EnablePetrotheumCrafting", category, TFProps.enablePetrotheumCrafting, comment);
        comment = "If TRUE, Cryotheum Dust can be used to create Ice and solidify Clathrates.";
        TFProps.enableCryotheumCrafting = ThermalFoundation.CONFIG.getConfiguration().getBoolean("EnableCryotheumCrafting", category, TFProps.enableCryotheumCrafting, comment);
        comment = "If TRUE, Horse Armor will be craftable.";
        TFProps.enableHorseArmorCrafting = ThermalFoundation.CONFIG.getConfiguration().getBoolean("EnableHorseArmorCrafting", category, TFProps.enableHorseArmorCrafting, comment);
        comment = "If TRUE, Saddles will be craftable.";
        TFProps.enableSaddleCrafting = ThermalFoundation.CONFIG.getConfiguration().getBoolean("EnableSaddleCrafting", category, TFProps.enableSaddleCrafting, comment);
        category = "Equipment";
        comment = "If TRUE, recipes for all Armor Sets are disabled.";
        TFProps.disableAllArmor = ThermalFoundation.CONFIG.getConfiguration().getBoolean("DisableAllArmorRecipes", category, TFProps.disableAllArmor, comment);
        comment = "If TRUE, recipes for all Tools are disabled.";
        TFProps.disableAllTools = ThermalFoundation.CONFIG.getConfiguration().getBoolean("DisableAllToolRecipes", category, TFProps.disableAllTools, comment);
        comment = "If TRUE, recipes for new Vanilla material (Wood, Stone, Iron, Gold, Diamond) Tools are disabled.";
        TFProps.disableVanillaTools = ThermalFoundation.CONFIG.getConfiguration().getBoolean("DisableVanillaToolRecipes", category, TFProps.disableVanillaTools, comment);
        comment = "If TRUE, recipes for all new Bows will be disabled, leaving only the Vanilla Bow";
        TFProps.disableAllBows = ThermalFoundation.CONFIG.getConfiguration().getBoolean("DisableAllBows", category, TFProps.disableAllBows, comment);
        comment = "If TRUE, recipes for all new Shears will be disabled, leaving only the Vanilla (Iron) Shears.";
        TFProps.disableAllShears = ThermalFoundation.CONFIG.getConfiguration().getBoolean("DisableAllShears", category, TFProps.disableAllShears, comment);
        comment = "If TRUE, recipes for all new Fishing Rods will be disabled, leaving only the Vanilla (Wood) Fishing Rod";
        TFProps.disableAllFishingRods = ThermalFoundation.CONFIG.getConfiguration().getBoolean("DisableAllFishingRods", category, TFProps.disableAllFishingRods, comment);
        comment = "If TRUE, recipes for all new Shields will be disabled, leaving only the Vanilla (Wood) Shield";
        TFProps.disableAllShields = ThermalFoundation.CONFIG.getConfiguration().getBoolean("DisableAllShields", category, TFProps.disableAllShields, comment);
        comment = "If TRUE, items which have had their recipes disabled will show in the Creative Tab and JEI.";
        TFProps.showDisabledEquipment = ThermalFoundation.CONFIG.getConfiguration().getBoolean("ShowDisabledEquipment", category, TFProps.showDisabledEquipment, comment);
    }
    
    private static void configClient() {
        String category = "Render";
        String comment = "If TRUE, Ender devices will be a bit more Cagey year-round.";
        TFProps.renderStarfieldCage = ThermalFoundation.CONFIG_CLIENT.getConfiguration().getBoolean("CageyEnder", category, TFProps.renderStarfieldCage, comment);
        boolean utilTabCommon = false;
        boolean toolTabCommon = false;
        boolean armorTabCommon = false;
        category = "Global";
        comment = "If TRUE, Creative versions of Items will show in Creative Tabs.";
        TFProps.showCreativeItems = ThermalFoundation.CONFIG_CLIENT.getConfiguration().getBoolean("ShowCreativeItems", category, TFProps.showCreativeItems, comment);
        comment = "If TRUE, Empty versions of Items which contain a specific resource (such as RF or Water) will show in Creative Tabs.";
        TFProps.showEmptyItems = ThermalFoundation.CONFIG_CLIENT.getConfiguration().getBoolean("ShowEmptyItems", category, TFProps.showEmptyItems, comment);
        comment = "If TRUE, Full versions of Items which contain a specific resource (such as RF or Water) will show in Creative Tabs.";
        TFProps.showFullItems = ThermalFoundation.CONFIG_CLIENT.getConfiguration().getBoolean("ShowFullItems", category, TFProps.showFullItems, comment);
        comment = "If TRUE, all Thermal Series mods will be share common pre-configured \"Thermal Series\" Creative Tabs. Basic Armor and Basic Tools will go to appropriate vanilla Creative Tabs.";
        TFProps.useUnifiedTabs = ThermalFoundation.CONFIG_CLIENT.getConfiguration().getBoolean("ThermalSeriesTabs", category, TFProps.useUnifiedTabs, comment);
        category = "Interface";
        comment = "If TRUE, Thermal Foundation Utility Items appear under the general \"Thermal Foundation\" Creative Tab. Does not work if \"Thermal Series\" Creative Tabs are in use.";
        utilTabCommon = ThermalFoundation.CONFIG_CLIENT.getConfiguration().getBoolean("UtilsInCommonTab", category, utilTabCommon, comment);
        comment = "If TRUE, Thermal Foundation Basic Tools appear under the general \"Thermal Foundation\" Creative Tab. Does not work if \"Thermal Series\" Creative Tabs are in use.";
        toolTabCommon = ThermalFoundation.CONFIG_CLIENT.getConfiguration().getBoolean("ToolsInCommonTab", category, toolTabCommon, comment);
        comment = "If TRUE, Thermal Foundation Basic Armor Sets appear under the general \"Thermal Foundation\" Creative Tab. Does not work if \"Thermal Series\" Creative Tabs are in use.";
        armorTabCommon = ThermalFoundation.CONFIG_CLIENT.getConfiguration().getBoolean("ArmorInCommonTab", category, armorTabCommon, comment);
        if (TFProps.useUnifiedTabs) {
            initCommonTab();
            initItemTab();
            initUtilTab();
            ThermalFoundation.tabBasicTools = CreativeTabs.field_78040_i;
            ThermalFoundation.tabBasicCombat = CreativeTabs.field_78037_j;
            ThermalFoundation.tabBasicArmor = CreativeTabs.field_78037_j;
        }
        else {
            ThermalFoundation.tabCommon = (CreativeTabs)new CreativeTabCore("thermalfoundation") {
                @SideOnly(Side.CLIENT)
                public ItemStack func_78016_d() {
                    return BlockOre.oreNickel;
                }
            };
            if (utilTabCommon) {
                ThermalFoundation.tabUtils = ThermalFoundation.tabCommon;
            }
            else {
                ThermalFoundation.tabUtils = (CreativeTabs)new CreativeTabCore("thermalfoundation", "Utils") {
                    @SideOnly(Side.CLIENT)
                    public ItemStack func_78016_d() {
                        return ItemTomeLexicon.tomeLexicon;
                    }
                };
                if (toolTabCommon) {
                    ThermalFoundation.tabBasicTools = ThermalFoundation.tabCommon;
                }
                else {
                    ThermalFoundation.tabBasicTools = (CreativeTabs)new CreativeTabCore("thermalfoundation", "Tools") {
                        @SideOnly(Side.CLIENT)
                        public ItemStack func_78016_d() {
                            return TFEquipment.ToolSet.INVAR.toolPickaxe;
                        }
                    };
                }
                if (armorTabCommon) {
                    ThermalFoundation.tabBasicArmor = ThermalFoundation.tabCommon;
                }
                else {
                    ThermalFoundation.tabBasicArmor = (CreativeTabs)new CreativeTabCore("thermalfoundation", "Armor") {
                        @SideOnly(Side.CLIENT)
                        public ItemStack func_78016_d() {
                            return TFEquipment.ArmorSet.INVAR.armorChestplate;
                        }
                    };
                }
                ThermalFoundation.tabItems = ThermalFoundation.tabCommon;
                ThermalFoundation.tabMisc = ThermalFoundation.tabCommon;
                ThermalFoundation.tabBasicCombat = ThermalFoundation.tabBasicTools;
            }
        }
    }
    
    public static void initCommonTab() {
        if (!TFProps.useUnifiedTabs || ThermalFoundation.tabCommon != null) {
            return;
        }
        ThermalFoundation.tabCommon = (CreativeTabs)new CreativeTabCore("thermalseries", "Blocks") {
            int iconIndex = 0;
            TimeTracker iconTracker = new TimeTracker();
            
            public void updateIcon() {
                final World world = CoFHCore.proxy.getClientWorld();
                if (CoreUtils.isClient() && this.iconTracker.hasDelayPassed(world, 80)) {
                    this.iconIndex = MathHelper.RANDOM.nextInt(TFProps.blockList.size());
                    this.iconTracker.markTime(world);
                }
            }
            
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                if (TFProps.blockList.isEmpty()) {
                    return ItemStack.field_190927_a;
                }
                this.updateIcon();
                return TFProps.blockList.get(this.iconIndex);
            }
        };
    }
    
    public static void initItemTab() {
        if (!TFProps.useUnifiedTabs || ThermalFoundation.tabItems != null) {
            return;
        }
        ThermalFoundation.tabItems = (CreativeTabs)new CreativeTabCore("thermalseries", "Items") {
            int iconIndex = 0;
            TimeTracker iconTracker = new TimeTracker();
            
            public void updateIcon() {
                final World world = CoFHCore.proxy.getClientWorld();
                if (CoreUtils.isClient() && this.iconTracker.hasDelayPassed(world, 80)) {
                    this.iconIndex = MathHelper.RANDOM.nextInt(TFProps.itemList.size());
                    this.iconTracker.markTime(world);
                }
            }
            
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                if (TFProps.itemList.isEmpty()) {
                    return ItemStack.field_190927_a;
                }
                this.updateIcon();
                return TFProps.itemList.get(this.iconIndex);
            }
        };
    }
    
    public static void initUtilTab() {
        if (!TFProps.useUnifiedTabs || ThermalFoundation.tabUtils != null) {
            return;
        }
        ThermalFoundation.tabUtils = (CreativeTabs)new CreativeTabCore("thermalseries", "Utils") {
            int iconIndex = 0;
            TimeTracker iconTracker = new TimeTracker();
            
            public void updateIcon() {
                final World world = CoFHCore.proxy.getClientWorld();
                if (CoreUtils.isClient() && this.iconTracker.hasDelayPassed(world, 80)) {
                    this.iconIndex = MathHelper.RANDOM.nextInt(TFProps.utilList.size());
                    this.iconTracker.markTime(world);
                }
            }
            
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                if (TFProps.utilList.isEmpty()) {
                    return ItemStack.field_190927_a;
                }
                this.updateIcon();
                return TFProps.utilList.get(this.iconIndex);
            }
        };
    }
    
    public static void initToolTab() {
        if (!TFProps.useUnifiedTabs || ThermalFoundation.tabTools != null) {
            return;
        }
        ThermalFoundation.tabTools = (CreativeTabs)new CreativeTabCore("thermalseries", "Tools") {
            int iconIndex = 0;
            TimeTracker iconTracker = new TimeTracker();
            
            public void updateIcon() {
                final World world = CoFHCore.proxy.getClientWorld();
                if (CoreUtils.isClient() && this.iconTracker.hasDelayPassed(world, 80)) {
                    this.iconIndex = MathHelper.RANDOM.nextInt(TFProps.toolList.size());
                    this.iconTracker.markTime(world);
                }
            }
            
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                if (TFProps.toolList.isEmpty()) {
                    return ItemStack.field_190927_a;
                }
                this.updateIcon();
                return TFProps.toolList.get(this.iconIndex);
            }
        };
    }
    
    public static void initMiscTab() {
        if (!TFProps.useUnifiedTabs || ThermalFoundation.tabMisc != null) {
            return;
        }
        ThermalFoundation.tabMisc = (CreativeTabs)new CreativeTabCore("thermalseries", "Misc") {
            int iconIndex = 0;
            TimeTracker iconTracker = new TimeTracker();
            
            public void updateIcon() {
                final World world = CoFHCore.proxy.getClientWorld();
                if (CoreUtils.isClient() && this.iconTracker.hasDelayPassed(world, 80)) {
                    this.iconIndex = MathHelper.RANDOM.nextInt(TFProps.miscList.size());
                    this.iconTracker.markTime(world);
                }
            }
            
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                if (TFProps.miscList.isEmpty()) {
                    return ItemStack.field_190927_a;
                }
                this.updateIcon();
                return TFProps.miscList.get(this.iconIndex);
            }
        };
    }
    
    private static void addWorldGeneration() {
        final String worldGenPath = "assets/thermalfoundation/world/";
        final String worldGenOre = "01_thermalfoundation_ores.json";
        final String worldGenOil = "02_thermalfoundation_oil.json";
        final String worldGenClathrates = "03_thermalfoundation_clathrates.json";
        final String category = "World";
        final String comment = "If TRUE, Thermal Foundation will create default world generation files if it cannot find existing ones. These files will only work if CoFH World is installed! Only disable this if you know what you are doing.";
        final boolean generateDefaultFiles = ThermalFoundation.CONFIG.getConfiguration().getBoolean("GenerateDefaultFiles", category, true, comment);
        if (!generateDefaultFiles) {
            return;
        }
        File worldGenFile = new File(CoreProps.configDir, "/cofh/world/" + worldGenOre);
        if (!worldGenFile.exists()) {
            try {
                worldGenFile.createNewFile();
                FileUtils.copyInputStreamToFile(Loader.getResource(worldGenPath + worldGenOre, (ClassLoader)null).openStream(), worldGenFile);
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
        }
        worldGenFile = new File(CoreProps.configDir, "/cofh/world/" + worldGenOil);
        if (!worldGenFile.exists()) {
            try {
                worldGenFile.createNewFile();
                FileUtils.copyInputStreamToFile(Loader.getResource(worldGenPath + worldGenOil, (ClassLoader)null).openStream(), worldGenFile);
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
        }
        worldGenFile = new File(CoreProps.configDir, "/cofh/world/" + worldGenClathrates);
        if (!worldGenFile.exists()) {
            try {
                worldGenFile.createNewFile();
                FileUtils.copyInputStreamToFile(Loader.getResource(worldGenPath + worldGenClathrates, (ClassLoader)null).openStream(), worldGenFile);
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
        }
    }
    
    public static PacketBase getConfigSync() {
        final PacketBase payload = PacketTFBase.getPacket(PacketTFBase.PacketTypes.CONFIG_SYNC);
        return payload;
    }
    
    public static void handleConfigSync(final PacketBase payload) {
    }
    
    static {
        TFProps.dropSulfurFireImmuneMobs = true;
        TFProps.enablePyrotheumCrafting = true;
        TFProps.enablePetrotheumCrafting = true;
        TFProps.enableCryotheumCrafting = true;
        TFProps.enableAlternateGears = false;
        TFProps.enableBasicGears = true;
        TFProps.enableHorseArmorCrafting = true;
        TFProps.enableSaddleCrafting = true;
        TFProps.fuelCokeFuel = 3200;
        TFProps.globRosinFuel = 800;
        TFProps.globTarFuel = 800;
        TFProps.dustPyrotheumFuel = 24000;
        TFProps.disableBasicItems = false;
        TFProps.disableUpgradeItems = false;
        TFProps.disableAllTools = false;
        TFProps.disableAllArmor = false;
        TFProps.disableVanillaTools = false;
        TFProps.disableAllBows = false;
        TFProps.disableAllFishingRods = false;
        TFProps.disableAllShears = false;
        TFProps.disableAllShields = false;
        TFProps.showDisabledEquipment = false;
        TFProps.showCreativeItems = true;
        TFProps.showEmptyItems = false;
        TFProps.showFullItems = true;
        TFProps.useUnifiedTabs = true;
        TFProps.blockList = new ArrayList<ItemStack>();
        TFProps.itemList = new ArrayList<ItemStack>();
        TFProps.utilList = new ArrayList<ItemStack>();
        TFProps.toolList = new ArrayList<ItemStack>();
        TFProps.miscList = new ArrayList<ItemStack>();
        TFProps.renderStarfieldCage = false;
    }
}
