// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element;

import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import java.util.ArrayList;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiGraph extends GuiElement
{
    private final List<Integer> graphData;
    private final GraphDataHandler dataHandler;
    private final int xPosition;
    private final int yPosition;
    private final int xSize;
    private final int ySize;
    private int currentScale;
    private boolean fixedScale;
    
    public GuiGraph(final IGuiWrapper gui, final ResourceLocation def, final int x, final int y, final int sizeX, final int sizeY, final GraphDataHandler handler) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiGraph.png"), gui, def);
        this.graphData = new ArrayList<Integer>();
        this.currentScale = 10;
        this.fixedScale = false;
        this.xPosition = x;
        this.yPosition = y;
        this.xSize = sizeX;
        this.ySize = sizeY;
        this.dataHandler = handler;
    }
    
    public void enableFixedScale(final int scale) {
        this.fixedScale = true;
        this.currentScale = scale;
    }
    
    public void addData(final int data) {
        if (this.graphData.size() == this.xSize) {
            this.graphData.remove(0);
        }
        this.graphData.add(data);
        if (!this.fixedScale) {
            for (final int i : this.graphData) {
                if (i > this.currentScale) {
                    this.currentScale = i;
                }
            }
        }
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + this.xPosition, guiHeight + this.yPosition, this.xSize, this.ySize);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= this.xPosition && xAxis <= this.xPosition + this.xSize && yAxis >= this.yPosition && yAxis <= this.yPosition + this.ySize;
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiGraph.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.drawBlack(guiWidth, guiHeight);
        this.drawGraph(guiWidth, guiHeight);
        GuiGraph.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        if (this.inBounds(xAxis, yAxis)) {
            final int height = this.ySize - (yAxis - this.yPosition);
            final int scaled = (int)(height / (double)this.ySize * this.currentScale);
            this.displayTooltip(this.dataHandler.getDataDisplay(scaled), xAxis, yAxis);
        }
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    public void drawBlack(final int guiWidth, final int guiHeight) {
        final int xDisplays = this.xSize / 10 + ((this.xSize % 10 > 0) ? 1 : 0);
        for (int yDisplays = this.ySize / 10 + ((this.ySize % 10 > 0) ? 1 : 0), yIter = 0; yIter < yDisplays; ++yIter) {
            for (int xIter = 0; xIter < xDisplays; ++xIter) {
                final int width = (this.xSize % 10 > 0 && xIter == xDisplays - 1) ? (this.xSize % 10) : 10;
                final int height = (this.ySize % 10 > 0 && yIter == yDisplays - 1) ? (this.ySize % 10) : 10;
                this.guiObj.drawTexturedRect(guiWidth + this.xPosition + xIter * 10, guiHeight + this.yPosition + yIter * 10, 0, 0, width, height);
            }
        }
    }
    
    public void drawGraph(final int guiWidth, final int guiHeight) {
        for (int i = 0; i < this.graphData.size(); ++i) {
            final int data = Math.min(this.currentScale, this.graphData.get(i));
            final int relativeHeight = (int)(data / (double)this.currentScale * this.ySize);
            this.guiObj.drawTexturedRect(guiWidth + this.xPosition + i, guiHeight + this.yPosition + (this.ySize - relativeHeight), 10, 0, 1, 1);
            final int displays = (relativeHeight - 1) / 10 + (((relativeHeight - 1) % 10 > 0) ? 1 : 0);
            GlStateManager.func_179103_j(7425);
            GlStateManager.func_179118_c();
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            for (int iter = 0; iter < displays; ++iter) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.2f + 0.8f * (i / (float)this.graphData.size()));
                final int height = ((relativeHeight - 1) % 10 > 0 && iter == displays - 1) ? ((relativeHeight - 1) % 10) : 10;
                this.guiObj.drawTexturedRect(guiWidth + this.xPosition + i, guiHeight + this.yPosition + (this.ySize - iter * 10) - 10 + (10 - height), 11, 0, 1, height);
            }
            MekanismRenderer.resetColor();
            GlStateManager.func_179084_k();
            GlStateManager.func_179141_d();
        }
    }
    
    public interface GraphDataHandler
    {
        String getDataDisplay(final int p0);
    }
}
