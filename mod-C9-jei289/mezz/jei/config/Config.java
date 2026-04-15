// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.config;

import java.util.HashSet;
import java.util.List;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.gui.ingredients.IIngredientListElement;
import com.google.common.base.Preconditions;
import mezz.jei.ingredients.IngredientListElementFactory;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.Internal;
import mezz.jei.color.ColorNamer;
import java.awt.Color;
import com.google.common.collect.ImmutableMap;
import mezz.jei.color.ColorGetter;
import mezz.jei.util.Translator;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.EnumSet;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.config.ConfigCategory;
import mezz.jei.util.Log;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import mezz.jei.startup.IModIdHelper;
import mezz.jei.startup.ForgeModIdHelper;
import mezz.jei.util.GiveMode;
import mezz.jei.network.packets.PacketJei;
import mezz.jei.network.packets.PacketRequestCheatPermission;
import mezz.jei.JustEnoughItems;
import net.minecraftforge.common.config.Property;
import net.minecraft.network.NetworkManager;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.FMLClientHandler;
import java.util.Set;
import java.io.File;
import net.minecraftforge.common.config.Configuration;
import javax.annotation.Nullable;

public final class Config
{
    private static final String configKeyPrefix = "config.jei";
    public static final String CATEGORY_SEARCH = "search";
    public static final String CATEGORY_ADVANCED = "advanced";
    public static final String CATEGORY_SEARCH_COLORS = "searchColors";
    public static final String defaultModNameFormatFriendly = "blue italic";
    public static final int smallestNumColumns = 4;
    public static final int largestNumColumns = 100;
    public static final int minRecipeGuiHeight = 175;
    public static final int maxRecipeGuiHeight = 5000;
    @Nullable
    private static LocalizedConfiguration config;
    @Nullable
    private static Configuration worldConfig;
    @Nullable
    private static LocalizedConfiguration itemBlacklistConfig;
    @Nullable
    private static LocalizedConfiguration searchColorsConfig;
    @Nullable
    private static File bookmarkFile;
    private static final ConfigValues defaultValues;
    private static final ConfigValues values;
    @Nullable
    private static String modNameFormatOverride;
    private static final Set<String> itemBlacklist;
    private static final String[] defaultItemBlacklist;
    
    private Config() {
    }
    
    public static boolean isOverlayEnabled() {
        return Config.values.overlayEnabled || KeyBindings.toggleOverlay.func_151463_i() == 0;
    }
    
    public static void toggleOverlayEnabled() {
        Config.values.overlayEnabled = !Config.values.overlayEnabled;
        if (Config.worldConfig != null) {
            final NetworkManager networkManager = FMLClientHandler.instance().getClientToServerNetworkManager();
            final String worldCategory = ServerInfo.getWorldUid(networkManager);
            final Property property = Config.worldConfig.get(worldCategory, "overlayEnabled", Config.defaultValues.overlayEnabled);
            property.set(Config.values.overlayEnabled);
            if (Config.worldConfig.hasChanged()) {
                Config.worldConfig.save();
            }
        }
        MinecraftForge.EVENT_BUS.post((Event)new OverlayToggleEvent(Config.values.overlayEnabled));
    }
    
    public static boolean isBookmarkOverlayEnabled() {
        return isOverlayEnabled() && Config.values.bookmarkOverlayEnabled;
    }
    
    public static void toggleBookmarkEnabled() {
        Config.values.bookmarkOverlayEnabled = !Config.values.bookmarkOverlayEnabled;
        if (Config.worldConfig != null) {
            final NetworkManager networkManager = FMLClientHandler.instance().getClientToServerNetworkManager();
            final String worldCategory = ServerInfo.getWorldUid(networkManager);
            final Property property = Config.worldConfig.get(worldCategory, "bookmarkOverlayEnabled", Config.defaultValues.bookmarkOverlayEnabled);
            property.set(Config.values.bookmarkOverlayEnabled);
            if (Config.worldConfig.hasChanged()) {
                Config.worldConfig.save();
            }
        }
        MinecraftForge.EVENT_BUS.post((Event)new BookmarkOverlayToggleEvent(Config.values.bookmarkOverlayEnabled));
    }
    
    public static boolean isCheatItemsEnabled() {
        return Config.values.cheatItemsEnabled;
    }
    
    public static void toggleCheatItemsEnabled() {
        setCheatItemsEnabled(!Config.values.cheatItemsEnabled);
    }
    
    public static void setCheatItemsEnabled(final boolean value) {
        if (Config.values.cheatItemsEnabled != value) {
            Config.values.cheatItemsEnabled = value;
            if (Config.worldConfig != null) {
                final NetworkManager networkManager = FMLClientHandler.instance().getClientToServerNetworkManager();
                final String worldCategory = ServerInfo.getWorldUid(networkManager);
                final Property property = Config.worldConfig.get(worldCategory, "cheatItemsEnabled", Config.defaultValues.cheatItemsEnabled);
                property.set(Config.values.cheatItemsEnabled);
                if (Config.worldConfig.hasChanged()) {
                    Config.worldConfig.save();
                }
            }
            if (Config.values.cheatItemsEnabled && ServerInfo.isJeiOnServer()) {
                JustEnoughItems.getProxy().sendPacketToServer(new PacketRequestCheatPermission());
            }
        }
    }
    
    public static boolean isEditModeEnabled() {
        return Config.values.editModeEnabled;
    }
    
    public static void toggleEditModeEnabled() {
        Config.values.editModeEnabled = !Config.values.editModeEnabled;
        if (Config.worldConfig != null) {
            final NetworkManager networkManager = FMLClientHandler.instance().getClientToServerNetworkManager();
            final String worldCategory = ServerInfo.getWorldUid(networkManager);
            final Property property = Config.worldConfig.get(worldCategory, "editEnabled", Config.defaultValues.editModeEnabled);
            property.set(Config.values.editModeEnabled);
            if (Config.worldConfig.hasChanged()) {
                Config.worldConfig.save();
            }
        }
        MinecraftForge.EVENT_BUS.post((Event)new EditModeToggleEvent(Config.values.editModeEnabled));
    }
    
    public static boolean isDebugModeEnabled() {
        return Config.values.debugModeEnabled;
    }
    
    public static boolean isDeleteItemsInCheatModeActive() {
        return Config.values.cheatItemsEnabled && ServerInfo.isJeiOnServer();
    }
    
    public static boolean isCenterSearchBarEnabled() {
        return Config.values.centerSearchBarEnabled;
    }
    
    public static GiveMode getGiveMode() {
        return Config.values.giveMode;
    }
    
    public static String getModNameFormat() {
        final String override = Config.modNameFormatOverride;
        if (override != null) {
            return override;
        }
        return Config.values.modNameFormat;
    }
    
    public static boolean isModNameFormatOverrideActive() {
        return Config.modNameFormatOverride != null;
    }
    
    public static void checkForModNameFormatOverride() {
        final IModIdHelper modIdHelper = ForgeModIdHelper.getInstance();
        Config.modNameFormatOverride = modIdHelper.getModNameTooltipFormatting();
        if (Config.config != null) {
            updateModNameFormat(Config.config);
        }
    }
    
    public static int getMaxColumns() {
        return Config.values.maxColumns;
    }
    
    public static int getMaxRecipeGuiHeight() {
        return Config.values.maxRecipeGuiHeight;
    }
    
    public static SearchMode getModNameSearchMode() {
        return Config.values.modNameSearchMode;
    }
    
    public static SearchMode getTooltipSearchMode() {
        return Config.values.tooltipSearchMode;
    }
    
    public static SearchMode getOreDictSearchMode() {
        return Config.values.oreDictSearchMode;
    }
    
    public static SearchMode getCreativeTabSearchMode() {
        return Config.values.creativeTabSearchMode;
    }
    
    public static SearchMode getColorSearchMode() {
        return Config.values.colorSearchMode;
    }
    
    public static SearchMode getResourceIdSearchMode() {
        return Config.values.resourceIdSearchMode;
    }
    
    public static boolean getSearchAdvancedTooltips() {
        return Config.values.searchAdvancedTooltips;
    }
    
    public static boolean setFilterText(final String filterText) {
        if (Config.values.filterText.equals(filterText)) {
            return false;
        }
        Config.values.filterText = filterText;
        return true;
    }
    
    public static String getFilterText() {
        return Config.values.filterText;
    }
    
    public static void saveFilterText() {
        if (Config.worldConfig != null) {
            final NetworkManager networkManager = FMLClientHandler.instance().getClientToServerNetworkManager();
            final String worldCategory = ServerInfo.getWorldUid(networkManager);
            final Property property = Config.worldConfig.get(worldCategory, "filterText", Config.defaultValues.filterText);
            property.set(Config.values.filterText);
            if (Config.worldConfig.hasChanged()) {
                Config.worldConfig.save();
            }
        }
    }
    
    @Nullable
    public static LocalizedConfiguration getConfig() {
        return Config.config;
    }
    
    @Nullable
    public static Configuration getWorldConfig() {
        return Config.worldConfig;
    }
    
    @Nullable
    public static File getBookmarkFile() {
        return Config.bookmarkFile;
    }
    
    public static void preInit(final FMLPreInitializationEvent event) {
        final File jeiConfigurationDir = new File(event.getModConfigurationDirectory(), "jei");
        if (!jeiConfigurationDir.exists()) {
            try {
                if (!jeiConfigurationDir.mkdir()) {
                    Log.get().error("Could not create config directory {}", (Object)jeiConfigurationDir);
                    return;
                }
            }
            catch (final SecurityException e) {
                Log.get().error("Could not create config directory {}", (Object)jeiConfigurationDir, (Object)e);
                return;
            }
        }
        final File configFile = new File(jeiConfigurationDir, "jei.cfg");
        final File itemBlacklistConfigFile = new File(jeiConfigurationDir, "itemBlacklist.cfg");
        final File searchColorsConfigFile = new File(jeiConfigurationDir, "searchColors.cfg");
        final File worldConfigFile = new File(jeiConfigurationDir, "worldSettings.cfg");
        Config.bookmarkFile = new File(jeiConfigurationDir, "bookmarks.ini");
        Config.worldConfig = new Configuration(worldConfigFile, "0.1.0");
        Config.config = new LocalizedConfiguration("config.jei", configFile, "0.4.0");
        Config.itemBlacklistConfig = new LocalizedConfiguration("config.jei", itemBlacklistConfigFile, "0.1.0");
        Config.searchColorsConfig = new LocalizedConfiguration("config.jei", searchColorsConfigFile, "0.1.0");
        syncConfig();
        syncItemBlacklistConfig();
        syncSearchColorsConfig();
    }
    
    public static boolean syncAllConfig() {
        boolean needsReload = false;
        if (syncConfig()) {
            needsReload = true;
        }
        if (syncItemBlacklistConfig()) {
            needsReload = true;
        }
        final NetworkManager networkManager = FMLClientHandler.instance().getClientToServerNetworkManager();
        if (syncWorldConfig(networkManager)) {
            needsReload = true;
        }
        if (syncSearchColorsConfig()) {
            needsReload = true;
        }
        return needsReload;
    }
    
    private static boolean syncConfig() {
        if (Config.config == null) {
            return false;
        }
        boolean needsReload = false;
        Config.config.addCategory("search");
        Config.config.addCategory("advanced");
        final ConfigCategory modeCategory = Config.config.getCategory("mode");
        if (modeCategory != null) {
            Config.config.removeCategory(modeCategory);
        }
        final ConfigCategory addonsCategory = Config.config.getCategory("addons");
        if (addonsCategory != null) {
            Config.config.removeCategory(addonsCategory);
        }
        final ConfigCategory interfaceCategory = Config.config.getCategory("interface");
        if (interfaceCategory != null) {
            Config.config.removeCategory(interfaceCategory);
        }
        final ConfigCategory searchCategory = Config.config.getCategory("search");
        searchCategory.remove((Object)"atPrefixRequiredForModName");
        searchCategory.remove((Object)"prefixRequiredForTooltipSearch");
        searchCategory.remove((Object)"prefixRequiredForOreDictSearch");
        searchCategory.remove((Object)"prefixRequiredForCreativeTabSearch");
        searchCategory.remove((Object)"prefixRequiredForColorSearch");
        final SearchMode[] searchModes = SearchMode.values();
        final String loadedConfigVersion = Config.config.getLoadedConfigVersion();
        if (loadedConfigVersion != null && versionCompare(loadedConfigVersion, "0.3.0") < 0) {
            Config.config.setEnum("creativeTabSearchMode", "search", Config.defaultValues.creativeTabSearchMode, searchModes);
            Config.config.setEnum("oreDictSearchMode", "search", Config.defaultValues.oreDictSearchMode, searchModes);
        }
        Config.values.modNameSearchMode = Config.config.getEnum("modNameSearchMode", "search", Config.defaultValues.modNameSearchMode, searchModes);
        Config.values.tooltipSearchMode = Config.config.getEnum("tooltipSearchMode", "search", Config.defaultValues.tooltipSearchMode, searchModes);
        Config.values.oreDictSearchMode = Config.config.getEnum("oreDictSearchMode", "search", Config.defaultValues.oreDictSearchMode, searchModes);
        Config.values.creativeTabSearchMode = Config.config.getEnum("creativeTabSearchMode", "search", Config.defaultValues.creativeTabSearchMode, searchModes);
        Config.values.colorSearchMode = Config.config.getEnum("colorSearchMode", "search", Config.defaultValues.colorSearchMode, searchModes);
        Config.values.resourceIdSearchMode = Config.config.getEnum("resourceIdSearchMode", "search", Config.defaultValues.resourceIdSearchMode, searchModes);
        if (Config.config.getCategory("search").hasChanged()) {
            needsReload = true;
        }
        Config.values.searchAdvancedTooltips = Config.config.getBoolean("searchAdvancedTooltips", "search", Config.defaultValues.searchAdvancedTooltips);
        final ConfigCategory categoryAdvanced = Config.config.getCategory("advanced");
        categoryAdvanced.remove((Object)"nbtKeyIgnoreList");
        categoryAdvanced.remove((Object)"deleteItemsInCheatModeEnabled");
        categoryAdvanced.remove((Object)"hideLaggyModelsEnabled");
        categoryAdvanced.remove((Object)"hideMissingModelsEnabled");
        categoryAdvanced.remove((Object)"debugItemEnabled");
        categoryAdvanced.remove((Object)"colorSearchEnabled");
        categoryAdvanced.remove((Object)"maxSubtypes");
        Config.values.centerSearchBarEnabled = Config.config.getBoolean("advanced", "centerSearchBarEnabled", Config.defaultValues.centerSearchBarEnabled);
        Config.values.giveMode = Config.config.getEnum("giveMode", "advanced", Config.defaultValues.giveMode, GiveMode.values());
        Config.values.maxColumns = Config.config.getInt("maxColumns", "advanced", Config.defaultValues.maxColumns, 4, 100);
        Config.values.maxRecipeGuiHeight = Config.config.getInt("maxRecipeGuiHeight", "advanced", Config.defaultValues.maxRecipeGuiHeight, 175, 5000);
        updateModNameFormat(Config.config);
        final Property property = Config.config.get("advanced", "debugModeEnabled", Config.defaultValues.debugModeEnabled);
        property.setShowInGui(false);
        Config.values.debugModeEnabled = property.getBoolean();
        final boolean configChanged = Config.config.hasChanged();
        if (configChanged) {
            Config.config.save();
        }
        return needsReload;
    }
    
    private static void updateModNameFormat(final LocalizedConfiguration config) {
        final EnumSet<TextFormatting> validFormatting = EnumSet.allOf(TextFormatting.class);
        validFormatting.remove(TextFormatting.RESET);
        final String[] validValues = new String[validFormatting.size()];
        int i = 0;
        for (final TextFormatting formatting : validFormatting) {
            validValues[i] = formatting.func_96297_d().toLowerCase(Locale.ENGLISH);
            ++i;
        }
        final Property property = config.getString("modNameFormat", "advanced", "blue italic", validValues);
        final boolean showInGui = !isModNameFormatOverrideActive();
        property.setShowInGui(showInGui);
        final String modNameFormatFriendly = property.getString();
        Config.values.modNameFormat = parseFriendlyModNameFormat(modNameFormatFriendly);
    }
    
    public static String parseFriendlyModNameFormat(final String formatWithEnumNames) {
        if (formatWithEnumNames.isEmpty()) {
            return "";
        }
        final StringBuilder format = new StringBuilder();
        final String[] split;
        final String[] strings = split = formatWithEnumNames.split(" ");
        for (final String string : split) {
            final TextFormatting valueByName = TextFormatting.func_96300_b(string);
            if (valueByName != null) {
                format.append(valueByName.toString());
            }
            else {
                Log.get().error("Invalid format: {}", (Object)string);
            }
        }
        return format.toString();
    }
    
    private static boolean syncItemBlacklistConfig() {
        if (Config.itemBlacklistConfig == null) {
            return false;
        }
        Config.itemBlacklistConfig.addCategory("advanced");
        final String[] itemBlacklistArray = Config.itemBlacklistConfig.getStringList("itemBlacklist", "advanced", Config.defaultItemBlacklist);
        Config.itemBlacklist.clear();
        Collections.addAll(Config.itemBlacklist, itemBlacklistArray);
        final boolean configChanged = Config.itemBlacklistConfig.hasChanged();
        if (configChanged) {
            Config.itemBlacklistConfig.save();
        }
        return configChanged;
    }
    
    public static boolean syncWorldConfig(@Nullable final NetworkManager networkManager) {
        if (Config.worldConfig == null) {
            return false;
        }
        final String worldCategory = ServerInfo.getWorldUid(networkManager);
        Property property = Config.worldConfig.get(worldCategory, "overlayEnabled", Config.defaultValues.overlayEnabled);
        property.setLanguageKey("config.jei.interface.overlayEnabled");
        property.setComment(Translator.translateToLocal("config.jei.interface.overlayEnabled.comment"));
        property.setShowInGui(false);
        Config.values.overlayEnabled = property.getBoolean();
        property = Config.worldConfig.get(worldCategory, "cheatItemsEnabled", Config.defaultValues.cheatItemsEnabled);
        property.setLanguageKey("config.jei.mode.cheatItemsEnabled");
        property.setComment(Translator.translateToLocal("config.jei.mode.cheatItemsEnabled.comment"));
        Config.values.cheatItemsEnabled = property.getBoolean();
        property = Config.worldConfig.get(worldCategory, "editEnabled", Config.defaultValues.editModeEnabled);
        property.setLanguageKey("config.jei.mode.editEnabled");
        property.setComment(Translator.translateToLocal("config.jei.mode.editEnabled.comment"));
        Config.values.editModeEnabled = property.getBoolean();
        if (property.hasChanged()) {
            MinecraftForge.EVENT_BUS.post((Event)new EditModeToggleEvent(Config.values.editModeEnabled));
        }
        property = Config.worldConfig.get(worldCategory, "bookmarkOverlayEnabled", Config.defaultValues.bookmarkOverlayEnabled);
        property.setLanguageKey("config.jei.interface.bookmarkOverlayEnabled");
        property.setComment(Translator.translateToLocal("config.jei.interface.bookmarkOverlayEnabled.comment"));
        property.setShowInGui(false);
        Config.values.bookmarkOverlayEnabled = property.getBoolean();
        property = Config.worldConfig.get(worldCategory, "filterText", Config.defaultValues.filterText);
        property.setShowInGui(false);
        Config.values.filterText = property.getString();
        final boolean configChanged = Config.worldConfig.hasChanged();
        if (configChanged) {
            Config.worldConfig.save();
        }
        return false;
    }
    
    private static boolean syncSearchColorsConfig() {
        if (Config.searchColorsConfig == null) {
            return false;
        }
        Config.searchColorsConfig.addCategory("searchColors");
        final String[] searchColorDefaults = ColorGetter.getColorDefaults();
        final String[] searchColors = Config.searchColorsConfig.getStringList("searchColors", "searchColors", searchColorDefaults);
        final ImmutableMap.Builder<Color, String> searchColorsMapBuilder = (ImmutableMap.Builder<Color, String>)ImmutableMap.builder();
        for (final String entry : searchColors) {
            final String[] values = entry.split(":");
            if (values.length != 2) {
                Log.get().error("Invalid format for searchColor entry: {}", (Object)entry);
            }
            else {
                try {
                    final String name = values[0];
                    final int colorValue = Integer.decode("0x" + values[1]);
                    final Color color = new Color(colorValue);
                    searchColorsMapBuilder.put((Object)color, (Object)name);
                }
                catch (final NumberFormatException e) {
                    Log.get().error("Invalid number format for searchColor entry: {}", (Object)entry, (Object)e);
                }
            }
        }
        final ColorNamer colorNamer = new ColorNamer((ImmutableMap<Color, String>)searchColorsMapBuilder.build());
        Internal.setColorNamer(colorNamer);
        final boolean configChanged = Config.searchColorsConfig.hasChanged();
        if (configChanged) {
            Config.searchColorsConfig.save();
        }
        return configChanged;
    }
    
    private static void updateBlacklist() {
        if (Config.itemBlacklistConfig == null) {
            return;
        }
        final Property property = Config.itemBlacklistConfig.get("advanced", "itemBlacklist", Config.defaultItemBlacklist);
        final String[] currentBlacklist = Config.itemBlacklist.toArray(new String[0]);
        property.set(currentBlacklist);
        final boolean changed = Config.itemBlacklistConfig.hasChanged();
        if (changed) {
            Config.itemBlacklistConfig.save();
        }
    }
    
    public static <V> void addIngredientToConfigBlacklist(final IngredientFilter ingredientFilter, final IIngredientRegistry ingredientRegistry, final V ingredient, final IngredientBlacklistType blacklistType, final IIngredientHelper<V> ingredientHelper) {
        final IIngredientType<V> ingredientType = ingredientRegistry.getIngredientType(ingredient);
        final IIngredientListElement<V> element = IngredientListElementFactory.createUnorderedElement(ingredientRegistry, ingredientType, ingredient, ForgeModIdHelper.getInstance());
        Preconditions.checkNotNull((Object)element, (Object)"Failed to create element for blacklist");
        if (blacklistType == IngredientBlacklistType.ITEM) {
            final String uid = getIngredientUid(ingredient, IngredientBlacklistType.ITEM, ingredientHelper);
            final List<IIngredientListElement<V>> elementsToBeBlacklisted = ingredientFilter.getMatches(element, input -> getIngredientUid((IIngredientListElement<Object>)input, IngredientBlacklistType.WILDCARD));
            if (areAllBlacklisted(elementsToBeBlacklisted, uid, IngredientBlacklistType.ITEM)) {
                if (addIngredientToConfigBlacklist(ingredientFilter, element, ingredient, IngredientBlacklistType.WILDCARD, ingredientHelper)) {
                    updateBlacklist();
                }
                return;
            }
        }
        if (addIngredientToConfigBlacklist(ingredientFilter, element, ingredient, blacklistType, ingredientHelper)) {
            updateBlacklist();
        }
    }
    
    private static <V> boolean addIngredientToConfigBlacklist(final IngredientFilter ingredientFilter, final IIngredientListElement<V> element, final V ingredient, final IngredientBlacklistType blacklistType, final IIngredientHelper<V> ingredientHelper) {
        boolean updated = false;
        if (blacklistType == IngredientBlacklistType.WILDCARD) {
            final List<IIngredientListElement<V>> elementsToBeBlacklisted = ingredientFilter.getMatches(element, input -> getIngredientUid((IIngredientListElement<Object>)input, blacklistType));
            for (final IIngredientListElement<V> elementToBeBlacklisted : elementsToBeBlacklisted) {
                final String uid = getIngredientUid(elementToBeBlacklisted, IngredientBlacklistType.ITEM);
                updated |= Config.itemBlacklist.remove(uid);
            }
        }
        final String uid2 = getIngredientUid(ingredient, blacklistType, ingredientHelper);
        updated |= Config.itemBlacklist.add(uid2);
        return updated;
    }
    
    private static <V> boolean areAllBlacklisted(final List<IIngredientListElement<V>> elements, final String newUid, final IngredientBlacklistType blacklistType) {
        for (final IIngredientListElement<V> element : elements) {
            final String uid = getIngredientUid(element, blacklistType);
            if (!uid.equals(newUid) && !Config.itemBlacklist.contains(uid)) {
                return false;
            }
        }
        return true;
    }
    
    public static <V> void removeIngredientFromConfigBlacklist(final IngredientFilter ingredientFilter, final IIngredientRegistry ingredientRegistry, final V ingredient, final IngredientBlacklistType blacklistType, final IIngredientHelper<V> ingredientHelper) {
        final IIngredientType<V> ingredientType = ingredientRegistry.getIngredientType(ingredient);
        final IIngredientListElement<V> element = IngredientListElementFactory.createUnorderedElement(ingredientRegistry, ingredientType, ingredient, ForgeModIdHelper.getInstance());
        Preconditions.checkNotNull((Object)element, (Object)"Failed to create element for blacklist");
        boolean updated = false;
        final String modUid = getIngredientUid(ingredient, IngredientBlacklistType.MOD_ID, ingredientHelper);
        if (Config.itemBlacklist.contains(modUid)) {
            updated = true;
            Config.itemBlacklist.remove(modUid);
            final List<IIngredientListElement<V>> modMatches = ingredientFilter.getMatches(element, input -> getIngredientUid((IIngredientListElement<Object>)input, IngredientBlacklistType.MOD_ID));
            for (final IIngredientListElement<V> modMatch : modMatches) {
                addIngredientToConfigBlacklist(ingredientFilter, modMatch, modMatch.getIngredient(), IngredientBlacklistType.ITEM, ingredientHelper);
            }
        }
        if (blacklistType == IngredientBlacklistType.ITEM) {
            final String wildUid = getIngredientUid(ingredient, IngredientBlacklistType.WILDCARD, ingredientHelper);
            if (Config.itemBlacklist.contains(wildUid)) {
                updated = true;
                Config.itemBlacklist.remove(wildUid);
                final List<IIngredientListElement<V>> modMatches = ingredientFilter.getMatches(element, input -> getIngredientUid((IIngredientListElement<Object>)input, IngredientBlacklistType.WILDCARD));
                for (final IIngredientListElement<V> modMatch : modMatches) {
                    addIngredientToConfigBlacklist(ingredientFilter, modMatch, modMatch.getIngredient(), IngredientBlacklistType.ITEM, ingredientHelper);
                }
            }
        }
        else if (blacklistType == IngredientBlacklistType.WILDCARD) {
            final List<IIngredientListElement<V>> modMatches2 = ingredientFilter.getMatches(element, input -> getIngredientUid((IIngredientListElement<Object>)input, IngredientBlacklistType.WILDCARD));
            for (final IIngredientListElement<V> modMatch2 : modMatches2) {
                final String uid = getIngredientUid(modMatch2, IngredientBlacklistType.ITEM);
                updated |= Config.itemBlacklist.remove(uid);
            }
        }
        final String uid2 = getIngredientUid(ingredient, blacklistType, ingredientHelper);
        updated |= Config.itemBlacklist.remove(uid2);
        if (updated) {
            updateBlacklist();
        }
    }
    
    public static <V> boolean isIngredientOnConfigBlacklist(final V ingredient, final IIngredientHelper<V> ingredientHelper) {
        for (final IngredientBlacklistType ingredientBlacklistType : IngredientBlacklistType.VALUES) {
            if (isIngredientOnConfigBlacklist(ingredient, ingredientBlacklistType, ingredientHelper)) {
                return true;
            }
        }
        return false;
    }
    
    public static <V> boolean isIngredientOnConfigBlacklist(final V ingredient, final IngredientBlacklistType blacklistType, final IIngredientHelper<V> ingredientHelper) {
        final String uid = getIngredientUid(ingredient, blacklistType, ingredientHelper);
        return Config.itemBlacklist.contains(uid);
    }
    
    private static <V> String getIngredientUid(@Nullable final IIngredientListElement<V> element, final IngredientBlacklistType blacklistType) {
        if (element == null) {
            return "";
        }
        final V ingredient = element.getIngredient();
        final IIngredientHelper<V> ingredientHelper = element.getIngredientHelper();
        return getIngredientUid(ingredient, blacklistType, ingredientHelper);
    }
    
    private static <V> String getIngredientUid(final V ingredient, final IngredientBlacklistType blacklistType, final IIngredientHelper<V> ingredientHelper) {
        switch (blacklistType) {
            case ITEM: {
                return ingredientHelper.getUniqueId(ingredient);
            }
            case WILDCARD: {
                return ingredientHelper.getWildcardId(ingredient);
            }
            case MOD_ID: {
                return ingredientHelper.getModId(ingredient);
            }
            default: {
                throw new IllegalStateException("Unknown blacklist type: " + blacklistType);
            }
        }
    }
    
    private static int versionCompare(final String str1, final String str2) {
        String[] vals1;
        String[] vals2;
        int i;
        for (vals1 = str1.split("\\."), vals2 = str2.split("\\."), i = 0; i < vals1.length && i < vals2.length && vals1[i].equals(vals2[i]); ++i) {}
        if (i < vals1.length && i < vals2.length) {
            final int diff = Integer.valueOf(vals1[i]).compareTo(Integer.valueOf(vals2[i]));
            return Integer.signum(diff);
        }
        return Integer.signum(vals1.length - vals2.length);
    }
    
    static {
        defaultValues = new ConfigValues();
        values = new ConfigValues();
        itemBlacklist = new HashSet<String>();
        defaultItemBlacklist = new String[0];
    }
    
    public enum SearchMode
    {
        ENABLED, 
        REQUIRE_PREFIX, 
        DISABLED;
    }
}
