// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.guielements;

import java.io.IOException;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.draconicevolution.client.gui.modwiki.WikiConfig;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.ModContentPage;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntry;

@Deprecated
public class MGuiModDataEntry extends MGuiListEntry
{
    public final ModContentPage dataEntry;
    private MGuiLabel label;
    
    public MGuiModDataEntry(final IModularGui modularGui, final ModContentPage dataEntry) {
        super(modularGui);
        this.dataEntry = dataEntry;
    }
    
    public void setList(final MGuiList list) {
        super.setList(list);
    }
    
    public void initElement() {
        this.childElements.clear();
        this.ySize = this.modularGui.getMinecraft().field_71466_p.func_78271_c(this.dataEntry.readableName, this.xSize - 10).size() * 8 + 10;
        this.addChild((MGuiElementBase)(this.label = new MGuiLabel(this.modularGui, this.xPos, this.yPos, this.xSize, this.getEntryHeight(), this.dataEntry.readableName) {
            public int getTextColour() {
                return WikiConfig.NAV_TEXT;
            }
        }.setAlignment(EnumAlignment.LEFT).setWrap(true)));
        super.initElement();
    }
    
    public int getEntryHeight() {
        if (this.ySize == 0) {
            this.ySize = this.modularGui.getMinecraft().field_71466_p.func_78271_c(this.dataEntry.readableName, this.xSize - 10).size() * 8 + 10;
        }
        return this.ySize;
    }
    
    public void moveEntry(final int newXPos, final int newYPos) {
        this.xPos = newXPos;
        this.yPos = newYPos;
        for (final MGuiElementBase element : this.childElements) {
            element.xPos = this.xPos;
            element.yPos = this.yPos;
        }
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        final int navWindowColour = WikiConfig.NAV_WINDOW;
        final boolean hovering = this.isMouseOver(mouseX, mouseY);
        final int back = mixColours(navWindowColour, hovering ? 4210752 : 3158064);
        final int pos = mixColours(navWindowColour, 5263440);
        final int neg = mixColours(navWindowColour, 2105376, true);
        this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + 1), (double)(this.xSize - 2), (double)(this.ySize - 2), back);
        this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + 1), (double)(this.xSize - 2), 0.5, pos);
        this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + 1), 0.5, (double)(this.ySize - 2), pos);
        this.drawColouredRect((double)(this.xPos + 1), (double)(this.yPos + this.ySize - 1), (double)(this.xSize - 2), 0.5, neg);
        this.drawColouredRect((double)(this.xPos + this.xSize - 1), (double)(this.yPos + 1), 0.5, (double)(this.ySize - 2), neg);
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY)) {
            this.modularGui.getMinecraft().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
}
