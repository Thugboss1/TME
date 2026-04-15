// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import java.util.Collection;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.BCFontRenderer;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.LayoutHelper;
import java.util.function.Supplier;

public class TextElement extends MDElementBase<TextElement>
{
    private String text;
    public Supplier<Integer> colour;
    public boolean shadow;
    private double textScale;
    
    public TextElement(final String text, int heading) {
        this.colour = null;
        this.shadow = false;
        this.boundless = true;
        this.text = text;
        this.hasSubParts = true;
        if (heading == 0) {
            this.textScale = 1.0;
        }
        else {
            heading = 7 - heading;
            this.textScale = 1.0 + heading / 3.0;
        }
    }
    
    @Override
    public void layoutElement(final LayoutHelper layout, final List<MDElementBase> lineElement) {
        if (layout.getWidth() < 5) {
            return;
        }
        this.fontRenderer.func_78265_b();
        BCFontRenderer.setStyleToggleMode(true);
        this.toRemove.addAll(this.subParts);
        this.subParts.clear();
        final double fHeight = (this.fontRenderer.field_78288_b + 1) * this.textScale;
        String text = this.text;
        boolean newln = false;
        while (text.length() > 0) {
            final int avalibleWidth = layout.getWidth() - layout.getCaretXOffset();
            int nextSplit = this.fontRenderer.func_78259_e(text, (int)Math.ceil(avalibleWidth / this.textScale));
            if (nextSplit == 0 && avalibleWidth == layout.getWidth()) {
                nextSplit = 1;
            }
            if (nextSplit == 0) {
                layout.newLine(0);
                final MarkerElement marker = new MarkerElement(MarkerElement.Type.NEW_LINE);
                this.subParts.add(marker);
                newln = true;
            }
            else {
                String nextPart = text.substring(0, nextSplit);
                nextPart = nextPart.replace("\n", "");
                if (newln && nextPart.length() > 1 && nextPart.startsWith(" ")) {
                    nextPart = nextPart.substring(1);
                }
                text = text.substring(nextSplit);
                final double nextWidth = this.fontRenderer.func_78256_a(nextPart) * this.textScale;
                final TextElementPart part = new TextElementPart(nextPart, this.textScale, this.shadow, this.colour);
                part.setSize((int)Math.ceil(nextWidth), (int)Math.ceil(fHeight));
                this.addChild(part);
                this.subParts.add(part);
                part.layoutElement(layout, (List<MDElementBase<TextElementPart>>)lineElement);
                newln = false;
            }
        }
        BCFontRenderer.setStyleToggleMode(false);
        this.fontRenderer.func_78265_b();
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.fontRenderer.func_78265_b();
        BCFontRenderer.setStyleToggleMode(true);
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
        BCFontRenderer.setStyleToggleMode(false);
        this.fontRenderer.func_78265_b();
    }
    
    private static class TextElementPart extends MDElementBase<TextElementPart>
    {
        private final String text;
        private final double scale;
        private boolean shadow;
        private Supplier<Integer> colour;
        
        public TextElementPart(final String text, final double scale, final boolean shadow, final Supplier<Integer> colour) {
            this.text = text;
            this.scale = scale;
            this.shadow = shadow;
            this.colour = colour;
        }
        
        @Override
        public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
            if (this.scale > 1.0) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)this.xPos(), (float)this.yPos(), 0.0f);
                GlStateManager.func_179139_a(this.scale, this.scale, 1.0);
                this.drawString(this.fontRenderer, this.text, 0.0f, 0.0f, this.colour.get(), this.shadow);
                GlStateManager.func_179121_F();
            }
            else {
                this.drawString(this.fontRenderer, this.text, (float)this.xPos(), (float)this.yPos(), this.colour.get(), this.shadow);
            }
            super.renderElement(minecraft, mouseX, mouseY, partialTicks);
        }
    }
}
