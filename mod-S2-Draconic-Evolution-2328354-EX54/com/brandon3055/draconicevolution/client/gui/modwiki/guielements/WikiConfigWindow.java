// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.guielements;

import java.util.Iterator;
import java.util.List;
import com.brandon3055.draconicevolution.client.gui.modwiki.StylePreset;
import java.util.LinkedList;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiColourPicker;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiTextField;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import codechicken.lib.reflect.ObfMapping;
import com.brandon3055.draconicevolution.client.gui.modwiki.WikiConfig;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import net.minecraft.client.resources.I18n;
import java.util.Collection;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiSelectDialog;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class WikiConfigWindow extends MGuiElementBase implements IMGuiListener
{
    public static volatile boolean requiresSave;
    public MGuiSelectDialog selector;
    
    public WikiConfigWindow(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
    }
    
    public void initElement() {
        this.toRemove.addAll(this.childElements);
        final int size = (this.xSize - 34) / 3;
        this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "COLOUR_NAV", this.xPos + 15, this.yPos + 30, size, 12, I18n.func_135052_a("modwiki.style.navWindow", new Object[0])) {
            public int getFillColour(final boolean hovering, final boolean disabled) {
                return WikiConfig.NAV_WINDOW;
            }
            
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return WikiConfig.NAV_WINDOW;
            }
        }.setListener((IMGuiListener)this));
        this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "COLOUR_MAIN", this.xPos + 17 + size, this.yPos + 30, size, 12, I18n.func_135052_a("modwiki.style.mainWindow", new Object[0])) {
            public int getFillColour(final boolean hovering, final boolean disabled) {
                return WikiConfig.CONTENT_WINDOW;
            }
            
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return WikiConfig.CONTENT_WINDOW;
            }
        }.setListener((IMGuiListener)this));
        this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "COLOUR_MENU", this.xPos + 19 + size * 2, this.yPos + 30, size, 12, I18n.func_135052_a("modwiki.style.menu", new Object[0])) {
            public int getFillColour(final boolean hovering, final boolean disabled) {
                return WikiConfig.MENU_BAR;
            }
            
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return WikiConfig.MENU_BAR;
            }
        }.setListener((IMGuiListener)this));
        this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "COLOUR_NAV_TEXT", this.xPos + 15, this.yPos + 44, size, 12, I18n.func_135052_a("modwiki.style.navText", new Object[0])) {
            public int getFillColour(final boolean hovering, final boolean disabled) {
                return mixColours(WikiConfig.NAV_TEXT, -16777216);
            }
            
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return mixColours(WikiConfig.NAV_TEXT, -16777216);
            }
        }.setListener((IMGuiListener)this));
        this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "COLOUR_MISC_TEXT", this.xPos + 17 + size, this.yPos + 44, size, 12, I18n.func_135052_a("modwiki.style.text", new Object[0])) {
            public int getFillColour(final boolean hovering, final boolean disabled) {
                return mixColours(WikiConfig.TEXT_COLOUR, -16777216);
            }
            
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return mixColours(WikiConfig.TEXT_COLOUR, -16777216);
            }
        }.setListener((IMGuiListener)this));
        this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "PRESETS", this.xPos + 19 + size * 2, this.yPos + 44, size, 12, I18n.func_135052_a("modwiki.style.presets", new Object[0])) {
            public int getFillColour(final boolean hovering, final boolean disabled) {
                return -1;
            }
            
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711681 : -16777216;
            }
        }.setListener((IMGuiListener)this));
        if (!ObfMapping.obfuscated) {
            this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "TOGGLE_EDIT", this.xPos + 15, this.yPos + 77, size, 12, "Edit Mode") {
                public int getFillColour(final boolean hovering, final boolean disabled) {
                    return -1;
                }
                
                public int getBorderColour(final boolean hovering, final boolean disabled) {
                    return hovering ? -16711681 : -16777216;
                }
            }.setListener((IMGuiListener)this));
            this.addChild((MGuiElementBase)new MGuiLabel(this.modularGui, this.xPos + 17 + size, this.yPos + 77, size, 12, "Edit Directory"));
            this.addChild((MGuiElementBase)new MGuiTextField(this.modularGui, this.xPos + 15, this.yPos + 91, size * 3 + 4, 12, this.modularGui.getMinecraft().field_71466_p).setMaxStringLength(1024).setText(WikiConfig.docLocation).setListener((IMGuiListener)this));
        }
        super.initElement();
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.drawBorderedRect((double)this.xPos, (double)this.yPos, (double)this.xSize, (double)this.ySize, 1.0, -9408400, -16777216);
        this.drawCenteredString(this.fontRenderer, I18n.func_135052_a("generic.options.txt", new Object[0]), (float)(this.xPos + this.xSize / 2), (float)(this.yPos + 4), 16777215, true);
        this.drawColouredRect((double)(this.xPos + 15), (double)(this.yPos + 13), (double)(this.xSize - 30), 0.5, -1);
        this.drawColouredRect((double)(this.xPos + 20), this.yPos + 13.5, (double)(this.xSize - 40), 0.5, -16777216);
        this.drawCenteredString(this.fontRenderer, I18n.func_135052_a("modwiki.label.style", new Object[0]), (float)(this.xPos + this.xSize / 2), (float)(this.yPos + 18), 65535, true);
        this.drawColouredRect((double)(this.xPos + 15), (double)(this.yPos + 60), (double)(this.xSize - 30), 0.5, -16711681);
        this.drawColouredRect((double)(this.xPos + 20), this.yPos + 60.5, (double)(this.xSize - 40), 0.5, -16777216);
        this.drawCenteredString(this.fontRenderer, I18n.func_135052_a("modwiki.label.edit", new Object[0]), (float)(this.xPos + this.xSize / 2), (float)(this.yPos + 65), 16711680, false);
        this.drawColouredRect((double)(this.xPos + 15), (double)(this.yPos + 107), (double)(this.xSize - 30), 0.5, -65536);
        this.drawColouredRect((double)(this.xPos + 20), this.yPos + 107.5, (double)(this.xSize - 40), 0.5, -16777216);
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("COLOUR_NAV")) {
            final MGuiColourPicker picker = new MGuiColourPicker(this.modularGui, this.xPos, this.yPos, (MGuiElementBase)this);
            picker.xPos = this.xPos + this.xSize / 2 - picker.xSize / 2;
            picker.yPos = this.yPos + this.ySize / 2 - picker.ySize / 2;
            picker.setId("SELECT_COLOUR_NAV");
            picker.canDrag = true;
            picker.setColour(WikiConfig.NAV_WINDOW);
            picker.initElement();
            picker.show();
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("COLOUR_MAIN")) {
            final MGuiColourPicker picker = new MGuiColourPicker(this.modularGui, this.xPos, this.yPos, (MGuiElementBase)this);
            picker.xPos = this.xPos + this.xSize / 2 - picker.xSize / 2;
            picker.yPos = this.yPos + this.ySize / 2 - picker.ySize / 2;
            picker.setId("SELECT_COLOUR_MAIN");
            picker.canDrag = true;
            picker.setColour(WikiConfig.CONTENT_WINDOW);
            picker.initElement();
            picker.show();
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("COLOUR_MENU")) {
            final MGuiColourPicker picker = new MGuiColourPicker(this.modularGui, this.xPos, this.yPos, (MGuiElementBase)this);
            picker.xPos = this.xPos + this.xSize / 2 - picker.xSize / 2;
            picker.yPos = this.yPos + this.ySize / 2 - picker.ySize / 2;
            picker.setId("SELECT_COLOUR_MENU");
            picker.canDrag = true;
            picker.setColour(WikiConfig.MENU_BAR);
            picker.initElement();
            picker.show();
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("COLOUR_NAV_TEXT")) {
            final MGuiColourPicker picker = new MGuiColourPicker(this.modularGui, this.xPos, this.yPos, (MGuiElementBase)this);
            picker.setIncludeAlpha(false);
            picker.xPos = this.xPos + this.xSize / 2 - picker.xSize / 2;
            picker.yPos = this.yPos + this.ySize / 2 - picker.ySize / 2;
            picker.setId("SELECT_COLOUR_NAV_TEXT");
            picker.canDrag = true;
            picker.setColour(WikiConfig.NAV_TEXT);
            picker.initElement();
            picker.show();
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("COLOUR_MISC_TEXT")) {
            final MGuiColourPicker picker = new MGuiColourPicker(this.modularGui, this.xPos, this.yPos, (MGuiElementBase)this);
            picker.setIncludeAlpha(false);
            picker.xPos = this.xPos + this.xSize / 2 - picker.xSize / 2;
            picker.yPos = this.yPos + this.ySize / 2 - picker.ySize / 2;
            picker.setId("SELECT_COLOUR_MISC_TEXT");
            picker.canDrag = true;
            picker.setColour(WikiConfig.TEXT_COLOUR);
            picker.initElement();
            picker.show();
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("TOGGLE_EDIT")) {
            WikiConfig.editMode = !WikiConfig.editMode;
            WikiConfig.save();
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiModWiki());
        }
        else if (eventElement instanceof MGuiColourPicker && eventString.equals("COLOUR_PICKED")) {
            if (eventElement.id.equals("SELECT_COLOUR_NAV")) {
                WikiConfig.NAV_WINDOW = ((MGuiColourPicker)eventElement).getColourARGB();
            }
            else if (eventElement.id.equals("SELECT_COLOUR_MAIN")) {
                WikiConfig.CONTENT_WINDOW = ((MGuiColourPicker)eventElement).getColourARGB();
            }
            else if (eventElement.id.equals("SELECT_COLOUR_MENU")) {
                WikiConfig.MENU_BAR = ((MGuiColourPicker)eventElement).getColourARGB();
            }
            else if (eventElement.id.equals("SELECT_COLOUR_NAV_TEXT")) {
                WikiConfig.NAV_TEXT = ((MGuiColourPicker)eventElement).getColourARGB();
            }
            else if (eventElement.id.equals("SELECT_COLOUR_MISC_TEXT")) {
                WikiConfig.TEXT_COLOUR = ((MGuiColourPicker)eventElement).getColourARGB();
            }
            WikiConfig.save();
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("PRESETS")) {
            if (this.selector != null) {
                this.modularGui.getManager().remove((MGuiElementBase)this.selector);
                this.selector = null;
                return;
            }
            this.selector = new MGuiSelectDialog(this.modularGui, eventElement.xPos, eventElement.yPos + eventElement.ySize);
            final List<MGuiElementBase> list = new LinkedList<MGuiElementBase>();
            int y = 0;
            for (final StylePreset preset : StylePreset.PRESETS) {
                final MGuiLabel label = new MGuiLabel(this.modularGui, 0, 0, this.fontRenderer.func_78256_a(preset.getName()) + 4, 12, preset.getName());
                label.linkedObject = preset;
                list.add((MGuiElementBase)label);
                y += label.ySize;
            }
            this.selector.ySize = Math.min(y + 3, this.ySize - eventElement.yPos - eventElement.ySize);
            this.selector.initElement();
            this.selector.setOptions((List)list);
            this.selector.setListener((IMGuiListener)this);
            this.modularGui.getManager().add((MGuiElementBase)this.selector, this.displayLevel + 1);
        }
        else if (eventString.equals("SELECTOR_PICK") && eventElement.linkedObject instanceof StylePreset) {
            ((StylePreset)eventElement.linkedObject).apply();
            if (this.selector != null) {
                this.modularGui.getManager().remove((MGuiElementBase)this.selector);
                this.selector = null;
            }
        }
        else if (eventString.equals("TEXT_FIELD_CHANGED") && eventElement instanceof MGuiTextField) {
            WikiConfig.docLocation = ((MGuiTextField)eventElement).getText();
            WikiConfig.save();
        }
    }
    
    public boolean onUpdate() {
        if (WikiConfigWindow.requiresSave) {
            WikiConfigWindow.requiresSave = false;
            WikiConfig.save();
        }
        return super.onUpdate();
    }
    
    static {
        WikiConfigWindow.requiresSave = false;
    }
}
