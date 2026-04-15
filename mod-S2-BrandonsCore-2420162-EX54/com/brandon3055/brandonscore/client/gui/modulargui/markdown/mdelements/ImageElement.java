// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements;

import com.google.common.collect.Lists;
import net.minecraft.init.Blocks;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import java.util.Collection;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Cuboid6;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.RenderHelper;
import com.brandon3055.brandonscore.lib.ScissorHelper;
import com.brandon3055.brandonscore.client.BCClientEventHandler;
import com.brandon3055.brandonscore.client.BCTextures;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.brandonscore.client.ResourceHelperBC;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import codechicken.lib.math.MathHelper;
import com.brandon3055.brandonscore.lib.DLRSCache;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.LayoutHelper;
import com.brandon3055.brandonscore.lib.DLResourceLocation;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.MDElementContainer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import java.util.List;
import java.util.Random;

public class ImageElement extends MDElementBase<ImageElement>
{
    private static final Random rand;
    private static final List<Block> LOADING_BLOCKS;
    private ItemStack renderLoadingStack;
    private int loadingTime;
    private int maxLoadTime;
    private boolean downloading;
    private MDElementContainer container;
    private String imageURL;
    private DLResourceLocation resourceLocation;
    public String linkTo;
    
    public ImageElement(final MDElementContainer container, final String imageURL) {
        this.renderLoadingStack = ItemStack.field_190927_a;
        this.loadingTime = 0;
        this.maxLoadTime = 40;
        this.downloading = false;
        this.linkTo = "";
        this.container = container;
        this.imageURL = imageURL;
    }
    
    @Override
    public void layoutElement(final LayoutHelper layout, final List<MDElementBase> lineElement) {
        this.resourceLocation = DLRSCache.getResource(this.imageURL);
        int w = 0;
        int h = 0;
        if (!this.resourceLocation.dlFinished || this.resourceLocation.dlFailed) {
            w = 76;
            h = 76;
            this.downloading = true;
        }
        else {
            if (this.width == -1 && this.height == -1) {
                this.width = 32;
            }
            if (this.width != -1) {
                w = (this.screenRelativeSize ? ((int)(MathHelper.clip(this.width / 100.0, 0.0, 1.0) * layout.getWidth())) : MathHelper.clip(this.width, 8, layout.getWidth()));
                if (this.height == -1) {
                    if (this.resourceLocation.sizeSet) {
                        h = (int)(this.resourceLocation.height / (double)this.resourceLocation.width * w);
                    }
                    else {
                        h = w;
                    }
                }
            }
            if (this.height != -1) {
                h = this.height;
                if (this.width == -1) {
                    if (this.resourceLocation.sizeSet) {
                        w = (int)(this.resourceLocation.width / (double)this.resourceLocation.height * this.height);
                    }
                    else {
                        w = this.height;
                    }
                }
            }
        }
        this.setSize(w, h);
        super.layoutElement(layout, (List<MDElementBase<ImageElement>>)lineElement);
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.downloading) {
            this.renderDownloading(partialTicks);
        }
        else {
            ResourceHelperBC.bindTexture(this.resourceLocation);
            final boolean mouseOver = this.isMouseOver(mouseX, mouseY);
            if (this.hasColourBorder) {
                this.drawColouredRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), 0xFF000000 | this.getColourBorder(mouseOver));
            }
            else if (this.hasColourBorderHover && mouseOver) {
                this.drawColouredRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), 0xFF000000 | this.colourBorderHover);
            }
            final int w = this.xSize() - this.rightPad - this.leftPad;
            final int h = this.ySize() - this.bottomPad - this.topPad;
            GlStateManager.func_179147_l();
            this.container.drawModalRectWithCustomSizedTexture(this.xPos() + this.leftPad, this.yPos() + this.topPad, 0.0, 0.0, w, h, w, h);
            GlStateManager.func_179084_k();
        }
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
    
    private void renderDownloading(final float partialTicks) {
        final boolean failed = this.resourceLocation.dlFailed;
        final float failTicks = failed ? 0.0f : partialTicks;
        this.drawBorderedRect(this.xPos(), this.yPos(), this.xSize(), this.ySize(), 1.0, 0, failed ? -65536 : -16711936);
        final double anim = 74.0 * ((this.loadingTime + failTicks) / (double)this.maxLoadTime);
        this.bindTexture(BCTextures.MODULAR_GUI);
        final double texAnim = Math.max(0.0, (1.0 - anim / 64.0) * 48.0);
        final double texX = this.xPos() + this.xSize() / 2.0 - 20.0;
        final double texY = Math.max(this.yPos() - 48 + (48.0 - texAnim) * 2.0, this.yPos());
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.0, 0.0, this.getRenderZLevel() + 200.0);
        this.drawScaledCustomSizeModalRect(texX, texY + 1.0, failed ? 20.0 : 0.0, 18.0 + (24.0 - Math.min(24.0, 48.0 - texAnim)), 20.0, Math.min(Math.min(24.0, 48.0 - texAnim), texAnim), 40.0, Math.min(Math.min(48.0, (48.0 - texAnim) * 2.0), texAnim * 2.0), 256.0, 256.0);
        GlStateManager.func_179137_b(this.xPos() + this.xSize() / 2.0, (double)(this.yPos() + this.ySize() - 32), 0.0);
        GlStateManager.func_179114_b((BCClientEventHandler.elapsedTicks + partialTicks) * 3.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179152_a(-64.0f, -64.0f, -64.0f);
        GlStateManager.func_179114_b(-30.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(45.0f, 0.0f, 1.0f, 0.0f);
        ScissorHelper.pushGuiScissor(this.mc, this.xPos(), this.maxYPos() - anim, this.xSize(), anim, this.screenWidth, this.screenHeight);
        RenderHelper.func_74519_b();
        GlStateManager.func_179094_E();
        final double shrink = 1.0 - MathHelper.clip((anim - 64.0) / 10.0, 0.0, 1.0);
        GlStateManager.func_179139_a(shrink, shrink, shrink);
        this.mc.func_175599_af().func_181564_a(this.renderLoadingStack, ItemCameraTransforms.TransformType.FIXED);
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        ScissorHelper.popScissor();
        final Cuboid6 cuboid6 = new Cuboid6(-0.251, -0.251, -0.251, 0.251, 0.251, 0.251);
        GlStateManager.func_179090_x();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        if (failed) {
            GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 1.0f);
        }
        else {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        RenderUtils.drawCuboidOutline(cuboid6);
        GlStateManager.func_179098_w();
        GlStateManager.func_179131_c(this.fontRenderer.field_78291_n, this.fontRenderer.field_78292_o, this.fontRenderer.field_78306_p, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.isMouseOver(mouseX, mouseY)) {
            if (!this.linkTo.isEmpty() && this.container.linkDisplayTarget != null) {
                final MGuiElementBase e = this.container.linkDisplayTarget;
                final int width = this.fontRenderer.func_78256_a(this.linkTo);
                final int height = this.fontRenderer.func_78267_b(this.linkTo, e.xSize()) + 4;
                this.zOffset += this.container.linkDisplayZOffset;
                this.drawColouredRect(e.xPos(), e.maxYPos() - height, Math.min(Math.max(width + 4, e.xSize() / 2), e.xSize()), height, -1879048192);
                this.drawSplitString(this.fontRenderer, this.linkTo, (float)(e.xPos() + 2), (float)(e.maxYPos() - height + 2), e.xSize(), 12632256, false);
                this.zOffset -= this.container.linkDisplayZOffset;
            }
            final List<String> tooltip = new ArrayList<String>();
            if (this.resourceLocation.dlFailed) {
                tooltip.add(TextFormatting.RED + I18n.func_135052_a("gui.bc.downloading_image_failed.info", new Object[0]));
            }
            else if (!this.resourceLocation.dlFinished) {
                tooltip.add(TextFormatting.GREEN + I18n.func_135052_a("gui.bc.downloading_image.info", new Object[0]));
            }
            if (this.enableTooltip && !this.tooltip.isEmpty()) {
                tooltip.addAll(this.tooltip);
            }
            if (!tooltip.isEmpty()) {
                this.drawHoveringText(tooltip, mouseX, mouseY, this.fontRenderer, this.screenWidth, this.screenHeight);
                return true;
            }
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (this.isMouseOver(mouseX, mouseY)) {
            if (mouseButton == 0 && GuiScreen.func_146272_n()) {
                DLRSCache.clearResourceCache(this.imageURL);
                DLRSCache.clearFileCache(this.imageURL);
                this.container.layoutMarkdownElements();
                this.loadingTime = 0;
                return true;
            }
            if (mouseButton != 1 && !this.linkTo.isEmpty()) {
                this.container.handleLinkClick(this.linkTo, mouseButton);
                return true;
            }
            if (mouseButton == 1) {
                this.container.handleLinkClick(this.imageURL, mouseButton);
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    @Override
    public boolean onUpdate() {
        if (this.resourceLocation != null) {
            if (!this.resourceLocation.dlFinished || this.resourceLocation.dlFailed || this.loadingTime > 0) {
                if (this.loadingTime == 0) {
                    this.renderLoadingStack = new ItemStack((Block)ImageElement.LOADING_BLOCKS.get(ImageElement.rand.nextInt(ImageElement.LOADING_BLOCKS.size())));
                }
                ++this.loadingTime;
                if (this.resourceLocation.dlFailed && this.loadingTime == this.maxLoadTime / 2) {
                    this.loadingTime = this.maxLoadTime / 2 - 1;
                }
                if (this.loadingTime >= this.maxLoadTime) {
                    this.loadingTime = 0;
                }
                if (this.resourceLocation.dlStateChanged()) {
                    this.container.getTopLevelContainer().layoutMarkdownElements();
                    this.downloading = false;
                    return true;
                }
            }
            else if (this.downloading) {
                this.loadingTime = 0;
                this.downloading = false;
                this.container.getTopLevelContainer().layoutMarkdownElements();
                return true;
            }
        }
        return super.onUpdate();
    }
    
    static {
        rand = new Random();
        LOADING_BLOCKS = Lists.newArrayList((Object[])new Block[] { Blocks.field_150348_b, (Block)Blocks.field_150354_m, (Block)Blocks.field_150349_c, Blocks.field_150347_e, Blocks.field_150364_r, Blocks.field_150359_w, (Block)Blocks.field_150391_bh, (Block)Blocks.field_150486_ae, Blocks.field_150381_bn, Blocks.field_150462_ai, Blocks.field_150467_bQ, (Block)Blocks.field_150461_bJ, Blocks.field_150342_X, Blocks.field_150482_ag, Blocks.field_150343_Z, Blocks.field_150346_d, Blocks.field_150367_z, Blocks.field_150460_al, Blocks.field_150407_cf });
    }
}
