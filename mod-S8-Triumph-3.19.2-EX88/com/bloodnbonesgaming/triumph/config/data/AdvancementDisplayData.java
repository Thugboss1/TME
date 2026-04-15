// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import com.google.gson.TypeAdapterFactory;
import net.minecraft.util.EnumTypeAdapterFactory;
import net.minecraft.util.text.Style;
import com.google.gson.GsonBuilder;
import net.minecraft.item.ItemStack;
import com.bloodnbonesgaming.triumph.advancements.display.ExtendedDisplayInfo;
import net.minecraft.advancements.DisplayInfo;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import com.bloodnbonesgaming.triumph.advancements.display.HiddenUnless;
import com.bloodnbonesgaming.triumph.advancements.display.VisibleUnless;
import com.bloodnbonesgaming.triumph.advancements.display.HiddenIf;
import com.bloodnbonesgaming.triumph.advancements.display.VisibleIf;
import com.bloodnbonesgaming.triumph.advancements.display.HiddenAlways;
import com.bloodnbonesgaming.triumph.advancements.display.VisibleAlways;
import net.minecraft.nbt.NBTException;
import net.minecraft.advancements.critereon.MinMaxBounds;
import java.awt.Color;
import com.bloodnbonesgaming.triumph.Triumph;
import java.util.ArrayList;
import com.bloodnbonesgaming.triumph.advancements.display.VisibilityOption;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraft.advancements.FrameType;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import com.google.gson.Gson;

public class AdvancementDisplayData
{
    public static final Gson GSON;
    private ItemBlockData icon;
    private String title;
    private String description;
    private boolean translateDescription;
    private FrameType frameType;
    private ResourceLocation background;
    private boolean showToast;
    private boolean announceToChat;
    private boolean hidden;
    private int uncompletedIconColor;
    private int completedIconColor;
    private int uncompletedTitleColor;
    private int completedTitleColor;
    private Integer posX;
    private Integer posY;
    private Boolean drawDirectLines;
    private int uncompletedLineColor;
    private int completedLineColor;
    private Boolean hideLines;
    private final List<ResourceLocation> extraConnections;
    private final List<VisibilityOption> visibilityOptions;
    
    public AdvancementDisplayData() {
        this.translateDescription = false;
        this.showToast = true;
        this.announceToChat = true;
        this.hidden = false;
        this.uncompletedIconColor = -1;
        this.completedIconColor = -1;
        this.uncompletedTitleColor = -1;
        this.completedTitleColor = -1;
        this.posX = null;
        this.posY = null;
        this.drawDirectLines = null;
        this.uncompletedLineColor = -1;
        this.completedLineColor = -1;
        this.hideLines = null;
        this.extraConnections = new ArrayList<ResourceLocation>();
        this.visibilityOptions = new ArrayList<VisibilityOption>();
    }
    
    public void setUncompletedIconColor(final int color) {
        this.uncompletedIconColor = color;
    }
    
    public void setUncompletedIconColor(final String hex) {
        try {
            final int color = Integer.parseUnsignedInt(hex, 16);
            this.uncompletedIconColor = color;
        }
        catch (final Exception e) {
            Triumph.instance.getLog().error((Object)(hex + " cannot be converted to a color!"));
        }
    }
    
    public void setUncompletedIconColor(final int red, final int green, final int blue) {
        this.uncompletedIconColor = new Color(red, blue, green).getRGB();
    }
    
    public void setCompletedIconColor(final int color) {
        this.completedIconColor = color;
    }
    
    public void setCompletedIconColor(final String hex) {
        try {
            final int color = Integer.parseUnsignedInt(hex, 16);
            this.completedIconColor = color;
        }
        catch (final Exception e) {
            Triumph.instance.getLog().error((Object)(hex + " cannot be converted to a color!"));
        }
    }
    
    public void setCompletedIconColor(final int red, final int green, final int blue) {
        this.completedIconColor = new Color(red, green, blue).getRGB();
    }
    
    public void setUncompletedTitleColor(final int color) {
        this.uncompletedTitleColor = color;
    }
    
    public void setUncompletedTitleColor(final String hex) {
        try {
            final int color = Integer.parseUnsignedInt(hex, 16);
            this.uncompletedTitleColor = color;
        }
        catch (final Exception e) {
            Triumph.instance.getLog().error((Object)(hex + " cannot be converted to a color!"));
        }
    }
    
    public void setUncompletedTitleColor(final int red, final int green, final int blue) {
        this.uncompletedTitleColor = new Color(red, green, blue).getRGB();
    }
    
    public void setCompletedTitleColor(final int color) {
        this.completedTitleColor = color;
    }
    
    public void setCompletedTitleColor(final String hex) {
        try {
            final int color = Integer.parseUnsignedInt(hex, 16);
            this.completedTitleColor = color;
        }
        catch (final Exception e) {
            Triumph.instance.getLog().error((Object)(hex + " cannot be converted to a color!"));
        }
    }
    
    public void setCompletedTitleColor(final int red, final int green, final int blue) {
        this.completedTitleColor = new Color(red, green, blue).getRGB();
    }
    
    public void drawDirectLines(final boolean bool) {
        this.drawDirectLines = bool;
    }
    
    public void hideLines() {
        this.hideLines = true;
    }
    
    public void setUncompletedLineColor(final int color) {
        this.uncompletedLineColor = color;
    }
    
    public void setCompletedLineColor(final int color) {
        this.completedLineColor = color;
    }
    
    public void setPos(final int x, final int y) {
        this.posX = x;
        this.posY = y;
    }
    
    public void setTitle(final String title) {
        this.title = title;
    }
    
    public void setDescription(final String description) {
        this.translateDescription = false;
        this.description = description;
    }
    
    public void setTranslatedTitle(final String title) {
        this.title = "{\"translate\":\"" + title + "\"}";
    }
    
    public void setTranslatedDescription(final String description) {
        this.translateDescription = true;
        this.description = description;
    }
    
    public ItemBlockData getIcon() {
        if (this.icon == null) {
            this.icon = new ItemBlockData();
        }
        return this.icon;
    }
    
    public void setIcon(final ItemBlockData data) {
        this.icon = data;
    }
    
    public void setIcon(final String itemName) {
        this.setIcon(itemName, 0);
    }
    
    public void setIcon(final String itemName, final int meta) {
        this.getIcon().setLocation(itemName);
        this.getIcon().setMeta(new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)));
    }
    
    public void setIcon(final String itemName, final int meta, final String nbt) throws NBTException {
        this.getIcon().setLocation(itemName);
        this.getIcon().setMeta(new MinMaxBounds(Float.valueOf(meta), Float.valueOf(meta)));
        this.getIcon().setNBT(nbt);
    }
    
    public void setFrameType(final String frameType) {
        final FrameType frame = FrameType.valueOf(frameType.toUpperCase());
        if (frame != null) {
            this.frameType = frame;
        }
    }
    
    public void setBackground(final String location) {
        this.background = new ResourceLocation(location);
    }
    
    public void setHidden(final boolean hidden) {
        this.hidden = hidden;
    }
    
    public void setShowToast(final boolean showToast) {
        this.showToast = showToast;
    }
    
    public void setAnnounceToChat(final boolean announceToChat) {
        this.announceToChat = announceToChat;
    }
    
    public void addExtraConnection(final ResourceLocation connection) {
        this.extraConnections.add(connection);
    }
    
    public void alwaysVisible() {
        this.visibilityOptions.add(new VisibleAlways());
    }
    
    public void alwaysHidden() {
        this.visibilityOptions.add(new HiddenAlways());
    }
    
    public void visibleIf(final String string) {
        this.visibilityOptions.add(new VisibleIf(string));
    }
    
    public void hiddenIf(final String string) {
        this.visibilityOptions.add(new HiddenIf(string));
    }
    
    public void visibleUnless(final String string) {
        this.visibilityOptions.add(new VisibleUnless(string));
    }
    
    public void hiddenUnless(final String string) {
        this.visibilityOptions.add(new HiddenUnless(string));
    }
    
    public void addVisibilityOption(final VisibilityOption option) {
        this.visibilityOptions.add(option);
    }
    
    public List<ResourceLocation> getExtraConnections() {
        return this.extraConnections;
    }
    
    public ITextComponent buildDescription() {
        if (this.description == null) {
            return null;
        }
        if (this.translateDescription) {
            return (ITextComponent)new TextComponentTranslation(this.description, new Object[0]);
        }
        final JsonParser parser = new JsonParser();
        JsonObject jsonObj;
        if (this.description.startsWith("{") && this.description.endsWith("}")) {
            jsonObj = (JsonObject)parser.parse("{\"Description\":" + this.description + "}");
        }
        else {
            jsonObj = (JsonObject)parser.parse("{\"Description\":\"" + this.description + "\"}");
        }
        return (ITextComponent)AdvancementDisplayData.GSON.fromJson(jsonObj.get("Description"), (Class)ITextComponent.class);
    }
    
    public ITextComponent buildTitle() {
        if (this.title != null) {
            final JsonParser parser = new JsonParser();
            JsonObject jsonObj;
            if (this.title.startsWith("{") && this.title.endsWith("}")) {
                jsonObj = (JsonObject)parser.parse("{\"Title\":" + this.title + "}");
            }
            else {
                jsonObj = (JsonObject)parser.parse("{\"Title\":\"" + this.title + "\"}");
            }
            return (ITextComponent)AdvancementDisplayData.GSON.fromJson(jsonObj.get("Title"), (Class)ITextComponent.class);
        }
        return null;
    }
    
    public DisplayInfo buildDisplayInfo(final ResourceLocation advancementName) throws Exception {
        if (this.icon != null) {
            final ItemStack icon = this.icon.buildItemStack();
            if (icon != null) {
                final ITextComponent title = this.buildTitle();
                if (title != null) {
                    final ITextComponent description = this.buildDescription();
                    if (description != null) {
                        final FrameType frameType = (this.frameType != null) ? this.frameType : FrameType.TASK;
                        final ExtendedDisplayInfo info = new ExtendedDisplayInfo(advancementName, icon, title, description, this.background, frameType, this.showToast, this.announceToChat, this.hidden, this.uncompletedIconColor, this.completedIconColor, this.uncompletedTitleColor, this.completedTitleColor, this.posX, this.posY, this.drawDirectLines, this.uncompletedLineColor, this.completedLineColor, this.hideLines, this.extraConnections, this.visibilityOptions);
                        return info;
                    }
                }
            }
        }
        return null;
    }
    
    static {
        GSON = new GsonBuilder().registerTypeHierarchyAdapter((Class)ITextComponent.class, (Object)new ITextComponent.Serializer()).registerTypeHierarchyAdapter((Class)Style.class, (Object)new Style.Serializer()).registerTypeAdapterFactory((TypeAdapterFactory)new EnumTypeAdapterFactory()).create();
    }
}
