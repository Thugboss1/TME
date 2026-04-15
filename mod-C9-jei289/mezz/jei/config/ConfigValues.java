// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.config;

import mezz.jei.util.GiveMode;

public class ConfigValues
{
    public boolean debugModeEnabled;
    public boolean centerSearchBarEnabled;
    public GiveMode giveMode;
    public String modNameFormat;
    public int maxColumns;
    public int maxRecipeGuiHeight;
    public Config.SearchMode modNameSearchMode;
    public Config.SearchMode tooltipSearchMode;
    public Config.SearchMode oreDictSearchMode;
    public Config.SearchMode creativeTabSearchMode;
    public Config.SearchMode colorSearchMode;
    public Config.SearchMode resourceIdSearchMode;
    public boolean searchAdvancedTooltips;
    public boolean overlayEnabled;
    public boolean cheatItemsEnabled;
    public boolean editModeEnabled;
    public boolean bookmarkOverlayEnabled;
    public String filterText;
    
    public ConfigValues() {
        this.debugModeEnabled = false;
        this.centerSearchBarEnabled = false;
        this.giveMode = GiveMode.MOUSE_PICKUP;
        this.modNameFormat = Config.parseFriendlyModNameFormat("blue italic");
        this.maxColumns = 100;
        this.maxRecipeGuiHeight = 350;
        this.modNameSearchMode = Config.SearchMode.REQUIRE_PREFIX;
        this.tooltipSearchMode = Config.SearchMode.ENABLED;
        this.oreDictSearchMode = Config.SearchMode.DISABLED;
        this.creativeTabSearchMode = Config.SearchMode.DISABLED;
        this.colorSearchMode = Config.SearchMode.DISABLED;
        this.resourceIdSearchMode = Config.SearchMode.DISABLED;
        this.searchAdvancedTooltips = false;
        this.overlayEnabled = true;
        this.cheatItemsEnabled = false;
        this.editModeEnabled = false;
        this.bookmarkOverlayEnabled = true;
        this.filterText = "";
    }
}
