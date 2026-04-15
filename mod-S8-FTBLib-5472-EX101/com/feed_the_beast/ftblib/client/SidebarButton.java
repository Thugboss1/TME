// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import net.minecraftforge.fml.common.Loader;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiLoading;
import net.minecraft.client.resources.I18n;
import java.util.Iterator;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.util.SidedUtils;
import java.util.LinkedHashSet;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.google.gson.JsonElement;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import java.util.ArrayList;
import com.google.gson.JsonObject;
import java.util.function.Consumer;
import java.util.function.Supplier;
import com.feed_the_beast.ftblib.lib.util.ChainedBooleanSupplier;
import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.util.ResourceLocation;
import java.util.function.BooleanSupplier;

public class SidebarButton implements Comparable<SidebarButton>
{
    private static final BooleanSupplier NEI_NOT_LOADED;
    public final ResourceLocation id;
    public final SidebarButtonGroup group;
    private Icon icon;
    private int x;
    private boolean defaultConfig;
    private boolean configValue;
    private final List<String> clickEvents;
    private final List<String> shiftClickEvents;
    private boolean loadingScreen;
    private ChainedBooleanSupplier visible;
    private Supplier<String> customTextHandler;
    private Consumer<List<String>> tooltipHandler;
    
    public SidebarButton(final ResourceLocation _id, final SidebarButtonGroup g, final JsonObject json) {
        this.icon = Icon.EMPTY;
        this.x = 0;
        this.defaultConfig = true;
        this.configValue = true;
        this.clickEvents = new ArrayList<String>();
        this.shiftClickEvents = new ArrayList<String>();
        this.visible = ChainedBooleanSupplier.TRUE;
        this.customTextHandler = null;
        this.tooltipHandler = null;
        this.group = g;
        this.id = _id;
        if (json.has("icon")) {
            this.icon = Icon.getIcon(json.get("icon"));
        }
        if (this.icon.isEmpty()) {
            this.icon = GuiIcons.ACCEPT_GRAY;
        }
        if (json.has("click")) {
            for (final JsonElement e : JsonUtils.toArray(json.get("click"))) {
                if (e.isJsonPrimitive()) {
                    this.clickEvents.add(e.getAsString());
                }
                else {
                    this.clickEvents.add(GuiHelper.clickEventToString(JsonUtils.deserializeClickEvent(e)));
                }
            }
        }
        if (json.has("shift_click")) {
            for (final JsonElement e : JsonUtils.toArray(json.get("shift_click"))) {
                if (e.isJsonPrimitive()) {
                    this.shiftClickEvents.add(e.getAsString());
                }
                else {
                    this.shiftClickEvents.add(GuiHelper.clickEventToString(JsonUtils.deserializeClickEvent(e)));
                }
            }
        }
        if (json.has("config")) {
            final boolean asBoolean = json.get("config").getAsBoolean();
            this.configValue = asBoolean;
            this.defaultConfig = asBoolean;
        }
        if (json.has("x")) {
            this.x = json.get("x").getAsInt();
        }
        if (json.has("requires_op") && json.get("requires_op").getAsBoolean()) {
            this.addVisibilityCondition(ClientUtils.IS_CLIENT_OP);
        }
        if (json.has("hide_with_nei") && json.get("hide_with_nei").getAsBoolean()) {
            this.addVisibilityCondition(SidebarButton.NEI_NOT_LOADED);
        }
        if (json.has("required_server_mods")) {
            final LinkedHashSet<String> requiredServerMods = new LinkedHashSet<String>();
            for (final JsonElement e2 : JsonUtils.toArray(json.get("required_server_mods"))) {
                requiredServerMods.add(e2.getAsString());
            }
            this.addVisibilityCondition(() -> SidedUtils.areAllModsLoadedOnServer(requiredServerMods));
        }
        this.loadingScreen = (json.has("loading_screen") && json.get("loading_screen").getAsBoolean());
    }
    
    public void addVisibilityCondition(final BooleanSupplier supplier) {
        this.visible = this.visible.and(supplier);
    }
    
    public String getLangKey() {
        return "sidebar_button." + this.id.func_110624_b() + '.' + this.id.func_110623_a();
    }
    
    public String getTooltipLangKey() {
        return this.getLangKey() + ".tooltip";
    }
    
    @Override
    public String toString() {
        return this.id.toString();
    }
    
    @Override
    public final int hashCode() {
        return this.id.hashCode();
    }
    
    @Override
    public final boolean equals(final Object o) {
        return o == this || (o instanceof SidebarButton && this.id.equals((Object)((SidebarButton)o).id));
    }
    
    public Icon getIcon() {
        return this.icon;
    }
    
    public int getX() {
        return this.x;
    }
    
    public boolean getDefaultConfig() {
        return this.defaultConfig;
    }
    
    public void onClicked(final boolean shift) {
        if (this.loadingScreen) {
            new GuiLoading(I18n.func_135052_a(this.getLangKey(), new Object[0])).openGui();
        }
        for (final String event : (shift && !this.shiftClickEvents.isEmpty()) ? this.shiftClickEvents : this.clickEvents) {
            GuiHelper.BLANK_GUI.handleClick(event);
        }
    }
    
    public boolean isActuallyVisible() {
        return this.configValue && FTBLibClientConfig.action_buttons != EnumSidebarButtonPlacement.DISABLED && this.isVisible();
    }
    
    public boolean isVisible() {
        return this.visible.getAsBoolean();
    }
    
    public boolean getConfig() {
        return this.configValue;
    }
    
    public void setConfig(final boolean value) {
        this.configValue = value;
    }
    
    @Nullable
    public Supplier<String> getCustomTextHandler() {
        return this.customTextHandler;
    }
    
    public void setCustomTextHandler(final Supplier<String> text) {
        this.customTextHandler = text;
    }
    
    @Nullable
    public Consumer<List<String>> getTooltipHandler() {
        return this.tooltipHandler;
    }
    
    public void setTooltipHandler(final Consumer<List<String>> text) {
        this.tooltipHandler = text;
    }
    
    @Override
    public int compareTo(final SidebarButton button) {
        return this.getX() - button.getX();
    }
    
    static {
        NEI_NOT_LOADED = (() -> !Loader.isModLoaded("nei"));
    }
}
