// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.init;

import java.util.UUID;
import cofh.core.util.helpers.StringHelper;
import cofh.core.enchantment.EnchantmentVorpal;
import cofh.core.enchantment.EnchantmentSoulbound;
import cofh.core.enchantment.EnchantmentSmelting;
import cofh.core.enchantment.EnchantmentSmashing;
import cofh.core.enchantment.EnchantmentMultishot;
import cofh.core.enchantment.EnchantmentLeech;
import cofh.core.enchantment.EnchantmentInsight;
import cofh.core.enchantment.EnchantmentHolding;
import cofh.CoFHCore;
import net.minecraft.server.MinecraftServer;
import java.io.File;
import net.minecraft.util.ResourceLocation;
import com.mojang.authlib.GameProfile;

public class CoreProps
{
    private static final String BUILD = "2705";
    private static final String FORGE_REQ = "14.23.4.2705";
    private static final String FORGE_REQ_MAX = "15.0.0.0";
    public static final String FORGE_DEP = "required-after:forge@[14.23.4.2705,15.0.0.0);";
    public static final GameProfile DEFAULT_OWNER;
    public static final byte LEVEL_MIN = 0;
    public static final byte LEVEL_MAX = 4;
    public static final byte AUGMENT_MIN = 0;
    public static final byte AUGMENT_MAX = 9;
    public static final int ENTITY_TRACKING_DISTANCE = 64;
    public static final int NETWORK_UPDATE_RANGE = 192;
    public static final int TIME_CONSTANT = 32;
    public static final int TIME_CONSTANT_HALF = 16;
    public static final int TIME_CONSTANT_QUARTER = 8;
    public static final int TIME_CONSTANT_EIGHTH = 4;
    public static final int RGB_DURABILITY_FLUX = 13635600;
    public static final int RGB_DURABILITY_WATER = 4219135;
    public static final int RGB_DURABILITY_ENDER = 1333581;
    public static final int RGB_DURABILITY_EXP = 8039506;
    public static final int RF_PER_MJ = 10;
    public static final int BOTTLE_VOLUME = 250;
    public static final int LAVA_RF = 200000;
    public static final int MAGMATIC_TEMPERATURE = 1000;
    public static final int MB_PER_XP = 20;
    public static final String ESSENCE = "essence";
    public static final String XPJUICE = "xpjuice";
    public static final String ACTIVE = "Active";
    public static final String AMOUNT = "Amount";
    public static final String ARROWS = "Arrows";
    public static final String COLOR = "Color";
    public static final String COLOR_0 = "Color0";
    public static final String COLOR_1 = "Color1";
    public static final String CREATIVE = "Creative";
    public static final String CREATIVE_TAB = "CreativeTab";
    public static final String ENERGY = "Energy";
    public static final String FACING = "Facing";
    public static final String FILTER = "Filter";
    public static final String FLUID = "Fluid";
    public static final String LEVEL = "Level";
    public static final String MODE = "Mode";
    public static final String SIDE_CACHE = "SideCache";
    public static final String WATER = "Water";
    public static final String TRACK_IN = "TrackIn";
    public static final String TRACK_IN_2 = "TrackIn2";
    public static final String TRACK_OUT = "TrackOut";
    public static final String TRACK_OUT_2 = "TrackOut2";
    public static final String DEMAGNETIZE_COMPAT = "AllowMachineRemoteMovement";
    public static final String CONVEYOR_COMPAT = "PreventRemoteMovement";
    public static final int[] EMPTY_INVENTORY;
    public static final int[] SINGLE_INVENTORY;
    public static final int[] STORAGE_SIZE;
    public static final int[] FILTER_SIZE;
    public static final int[][] SLOTS;
    public static final String PATH_GFX = "cofh:textures/";
    public static final String PATH_GUI = "cofh:textures/gui/";
    public static final String PATH_ELEMENTS = "cofh:textures/gui/elements/";
    public static final String PATH_GUI_STORAGE = "cofh:textures/gui/storage/";
    public static final String PATH_GUI_FILTER = "cofh:textures/gui/filter/";
    public static final ResourceLocation[] TEXTURE_STORAGE;
    public static final ResourceLocation[] TEXTURE_FILTER;
    public static boolean disableParticles;
    public static int tileUpdateDelay;
    public static final int AOE_BREAK_FACTOR = 8;
    public static boolean enableDismantleLogging;
    public static boolean enableLivingEntityDeathMessages;
    public static File configDir;
    public static MinecraftServer server;
    public static boolean enableColorBlindTextures;
    public static boolean enableEnchantEffects;
    public static boolean enableGUISlotBorders;
    public static boolean enableShaderEffects;
    public static boolean holidayAprilFools;
    public static boolean holidayChristmas;
    public static boolean enableOpSecureAccess;
    public static boolean enableOpSecureAccessWarning;
    
    private CoreProps() {
    }
    
    public static void preInit() {
        configCommon();
        configClient();
    }
    
    private static void configCommon() {
        String category = "General";
        String comment = "If TRUE, a log message is generated when a block is dismantled.";
        CoreProps.enableDismantleLogging = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("EnableDismantleLogging", category, CoreProps.enableDismantleLogging, comment);
        comment = "If TRUE, death messages are displayed for any named entity.";
        CoreProps.enableLivingEntityDeathMessages = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("EnableGenericDeathMessage", category, CoreProps.enableLivingEntityDeathMessages, comment);
        comment = "Adjust this value to change the render update delay for most CoFH tiles. You should really only mess with this if you know what you're doing. This is a server-wide setting.";
        CoreProps.tileUpdateDelay = CoFHCore.CONFIG_CORE.getConfiguration().getInt("TileUpdateDelay", category, CoreProps.tileUpdateDelay, 80, 1600, comment);
        category = "Enchantment";
        comment = "If TRUE, CoFH Enchantments will be disabled and NOT REGISTERED. Only do this if you fully understand the consequences. World backup is recommended.";
        CoreEnchantments.disableAll = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("DisableAllEnchantments", category, CoreEnchantments.disableAll, comment);
        comment = "If TRUE, the Holding Enchantment is available for various Storage Items.";
        EnchantmentHolding.enable = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("EnableHoldingEnchant", category, EnchantmentHolding.enable, comment);
        comment = "If TRUE, the Insight Enchantment is available for various Tools and Weapons.";
        EnchantmentInsight.enable = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("EnableInsightEnchant", category, EnchantmentInsight.enable, comment);
        comment = "If TRUE, the Leech Enchantment is available for various Weapons.";
        EnchantmentLeech.enable = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("EnableLeechEnchant", category, EnchantmentLeech.enable, comment);
        comment = "If TRUE, the Multishot Enchantment is available for various Bows.";
        EnchantmentMultishot.enable = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("EnableMultishotEnchant", category, EnchantmentMultishot.enable, comment);
        comment = "If TRUE, the Smashing Enchantment is available for various Tools.";
        EnchantmentSmashing.enable = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("EnableSmashingEnchant", category, EnchantmentSmashing.enable, comment);
        comment = "If TRUE, the Smelting Enchantment is available for various Tools.";
        EnchantmentSmelting.enable = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("EnableSmeltingEnchant", category, EnchantmentSmelting.enable, comment);
        comment = "If TRUE, the Soulbound Enchantment is available.";
        EnchantmentSoulbound.enable = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("EnableSoulboundEnchant", category, EnchantmentSoulbound.enable, comment);
        comment = "If TRUE, the Soulbound Enchantment is permanent.";
        EnchantmentSoulbound.permanent = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("PermanentSoulboundEnchant", category, EnchantmentSoulbound.permanent, comment);
        comment = "If TRUE, the Vorpal Enchantment is available for various Weapons.";
        EnchantmentVorpal.enable = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("EnableVorpalEnchant", category, EnchantmentVorpal.enable, comment);
        category = "Holidays";
        comment = "If TRUE, April Foolishness is disabled. Boring! :P";
        CoreProps.holidayAprilFools = !CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("IHateApril", category, !CoreProps.holidayAprilFools, comment);
        comment = "If TRUE, Christmas cheer is disabled. Scrooge. :(";
        CoreProps.holidayChristmas = !CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("HoHoNo", category, !CoreProps.holidayChristmas, comment);
        category = "Potion";
        comment = "If TRUE, CoFH Potions will be disabled and NOT REGISTERED. Only do this if you fully understand the consequences. World backup is recommended.";
        CorePotions.disableAll = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("DisableAllPotions", category, CorePotions.disableAll, comment);
        category = "Security";
        comment = "If TRUE, Server Ops can access \"secure\" blocks. Your players will be warned upon server connection.";
        CoreProps.enableOpSecureAccess = CoFHCore.CONFIG_CORE.getConfiguration().getBoolean("OpsCanAccessSecureBlocks", category, CoreProps.enableOpSecureAccess, comment);
    }
    
    private static void configClient() {
        String category = "Global";
        CoFHCore.CONFIG_CLIENT.getCategory(category).setComment("The options in this section change core Minecraft behavior and are not limited to CoFH mods.");
        String comment = "If TRUE, particles will be disabled.";
        CoreProps.disableParticles = CoFHCore.CONFIG_CLIENT.getConfiguration().getBoolean("DisableParticles", category, CoreProps.disableParticles, comment);
        category = "Render";
        comment = "If TRUE, Color Blind Textures will be enabled in CoFH Mods, where applicable.";
        CoreProps.enableColorBlindTextures = CoFHCore.CONFIG_CLIENT.getConfiguration().getBoolean("EnableColorBlindTextures", category, CoreProps.enableColorBlindTextures, comment);
        comment = "If TRUE, the standard Enchant Effects will be shown for enchanted items in CoFH Mods, where applicable.";
        CoreProps.enableEnchantEffects = CoFHCore.CONFIG_CLIENT.getConfiguration().getBoolean("EnableEnchantEffects", category, CoreProps.enableEnchantEffects, comment);
        comment = "If TRUE, borders will be drawn on GUI slots in CoFH Mods, where applicable.";
        CoreProps.enableGUISlotBorders = CoFHCore.CONFIG_CLIENT.getConfiguration().getBoolean("EnableGUISlotBorders", category, CoreProps.enableGUISlotBorders, comment);
        comment = "If TRUE, Shader Effects will be enabled in CoFH Mods, where applicable.";
        CoreProps.enableShaderEffects = CoFHCore.CONFIG_CLIENT.getConfiguration().getBoolean("EnableShaderEffects", category, CoreProps.enableShaderEffects, comment);
        category = "Interface";
        comment = "If TRUE, a tooltip will be used which prompts to press Shift for more details on various items.";
        StringHelper.displayShiftForDetail = CoFHCore.CONFIG_CLIENT.getConfiguration().getBoolean("DisplayHoldShiftForDetail", category, StringHelper.displayShiftForDetail, comment);
        comment = "If TRUE, large item counts will be displayed as stacks rather than a single quantity.";
        StringHelper.displayStackCount = CoFHCore.CONFIG_CLIENT.getConfiguration().getBoolean("DisplayContainedItemsAsStackCount", category, StringHelper.displayStackCount, comment);
        category = "Security";
        comment = "If TRUE, a warning will display if Ops have access to \"secure\" blocks upon logging on to a server.";
        CoreProps.enableOpSecureAccessWarning = CoFHCore.CONFIG_CLIENT.getConfiguration().getBoolean("OpsCanAccessSecureBlocksWarning", category, CoreProps.enableOpSecureAccessWarning, comment);
    }
    
    static {
        DEFAULT_OWNER = new GameProfile(UUID.fromString("1ef1a6f0-87bc-4e78-0a0b-c6824eb787ea"), "[None]");
        EMPTY_INVENTORY = new int[0];
        SINGLE_INVENTORY = new int[] { 0 };
        STORAGE_SIZE = new int[] { 1, 9, 18, 27, 36, 45, 54, 63, 72, 81, 90, 99, 108, 117, 126 };
        FILTER_SIZE = new int[] { 3, 6, 9, 12, 15 };
        SLOTS = new int[CoreProps.STORAGE_SIZE.length][];
        for (int i = 0; i < CoreProps.STORAGE_SIZE.length; ++i) {
            CoreProps.SLOTS[i] = new int[CoreProps.STORAGE_SIZE[i]];
            for (int j = 0; j < CoreProps.STORAGE_SIZE[i]; ++j) {
                CoreProps.SLOTS[i][j] = j;
            }
        }
        TEXTURE_STORAGE = new ResourceLocation[CoreProps.STORAGE_SIZE.length];
        TEXTURE_FILTER = new ResourceLocation[CoreProps.FILTER_SIZE.length];
        for (int i = 0; i < CoreProps.STORAGE_SIZE.length; ++i) {
            CoreProps.TEXTURE_STORAGE[i] = new ResourceLocation("cofh:textures/gui/storage/storage_" + CoreProps.STORAGE_SIZE[i] + ".png");
        }
        for (int i = 0; i < CoreProps.FILTER_SIZE.length; ++i) {
            CoreProps.TEXTURE_FILTER[i] = new ResourceLocation("cofh:textures/gui/filter/filter_" + CoreProps.FILTER_SIZE[i] + ".png");
        }
        CoreProps.disableParticles = false;
        CoreProps.tileUpdateDelay = 160;
        CoreProps.enableDismantleLogging = false;
        CoreProps.enableLivingEntityDeathMessages = true;
        CoreProps.enableColorBlindTextures = false;
        CoreProps.enableEnchantEffects = true;
        CoreProps.enableGUISlotBorders = true;
        CoreProps.enableShaderEffects = true;
        CoreProps.holidayAprilFools = true;
        CoreProps.holidayChristmas = true;
        CoreProps.enableOpSecureAccess = false;
        CoreProps.enableOpSecureAccessWarning = true;
    }
}
