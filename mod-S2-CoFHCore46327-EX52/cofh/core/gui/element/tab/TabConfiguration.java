// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

import net.minecraft.client.gui.GuiScreen;
import cofh.core.util.helpers.RenderHelper;
import cofh.core.init.CoreTextures;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.util.helpers.BlockHelper;
import cofh.core.util.helpers.StringHelper;
import java.util.List;
import cofh.core.gui.GuiContainerCore;
import cofh.core.render.ISidedTexture;
import cofh.api.tileentity.IReconfigurableSides;
import cofh.api.tileentity.IReconfigurableFacing;

public class TabConfiguration extends TabBase
{
    public static int defaultSide;
    public static int defaultHeaderColor;
    public static int defaultSubHeaderColor;
    public static int defaultTextColor;
    public static int defaultBackgroundColor;
    private IReconfigurableFacing myTileFacing;
    private IReconfigurableSides myTileSides;
    private ISidedTexture myTileTexture;
    
    public TabConfiguration(final GuiContainerCore gui, final IReconfigurableSides theTile) {
        this(gui, TabConfiguration.defaultSide, theTile);
    }
    
    public TabConfiguration(final GuiContainerCore gui, final int side, final IReconfigurableSides theTile) {
        super(gui, side);
        this.headerColor = TabConfiguration.defaultHeaderColor;
        this.subheaderColor = TabConfiguration.defaultSubHeaderColor;
        this.textColor = TabConfiguration.defaultTextColor;
        this.backgroundColor = TabConfiguration.defaultBackgroundColor;
        this.maxHeight = 92;
        this.maxWidth = 100;
        this.myTileSides = theTile;
        this.myTileFacing = (IReconfigurableFacing)theTile;
        this.myTileTexture = (ISidedTexture)theTile;
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (!this.isFullyOpened()) {
            list.add(StringHelper.localize("info.cofh.configuration"));
        }
    }
    
    @Override
    public boolean onMousePressed(int mouseX, int mouseY, final int mouseButton) {
        if (!this.isFullyOpened()) {
            return false;
        }
        if (this.side == 0) {
            mouseX += this.currentWidth;
        }
        mouseX -= this.currentShiftX;
        mouseY -= this.currentShiftY;
        if (mouseX < 16 || mouseX >= 80 || mouseY < 20 || mouseY >= 84) {
            return false;
        }
        if (40 <= mouseX && mouseX < 56 && 24 <= mouseY && mouseY < 40) {
            this.handleSideChange(BlockHelper.SIDE_ABOVE[this.myTileFacing.getFacing()], mouseButton);
        }
        else if (20 <= mouseX && mouseX < 36 && 44 <= mouseY && mouseY < 60) {
            this.handleSideChange(BlockHelper.SIDE_LEFT[this.myTileFacing.getFacing()], mouseButton);
        }
        else if (40 <= mouseX && mouseX < 56 && 44 <= mouseY && mouseY < 60) {
            this.handleSideChange(this.myTileFacing.getFacing(), mouseButton);
        }
        else if (60 <= mouseX && mouseX < 76 && 44 <= mouseY && mouseY < 60) {
            this.handleSideChange(BlockHelper.SIDE_RIGHT[this.myTileFacing.getFacing()], mouseButton);
        }
        else if (40 <= mouseX && mouseX < 56 && 64 <= mouseY && mouseY < 80) {
            this.handleSideChange(BlockHelper.SIDE_BELOW[this.myTileFacing.getFacing()], mouseButton);
        }
        else if (60 <= mouseX && mouseX < 76 && 64 <= mouseY && mouseY < 80) {
            this.handleSideChange(BlockHelper.SIDE_OPPOSITE[this.myTileFacing.getFacing()], mouseButton);
        }
        return true;
    }
    
    @Override
    protected void drawBackground() {
        super.drawBackground();
        if (!this.isFullyOpened()) {
            return;
        }
        final float colorR = (this.backgroundColor >> 16 & 0xFF) / 255.0f * 0.6f;
        final float colorG = (this.backgroundColor >> 8 & 0xFF) / 255.0f * 0.6f;
        final float colorB = (this.backgroundColor & 0xFF) / 255.0f * 0.6f;
        GlStateManager.func_179131_c(colorR, colorG, colorB, 1.0f);
        this.gui.func_73729_b(16, 20, 16, 20, 64, 64);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    protected void drawForeground() {
        this.drawTabIcon(CoreTextures.ICON_CONFIG);
        if (!this.isFullyOpened()) {
            return;
        }
        this.getFontRenderer().func_175063_a(StringHelper.localize("info.cofh.configuration"), (float)(this.sideOffset() + 18), 6.0f, this.headerColor);
        RenderHelper.setBlockTextureSheet();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        for (int pass = 0; pass < this.myTileTexture.getNumPasses(); ++pass) {
            this.gui.drawIcon(this.myTileTexture.getTexture(BlockHelper.SIDE_ABOVE[this.myTileFacing.getFacing()], pass), 40, 24);
            this.gui.drawIcon(this.myTileTexture.getTexture(BlockHelper.SIDE_LEFT[this.myTileFacing.getFacing()], pass), 20, 44);
            this.gui.drawIcon(this.myTileTexture.getTexture(this.myTileFacing.getFacing(), pass), 40, 44);
            this.gui.drawIcon(this.myTileTexture.getTexture(BlockHelper.SIDE_RIGHT[this.myTileFacing.getFacing()], pass), 60, 44);
            this.gui.drawIcon(this.myTileTexture.getTexture(BlockHelper.SIDE_BELOW[this.myTileFacing.getFacing()], pass), 40, 64);
            this.gui.drawIcon(this.myTileTexture.getTexture(BlockHelper.SIDE_OPPOSITE[this.myTileFacing.getFacing()], pass), 60, 64);
        }
        GlStateManager.func_179084_k();
        RenderHelper.setDefaultFontTextureSheet();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    void handleSideChange(final int side, final int mouseButton) {
        if (GuiScreen.func_146272_n()) {
            if (side == this.myTileFacing.getFacing()) {
                if (this.myTileSides.resetSides()) {
                    GuiContainerCore.playClickSound(0.2f);
                }
            }
            else if (this.myTileSides.setSide(side, 0)) {
                GuiContainerCore.playClickSound(0.4f);
            }
            return;
        }
        if (mouseButton == 0) {
            if (this.myTileSides.incrSide(side)) {
                GuiContainerCore.playClickSound(0.8f);
            }
        }
        else if (mouseButton == 1 && this.myTileSides.decrSide(side)) {
            GuiContainerCore.playClickSound(0.6f);
        }
    }
    
    static {
        TabConfiguration.defaultSide = 1;
        TabConfiguration.defaultHeaderColor = 14797103;
        TabConfiguration.defaultSubHeaderColor = 11186104;
        TabConfiguration.defaultTextColor = 0;
        TabConfiguration.defaultBackgroundColor = 2254472;
    }
}
