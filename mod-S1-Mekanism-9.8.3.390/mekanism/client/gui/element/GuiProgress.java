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
public class GuiProgress extends GuiElement
{
    private final IProgressInfoHandler handler;
    private final ProgressBar type;
    private final int xLocation;
    private final int yLocation;
    
    public GuiProgress(final IProgressInfoHandler handler, final ProgressBar type, final IGuiWrapper gui, final ResourceLocation def, final int x, final int y) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiProgress.png"), gui, def);
        this.xLocation = x;
        this.yLocation = y;
        this.type = type;
        this.handler = handler;
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + this.xLocation, guiHeight + this.yLocation, this.type.width, this.type.height);
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiProgress.mc.field_71446_o.func_110577_a(this.RESOURCE);
        if (this.handler.isActive()) {
            this.guiObj.drawTexturedRect(guiWidth + this.xLocation, guiHeight + this.yLocation, this.type.textureX, this.type.textureY, this.type.width, this.type.height);
            final int innerOffsetX = 2;
            final int displayInt = (int)(this.handler.getProgress() * (this.type.width - 2 * innerOffsetX));
            this.guiObj.drawTexturedRect(guiWidth + this.xLocation + innerOffsetX, guiHeight + this.yLocation, this.type.textureX + this.type.width + innerOffsetX, this.type.textureY, displayInt, this.type.height);
        }
        GuiProgress.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    public enum ProgressBar
    {
        BLUE(28, 11, 0, 0), 
        YELLOW(28, 11, 0, 11), 
        RED(28, 11, 0, 22), 
        GREEN(28, 11, 0, 33), 
        PURPLE(28, 11, 0, 44), 
        STONE(28, 11, 0, 55), 
        CRUSH(28, 11, 0, 66), 
        LARGE_RIGHT(52, 10, 128, 0), 
        LARGE_LEFT(52, 10, 128, 10), 
        MEDIUM(36, 10, 128, 20), 
        SMALL_RIGHT(32, 10, 128, 30), 
        SMALL_LEFT(32, 10, 128, 40), 
        BI(20, 8, 128, 50);
        
        public final int width;
        public final int height;
        public final int textureX;
        public final int textureY;
        
        private ProgressBar(final int w, final int h, final int u, final int v) {
            this.width = w;
            this.height = h;
            this.textureX = u;
            this.textureY = v;
        }
    }
    
    public abstract static class IProgressInfoHandler
    {
        public abstract double getProgress();
        
        public boolean isActive() {
            return true;
        }
    }
}
