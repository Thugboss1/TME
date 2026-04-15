// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent;

import com.brandon3055.draconicevolution.utils.LogHelper;
import org.w3c.dom.Element;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import java.util.LinkedList;
import com.brandon3055.draconicevolution.client.gui.modwiki.WikiConfig;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;

public class DCVSpacer extends DisplayComponentBase
{
    public DCVSpacer(final GuiModWiki modularGui, final String componentType, final TreeBranchRoot branch) {
        super(modularGui, componentType, branch);
        this.ySize = 8;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
        if (WikiConfig.editMode && this.isMouseOver(mouseX, mouseY)) {
            final String text = String.format("[Separator: %s Line%s]", this.ySize / 8.0, (this.ySize == 8) ? "" : "s");
            this.drawCenteredString(this.fontRenderer, text, (float)(this.xPos + this.xSize / 2), (float)(this.yPos + this.ySize / 2 - 4), 65280, true);
        }
    }
    
    @Override
    public LinkedList<MGuiElementBase> getEditControls() {
        final LinkedList<MGuiElementBase> list = super.getEditControls();
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "SIZE_+", 0, 0, 20, 12, "+") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Increase Spacer Size (Hold shift for fine adjustment)" }));
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "SIZE_-", 0, 0, 20, 12, "-") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Decrease Spacer Size (Hold shift for fine adjustment)" }));
        return list;
    }
    
    @Override
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        super.onMGuiEvent(eventString, eventElement);
        final int modifier = GuiScreen.func_146272_n() ? 1 : 8;
        if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("SIZE_+")) {
            this.ySize += modifier;
            this.element.setAttribute("size", String.valueOf(this.ySize));
            this.save();
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("SIZE_-")) {
            this.ySize -= modifier;
            if (this.ySize < 4) {
                this.ySize = 4;
            }
            this.element.setAttribute("size", String.valueOf(this.ySize));
            this.save();
        }
    }
    
    @Override
    public void onCreated() {
        this.element.setAttribute("size", "8");
    }
    
    @Override
    public void loadFromXML(final Element element) {
        super.loadFromXML(element);
        if (!element.hasAttribute("size")) {
            LogHelper.error((Object)("No size found for space in " + this.branch.branchID));
            return;
        }
        this.ySize = Integer.parseInt(element.getAttribute("size"));
    }
    
    public static class Factory implements IDisplayComponentFactory
    {
        @Override
        public DisplayComponentBase createNewInstance(final GuiModWiki guiWiki, final TreeBranchRoot branch) {
            final DisplayComponentBase component = new DCVSpacer(guiWiki, this.getID(), branch);
            component.setWorldAndResolution(guiWiki.field_146297_k, guiWiki.screenWidth(), guiWiki.screenHeight());
            return component;
        }
        
        @Override
        public String getID() {
            return "vSpacer";
        }
    }
}
