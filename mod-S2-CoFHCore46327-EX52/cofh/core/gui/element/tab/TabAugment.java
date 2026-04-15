// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

import cofh.core.init.CoreTextures;
import cofh.core.util.helpers.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.util.helpers.StringHelper;
import java.util.List;
import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.container.IAugmentableContainer;
import net.minecraft.util.ResourceLocation;

public class TabAugment extends TabBase
{
    public static int defaultSide;
    public static int defaultHeaderColor;
    public static int defaultSubHeaderColor;
    public static int defaultTextColor;
    public static int defaultBackgroundColor;
    public static ResourceLocation GRID_TEXTURE;
    IAugmentableContainer myContainer;
    private int numAugments;
    private int slotsBorderX1;
    private int slotsBorderX2;
    private int slotsBorderY1;
    private int slotsBorderY2;
    
    public TabAugment(final GuiContainerCore gui, final IAugmentableContainer container) {
        this(gui, TabAugment.defaultSide, container);
    }
    
    public TabAugment(final GuiContainerCore gui, final int side, final IAugmentableContainer container) {
        super(gui, side);
        this.numAugments = 0;
        this.slotsBorderX1 = 18;
        this.slotsBorderX2 = this.slotsBorderX1 + 60;
        this.slotsBorderY1 = 20;
        this.slotsBorderY2 = this.slotsBorderY1 + 42;
        this.headerColor = TabAugment.defaultHeaderColor;
        this.subheaderColor = TabAugment.defaultSubHeaderColor;
        this.textColor = TabAugment.defaultTextColor;
        this.backgroundColor = TabAugment.defaultBackgroundColor;
        this.maxHeight = 92;
        this.maxWidth = 100;
        this.myContainer = container;
        this.numAugments = this.myContainer.getAugmentSlots().length;
        if (this.numAugments > 0) {
            for (int i = 0; i < this.numAugments; ++i) {
                this.myContainer.getAugmentSlots()[i].field_75223_e = -gui.getGuiLeft() - 16;
                this.myContainer.getAugmentSlots()[i].field_75221_f = -gui.getGuiTop() - 16;
            }
            switch (this.numAugments) {
                case 4: {
                    this.slotsBorderX1 += 9;
                    this.slotsBorderX2 -= 9;
                }
                case 5:
                case 6: {
                    break;
                }
                case 7:
                case 8:
                case 9: {
                    this.slotsBorderY2 += 18;
                    break;
                }
                default: {
                    this.slotsBorderX1 += 9 * (3 - this.numAugments);
                    this.slotsBorderX2 = this.slotsBorderX1 + 18 * this.numAugments + 6;
                    this.slotsBorderY1 += 9;
                    this.slotsBorderY2 -= 9;
                    break;
                }
            }
        }
        this.myContainer.setAugmentLock(true);
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (!this.isFullyOpened()) {
            list.add(StringHelper.localize("info.cofh.augmentation"));
            if (this.numAugments == 0) {
                list.add("§e" + StringHelper.localize("info.cofh.upgradeRequired"));
            }
        }
    }
    
    @Override
    public boolean onMousePressed(int mouseX, int mouseY, final int mouseButton) {
        if (this.numAugments == 0) {
            return true;
        }
        if (!this.isFullyOpened()) {
            return false;
        }
        if (this.side == 0) {
            mouseX += this.currentWidth;
        }
        mouseX -= this.currentShiftX;
        mouseY -= this.currentShiftY;
        return mouseX >= this.slotsBorderX1 + this.sideOffset() && mouseX < this.slotsBorderX2 + this.sideOffset() && mouseY >= this.slotsBorderY1 && mouseY < this.slotsBorderY2;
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
        if (this.numAugments > 0) {
            this.gui.func_73729_b(this.sideOffset() + this.slotsBorderX1, this.slotsBorderY1, 16, 20, this.slotsBorderX2 - this.slotsBorderX1, this.slotsBorderY2 - this.slotsBorderY1);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            RenderHelper.bindTexture(TabAugment.GRID_TEXTURE);
            switch (this.numAugments) {
                case 4: {
                    this.drawSlots(0, 0, 2);
                    this.drawSlots(0, 1, 2);
                    break;
                }
                case 5: {
                    this.drawSlots(0, 0, 3);
                    this.drawSlots(1, 1, 2);
                    break;
                }
                case 6: {
                    this.drawSlots(0, 0, 3);
                    this.drawSlots(0, 1, 3);
                    break;
                }
                case 7: {
                    this.drawSlots(1, 0, 2);
                    this.drawSlots(0, 1, 3);
                    this.drawSlots(1, 2, 2);
                    break;
                }
                case 8: {
                    this.drawSlots(0, 0, 3);
                    this.drawSlots(0, 1, 3);
                    this.drawSlots(1, 2, 2);
                    break;
                }
                case 9: {
                    this.drawSlots(0, 0, 3);
                    this.drawSlots(0, 1, 3);
                    this.drawSlots(0, 2, 3);
                    break;
                }
                default: {
                    this.drawSlots(0, 0, this.numAugments);
                    break;
                }
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    protected void drawForeground() {
        this.drawTabIcon(CoreTextures.ICON_AUGMENT);
        if (!this.isFullyOpened()) {
            return;
        }
        this.getFontRenderer().func_175063_a(StringHelper.localize("info.cofh.augmentation"), (float)(this.sideOffset() + 18), 6.0f, this.headerColor);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void setFullyOpen() {
        if (this.numAugments == 0) {
            return;
        }
        super.setFullyOpen();
        switch (this.numAugments) {
            case 4: {
                for (int i = 0; i < this.numAugments; ++i) {
                    this.myContainer.getAugmentSlots()[i].field_75223_e = this.posXOffset() + this.slotsBorderX1 + 4 + 18 * (i % 2);
                    this.myContainer.getAugmentSlots()[i].field_75221_f = this.posY + this.slotsBorderY1 + 4 + 18 * (i / 2);
                }
                break;
            }
            case 5: {
                for (int i = 0; i < this.numAugments; ++i) {
                    this.myContainer.getAugmentSlots()[i].field_75223_e = this.posXOffset() + this.slotsBorderX1 + 4 + 18 * (i % 3) + 9 * (i / 3);
                    this.myContainer.getAugmentSlots()[i].field_75221_f = this.posY + this.slotsBorderY1 + 4 + 18 * (i / 3);
                }
                break;
            }
            case 7: {
                for (int i = 0; i < 2; ++i) {
                    this.myContainer.getAugmentSlots()[i].field_75223_e = this.posXOffset() + this.slotsBorderX1 + 4 + 9 + 18 * (i % 2);
                    this.myContainer.getAugmentSlots()[i].field_75221_f = this.posY + this.slotsBorderY1 + 4;
                }
                for (int i = 2; i < 5; ++i) {
                    this.myContainer.getAugmentSlots()[i].field_75223_e = this.posXOffset() + this.slotsBorderX1 + 4 + 18 * (i - 2);
                    this.myContainer.getAugmentSlots()[i].field_75221_f = this.posY + this.slotsBorderY1 + 4 + 18;
                }
                for (int i = 5; i < this.numAugments; ++i) {
                    this.myContainer.getAugmentSlots()[i].field_75223_e = this.posXOffset() + this.slotsBorderX1 + 4 + 9 + 18 * (i % 2);
                    this.myContainer.getAugmentSlots()[i].field_75221_f = this.posY + this.slotsBorderY1 + 4 + 36;
                }
                break;
            }
            case 8: {
                for (int i = 0; i < 6; ++i) {
                    this.myContainer.getAugmentSlots()[i].field_75223_e = this.posXOffset() + this.slotsBorderX1 + 4 + 18 * (i % 3);
                    this.myContainer.getAugmentSlots()[i].field_75221_f = this.posY + this.slotsBorderY1 + 4 + 18 * (i / 3);
                }
                for (int i = 6; i < this.numAugments; ++i) {
                    this.myContainer.getAugmentSlots()[i].field_75223_e = this.posXOffset() + this.slotsBorderX1 + 4 + 9 + 18 * (i % 2);
                    this.myContainer.getAugmentSlots()[i].field_75221_f = this.posY + this.slotsBorderY1 + 4 + 36;
                }
                break;
            }
            default: {
                for (int i = 0; i < this.numAugments; ++i) {
                    this.myContainer.getAugmentSlots()[i].field_75223_e = this.posXOffset() + this.slotsBorderX1 + 4 + 18 * (i % 3);
                    this.myContainer.getAugmentSlots()[i].field_75221_f = this.posY + this.slotsBorderY1 + 4 + 18 * (i / 3);
                }
                break;
            }
        }
        this.myContainer.setAugmentLock(false);
    }
    
    @Override
    public void toggleOpen() {
        if (this.open) {
            for (int i = 0; i < this.numAugments; ++i) {
                this.myContainer.getAugmentSlots()[i].field_75223_e = -this.gui.getGuiLeft() - 16;
                this.myContainer.getAugmentSlots()[i].field_75221_f = -this.gui.getGuiTop() - 16;
            }
            this.myContainer.setAugmentLock(true);
        }
        super.toggleOpen();
    }
    
    private void drawSlots(final int xOffset, final int yOffset, final int slots) {
        this.gui.drawSizedTexturedModalRect(this.sideOffset() + this.slotsBorderX1 + 3 + 9 * xOffset, this.slotsBorderY1 + 3 + 18 * yOffset, 0, 0, 18 * slots, 18, 96.0f, 32.0f);
    }
    
    static {
        TabAugment.defaultSide = 1;
        TabAugment.defaultHeaderColor = 14797103;
        TabAugment.defaultSubHeaderColor = 11186104;
        TabAugment.defaultTextColor = 0;
        TabAugment.defaultBackgroundColor = 564812;
        TabAugment.GRID_TEXTURE = new ResourceLocation("cofh:textures/gui/elements/slot_grid_augment.png");
    }
}
