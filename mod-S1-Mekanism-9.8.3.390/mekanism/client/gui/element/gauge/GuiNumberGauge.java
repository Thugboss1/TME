// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.gauge;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import mekanism.api.transmitters.TransmissionType;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiNumberGauge extends GuiGauge
{
    private final INumberInfoHandler infoHandler;
    
    public GuiNumberGauge(final INumberInfoHandler handler, final Type type, final IGuiWrapper gui, final ResourceLocation def, final int x, final int y) {
        super(type, gui, def, x, y);
        this.infoHandler = handler;
    }
    
    @Override
    public TransmissionType getTransmission() {
        return null;
    }
    
    @Override
    public int getScaledLevel() {
        return (int)((this.height - 2) * Math.min(this.infoHandler.getLevel() / this.infoHandler.getMaxLevel(), 1.0));
    }
    
    @Override
    public TextureAtlasSprite getIcon() {
        return this.infoHandler.getIcon();
    }
    
    @Override
    public String getTooltipText() {
        return this.infoHandler.getText(this.infoHandler.getLevel());
    }
    
    public interface INumberInfoHandler
    {
        TextureAtlasSprite getIcon();
        
        double getLevel();
        
        double getMaxLevel();
        
        String getText(final double p0);
    }
}
