// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki;

import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import java.util.Collection;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.draconicevolution.client.gui.modwiki.guielements.WikiConfigWindow;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class WikiMenu extends MGuiElementBase implements IMGuiListener
{
    private GuiModWiki guiModWiki;
    private WikiConfigWindow wikiConfigWindow;
    
    public WikiMenu(final GuiModWiki parentGui) {
        super((IModularGui)parentGui);
        this.wikiConfigWindow = null;
        this.guiModWiki = parentGui;
    }
    
    public void initElement() {
        this.toRemove.addAll(this.childElements);
        super.initElement();
        this.xSize = this.modularGui.screenWidth();
        this.ySize = 20;
        if (WikiConfig.editMode) {
            this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "Reload", this.xPos + this.xSize / 2, this.yPos + 3, 50, 12, "Reload").setColours(-16777216, -13421773, -11184811));
            this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "TOGGLE_EDIT_LINES", this.xPos + this.xSize / 2 + 51, this.yPos + 3, 12, 12, "E").setColours(WikiConfig.MENU_BAR, -65536, -65536).setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Edit. Edit lines and info." }));
        }
        final String s = I18n.func_135052_a("generic.options.txt", new Object[0]);
        final int size = this.fontRenderer.func_78256_a(s);
        this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "OPTIONS", this.xPos + this.xSize - (size + 7), this.yPos + 4, size + 4, 12, s) {
            public int getFillColour(final boolean hovering, final boolean disabled) {
                return hovering ? mixColours(WikiConfig.MENU_BAR, 1381653) : WikiConfig.MENU_BAR;
            }
            
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? mixColours(WikiConfig.MENU_BAR, 1052688, true) : mixColours(WikiConfig.MENU_BAR, 2105376, true);
            }
            
            public int getTextColour(final boolean hovered, final boolean disabled) {
                return WikiConfig.TEXT_COLOUR;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Open Options Window" }));
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        final int base = WikiConfig.MENU_BAR;
        this.drawColouredRect((double)this.xPos, (double)this.yPos, (double)this.xSize, (double)this.ySize, base);
        this.drawColouredRect((double)this.xPos, (double)(this.yPos + this.ySize - 1), (double)this.xSize, 1.0, mixColours(base, 1381653, true));
        this.drawColouredRect((double)(this.xPos + this.xSize - 1), (double)this.yPos, 1.0, (double)this.ySize, mixColours(base, 1381653, true));
        this.drawColouredRect((double)this.xPos, (double)this.yPos, (double)this.xSize, 1.0, mixColours(base, 3158064));
        this.drawColouredRect((double)this.xPos, (double)this.yPos, 1.0, (double)this.ySize, mixColours(base, 3158064));
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void renderForegroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderForegroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("OPTIONS")) {
            if (this.wikiConfigWindow != null) {
                this.modularGui.getManager().remove((MGuiElementBase)this.wikiConfigWindow);
                this.wikiConfigWindow = null;
            }
            else {
                this.wikiConfigWindow = new WikiConfigWindow(this.modularGui, this.modularGui.screenWidth() / 2 - 128, this.modularGui.screenHeight() / 2 - 100, 256, 200);
                this.modularGui.getManager().add((MGuiElementBase)this.wikiConfigWindow, this.displayLevel + 1);
                this.wikiConfigWindow.initElement();
            }
        }
        else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("TOGGLE_EDIT_LINES")) {
            WikiConfig.drawEditInfo = !WikiConfig.drawEditInfo;
        }
    }
}
