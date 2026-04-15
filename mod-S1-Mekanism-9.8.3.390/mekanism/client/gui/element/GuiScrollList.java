// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element;

import java.util.ArrayList;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiScrollList extends GuiElement
{
    private final int xPosition;
    private final int yPosition;
    private final int xSize;
    private final int size;
    private List<String> textEntries;
    private boolean isDragging;
    private int dragOffset;
    private int selected;
    private float scroll;
    
    public GuiScrollList(final IGuiWrapper gui, final ResourceLocation def, final int x, final int y, final int sizeX, final int sizeY) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiScrollList.png"), gui, def);
        this.textEntries = new ArrayList<String>();
        this.dragOffset = 0;
        this.selected = -1;
        this.xPosition = x;
        this.yPosition = y;
        this.xSize = sizeX;
        this.size = sizeY;
    }
    
    public boolean hasSelection() {
        return this.selected != -1;
    }
    
    public int getSelection() {
        return this.selected;
    }
    
    public void clearSelection() {
        this.selected = -1;
    }
    
    public void setText(final List<String> text) {
        if (text == null) {
            this.textEntries.clear();
            return;
        }
        if (this.selected > text.size() - 1) {
            this.clearSelection();
        }
        this.textEntries = text;
        if (this.textEntries.size() <= this.size) {
            this.scroll = 0.0f;
        }
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + this.xPosition, guiHeight + this.yPosition, this.xSize, this.size * 10);
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiScrollList.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.drawBlack(guiWidth, guiHeight);
        this.drawSelected(guiWidth, guiHeight, this.selected);
        GuiScrollList.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    public void drawBlack(final int guiWidth, final int guiHeight) {
        final int xDisplays = this.xSize / 10 + ((this.xSize % 10 > 0) ? 1 : 0);
        for (int yIter = 0; yIter < this.size; ++yIter) {
            for (int xIter = 0; xIter < xDisplays; ++xIter) {
                final int width = (this.xSize % 10 > 0 && xIter == xDisplays - 1) ? (this.xSize % 10) : 10;
                this.guiObj.drawTexturedRect(guiWidth + this.xPosition + xIter * 10, guiHeight + this.yPosition + yIter * 10, 0, 0, width, 10);
            }
        }
    }
    
    public void drawSelected(final int guiWidth, final int guiHeight, final int index) {
        final int scroll = this.getScrollIndex();
        if (this.selected != -1 && index >= scroll && index <= scroll + this.size - 1) {
            for (int xDisplays = this.xSize / 10 + ((this.xSize % 10 > 0) ? 1 : 0), xIter = 0; xIter < xDisplays; ++xIter) {
                final int width = (this.xSize % 10 > 0 && xIter == xDisplays - 1) ? (this.xSize % 10) : 10;
                this.guiObj.drawTexturedRect(guiWidth + this.xPosition + xIter * 10, guiHeight + this.yPosition + (index - scroll) * 10, 0, 10, width, 10);
            }
        }
    }
    
    public void drawScroll() {
        final int xStart = this.xPosition + this.xSize - 6;
        final int yStart = this.yPosition;
        for (int i = 0; i < this.size; ++i) {
            this.guiObj.drawTexturedRect(xStart, yStart + i * 10, 10, 1, 6, 10);
        }
        this.guiObj.drawTexturedRect(xStart, yStart, 10, 0, 6, 1);
        this.guiObj.drawTexturedRect(xStart, yStart + this.size * 10 - 1, 10, 0, 6, 1);
        this.guiObj.drawTexturedRect(xStart + 1, yStart + 1 + this.getScroll(), 16, 0, 4, 4);
    }
    
    public int getMaxScroll() {
        return this.size * 10 - 2;
    }
    
    public int getScroll() {
        return Math.max(Math.min((int)(this.scroll * (this.getMaxScroll() - 4)), this.getMaxScroll() - 4), 0);
    }
    
    public int getScrollIndex() {
        if (this.textEntries.size() <= this.size) {
            return 0;
        }
        return (int)(this.textEntries.size() * this.scroll - this.size / (float)this.textEntries.size() * this.scroll);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        if (!this.textEntries.isEmpty()) {
            for (int i = 0; i < this.size; ++i) {
                final int index = this.getScrollIndex() + i;
                if (index <= this.textEntries.size() - 1) {
                    this.renderScaledText(this.textEntries.get(index), this.xPosition + 1, this.yPosition + 1 + 10 * i, 52480, this.xSize - 6);
                }
            }
        }
        GuiScrollList.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.drawScroll();
        GuiScrollList.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        if (button == 0) {
            final int xStart = this.xPosition + this.xSize - 5;
            if (xAxis >= xStart && xAxis <= xStart + 4 && yAxis >= this.getScroll() + this.yPosition + 1 && yAxis <= this.getScroll() + 4 + this.yPosition + 1) {
                if (this.textEntries.size() > this.size) {
                    this.dragOffset = yAxis - (this.getScroll() + this.yPosition + 1);
                    this.isDragging = true;
                }
            }
            else if (xAxis >= this.xPosition && xAxis <= this.xPosition + this.xSize - 6 && yAxis >= this.yPosition && yAxis <= this.yPosition + this.size * 10) {
                final int index = this.getScrollIndex();
                this.clearSelection();
                for (int i = 0; i < this.size; ++i) {
                    if (index + i <= this.textEntries.size() - 1 && yAxis >= this.yPosition + i * 10 && yAxis <= this.yPosition + i * 10 + 10) {
                        this.selected = index + i;
                        break;
                    }
                }
            }
        }
    }
    
    @Override
    public void mouseClickMove(final int xAxis, final int yAxis, final int button, final long ticks) {
        super.mouseClickMove(xAxis, yAxis, button, ticks);
        if (this.isDragging) {
            this.scroll = Math.min(Math.max((yAxis - (this.yPosition + 1) - this.dragOffset) / (float)(this.getMaxScroll() - 4), 0.0f), 1.0f);
        }
    }
    
    @Override
    public void mouseReleased(final int xAxis, final int yAxis, final int type) {
        super.mouseReleased(xAxis, yAxis, type);
        if (type == 0 && this.isDragging) {
            this.dragOffset = 0;
            this.isDragging = false;
        }
    }
    
    @Override
    public void mouseWheel(final int x, final int y, final int delta) {
        super.mouseWheel(x, y, delta);
        if (x > this.xPosition && x < this.xPosition + this.xSize && y > this.yPosition && y < this.yPosition + this.size * 10) {
            this.scroll = Math.min(Math.max(this.scroll - delta / 120.0f * (1.0f / this.textEntries.size()), 0.0f), 1.0f);
            this.drawScroll();
        }
    }
}
