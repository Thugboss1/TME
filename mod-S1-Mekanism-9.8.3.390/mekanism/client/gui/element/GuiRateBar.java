// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiRateBar extends GuiElement
{
    private final int xLocation;
    private final int yLocation;
    private final int width = 8;
    private final int height = 60;
    private final IRateInfoHandler handler;
    
    public GuiRateBar(final IGuiWrapper gui, final IRateInfoHandler h, final ResourceLocation def, final int x, final int y) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiRateBar.png"), gui, def);
        this.handler = h;
        this.xLocation = x;
        this.yLocation = y;
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + this.xLocation, guiHeight + this.yLocation, 8, 60);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= this.xLocation + 1 && xAxis <= this.xLocation + 8 - 1 && yAxis >= this.yLocation + 1 && yAxis <= this.yLocation + 60 - 1;
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiRateBar.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + this.xLocation, guiHeight + this.yLocation, 0, 0, 8, 60);
        if (this.handler.getLevel() > 0.0) {
            final int displayInt = (int)(this.handler.getLevel() * 58.0);
            this.guiObj.drawTexturedRect(guiWidth + this.xLocation + 1, guiHeight + this.yLocation + 60 - 1 - displayInt, 8, 58 - displayInt, 6, displayInt);
        }
        GuiRateBar.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        GuiRateBar.mc.field_71446_o.func_110577_a(this.RESOURCE);
        if (this.handler.getTooltip() != null && this.inBounds(xAxis, yAxis)) {
            this.displayTooltip(this.handler.getTooltip(), xAxis, yAxis);
        }
        GuiRateBar.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    public abstract static class IRateInfoHandler
    {
        public String getTooltip() {
            return null;
        }
        
        public abstract double getLevel();
    }
}
