// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

import net.minecraft.client.gui.GuiScreen;
import cofh.core.util.helpers.RenderHelper;
import cofh.core.init.CoreTextures;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import cofh.core.util.helpers.BlockHelper;
import cofh.core.util.helpers.StringHelper;
import java.util.List;
import cofh.core.gui.GuiContainerCore;
import cofh.api.tileentity.ITransferControl;
import cofh.core.render.ISidedTexture;
import cofh.api.tileentity.IReconfigurableSides;
import cofh.api.tileentity.IReconfigurableFacing;

public class TabConfigurationTransfer extends TabBase
{
    public static int defaultSide;
    public static int defaultHeaderColor;
    public static int defaultSubHeaderColor;
    public static int defaultTextColor;
    public static int defaultBackgroundColor;
    private IReconfigurableFacing myTileFacing;
    private IReconfigurableSides myTileSides;
    private ISidedTexture myTileTexture;
    private ITransferControl myTileControl;
    
    public TabConfigurationTransfer(final GuiContainerCore gui, final IReconfigurableSides theTile) {
        this(gui, TabConfigurationTransfer.defaultSide, theTile);
    }
    
    public TabConfigurationTransfer(final GuiContainerCore gui, final int side, final IReconfigurableSides theTile) {
        super(gui, side);
        this.headerColor = TabConfigurationTransfer.defaultHeaderColor;
        this.subheaderColor = TabConfigurationTransfer.defaultSubHeaderColor;
        this.textColor = TabConfigurationTransfer.defaultTextColor;
        this.backgroundColor = TabConfigurationTransfer.defaultBackgroundColor;
        this.maxHeight = 92;
        this.maxWidth = 100;
        this.myTileSides = theTile;
        this.myTileFacing = (IReconfigurableFacing)theTile;
        this.myTileTexture = (ISidedTexture)theTile;
        this.myTileControl = (ITransferControl)theTile;
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (!this.isFullyOpened()) {
            list.add(StringHelper.localize("info.cofh.configuration"));
            return;
        }
        final int x = this.gui.getMouseX() - this.currentShiftX;
        final int y = this.gui.getMouseY() - this.currentShiftY;
        if (8 <= x && x < 24 && 34 <= y && y < 50) {
            if (this.myTileControl.hasTransferIn()) {
                list.add(this.myTileControl.getTransferIn() ? StringHelper.localize("gui.cofh.transferInEnabled") : StringHelper.localize("gui.cofh.transferInDisabled"));
            }
            else {
                list.add(StringHelper.localize("gui.cofh.transferInUnavailable"));
            }
        }
        else if (8 <= x && x < 24 && 54 <= y && y < 68) {
            if (this.myTileControl.hasTransferOut()) {
                list.add(this.myTileControl.getTransferOut() ? StringHelper.localize("gui.cofh.transferOutEnabled") : StringHelper.localize("gui.cofh.transferOutDisabled"));
            }
            else {
                list.add(StringHelper.localize("gui.cofh.transferOutUnavailable"));
            }
        }
    }
    
    @Override
    public boolean onMousePressed(int mouseX, int mouseY, final int mouseButton) throws IOException {
        if (!this.isFullyOpened()) {
            return false;
        }
        if (this.side == 0) {
            mouseX += this.currentWidth;
        }
        mouseX -= this.currentShiftX;
        mouseY -= this.currentShiftY;
        if (mouseX < 8 || mouseX >= 92 || mouseY < 20 || mouseY >= 84) {
            return super.onMousePressed(mouseX, mouseY, mouseButton);
        }
        if (8 <= mouseX && mouseX < 24 && 34 <= mouseY && mouseY < 50) {
            this.handleTransferChange(0, mouseButton);
        }
        else if (8 <= mouseX && mouseX < 24 && 54 <= mouseY && mouseY < 68) {
            this.handleTransferChange(1, mouseButton);
        }
        else if (52 <= mouseX && mouseX < 68 && 24 <= mouseY && mouseY < 40) {
            this.handleSideChange(BlockHelper.SIDE_ABOVE[this.myTileFacing.getFacing()], mouseButton);
        }
        else if (32 <= mouseX && mouseX < 48 && 44 <= mouseY && mouseY < 60) {
            this.handleSideChange(BlockHelper.SIDE_LEFT[this.myTileFacing.getFacing()], mouseButton);
        }
        else if (52 <= mouseX && mouseX < 68 && 44 <= mouseY && mouseY < 60) {
            this.handleSideChange(this.myTileFacing.getFacing(), mouseButton);
        }
        else if (72 <= mouseX && mouseX < 88 && 44 <= mouseY && mouseY < 60) {
            this.handleSideChange(BlockHelper.SIDE_RIGHT[this.myTileFacing.getFacing()], mouseButton);
        }
        else if (52 <= mouseX && mouseX < 68 && 64 <= mouseY && mouseY < 80) {
            this.handleSideChange(BlockHelper.SIDE_BELOW[this.myTileFacing.getFacing()], mouseButton);
        }
        else if (72 <= mouseX && mouseX < 88 && 64 <= mouseY && mouseY < 80) {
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
        this.gui.func_73729_b(28, 20, 16, 20, 64, 64);
        this.gui.func_73729_b(6, 32, 16, 20, 20, 40);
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
        if (this.myTileControl.hasTransferIn()) {
            this.gui.drawButton(CoreTextures.ICON_INPUT, 8, 34, this.myTileControl.getTransferIn() ? 1 : 0);
        }
        else {
            this.gui.drawButton(CoreTextures.ICON_INPUT, 8, 34, 2);
        }
        if (this.myTileControl.hasTransferOut()) {
            this.gui.drawButton(CoreTextures.ICON_OUTPUT, 8, 54, this.myTileControl.getTransferOut() ? 1 : 0);
        }
        else {
            this.gui.drawButton(CoreTextures.ICON_OUTPUT, 8, 54, 2);
        }
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        for (int pass = 0; pass < this.myTileTexture.getNumPasses(); ++pass) {
            this.gui.drawIcon(this.myTileTexture.getTexture(BlockHelper.SIDE_ABOVE[this.myTileFacing.getFacing()], pass), 52, 24);
            this.gui.drawIcon(this.myTileTexture.getTexture(BlockHelper.SIDE_LEFT[this.myTileFacing.getFacing()], pass), 32, 44);
            this.gui.drawIcon(this.myTileTexture.getTexture(this.myTileFacing.getFacing(), pass), 52, 44);
            this.gui.drawIcon(this.myTileTexture.getTexture(BlockHelper.SIDE_RIGHT[this.myTileFacing.getFacing()], pass), 72, 44);
            this.gui.drawIcon(this.myTileTexture.getTexture(BlockHelper.SIDE_BELOW[this.myTileFacing.getFacing()], pass), 52, 64);
            this.gui.drawIcon(this.myTileTexture.getTexture(BlockHelper.SIDE_OPPOSITE[this.myTileFacing.getFacing()], pass), 72, 64);
        }
        GlStateManager.func_179084_k();
        RenderHelper.setDefaultFontTextureSheet();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    void handleTransferChange(final int direction, final int mouseButton) {
        if (direction == 0) {
            if (this.myTileControl.setTransferIn(!this.myTileControl.getTransferIn())) {
                GuiContainerCore.playClickSound(this.myTileControl.getTransferIn() ? 0.8f : 0.4f);
            }
        }
        else if (this.myTileControl.setTransferOut(!this.myTileControl.getTransferOut())) {
            GuiContainerCore.playClickSound(this.myTileControl.getTransferOut() ? 0.8f : 0.4f);
        }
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
        TabConfigurationTransfer.defaultSide = 1;
        TabConfigurationTransfer.defaultHeaderColor = 14797103;
        TabConfigurationTransfer.defaultSubHeaderColor = 11186104;
        TabConfigurationTransfer.defaultTextColor = 0;
        TabConfigurationTransfer.defaultBackgroundColor = 2254472;
    }
}
