// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import mekanism.api.energy.IStrictEnergyStorage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiPowerBar extends GuiElement
{
    private final IStrictEnergyStorage tileEntity;
    private final IPowerInfoHandler handler;
    private final int xLocation;
    private final int yLocation;
    private final int width = 6;
    private final int height = 56;
    
    public GuiPowerBar(final IGuiWrapper gui, final IStrictEnergyStorage tile, final ResourceLocation def, final int x, final int y) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiPowerBar.png"), gui, def);
        this.tileEntity = tile;
        this.handler = new IPowerInfoHandler() {
            @Override
            public String getTooltip() {
                return MekanismUtils.getEnergyDisplay(GuiPowerBar.this.tileEntity.getEnergy(), GuiPowerBar.this.tileEntity.getMaxEnergy());
            }
            
            @Override
            public double getLevel() {
                return GuiPowerBar.this.tileEntity.getEnergy() / GuiPowerBar.this.tileEntity.getMaxEnergy();
            }
        };
        this.xLocation = x;
        this.yLocation = y;
    }
    
    public GuiPowerBar(final IGuiWrapper gui, final IPowerInfoHandler h, final ResourceLocation def, final int x, final int y) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiPowerBar.png"), gui, def);
        this.tileEntity = null;
        this.handler = h;
        this.xLocation = x;
        this.yLocation = y;
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + this.xLocation, guiHeight + this.yLocation, 6, 56);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= this.xLocation && xAxis <= this.xLocation + 6 && yAxis >= this.yLocation && yAxis <= this.yLocation + 56;
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiPowerBar.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + this.xLocation, guiHeight + this.yLocation, 0, 0, 6, 56);
        if (this.handler.getLevel() > 0.0) {
            final int displayInt = (int)(this.handler.getLevel() * 52.0) + 2;
            this.guiObj.drawTexturedRect(guiWidth + this.xLocation, guiHeight + this.yLocation + 56 - displayInt, 6, 56 - displayInt, 6, displayInt);
        }
        GuiPowerBar.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        GuiPowerBar.mc.field_71446_o.func_110577_a(this.RESOURCE);
        if (this.handler.getTooltip() != null && this.inBounds(xAxis, yAxis)) {
            this.displayTooltip(this.handler.getTooltip(), xAxis, yAxis);
        }
        GuiPowerBar.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    public abstract static class IPowerInfoHandler
    {
        public String getTooltip() {
            return null;
        }
        
        public abstract double getLevel();
    }
}
