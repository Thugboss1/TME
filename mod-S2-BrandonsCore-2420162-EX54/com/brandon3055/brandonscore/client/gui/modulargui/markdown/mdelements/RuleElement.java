// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements;

import net.minecraft.client.Minecraft;
import codechicken.lib.math.MathHelper;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.LayoutHelper;

public class RuleElement extends MDElementBase<RuleElement>
{
    public RuleElement() {
        this.topPad = 5;
        this.bottomPad = 5;
        this.height = 3;
        this.width = 100;
    }
    
    @Override
    public void layoutElement(final LayoutHelper layout, final List<MDElementBase> lineElement) {
        final int w = this.screenRelativeSize ? ((int)(MathHelper.clip(this.width / 100.0, 0.0, 1.0) * layout.getWidth())) : MathHelper.clip(this.width, 0, layout.getWidth());
        this.setSize(w, this.height + this.topPad + this.bottomPad);
        super.layoutElement(layout, (List<MDElementBase<RuleElement>>)lineElement);
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.hasColourBorder) {
            this.drawColouredRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), 0xFF000000 | this.colourBorder);
        }
        if (this.hasColour) {
            this.drawColouredRect(this.xPos() + this.leftPad, this.yPos() + this.topPad, this.xSize() - this.leftPad - this.rightPad, this.ySize() - this.topPad - this.bottomPad, 0xFF000000 | this.colour);
        }
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
}
