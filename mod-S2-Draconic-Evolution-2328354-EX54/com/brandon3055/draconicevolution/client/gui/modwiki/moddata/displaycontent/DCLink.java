// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent;

import com.brandon3055.draconicevolution.utils.LogHelper;
import org.w3c.dom.Element;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import net.minecraft.util.StringUtils;
import com.brandon3055.brandonscore.utils.Utils;
import javax.annotation.Nullable;
import com.google.common.base.Predicate;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiHoverPopup;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiTextField;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import java.util.LinkedList;
import java.io.IOException;
import java.net.URISyntaxException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.GuiConfirmOpenLink;
import codechicken.lib.reflect.ReflectionManager;
import java.net.URI;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import java.util.List;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;
import codechicken.lib.reflect.ObfMapping;

public class DCLink extends DisplayComponentBase
{
    public static final String TARGET_BRANCH = "branch";
    public static final String TARGET_WEB = "web";
    public static final String ATTRIB_LINK_TARGET = "targetLocation";
    public static final String ATTRIB_LINK = "link";
    public static final String ATTRIB_SIZE = "size";
    public static final String ATTRIB_HC = "hoverColour";
    public static ObfMapping linkURIMapping;
    public int headingSize;
    public String displayString;
    public String linkTarget;
    public String link;
    public int hoverColour;
    private int xMin;
    private int xMax;
    
    public DCLink(final GuiModWiki modularGui, final String componentType, final TreeBranchRoot branch) {
        super(modularGui, componentType, branch);
        this.headingSize = 0;
        this.displayString = "";
        this.linkTarget = "";
        this.link = "";
        this.hoverColour = 255;
        this.xMin = 0;
        this.xMax = 1000;
        this.ySize = 12;
    }
    
    @Override
    public void setXSize(final int xSize) {
        super.setXSize(xSize);
        if (xSize < 10) {
            return;
        }
        final float scaleFactor = 1.0f + this.headingSize / 2.0f;
        final List<String> list = this.fontRenderer.func_78271_c(this.displayString, (int)(xSize / scaleFactor));
        final int split = list.size();
        this.ySize = (int)(this.fontRenderer.field_78288_b * scaleFactor * split);
        this.xMin = xSize;
        this.xMax = 0;
        for (final String string : list) {
            float x = 0.0f;
            final float scaledWidth = this.fontRenderer.func_78256_a(string) * scaleFactor;
            switch (this.alignment) {
                case LEFT: {
                    x = 2.0f * scaleFactor;
                    break;
                }
                case CENTER: {
                    x = xSize / 2.0f - scaledWidth / 2.0f;
                    break;
                }
                case RIGHT: {
                    x = xSize - scaledWidth - 2.0f * scaleFactor;
                    break;
                }
            }
            if (x < this.xMin) {
                this.xMin = (int)x;
            }
            if (x + scaledWidth > this.xMax) {
                this.xMax = (int)(x + scaledWidth);
            }
        }
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        final float scaleFactor = 1.0f + this.headingSize / 2.0f;
        final List<String> list = this.fontRenderer.func_78271_c(this.displayString, (int)(this.xSize / scaleFactor));
        for (final String string : list) {
            float x = 0.0f;
            final float y = this.yPos + this.fontRenderer.field_78288_b * scaleFactor * list.indexOf(string);
            final float scaledWidth = this.fontRenderer.func_78256_a(string) * scaleFactor;
            switch (this.alignment) {
                case LEFT: {
                    x = this.xPos + 2.0f * scaleFactor;
                    break;
                }
                case CENTER: {
                    x = this.xPos + this.xSize / 2.0f - scaledWidth / 2.0f;
                    break;
                }
                case RIGHT: {
                    x = this.xPos + (this.xSize - scaledWidth) - 2.0f * scaleFactor;
                    break;
                }
            }
            if (this.headingSize > 0) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(x, y, 0.0f);
                GlStateManager.func_179152_a(scaleFactor, scaleFactor, 1.0f);
                GlStateManager.func_179109_b(-x, -y, 0.0f);
            }
            final boolean mouseOver = this.isMouseOver(mouseX, mouseY) && mouseX >= this.xPos + this.xMin && mouseX <= this.xPos + this.xMax;
            this.drawString(this.fontRenderer, string, x, y, mouseOver ? this.hoverColour : this.getColour(), this.shadow);
            if (this.headingSize > 0) {
                GlStateManager.func_179121_F();
            }
        }
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        final boolean mouseOver = this.isMouseOver(mouseX, mouseY) && mouseX >= this.xPos + this.xMin && mouseX <= this.xPos + this.xMax;
        if (mouseOver) {
            if (this.linkTarget.equals("branch")) {
                if (this.branch.guiWiki.wikiDataTree.idToBranchMap.containsKey(this.link)) {
                    this.branch.guiWiki.wikiDataTree.setActiveBranch(this.branch.guiWiki.wikiDataTree.idToBranchMap.get(this.link));
                }
                else {
                    this.displayString = TextFormatting.DARK_RED + "[ERROR: Broken Link]";
                    this.headingSize = 0;
                }
            }
            else if (this.linkTarget.equals("web")) {
                try {
                    ReflectionManager.setField(DCLink.linkURIMapping, (Object)this.branch.guiWiki, (Object)new URI(this.link));
                    this.mc.func_147108_a((GuiScreen)new GuiConfirmOpenLink((GuiYesNoCallback)this.branch.guiWiki, this.link, 31102009, false));
                }
                catch (final URISyntaxException e) {
                    e.printStackTrace();
                }
            }
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    @Override
    public LinkedList<MGuiElementBase> getEditControls() {
        final LinkedList<MGuiElementBase> list = super.getEditControls();
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "TOGGLE_ALIGN", 0, 0, 26, 12, "Align") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Text Alignment" }));
        final MGuiTextField textField = new MGuiTextField(this.modularGui, 0, 0, 100, 12, this.fontRenderer).setListener((IMGuiListener)this).setMaxStringLength(2048).setText(this.displayString);
        textField.setId("TEXT");
        textField.addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui, new String[] { "Modify Link Text", TextFormatting.GREEN + "Will Auto-Save 3 seconds after you stop typing." }, (MGuiElementBase)textField));
        list.add((MGuiElementBase)textField);
        list.add((MGuiElementBase)new MGuiLabel(this.modularGui, 0, 0, 37, 12, "Colour:").setAlignment(EnumAlignment.CENTER));
        final MGuiTextField colourField = new MGuiTextField(this.modularGui, 0, 0, 45, 12, this.fontRenderer).setListener((IMGuiListener)this).setMaxStringLength(6);
        colourField.setId("COLOUR");
        colourField.addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui, new String[] { "Set the primary link colour.", TextFormatting.GOLD + "This is a HEX value meaning it accepts digits between 0 and F", TextFormatting.GOLD + "Format is Red, Green, Blue [RRGGBB]", TextFormatting.GREEN + "Will Auto-Save 3 seconds after you stop typing." }, (MGuiElementBase)colourField));
        colourField.setText(Integer.toHexString(this.getColour()));
        colourField.setValidator((Predicate)new Predicate<String>() {
            public boolean apply(@Nullable final String input) {
                try {
                    Utils.parseHex(input, false);
                }
                catch (final Exception e) {
                    return false;
                }
                return true;
            }
        });
        list.add((MGuiElementBase)colourField);
        list.add((MGuiElementBase)new MGuiLabel(this.modularGui, 0, 0, 70, 12, "Hover Colour:").setAlignment(EnumAlignment.CENTER));
        final MGuiTextField hoverColourField = new MGuiTextField(this.modularGui, 0, 0, 45, 12, this.fontRenderer).setListener((IMGuiListener)this).setMaxStringLength(6);
        hoverColourField.setId("COLOUR_HOVER");
        hoverColourField.addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui, new String[] { "Set the hover link colour.", TextFormatting.GOLD + "This is a HEX value meaning it accepts digits between 0 and F", TextFormatting.GOLD + "Format is Red, Green, Blue [RRGGBB]", TextFormatting.GREEN + "Will Auto-Save 3 seconds after you stop typing." }, (MGuiElementBase)hoverColourField));
        hoverColourField.setText(Integer.toHexString(this.hoverColour));
        hoverColourField.setValidator((Predicate)new Predicate<String>() {
            public boolean apply(@Nullable final String input) {
                try {
                    Utils.parseHex(input, false);
                }
                catch (final Exception e) {
                    return false;
                }
                return true;
            }
        });
        list.add((MGuiElementBase)hoverColourField);
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "CYCLE_SIZE", 0, 0, 20, 12, "S:") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Cycle Trough Link Sizes", "Hold Shift to reverse" }).setDisplayString("S:" + this.headingSize));
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "SHADOW", 0, 0, 10, 12, "S") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Shadow" }));
        list.add(new MGuiButtonSolid(this.modularGui, "OBFUSCATED", 0, 0, 10, 12, TextFormatting.OBFUSCATED + "O") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Obfuscated" }).addToGroup("STYLE"));
        list.add(new MGuiButtonSolid(this.modularGui, "BOLD", 0, 0, 10, 12, TextFormatting.BOLD + "B") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Bold" }).addToGroup("STYLE"));
        list.add(new MGuiButtonSolid(this.modularGui, "STRIKETHROUGH", 0, 0, 10, 12, TextFormatting.STRIKETHROUGH + "S") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Strike-through" }).addToGroup("STYLE"));
        list.add(new MGuiButtonSolid(this.modularGui, "UNDERLINE", 0, 0, 10, 12, TextFormatting.UNDERLINE + "U") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Underline" }).addToGroup("STYLE"));
        list.add(new MGuiButtonSolid(this.modularGui, "ITALIC", 0, 0, 10, 12, TextFormatting.ITALIC + "I") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Italic" }).addToGroup("STYLE"));
        final String type = this.linkTarget.equals("branch") ? "Target Branch ID:" : (this.linkTarget.equals("web") ? "Target URL:" : "Target Type Not Set");
        list.add((MGuiElementBase)new MGuiLabel(this.modularGui, 0, 0, this.fontRenderer.func_78256_a(type) + 4, 12, type).setAlignment(EnumAlignment.CENTER));
        final MGuiTextField linkField = new MGuiTextField(this.modularGui, 0, 0, 200, 12, this.fontRenderer).setListener((IMGuiListener)this).setMaxStringLength(2048).setText(this.link);
        linkField.setId("LINK_FIELD");
        hoverColourField.addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui, new String[] { "Set the link destination.", TextFormatting.GOLD + "Destination can be a web address if or a branch id depending on the target type.", TextFormatting.GOLD + "To get the id of a branch go to its edit menu and click the \"Copy ID\" button.", TextFormatting.GREEN + "Will Auto-Save 3 seconds after you stop typing." }, (MGuiElementBase)linkField));
        list.add((MGuiElementBase)linkField);
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "SWITCH_TARGET", 0, 0, 36, 12, "Target") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Switch Target Type" }));
        return list;
    }
    
    @Override
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        super.onMGuiEvent(eventString, eventElement);
        if (eventElement.id.equals("TEXT") && eventString.equals("TEXT_FIELD_CHANGED") && eventElement instanceof MGuiTextField) {
            if (StringUtils.func_151246_b(((MGuiTextField)eventElement).getText())) {
                return;
            }
            this.element.setTextContent(((MGuiTextField)eventElement).getText());
            this.displayString = ((MGuiTextField)eventElement).getText();
            this.requiresSave = true;
            this.saveTimer = 60;
        }
        else if (eventString.equals("BUTTON_PRESS") && eventElement instanceof MGuiButtonSolid && ((MGuiButtonSolid)eventElement).buttonName.equals("CYCLE_SIZE")) {
            this.headingSize += (GuiScreen.func_146272_n() ? -1 : 1);
            if (this.headingSize > 10) {
                this.headingSize = 0;
            }
            else if (this.headingSize < 0) {
                this.headingSize = 0;
            }
            this.element.setAttribute("size", String.valueOf(this.headingSize));
            this.save();
        }
        else if (eventString.equals("BUTTON_PRESS") && eventElement instanceof MGuiButtonSolid && ((MGuiButtonSolid)eventElement).buttonName.equals("SHADOW")) {
            this.shadow = !this.shadow;
            this.element.setAttribute("shadow", String.valueOf(this.shadow));
            this.save();
        }
        else if (eventElement.id.equals("COLOUR") && eventString.equals("TEXT_FIELD_CHANGED") && eventElement instanceof MGuiTextField) {
            try {
                this.setColour(Utils.parseHex(((MGuiTextField)eventElement).getText()));
                this.element.setAttribute("colour", Integer.toHexString(this.getColour()));
                this.requiresSave = true;
                this.saveTimer = 60;
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        else if (eventElement.id.equals("COLOUR_HOVER") && eventString.equals("TEXT_FIELD_CHANGED") && eventElement instanceof MGuiTextField) {
            try {
                this.hoverColour = Utils.parseHex(((MGuiTextField)eventElement).getText());
                this.element.setAttribute("hoverColour", Integer.toHexString(this.hoverColour));
                this.requiresSave = true;
                this.saveTimer = 60;
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        else if (eventElement instanceof MGuiButton && eventElement.isInGroup("STYLE")) {
            final TextFormatting format = TextFormatting.valueOf(((MGuiButton)eventElement).buttonName);
            if (this.displayString.contains(format.toString())) {
                this.displayString = this.displayString.replace(format.toString(), "");
            }
            else {
                this.displayString = format + this.displayString;
            }
            for (final MGuiElementBase element : this.branch.guiWiki.contentWindow.editControls) {
                if (element instanceof MGuiTextField) {
                    ((MGuiTextField)element).setText(this.displayString);
                    break;
                }
            }
            this.element.setTextContent(this.displayString);
            this.save();
        }
        else if (eventElement.id.equals("LINK_FIELD") && eventString.equals("TEXT_FIELD_CHANGED") && eventElement instanceof MGuiTextField) {
            try {
                this.linkTarget = ((MGuiTextField)eventElement).getText();
                this.element.setAttribute("link", this.linkTarget);
                this.requiresSave = true;
                this.saveTimer = 60;
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        else if (eventString.equals("BUTTON_PRESS") && eventElement instanceof MGuiButtonSolid && ((MGuiButtonSolid)eventElement).buttonName.equals("SWITCH_TARGET")) {
            if (this.linkTarget.equals("branch")) {
                this.linkTarget = "web";
            }
            else {
                this.linkTarget = "branch";
            }
            this.element.setAttribute("targetLocation", this.linkTarget);
            this.save();
        }
    }
    
    @Override
    public void onCreated() {
        this.element.setAttribute("targetLocation", "branch");
        this.element.setAttribute("link", this.branch.branchID);
        this.element.setAttribute("size", "0");
        this.element.setTextContent("Click to the left or right of this text to edit.");
        this.element.setAttribute("hoverColour", "0000FF");
        this.element.setAttribute("shadow", "true");
        this.element.setAttribute("alignment", "CENTER");
    }
    
    @Override
    public void loadFromXML(final Element element) {
        super.loadFromXML(element);
        this.linkTarget = element.getAttribute("targetLocation");
        this.link = element.getAttribute("link");
        this.displayString = element.getTextContent();
        if (element.hasAttribute("size")) {
            this.headingSize = Integer.parseInt(element.getAttribute("size"));
        }
        if (element.hasAttribute("hoverColour")) {
            try {
                this.hoverColour = Utils.parseHex(element.getAttribute("hoverColour"), false);
            }
            catch (final Exception e) {
                LogHelper.error((Object)("Error reading element colour: " + element + " In:" + this.branch.branchID));
                e.printStackTrace();
            }
        }
    }
    
    static {
        DCLink.linkURIMapping = new ObfMapping("net/minecraft/client/gui/GuiScreen", "field_175286_t");
    }
    
    public static class Factory implements IDisplayComponentFactory
    {
        @Override
        public DisplayComponentBase createNewInstance(final GuiModWiki guiWiki, final TreeBranchRoot branch) {
            final DisplayComponentBase component = new DCLink(guiWiki, this.getID(), branch);
            component.setWorldAndResolution(guiWiki.field_146297_k, guiWiki.screenWidth(), guiWiki.screenHeight());
            return component;
        }
        
        @Override
        public String getID() {
            return "link";
        }
    }
}
