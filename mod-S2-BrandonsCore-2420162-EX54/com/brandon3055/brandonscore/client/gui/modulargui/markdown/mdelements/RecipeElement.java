// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements;

import com.brandon3055.brandonscore.integration.PIHelper;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import java.awt.Point;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import java.util.Collection;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.LayoutHelper;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.integration.JeiHelper;
import com.brandon3055.brandonscore.lib.StackReference;
import com.brandon3055.brandonscore.integration.IRecipeRenderer;
import java.util.List;

public class RecipeElement extends MDElementBase<RecipeElement>
{
    private List<IRecipeRenderer> renderers;
    public int spacing;
    
    public RecipeElement(final String stackString) {
        this.spacing = 1;
        this.hasSubParts = true;
        this.boundless = true;
        this.colour = 13027014;
        this.colourHover = -1;
        final StackReference stackRef = StackReference.fromString(stackString);
        final ItemStack stack;
        if (stackRef == null || (stack = stackRef.createStack()).func_190926_b()) {
            this.error("[Broken recipe. Specified Item or Block could not be found!]");
            return;
        }
        if (!JeiHelper.jeiAvailable()) {
            this.error("[Broken recipe. The mod JEI (Just Enough Items) is required to display recipes!]");
            return;
        }
        this.renderers = JeiHelper.getRecipeRenderers(stack);
        if (this.renderers == null) {
            this.error("[Broken recipe. No recipe's were found for " + stackString + "]");
        }
        else if (this.renderers.isEmpty()) {}
    }
    
    @Override
    public void layoutElement(final LayoutHelper layout, final List<MDElementBase> lineElement) {
        this.toRemove.addAll(this.subParts);
        this.subParts.clear();
        for (int i = 0; i < this.renderers.size(); ++i) {
            final IRecipeRenderer renderer = this.renderers.get(i);
            final RecipeElementPart element = new RecipeElementPart(this, renderer);
            final int avalibleWidth = layout.getWidth() - layout.getCaretXOffset();
            final int nextWidth = renderer.getWidth() + this.leftPad + this.rightPad;
            if (avalibleWidth - this.spacing < nextWidth && layout.getCaretXOffset() > 0) {
                layout.newLine(0, this.subParts.isEmpty() ? 0 : 0);
                final MarkerElement marker = new MarkerElement(MarkerElement.Type.NEW_LINE);
                this.subParts.add(marker);
            }
            else if (lineElement.isEmpty() || !(lineElement.get(lineElement.size() - 1) instanceof RecipeElement)) {
                final MarkerElement spacer = new MarkerElement(this.spacing, 0);
                spacer.layoutElement(layout, lineElement);
                this.subParts.add(spacer);
            }
            this.addChild(element);
            this.subParts.add(element);
            element.layoutElement(layout, lineElement);
            if (i == 0) {
                this.setXPosMod((element1, integer) -> element.xPos());
                this.setYPosMod((element1, integer) -> element.yPos());
            }
        }
        if (!this.renderers.isEmpty()) {
            final MarkerElement spacer2 = new MarkerElement(this.spacing, 0);
            spacer2.layoutElement(layout, lineElement);
            this.subParts.add(spacer2);
        }
    }
    
    private static class RecipeElementPart extends MDElementBase<RecipeElementPart>
    {
        private RecipeElement parent;
        private IRecipeRenderer renderer;
        
        public RecipeElementPart(final RecipeElement parent, final IRecipeRenderer renderer) {
            this.parent = parent;
            this.renderer = renderer;
            this.setSize(renderer.getWidth() + parent.leftPad + parent.rightPad + 8, renderer.getHeight() + parent.topPad + parent.bottomPad + 8);
        }
        
        @Override
        public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
            final boolean mouseOver = this.isMouseOver(mouseX, mouseY);
            if (this.parent.hasColourBorder) {
                this.drawColouredRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), 0xFF000000 | this.parent.getColourBorder(mouseOver));
            }
            else if (this.parent.hasColourBorderHover && mouseOver) {
                this.drawColouredRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), 0xFF000000 | this.parent.colourBorderHover);
            }
            GlStateManager.func_179137_b(0.0, 0.0, this.getRenderZLevel());
            this.renderer.render(minecraft, this.xPos() + this.parent.leftPad + 4, this.yPos() + this.parent.topPad + 4, mouseX, mouseY);
            GlStateManager.func_179137_b(0.0, 0.0, -this.getRenderZLevel());
            super.renderElement(minecraft, mouseX, mouseY, partialTicks);
        }
        
        @Override
        public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
            if (this.isMouseOver(mouseX, mouseY)) {
                this.renderer.renderOverlay(this.mc, mouseX, mouseY);
                return true;
            }
            return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
        }
        
        @Override
        public void layoutElement(final LayoutHelper layout, final List<MDElementBase> lineElement) {
            final Point pos = layout.nextElementPos(this.xSize(), this.ySize() + this.parent.spacing);
            this.setPos(pos.x, pos.y);
        }
        
        @Override
        public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
            if (this.isMouseOver(mouseX, mouseY) && (mouseButton == 0 || mouseButton == 1)) {
                this.renderer.handleRecipeClick(this.mc, mouseX, mouseY, mouseButton == 1);
                return true;
            }
            return super.mouseClicked(mouseX, mouseY, mouseButton);
        }
        
        @Override
        protected boolean keyTyped(final char typedChar, final int keyCode) throws IOException {
            final int mouseX = Mouse.getX() * this.parent.screenWidth / this.mc.field_71443_c;
            final int mouseY = this.parent.screenHeight - Mouse.getY() * this.parent.screenHeight / this.mc.field_71440_d - 1;
            if (this.isMouseOver(mouseX, mouseY)) {
                final Object o = this.renderer.getIngredientUnderMouse(mouseX, mouseY);
                if (keyCode == JeiHelper.getRecipeKey(false)) {
                    this.renderer.handleRecipeClick(this.mc, mouseX, mouseY, false);
                    return true;
                }
                if (keyCode == JeiHelper.getRecipeKey(true)) {
                    this.renderer.handleRecipeClick(this.mc, mouseX, mouseY, true);
                    return true;
                }
                if (o instanceof ItemStack && !((ItemStack)o).func_190926_b() && PIHelper.isInstalled() && keyCode == PIHelper.getETGuiKey().func_151463_i()) {
                    final List<String> pages = PIHelper.getRelatedPages((ItemStack)o);
                    if (!pages.isEmpty()) {
                        PIHelper.openGui(this.modularGui.getScreen(), pages);
                        return true;
                    }
                }
            }
            return super.keyTyped(typedChar, keyCode);
        }
    }
}
