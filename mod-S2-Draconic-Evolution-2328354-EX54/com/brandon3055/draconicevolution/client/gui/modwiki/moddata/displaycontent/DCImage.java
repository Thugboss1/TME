// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent;

import org.w3c.dom.Element;
import java.util.Iterator;
import net.minecraft.util.StringUtils;
import javax.annotation.Nullable;
import com.google.common.base.Predicate;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiHoverPopup;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiTextField;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import java.io.IOException;
import java.net.URISyntaxException;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.GuiConfirmOpenLink;
import codechicken.lib.reflect.ReflectionManager;
import java.net.URI;
import com.brandon3055.brandonscore.lib.DLRSCache;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.text.TextFormatting;
import java.util.LinkedList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;
import com.brandon3055.brandonscore.lib.DLResourceLocation;
import codechicken.lib.reflect.ObfMapping;

public class DCImage extends DisplayComponentBase
{
    public static final String ATTRIB_URL = "imgURL";
    public static final String ATTRIB_SCALE = "scale";
    public static ObfMapping linkURIMapping;
    public String url;
    public int scale;
    public DLResourceLocation resourceLocation;
    public boolean ltComplete;
    
    public DCImage(final GuiModWiki modularGui, final String componentType, final TreeBranchRoot branch) {
        super(modularGui, componentType, branch);
        this.ltComplete = false;
        this.ySize = 20;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
        if (this.resourceLocation == null) {
            return;
        }
        double setScale = this.scale / 100.0;
        if (this.resourceLocation.dlFailed || !this.resourceLocation.dlFinished) {
            setScale = 2.0;
        }
        final int texXSize = this.resourceLocation.width;
        final int texYSize = this.resourceLocation.height;
        final double scaledWidth = Math.min(this.xSize - 4, texXSize * setScale);
        final double renderScale = scaledWidth / texXSize;
        final double scaledHeight = texYSize * renderScale;
        this.bindTexture((ResourceLocation)this.resourceLocation);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int texXPos = (int)((this.alignment == EnumAlignment.LEFT) ? (this.xPos + 2) : ((this.alignment == EnumAlignment.CENTER) ? (this.xPos + this.xSize / 2 - scaledWidth / 2.0) : (this.xPos + this.xSize - scaledWidth - 2.0)));
        this.drawScaledCustomSizeModalRect((double)texXPos, (double)this.yPos, 0.0, 0.0, (double)texXSize, (double)texYSize, scaledWidth, scaledHeight, (double)texXSize, (double)texYSize);
    }
    
    public void renderForegroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderForegroundLayer(minecraft, mouseX, mouseY, partialTicks);
        if (this.isMouseOver(mouseX, mouseY) && mouseY > this.list.yPos + this.list.topPadding) {
            final List<String> toolTip = new LinkedList<String>();
            if (this.resourceLocation == null) {
                toolTip.add(TextFormatting.DARK_RED + "An unknown error occurred...");
            }
            else if (GuiScreen.func_146272_n()) {
                toolTip.add(TextFormatting.DARK_RED + "Click to re-download image.");
            }
            else if (this.resourceLocation.dlFailed) {
                toolTip.add(TextFormatting.DARK_RED + "Image download failed! Click to retry.");
            }
            else if (!this.resourceLocation.dlFinished) {
                toolTip.add(TextFormatting.BLUE + "Downloading image...");
            }
            else {
                toolTip.add(TextFormatting.GREEN + "Right-Click to open image in browser.");
            }
            this.drawHoveringText((List)toolTip, mouseX, mouseY, this.fontRenderer, this.modularGui.screenWidth(), this.modularGui.screenHeight());
        }
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY)) {
            if (this.resourceLocation == null) {
                return false;
            }
            if (GuiScreen.func_146272_n()) {
                DLRSCache.clearFileCache(this.url);
                this.resourceLocation = DLRSCache.getResource(this.url);
                this.ltComplete = false;
                this.ySize = 32;
                this.list.schedualUpdate();
            }
            else if (this.resourceLocation.dlFailed) {
                DLRSCache.clearFileCache(this.url);
                this.resourceLocation = DLRSCache.getResource(this.url);
                this.ltComplete = false;
            }
            else if (this.resourceLocation.dlFinished && mouseButton == 1) {
                try {
                    ReflectionManager.setField(DCImage.linkURIMapping, (Object)this.branch.guiWiki, (Object)new URI(this.url));
                    this.mc.func_147108_a((GuiScreen)new GuiConfirmOpenLink((GuiYesNoCallback)this.branch.guiWiki, this.url, 31102009, false));
                }
                catch (final URISyntaxException e) {
                    e.printStackTrace();
                }
            }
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
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Horizontal Alignment" }));
        list.add((MGuiElementBase)new MGuiLabel(this.modularGui, 0, 0, 22, 12, "URL:").setAlignment(EnumAlignment.CENTER));
        final MGuiTextField urlField = new MGuiTextField(this.modularGui, 0, 0, 150, 12, this.fontRenderer).setListener((IMGuiListener)this).setMaxStringLength(2048).setText(this.url);
        urlField.addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui, new String[] { "Set the image URL. Note some URL's may not be supported.", TextFormatting.GREEN + "Will Auto-Save 3 seconds after you stop typing." }, (MGuiElementBase)urlField));
        urlField.setId("URL");
        list.add((MGuiElementBase)urlField);
        list.add((MGuiElementBase)new MGuiLabel(this.modularGui, 0, 0, 30, 12, "Scale:").setAlignment(EnumAlignment.CENTER));
        final MGuiTextField scaleField = new MGuiTextField(this.modularGui, 0, 0, 36, 12, this.fontRenderer).setListener((IMGuiListener)this).setMaxStringLength(2048).setText(String.valueOf(this.scale));
        scaleField.addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui, new String[] { "Set the image scale (As a percentage of the actual size)", TextFormatting.GOLD + "The size of the image will be limited by both this and the width of the GUI.", TextFormatting.GOLD + "Whichever value is smaller will take priority.", TextFormatting.GREEN + "Will save as you type." }, (MGuiElementBase)scaleField));
        scaleField.setId("SCALE");
        scaleField.setValidator((Predicate)new Predicate<String>() {
            public boolean apply(@Nullable final String input) {
                try {
                    Integer.parseInt(input);
                }
                catch (final Exception ex) {}
                return true;
            }
        });
        list.add((MGuiElementBase)scaleField);
        return list;
    }
    
    @Override
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        super.onMGuiEvent(eventString, eventElement);
        if (eventElement.id.equals("SCALE") && eventString.equals("TEXT_FIELD_CHANGED") && eventElement instanceof MGuiTextField) {
            if (StringUtils.func_151246_b(((MGuiTextField)eventElement).getText())) {
                return;
            }
            int newScale = 1;
            try {
                newScale = Integer.parseInt(((MGuiTextField)eventElement).getText());
            }
            catch (final Exception ex) {}
            if (newScale < 1) {
                newScale = 1;
            }
            this.element.setAttribute("scale", String.valueOf(newScale));
            final int pos = ((MGuiTextField)eventElement).getCursorPosition();
            this.save();
            for (final MGuiElementBase element : this.branch.guiWiki.contentWindow.editControls) {
                if (element instanceof MGuiTextField && element.id.equals("SCALE")) {
                    ((MGuiTextField)element).setFocused(true);
                    ((MGuiTextField)element).setCursorPosition(pos);
                    break;
                }
            }
        }
        else if (eventElement.id.equals("URL") && eventString.equals("TEXT_FIELD_CHANGED") && eventElement instanceof MGuiTextField) {
            this.element.setAttribute("imgURL", ((MGuiTextField)eventElement).getText());
            this.url = ((MGuiTextField)eventElement).getText();
            this.requiresSave = true;
            this.saveTimer = 60;
        }
    }
    
    @Override
    public void onCreated() {
        this.element.setAttribute("imgURL", "http://www.rd.com/wp-content/uploads/sites/2/2016/02/06-train-cat-shake-hands.jpg");
        this.element.setAttribute("scale", "100");
    }
    
    @Override
    public void setXSize(final int xSize) {
        super.setXSize(xSize);
        if (this.resourceLocation == null) {
            this.ltComplete = false;
            return;
        }
        final double setScale = this.scale / 100.0;
        final int texXSize = this.resourceLocation.width;
        final int texYSize = this.resourceLocation.height;
        final double scaledWidth = Math.min(xSize - 4, texXSize * setScale);
        final double renderScale = scaledWidth / texXSize;
        this.ySize = (int)(texYSize * renderScale);
    }
    
    @Override
    public boolean onUpdate() {
        if (!this.ltComplete && this.resourceLocation != null && this.resourceLocation.dlFinished) {
            this.ltComplete = true;
            final double setScale = this.scale / 100.0;
            final int texXSize = this.resourceLocation.width;
            final int texYSize = this.resourceLocation.height;
            final double scaledWidth = Math.min(this.xSize - 4, texXSize * setScale);
            final double renderScale = scaledWidth / texXSize;
            this.ySize = (int)(texYSize * renderScale);
            this.list.schedualUpdate();
        }
        return super.onUpdate();
    }
    
    @Override
    public void loadFromXML(final Element element) {
        super.loadFromXML(element);
        this.url = element.getAttribute("imgURL");
        try {
            this.scale = Integer.parseInt(element.getAttribute("scale"));
        }
        catch (final Exception ex) {}
        if (this.scale < 1) {
            this.scale = 1;
        }
        this.resourceLocation = DLRSCache.getResource(this.url);
    }
    
    static {
        DCImage.linkURIMapping = new ObfMapping("net/minecraft/client/gui/GuiScreen", "field_175286_t");
    }
    
    public static class Factory implements IDisplayComponentFactory
    {
        @Override
        public DisplayComponentBase createNewInstance(final GuiModWiki guiWiki, final TreeBranchRoot branch) {
            final DisplayComponentBase component = new DCImage(guiWiki, this.getID(), branch);
            component.setWorldAndResolution(guiWiki.field_146297_k, guiWiki.screenWidth(), guiWiki.screenHeight());
            return component;
        }
        
        @Override
        public String getID() {
            return "image";
        }
    }
}
