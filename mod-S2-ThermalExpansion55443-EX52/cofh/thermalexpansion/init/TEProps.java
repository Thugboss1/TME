// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.init;

import net.minecraft.creativetab.CreativeTabs;
import cofh.thermalexpansion.network.PacketTEBase;
import cofh.core.network.PacketBase;
import cofh.thermalexpansion.item.ItemMorb;
import net.minecraft.world.World;
import cofh.thermalexpansion.item.ItemFlorb;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.CoreUtils;
import cofh.CoFHCore;
import cofh.core.util.TimeTracker;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermalexpansion.block.machine.BlockMachine;
import net.minecraft.item.ItemStack;
import cofh.core.gui.CreativeTabCore;
import cofh.thermalfoundation.ThermalFoundation;
import cofh.thermalfoundation.init.TFProps;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.world.IBlockAccess;
import cofh.thermalexpansion.util.UnlistedGenericProperty;
import cofh.thermalexpansion.block.light.TileLightBase;
import cofh.thermalexpansion.block.device.TileDeviceBase;
import cofh.thermalexpansion.block.storage.TileCache;
import cofh.thermalexpansion.block.storage.TileCell;
import cofh.thermalexpansion.block.storage.TileTank;
import cofh.thermalexpansion.block.dynamo.TileDynamoBase;
import cofh.thermalexpansion.block.apparatus.TileApparatusBase;
import cofh.thermalexpansion.block.machine.TileMachineBase;
import codechicken.lib.block.property.unlisted.UnlistedGenericTile;
import net.minecraft.util.ResourceLocation;

public class TEProps
{
    public static final int MAX_FLUID_SMALL = 4000;
    public static final int MAX_FLUID_MEDIUM = 8000;
    public static final int MAX_FLUID_LARGE = 10000;
    public static boolean creativeTabShowAllBlockLevels;
    public static boolean creativeTabShowCreative;
    public static int creativeTabLevel;
    public static boolean creativeTabHideFlorbs;
    public static boolean creativeTabHideMorbs;
    public static boolean enableSounds;
    public static int levelAutoInput;
    public static int levelAutoOutput;
    public static int levelRedstoneControl;
    public static final String PATH_GFX = "thermalexpansion:textures/";
    public static final String PATH_ARMOR = "thermalexpansion:textures/armor/";
    public static final String PATH_GUI = "thermalexpansion:textures/gui/";
    public static final String PATH_ENTITY = "thermalexpansion:textures/entity/";
    public static final String PATH_RENDER = "thermalexpansion:textures/blocks/";
    public static final String PATH_ELEMENTS = "thermalexpansion:textures/gui/elements/";
    public static final String PATH_GUI_APPARATUS = "thermalexpansion:textures/gui/apparatus/";
    public static final String PATH_GUI_DEVICE = "thermalexpansion:textures/gui/device/";
    public static final String PATH_GUI_DYNAMO = "thermalexpansion:textures/gui/dynamo/";
    public static final String PATH_GUI_MACHINE = "thermalexpansion:textures/gui/machine/";
    public static final String PATH_GUI_STORAGE = "thermalexpansion:textures/gui/storage/";
    public static final ResourceLocation PATH_SLOTS;
    public static final ResourceLocation PATH_SLOTS_4;
    public static final ResourceLocation PATH_SLOTS_CB;
    public static final ResourceLocation PATH_SLOTS_4_CB;
    public static final ResourceLocation PATH_SLOTS_ALT;
    public static final ResourceLocation PATH_SLOTS_4_ALT;
    public static final ResourceLocation PATH_SLOTS_ALT_CB;
    public static final ResourceLocation PATH_SLOTS_4_ALT_CB;
    public static ResourceLocation textureGuiCommon;
    public static ResourceLocation textureGuiSlots4;
    public static ResourceLocation textureGuiSlotsCrafter;
    public static boolean animatedDynamoCoilTexture;
    public static boolean renderDynamoOverlay;
    public static boolean renderMachineOverlay;
    public static final UnlistedGenericTile<TileMachineBase> TILE_MACHINE;
    public static final UnlistedGenericTile<TileApparatusBase> TILE_APPARATUS;
    public static final UnlistedGenericTile<TileDynamoBase> TILE_DYNAMO;
    public static final UnlistedGenericTile<TileTank> TILE_TANK;
    public static final UnlistedGenericTile<TileCell> TILE_CELL;
    public static final UnlistedGenericTile<TileCache> TILE_CACHE;
    public static final UnlistedGenericTile<TileDeviceBase> TILE_DEVICE;
    public static final UnlistedGenericTile<TileLightBase> TILE_LIGHT;
    public static final UnlistedGenericProperty<IBlockAccess> BAKERY_WORLD;
    public static final String MACHINE_POWER = "machinePower";
    public static final String MACHINE_SECONDARY = "machineSecondary";
    public static final String MACHINE_SECONDARY_NULL = "machineSecondaryNull";
    public static final String MACHINE_FURNACE_FOOD = "machineFurnaceFood";
    public static final String MACHINE_FURNACE_ORE = "machineFurnaceOre";
    public static final String MACHINE_FURNACE_PYROLYSIS = "machineFurnacePyrolysis";
    public static final String MACHINE_PULVERIZER_GEODE = "machinePulverizerGeode";
    public static final String MACHINE_PULVERIZER_PETROTHEUM = "machinePulverizerPetrotheum";
    public static final String MACHINE_SAWMILL_TAPPER = "machineSawmillTapper";
    public static final String MACHINE_SMELTER_PYROTHEUM = "machineSmelterPyrotheum";
    public static final String MACHINE_SMELTER_FLUX = "machineSmelterFlux";
    public static final String MACHINE_INSOLATOR_FERTILIZER = "machineInsolatorFertilizer";
    public static final String MACHINE_INSOLATOR_MONOCULTURE = "machineInsolatorMonoculture";
    public static final String MACHINE_INSOLATOR_TREE = "machineInsolatorTree";
    public static final String MACHINE_COMPACTOR_COIN = "machineCompactorCoin";
    public static final String MACHINE_COMPACTOR_GEAR = "machineCompactorGear";
    public static final String MACHINE_CRUCIBLE_LAVA = "machineCrucibleLava";
    public static final String MACHINE_CRUCIBLE_ALLOY = "machineCrucibleAlloy";
    public static final String MACHINE_REFINERY_FOSSIL = "machineRefineryFossil";
    public static final String MACHINE_REFINERY_BIO = "machineRefineryBio";
    public static final String MACHINE_REFINERY_POTION = "machineRefineryPotion";
    public static final String MACHINE_CHARGER_THROUGHPUT = "machineChargerThroughput";
    public static final String MACHINE_CHARGER_REPAIR = "machineChargerRepair";
    public static final String MACHINE_CHARGER_WIRELESS = "machineChargerWireless";
    public static final String MACHINE_CENTRIFUGE_MOBS = "machineCentrifugeMobs";
    public static final String MACHINE_CRAFTER_INPUT = "machineCrafterInput";
    public static final String MACHINE_CRAFTER_TANK = "machineCrafterTank";
    public static final String MACHINE_BREWER_REAGENT = "machineBrewerReagent";
    public static final String MACHINE_ENCHANTER_EMPOWERED = "machineEnchanterEmpowered";
    public static final String MACHINE_EXTRUDER_NO_WATER = "machineExtruderNoWater";
    public static final String MACHINE_EXTRUDER_SEDIMENTARY = "machineExtruderSedimentary";
    public static final String DYNAMO_POWER = "dynamoPower";
    public static final String DYNAMO_EFFICIENCY = "dynamoEfficiency";
    public static final String DYNAMO_COIL_DUCT = "dynamoCoilDuct";
    public static final String DYNAMO_THROTTLE = "dynamoThrottle";
    public static final String DYNAMO_BOILER = "dynamoBoiler";
    public static final String DYNAMO_STEAM_TURBINE = "dynamoSteamTurbine";
    public static final String DYNAMO_MAGMATIC_COOLANT = "dynamoMagmaticCoolant";
    public static final String DYNAMO_COMPRESSION_COOLANT = "dynamoCompressionCoolant";
    public static final String DYNAMO_COMPRESSION_FUEL = "dynamoCompressionFuel";
    public static final String DYNAMO_COMPRESSION_BIOFUEL = "dynamoCompressionBiofuel";
    public static final String DYNAMO_REACTANT_ELEMENTAL = "dynamoReactantElemental";
    public static final String DYNAMO_ENERVATION_ENCHANT = "dynamoEnervationEnchant";
    public static final String DYNAMO_NUMISMATIC_GEM = "dynamoNumismaticGem";
    public static final String DYNAMO_GOURMAND_PALEO = "dynamoGourmandPaleo";
    public static final String APPARATUS_DEPTH = "apparatusDepth";
    public static final String APPARATUS_RADIUS = "apparatusRadius";
    
    private TEProps() {
    }
    
    public static void preInit() {
        configCommon();
        configClient();
    }
    
    private static void configCommon() {
        final String category = "Upgrades";
        String comment = "This sets the minimum upgradeable block tier for Automatic Input functionality.";
        TEProps.levelAutoInput = ThermalExpansion.CONFIG.getConfiguration().getInt("LevelAutoInput", category, TEProps.levelAutoInput, 0, 4, comment);
        comment = "This sets the minimum upgradeable block tier for Automatic Output functionality.";
        TEProps.levelAutoOutput = ThermalExpansion.CONFIG.getConfiguration().getInt("LevelAutoOutput", category, TEProps.levelAutoOutput, 0, 4, comment);
        comment = "This sets the minimum upgradeable block tier for Redstone Control functionality.";
        TEProps.levelRedstoneControl = ThermalExpansion.CONFIG.getConfiguration().getInt("LevelRedstoneControl", category, TEProps.levelRedstoneControl, 0, 4, comment);
    }
    
    private static void configClient() {
        String category = "Interface";
        boolean itemTabCommon = false;
        boolean florbTabCommon = false;
        boolean morbTabCommon = false;
        String comment = "If TRUE, Thermal Expansion Items and Tools appear under the general \"Thermal Expansion\" Creative Tab. Does not work if \"Thermal Series\" Creative Tabs are in use.";
        itemTabCommon = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("ItemsInCommonTab", category, itemTabCommon, comment);
        comment = "If TRUE, Thermal Expansion Florbs appear under the general \"Thermal Expansion\" Creative Tab. Does not work if \"Thermal Series\" Creative Tabs are in use.";
        florbTabCommon = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("FlorbsInCommonTab", category, florbTabCommon, comment);
        comment = "If TRUE, Thermal Expansion Morbs appear under the general \"Thermal Expansion\" Creative Tab. Does not work if \"Thermal Series\" Creative Tabs are in use.";
        morbTabCommon = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("MorbsInCommonTab", category, morbTabCommon, comment);
        category = "Interface.CreativeTabs";
        comment = "Set the default level for the Blocks shown in the Creative Tab, if all levels are not shown.";
        TEProps.creativeTabLevel = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getInt("DefaultLevel", category, TEProps.creativeTabLevel, 0, 4, comment);
        comment = "If TRUE, all regular levels for a given Block will show in the Creative Tab.";
        TEProps.creativeTabShowAllBlockLevels = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("ShowAllBlockLevels", category, TEProps.creativeTabShowAllBlockLevels, comment);
        comment = "If TRUE, Creative version of Blocks will show in the Creative Tab.";
        TEProps.creativeTabShowCreative = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("ShowCreativeBlocks", category, TEProps.creativeTabShowCreative, comment);
        comment = "If TRUE, Florbs will be completely hidden from Creative Mode and JEI.";
        TEProps.creativeTabHideFlorbs = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("HideFlorbs", category, TEProps.creativeTabHideFlorbs, comment);
        comment = "If TRUE, Morbs will be completely hidden from Creative Mode and JEI.";
        TEProps.creativeTabHideMorbs = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("HideMorbs", category, TEProps.creativeTabHideMorbs, comment);
        category = "Interface.GUI";
        comment = "If TRUE, alternate slot overlay textures will be used in GUIs which use them. Can be combined with Color Blind textures.";
        final boolean slotOverlayAlt = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("AlternateSlotOverlayTextures", category, morbTabCommon, comment);
        comment = "If TRUE, color blind slot overlay textures will be used in GUIs which use them. Can be combined with Alternate textures.";
        final boolean slotOverlayCB = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("ColorBlindSlotOverlayTextures", category, morbTabCommon, comment);
        category = "Sounds";
        comment = "If TRUE, various Thermal Expansion Blocks will play ambient sounds when active.";
        TEProps.enableSounds = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("EnableSounds", category, TEProps.enableSounds, comment);
        category = "Render";
        comment = "If TRUE, Dynamos will have animated coil textures.";
        TEProps.animatedDynamoCoilTexture = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("AnimatedDynamoCoilTextures", category, TEProps.animatedDynamoCoilTexture, comment);
        comment = "If TRUE, Dynamos will display overlay textures corresponding to their block level.";
        TEProps.renderDynamoOverlay = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("RenderDynamoLevelOverlay", category, TEProps.renderDynamoOverlay, comment);
        comment = "If TRUE, Machines will display overlay textures corresponding to their block level.";
        TEProps.renderMachineOverlay = ThermalExpansion.CONFIG_CLIENT.getConfiguration().getBoolean("RenderMachineLevelOverlay", category, TEProps.renderMachineOverlay, comment);
        if (slotOverlayAlt) {
            if (slotOverlayCB) {
                TEProps.textureGuiCommon = TEProps.PATH_SLOTS_ALT_CB;
                TEProps.textureGuiSlots4 = TEProps.PATH_SLOTS_4_ALT_CB;
                TEProps.textureGuiSlotsCrafter = TEProps.PATH_SLOTS_ALT_CB;
            }
            else {
                TEProps.textureGuiCommon = TEProps.PATH_SLOTS_ALT;
                TEProps.textureGuiSlots4 = TEProps.PATH_SLOTS_4_ALT;
                TEProps.textureGuiSlotsCrafter = TEProps.PATH_SLOTS_ALT;
            }
        }
        else if (slotOverlayCB) {
            TEProps.textureGuiCommon = TEProps.PATH_SLOTS_CB;
            TEProps.textureGuiSlots4 = TEProps.PATH_SLOTS_4_CB;
            TEProps.textureGuiSlotsCrafter = TEProps.PATH_SLOTS_CB;
        }
        if (TFProps.useUnifiedTabs) {
            ThermalExpansion.tabCommon = ThermalFoundation.tabCommon;
            ThermalExpansion.tabItems = ThermalFoundation.tabItems;
            ThermalExpansion.tabUtils = ThermalFoundation.tabUtils;
            TFProps.initToolTab();
            ThermalExpansion.tabTools = ThermalFoundation.tabTools;
            TFProps.initMiscTab();
            ThermalExpansion.tabFlorbs = ThermalFoundation.tabMisc;
            ThermalExpansion.tabMorbs = ThermalFoundation.tabMisc;
        }
        else {
            ThermalExpansion.tabCommon = (CreativeTabs)new CreativeTabCore("thermalexpansion") {
                @SideOnly(Side.CLIENT)
                public ItemStack func_78016_d() {
                    return BlockMachine.machineFurnace;
                }
            };
            if (itemTabCommon) {
                ThermalExpansion.tabItems = ThermalExpansion.tabCommon;
            }
            else {
                ThermalExpansion.tabItems = (CreativeTabs)new CreativeTabCore("thermalexpansion", "Items") {
                    @SideOnly(Side.CLIENT)
                    public ItemStack func_78016_d() {
                        return ItemMaterial.powerCoilElectrum;
                    }
                };
            }
            ThermalExpansion.tabFlorbs = (CreativeTabs)((florbTabCommon || TEProps.creativeTabHideFlorbs) ? ThermalExpansion.tabCommon : new CreativeTabCore("thermalexpansion", "Florbs") {
                int iconIndex = 0;
                TimeTracker iconTracker = new TimeTracker();
                
                public void updateIcon() {
                    final World world = CoFHCore.proxy.getClientWorld();
                    if (CoreUtils.isClient() && this.iconTracker.hasDelayPassed(world, 80)) {
                        final int next = MathHelper.RANDOM.nextInt(ItemFlorb.florbList.size() - 1);
                        this.iconIndex = ((next >= this.iconIndex) ? (next + 1) : next);
                        this.iconTracker.markTime(world);
                    }
                }
                
                @SideOnly(Side.CLIENT)
                public ItemStack func_78016_d() {
                    this.updateIcon();
                    return ItemFlorb.florbList.get(this.iconIndex);
                }
            });
            ThermalExpansion.tabMorbs = (CreativeTabs)((morbTabCommon || TEProps.creativeTabHideMorbs) ? ThermalExpansion.tabCommon : new CreativeTabCore("thermalexpansion", "Morbs") {
                int iconIndex = 0;
                TimeTracker iconTracker = new TimeTracker();
                
                public void updateIcon() {
                    final World world = CoFHCore.proxy.getClientWorld();
                    if (CoreUtils.isClient() && this.iconTracker.hasDelayPassed(world, 80)) {
                        final int next = MathHelper.RANDOM.nextInt(ItemMorb.morbList.size() - 1);
                        this.iconIndex = ((next >= this.iconIndex) ? (next + 1) : next);
                        this.iconTracker.markTime(world);
                    }
                }
                
                @SideOnly(Side.CLIENT)
                public ItemStack func_78016_d() {
                    this.updateIcon();
                    return ItemMorb.morbList.get(this.iconIndex);
                }
            });
            ThermalExpansion.tabUtils = ThermalExpansion.tabItems;
            ThermalExpansion.tabTools = ThermalExpansion.tabItems;
        }
    }
    
    public static PacketBase getConfigSync() {
        final PacketBase payload = PacketTEBase.getPacket(PacketTEBase.PacketTypes.CONFIG_SYNC);
        payload.addBool(TileMachineBase.disableAutoInput);
        payload.addBool(TileMachineBase.disableAutoOutput);
        payload.addBool(TileMachineBase.smallStorage);
        payload.addByteArray(TileMachineBase.NUM_AUGMENTS);
        payload.addBool(TileDeviceBase.disableAutoInput);
        payload.addBool(TileDeviceBase.disableAutoOutput);
        payload.addBool(TileDynamoBase.smallStorage);
        payload.addByteArray(TileDynamoBase.numAugments);
        return payload;
    }
    
    public static void handleConfigSync(final PacketBase payload) {
        TileMachineBase.disableAutoInput = payload.getBool();
        TileMachineBase.disableAutoOutput = payload.getBool();
        TileMachineBase.smallStorage = payload.getBool();
        payload.getByteArray(TileMachineBase.NUM_AUGMENTS);
        TileDeviceBase.disableAutoInput = payload.getBool();
        TileDeviceBase.disableAutoOutput = payload.getBool();
        TileDynamoBase.smallStorage = payload.getBool();
        payload.getByteArray(TileDynamoBase.numAugments);
    }
    
    static {
        TEProps.creativeTabShowAllBlockLevels = false;
        TEProps.creativeTabShowCreative = false;
        TEProps.creativeTabLevel = 0;
        TEProps.creativeTabHideFlorbs = false;
        TEProps.creativeTabHideMorbs = false;
        TEProps.enableSounds = true;
        TEProps.levelAutoInput = 0;
        TEProps.levelAutoOutput = 0;
        TEProps.levelRedstoneControl = 0;
        PATH_SLOTS = new ResourceLocation("thermalexpansion:textures/gui/elements/slots.png");
        PATH_SLOTS_4 = new ResourceLocation("thermalexpansion:textures/gui/elements/slots_4.png");
        PATH_SLOTS_CB = new ResourceLocation("thermalexpansion:textures/gui/elements/slots_cb.png");
        PATH_SLOTS_4_CB = new ResourceLocation("thermalexpansion:textures/gui/elements/slots_4_cb.png");
        PATH_SLOTS_ALT = new ResourceLocation("thermalexpansion:textures/gui/elements/slots_alt.png");
        PATH_SLOTS_4_ALT = new ResourceLocation("thermalexpansion:textures/gui/elements/slots_4_alt.png");
        PATH_SLOTS_ALT_CB = new ResourceLocation("thermalexpansion:textures/gui/elements/slots_alt_cb.png");
        PATH_SLOTS_4_ALT_CB = new ResourceLocation("thermalexpansion:textures/gui/elements/slots_4_alt_cb.png");
        TEProps.textureGuiCommon = TEProps.PATH_SLOTS;
        TEProps.textureGuiSlots4 = TEProps.PATH_SLOTS_4;
        TEProps.textureGuiSlotsCrafter = TEProps.PATH_SLOTS;
        TEProps.animatedDynamoCoilTexture = true;
        TEProps.renderDynamoOverlay = true;
        TEProps.renderMachineOverlay = true;
        TILE_MACHINE = new UnlistedGenericTile("tile_machine", (Class)TileMachineBase.class);
        TILE_APPARATUS = new UnlistedGenericTile("tile_apparatus", (Class)TileApparatusBase.class);
        TILE_DYNAMO = new UnlistedGenericTile("tile_dynamo", (Class)TileDynamoBase.class);
        TILE_TANK = new UnlistedGenericTile("tile_tank", (Class)TileTank.class);
        TILE_CELL = new UnlistedGenericTile("tile_cell", (Class)TileCell.class);
        TILE_CACHE = new UnlistedGenericTile("tile_cache", (Class)TileCache.class);
        TILE_DEVICE = new UnlistedGenericTile("tile_device", (Class)TileDeviceBase.class);
        TILE_LIGHT = new UnlistedGenericTile("tile_light", (Class)TileLightBase.class);
        BAKERY_WORLD = new UnlistedGenericProperty<IBlockAccess>("bakery_world", IBlockAccess.class);
    }
}
