// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.gauge;

import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import mekanism.api.transmitters.TransmissionType;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiEnergyGauge extends GuiGauge
{
    private final IEnergyInfoHandler infoHandler;
    
    public GuiEnergyGauge(final IEnergyInfoHandler handler, final Type type, final IGuiWrapper gui, final ResourceLocation def, final int x, final int y) {
        super(type, gui, def, x, y);
        this.infoHandler = handler;
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth - 26, guiHeight + 6, 26, 26);
    }
    
    @Override
    public TransmissionType getTransmission() {
        return TransmissionType.ENERGY;
    }
    
    @Override
    public int getScaledLevel() {
        if (this.infoHandler.getEnergyStorage().getEnergy() == Double.MAX_VALUE) {
            return this.height - 2;
        }
        return (int)(this.infoHandler.getEnergyStorage().getEnergy() * (this.height - 2) / this.infoHandler.getEnergyStorage().getMaxEnergy());
    }
    
    @Override
    public TextureAtlasSprite getIcon() {
        return MekanismRenderer.energyIcon;
    }
    
    @Override
    public String getTooltipText() {
        return (this.infoHandler.getEnergyStorage().getEnergy() > 0.0) ? MekanismUtils.getEnergyDisplay(this.infoHandler.getEnergyStorage().getEnergy(), this.infoHandler.getEnergyStorage().getMaxEnergy()) : LangUtils.localize("gui.empty");
    }
    
    public interface IEnergyInfoHandler
    {
        IStrictEnergyStorage getEnergyStorage();
    }
}
