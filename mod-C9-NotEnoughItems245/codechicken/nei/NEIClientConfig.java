// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import java.io.IOException;
import org.apache.commons.io.FileUtils;
import net.minecraft.world.storage.WorldSummary;
import codechicken.nei.widget.action.NEIActions;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.client.gui.inventory.GuiContainer;
import java.util.Collection;
import codechicken.nei.api.INEIGuiHandler;
import codechicken.nei.api.GuiInfo;
import codechicken.nei.api.TaggedInventoryArea;
import net.minecraft.nbt.NBTBase;
import codechicken.lib.config.ConfigTag;
import net.minecraft.nbt.NBTTagCompound;
import codechicken.nei.api.NEIInfo;
import codechicken.lib.util.ClientUtils;
import codechicken.nei.widget.SubsetWidget;
import codechicken.lib.util.ArrayUtils;
import codechicken.lib.config.ConfigFile;
import codechicken.lib.util.CommonUtils;
import codechicken.nei.util.LogHelper;
import net.minecraft.client.Minecraft;
import codechicken.nei.config.GuiNEIOptionList;
import codechicken.nei.config.GuiOptionList;
import net.minecraft.client.gui.GuiScreen;
import codechicken.nei.config.OptionList;
import codechicken.lib.config.ConfigTagParent;
import codechicken.nei.jei.EnumItemBrowser;
import codechicken.nei.jei.gui.ItemBrowserButton;
import codechicken.nei.jei.JEIIntegrationManager;
import codechicken.nei.config.OptionTextField;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import codechicken.nei.layout.LayoutStyle;
import java.util.Map;
import java.util.LinkedList;
import codechicken.nei.util.NEIClientUtils;
import codechicken.nei.config.OptionGamemodes;
import codechicken.nei.config.OptionUtilities;
import codechicken.nei.config.OptionCycled;
import codechicken.nei.config.Option;
import codechicken.nei.api.API;
import codechicken.nei.config.OptionToggleButton;
import codechicken.nei.util.ItemStackSet;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import codechicken.nei.config.ConfigSet;
import java.io.File;

public class NEIClientConfig
{
    private static boolean isEnabled;
    public static File configDir;
    public static ConfigSet global;
    public static ConfigSet world;
    public static ItemStack[] creativeInv;
    private static boolean[] statesSaved;
    public static boolean hasSMPCounterpart;
    public static HashSet<String> permissibleActions;
    public static HashSet<String> disabledActions;
    public static HashSet<String> enabledActions;
    public static ItemStackSet bannedItems;
    
    private static void setDefaults() {
        final ConfigTagParent tag = NEIClientConfig.global.config;
        tag.setComment("Main configuration of NEI.\nMost of these options can be changed ingame.\nDeleting any element will restore it to it's default value");
        tag.getTag("command").useBraces().setComment("Change these options if you have a different mod installed on the server that handles the commands differently, Eg. Bukkit Essentials");
        tag.setNewLineMode(1);
        tag.getTag("inventory.widgetsenabled").getBooleanValue(true);
        API.addOption(new OptionToggleButton("inventory.widgetsenabled"));
        tag.getTag("inventory.hidden").getBooleanValue(false);
        tag.getTag("inventory.cheatmode").getIntValue(2);
        tag.getTag("inventory.lockmode").setComment("For those who can't help themselves.\nSet this to a mode and you will be unable to change it ingame").getIntValue(-1);
        API.addOption(new OptionCycled("inventory.cheatmode", 3) {
            @Override
            public boolean optionValid(final int index) {
                return NEIClientConfig.getLockedMode() == -1 || NEIClientConfig.getLockedMode() == index;
            }
        });
        checkCheatMode();
        tag.getTag("inventory.utilities").setDefaultValue("delete, magnet");
        API.addOption(new OptionUtilities("inventory.utilities"));
        tag.getTag("inventory.gamemodes").setDefaultValue("creative, creative+, adventure");
        API.addOption(new OptionGamemodes("inventory.gamemodes"));
        tag.getTag("inventory.layoutstyle").getIntValue(0);
        API.addOption(new OptionCycled("inventory.layoutstyle", 0) {
            @Override
            public String getPrefix() {
                return this.translateN(this.name, new Object[0]);
            }
            
            @Override
            public String getButtonText() {
                return NEIClientUtils.translate("layoutstyle." + LayoutManager.getLayoutStyle(this.renderTag().getIntValue()).getName(), new Object[0]);
            }
            
            @Override
            public boolean cycle() {
                final LinkedList<Integer> list = new LinkedList<Integer>();
                for (final Map.Entry<Integer, LayoutStyle> entry : LayoutManager.layoutStyles.entrySet()) {
                    list.add(entry.getKey());
                }
                Collections.sort(list);
                int nextLayout = this.renderTag().getIntValue();
                if (nextLayout == list.getLast()) {
                    nextLayout = -1;
                }
                for (final Integer i : list) {
                    if (i > nextLayout) {
                        nextLayout = i;
                        break;
                    }
                }
                this.getTag().setIntValue(nextLayout);
                return true;
            }
        });
        ItemSorter.initConfig(tag);
        tag.getTag("inventory.itemIDs").getIntValue(1);
        API.addOption(new OptionCycled("inventory.itemIDs", 3, true));
        tag.getTag("inventory.searchmode").getIntValue(1);
        API.addOption(new OptionCycled("inventory.searchmode", 3, true));
        tag.getTag("inventory.profileRecipes").getBooleanValue(false);
        API.addOption(new OptionToggleButton("inventory.profileRecipes", true));
        tag.getTag("inventory.disableMouseScrollTransfer").getBooleanValue(false);
        API.addOption(new OptionToggleButton("inventory.disableMouseScrollTransfer", true));
        tag.getTag("inventory.invertMouseScrollTransfer").getBooleanValue(false);
        API.addOption(new OptionToggleButton("inventory.invertMouseScrollTransfer", true) {
            @Override
            public boolean isEnabled() {
                return NEIClientConfig.isMouseScrollTransferEnabled();
            }
        });
        tag.getTag("command.creative").setDefaultValue("/gamemode {0} {1}");
        API.addOption(new OptionTextField("command.creative"));
        tag.getTag("command.item").setDefaultValue("/give {0} {1} {2} {3} {4}");
        API.addOption(new OptionTextField("command.item"));
        tag.getTag("command.time").setDefaultValue("/time set {0}");
        API.addOption(new OptionTextField("command.time"));
        tag.getTag("command.rain").setDefaultValue("/toggledownfall");
        API.addOption(new OptionTextField("command.rain"));
        tag.getTag("command.heal").setDefaultValue("");
        API.addOption(new OptionTextField("command.heal"));
        JEIIntegrationManager.initConfig(tag);
        API.addOption(new ItemBrowserButton("jei.itemPanel") {
            @Override
            protected void setValue(final EnumItemBrowser itemBrowser) {
                JEIIntegrationManager.setItemPanelOwner(itemBrowser);
            }
        });
        API.addOption(new ItemBrowserButton("jei.searchBox") {
            @Override
            public boolean isEnabled() {
                return JEIIntegrationManager.itemPanelOwner == EnumItemBrowser.JEI;
            }
            
            @Override
            protected void setValue(final EnumItemBrowser itemBrowser) {
                JEIIntegrationManager.setSearchBoxOwner(itemBrowser);
            }
        });
    }
    
    private static void linkOptionList() {
        OptionList.setOptionList(new OptionList("nei.options") {
            @Override
            public ConfigSet globalConfigSet() {
                return NEIClientConfig.global;
            }
            
            @Override
            public ConfigSet worldConfigSet() {
                return NEIClientConfig.world;
            }
            
            @Override
            public OptionList configBase() {
                return this;
            }
            
            @Override
            public GuiOptionList getGui(final GuiScreen parent, final OptionList list, final boolean world) {
                return new GuiNEIOptionList(parent, list, world);
            }
        });
    }
    
    public static OptionList getOptionList() {
        return OptionList.getOptionList("nei.options");
    }
    
    public static void loadWorld(final String saveName) {
        setInternalEnabled(true);
        LogHelper.debug((Object)("Loading " + (Minecraft.func_71410_x().func_71356_B() ? "Local" : "Remote") + " World"));
        final File saveDir = new File(CommonUtils.getMinecraftDir(), "saves/NEI/" + saveName);
        final boolean newWorld = !saveDir.exists();
        if (newWorld) {
            saveDir.mkdirs();
        }
        NEIClientConfig.world = new ConfigSet(new File(saveDir, "NEI.dat"), (ConfigTagParent)new ConfigFile(new File(saveDir, "NEI.cfg")));
        onWorldLoad(newWorld);
    }
    
    private static void onWorldLoad(final boolean newWorld) {
        NEIClientConfig.world.config.setComment("World based configuration of NEI.\nMost of these options can be changed ingame.\nDeleting any element will restore it to it's default value");
        setWorldDefaults();
        ArrayUtils.fillArray((Object[])(NEIClientConfig.creativeInv = new ItemStack[54]), (Object)ItemStack.field_190927_a);
        LayoutManager.searchField.setText(getSearchExpression());
        LayoutManager.quantity.setText(Integer.toString(getItemQuantity()));
        SubsetWidget.loadHidden();
        if (newWorld && Minecraft.func_71410_x().func_71356_B()) {
            NEIClientConfig.world.config.getTag("inventory.cheatmode").setIntValue(Minecraft.func_71410_x().field_71442_b.func_78758_h() ? 2 : 0);
        }
        NEIInfo.load(ClientUtils.getWorld());
    }
    
    private static void setWorldDefaults() {
        final NBTTagCompound nbt = NEIClientConfig.world.nbt;
        if (!nbt.func_74764_b("search")) {
            nbt.func_74778_a("search", "");
        }
        if (!nbt.func_74764_b("quantity")) {
            nbt.func_74768_a("quantity", 0);
        }
        if (!nbt.func_74764_b("validateenchantments")) {
            nbt.func_74757_a("validateenchantments", false);
        }
        NEIClientConfig.world.saveNBT();
    }
    
    public static void loadStates() {
        for (int state = 0; state < 7; ++state) {
            NEIClientConfig.statesSaved[state] = !NEIClientConfig.global.nbt.func_74775_l("save" + state).func_82582_d();
        }
    }
    
    public static boolean isWorldSpecific(final String setting) {
        if (NEIClientConfig.world == null) {
            return false;
        }
        final ConfigTag tag = NEIClientConfig.world.config.getTag(setting, false);
        return tag != null && tag.value != null;
    }
    
    public static boolean isStateSaved(final int i) {
        return NEIClientConfig.statesSaved[i];
    }
    
    public static ConfigTag getSetting(final String s) {
        return isWorldSpecific(s) ? NEIClientConfig.world.config.getTag(s) : NEIClientConfig.global.config.getTag(s);
    }
    
    public static boolean getBooleanSetting(final String s) {
        return getSetting(s).getBooleanValue();
    }
    
    public static boolean isHidden() {
        return !NEIClientConfig.isEnabled || getBooleanSetting("inventory.hidden");
    }
    
    public static boolean isEnabled() {
        return NEIClientConfig.isEnabled && getBooleanSetting("inventory.widgetsenabled");
    }
    
    public static void setEnabled(final boolean flag) {
        getSetting("inventory.widgetsenabled").setBooleanValue(flag);
    }
    
    public static int getItemQuantity() {
        return NEIClientConfig.world.nbt.func_74762_e("quantity");
    }
    
    public static int getCheatMode() {
        return getIntSetting("inventory.cheatmode");
    }
    
    private static void checkCheatMode() {
        if (getLockedMode() != -1) {
            setIntSetting("inventory.cheatmode", getLockedMode());
        }
    }
    
    public static int getLockedMode() {
        return getIntSetting("inventory.lockmode");
    }
    
    public static int getLayoutStyle() {
        return getIntSetting("inventory.layoutstyle");
    }
    
    public static String getStringSetting(final String s) {
        return getSetting(s).getValue();
    }
    
    public static boolean showIDs() {
        final int i = getIntSetting("inventory.itemIDs");
        return i == 2 || (i == 1 && isEnabled() && !isHidden());
    }
    
    public static void toggleBooleanSetting(final String setting) {
        final ConfigTag tag = getSetting(setting);
        tag.setBooleanValue(!tag.getBooleanValue());
    }
    
    public static void cycleSetting(final String setting, final int max) {
        final ConfigTag tag = getSetting(setting);
        tag.setIntValue((tag.getIntValue() + 1) % max);
    }
    
    public static int getIntSetting(final String setting) {
        return getSetting(setting).getIntValue();
    }
    
    public static void setIntSetting(final String setting, final int val) {
        getSetting(setting).setIntValue(val);
    }
    
    public static String getSearchExpression() {
        return NEIClientConfig.world.nbt.func_74779_i("search");
    }
    
    public static void setSearchExpression(final String expression) {
        JEIIntegrationManager.setFilterText(expression);
        NEIClientConfig.world.nbt.func_74778_a("search", expression);
        NEIClientConfig.world.saveNBT();
    }
    
    public static void setSearchExpression(final String expression, final boolean updateJEI) {
        if (updateJEI) {
            setSearchExpression(expression);
        }
        else {
            NEIClientConfig.world.nbt.func_74778_a("search", expression);
            NEIClientConfig.world.saveNBT();
        }
    }
    
    public static boolean isMouseScrollTransferEnabled() {
        return !getBooleanSetting("inventory.disableMouseScrollTransfer");
    }
    
    public static boolean shouldInvertMouseScrollTransfer() {
        return !getBooleanSetting("inventory.invertMouseScrollTransfer");
    }
    
    public static boolean isMagnetModeEnabled() {
        return NEIClientConfig.enabledActions.contains("magnet");
    }
    
    public static boolean invCreativeMode() {
        return NEIClientConfig.enabledActions.contains("creative+") && canPerformAction("creative+");
    }
    
    public static boolean areDamageVariantsShown() {
        return hasSMPCounterPart() || getSetting("command.item").getValue().contains("{3}");
    }
    
    public static void clearState(final int state) {
        NEIClientConfig.statesSaved[state] = false;
        NEIClientConfig.global.nbt.func_74782_a("save" + state, (NBTBase)new NBTTagCompound());
        NEIClientConfig.global.saveNBT();
    }
    
    public static void loadState(final int state) {
        if (!NEIClientConfig.statesSaved[state]) {
            return;
        }
        final NBTTagCompound statesave = NEIClientConfig.global.nbt.func_74775_l("save" + state);
        final GuiContainer currentContainer = NEIClientUtils.getGuiContainer();
        final LinkedList<TaggedInventoryArea> saveAreas = new LinkedList<TaggedInventoryArea>();
        saveAreas.add(new TaggedInventoryArea(Minecraft.func_71410_x().field_71439_g.field_71071_by));
        for (final INEIGuiHandler handler : GuiInfo.guiHandlers) {
            final List<TaggedInventoryArea> areaList = handler.getInventoryAreas(currentContainer);
            if (areaList != null) {
                saveAreas.addAll(areaList);
            }
        }
        for (final TaggedInventoryArea area : saveAreas) {
            if (!statesave.func_74764_b(area.tagName)) {
                continue;
            }
            for (final int slot : area.slots) {
                NEIClientUtils.setSlotContents(slot, ItemStack.field_190927_a, area.isContainer());
            }
            final NBTTagList areaTag = statesave.func_150295_c(area.tagName, 10);
            for (int i = 0; i < areaTag.func_74745_c(); ++i) {
                final NBTTagCompound stacksave = areaTag.func_150305_b(i);
                final int slot2 = stacksave.func_74771_c("Slot") & 0xFF;
                if (area.slots.contains(slot2)) {
                    NEIClientUtils.setSlotContents(slot2, new ItemStack(stacksave), area.isContainer());
                }
            }
        }
    }
    
    public static void saveState(final int state) {
        final NBTTagCompound statesave = NEIClientConfig.global.nbt.func_74775_l("save" + state);
        final GuiContainer currentContainer = NEIClientUtils.getGuiContainer();
        final LinkedList<TaggedInventoryArea> saveAreas = new LinkedList<TaggedInventoryArea>();
        saveAreas.add(new TaggedInventoryArea(Minecraft.func_71410_x().field_71439_g.field_71071_by));
        for (final INEIGuiHandler handler : GuiInfo.guiHandlers) {
            final List<TaggedInventoryArea> areaList = handler.getInventoryAreas(currentContainer);
            if (areaList != null) {
                saveAreas.addAll(areaList);
            }
        }
        for (final TaggedInventoryArea area : saveAreas) {
            final NBTTagList areaTag = new NBTTagList();
            for (final int i : area.slots) {
                final ItemStack stack = area.getStackInSlot(i);
                if (stack.func_190926_b()) {
                    continue;
                }
                final NBTTagCompound stacksave = new NBTTagCompound();
                stacksave.func_74774_a("Slot", (byte)i);
                stack.func_77955_b(stacksave);
                areaTag.func_74742_a((NBTBase)stacksave);
            }
            statesave.func_74782_a(area.tagName, (NBTBase)areaTag);
        }
        NEIClientConfig.global.nbt.func_74782_a("save" + state, (NBTBase)statesave);
        NEIClientConfig.global.saveNBT();
        NEIClientConfig.statesSaved[state] = true;
    }
    
    public static boolean hasSMPCounterPart() {
        return NEIClientConfig.hasSMPCounterpart;
    }
    
    public static void setHasSMPCounterPart(final boolean flag) {
        NEIClientConfig.hasSMPCounterpart = flag;
        NEIClientConfig.permissibleActions.clear();
        NEIClientConfig.bannedItems.clear();
        NEIClientConfig.disabledActions.clear();
        NEIClientConfig.enabledActions.clear();
    }
    
    public static boolean canCheatItem(final ItemStack stack) {
        return canPerformAction("item") && !NEIClientConfig.bannedItems.contains(stack);
    }
    
    public static boolean canPerformAction(final String name) {
        if (!isEnabled()) {
            return false;
        }
        if (!modePermitsAction(name)) {
            return false;
        }
        final String base = NEIActions.base(name);
        if (NEIClientConfig.hasSMPCounterpart) {
            return NEIClientConfig.permissibleActions.contains(base);
        }
        if (NEIActions.smpRequired(name)) {
            return false;
        }
        final String cmd = getStringSetting("command." + base);
        return cmd != null && cmd.startsWith("/");
    }
    
    private static boolean modePermitsAction(final String name) {
        if (getCheatMode() == 0) {
            return false;
        }
        if (getCheatMode() == 2) {
            return true;
        }
        final String[] stringArrSetting;
        final String[] actions = stringArrSetting = getStringArrSetting("inventory.utilities");
        for (final String action : stringArrSetting) {
            if (action.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
    
    public static String[] getStringArrSetting(final String s) {
        return getStringSetting(s).replace(" ", "").split(",");
    }
    
    public static void setInternalEnabled(final boolean b) {
        NEIClientConfig.isEnabled = b;
    }
    
    public static void reloadSaves() {
        final File saveDir = new File(CommonUtils.getMinecraftDir(), "saves/NEI/local");
        if (!saveDir.exists()) {
            return;
        }
        List<WorldSummary> saves;
        try {
            saves = Minecraft.func_71410_x().func_71359_d().func_75799_b();
        }
        catch (final Exception e) {
            LogHelper.errorError("Error loading saves", e);
            return;
        }
        final HashSet<String> saveFileNames = new HashSet<String>();
        for (final WorldSummary save : saves) {
            saveFileNames.add(save.func_75786_a());
        }
        for (final File file : saveDir.listFiles()) {
            if (file.isDirectory() && !saveFileNames.contains(file.getName())) {
                try {
                    FileUtils.deleteDirectory(file);
                }
                catch (final IOException e2) {
                    throw new RuntimeException("Failed to delete folder: " + file, e2);
                }
            }
        }
    }
    
    static {
        NEIClientConfig.configDir = new File(CommonUtils.getMinecraftDir(), "config/NEI/");
        NEIClientConfig.global = new ConfigSet(new File("saves/NEI/client.dat"), (ConfigTagParent)new ConfigFile(new File(NEIClientConfig.configDir, "client.cfg")));
        NEIClientConfig.statesSaved = new boolean[7];
        NEIClientConfig.permissibleActions = new HashSet<String>();
        NEIClientConfig.disabledActions = new HashSet<String>();
        NEIClientConfig.enabledActions = new HashSet<String>();
        NEIClientConfig.bannedItems = new ItemStackSet();
        linkOptionList();
        setDefaults();
    }
}
