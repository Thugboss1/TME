// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.guielements;

import java.io.IOException;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.client.gui.modwiki.WikiConfig;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiVerticalButton;

public class WikiTreeButton extends MGuiVerticalButton
{
    private final TreeBranchRoot branch;
    
    public WikiTreeButton(final IModularGui gui, final int xPos, final int yPos, final int xSize, final int ySize, final String buttonText, final TreeBranchRoot branch) {
        super(gui, "", xPos, yPos, xSize, ySize, buttonText);
        this.branch = branch;
        this.setShadow(false);
        this.setColours(0, 0, 0);
    }
    
    public int getTextColour(final boolean hovered, final boolean disabled) {
        return mixColours(WikiConfig.TEXT_COLOUR, hovered ? 2105376 : 0);
    }
    
    public void renderBackgroundLayer(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        final int fill = this.isMouseOver(mouseX, mouseY) ? mixColours(WikiConfig.NAV_WINDOW, 2105376, true) : 0;
        final int border = this.isMouseOver(mouseX, mouseY) ? mixColours(WikiConfig.NAV_WINDOW, 4210752, false) : mixColours(WikiConfig.NAV_WINDOW, 2105376, true);
        this.drawBorderedRect(this.xPos + 0.5, this.yPos + 0.5, this.xSize - 1.5, (double)(this.ySize - 1), 0.5, fill, border);
        super.renderBackgroundLayer(mc, mouseX, mouseY, partialTicks);
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY)) {
            this.modularGui.getMinecraft().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            this.branch.guiWiki.wikiDataTree.setActiveBranch(this.branch);
            return true;
        }
        return false;
    }
}
