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
public class GuiSlot extends GuiElement
{
    private final int xLocation;
    private final int yLocation;
    private final int textureX;
    private final int textureY;
    private SlotOverlay overlay;
    private final int width;
    private final int height;
    
    public GuiSlot(final SlotType type, final IGuiWrapper gui, final ResourceLocation def, final int x, final int y) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiSlot.png"), gui, def);
        this.overlay = null;
        this.xLocation = x;
        this.yLocation = y;
        this.width = type.width;
        this.height = type.height;
        this.textureX = type.textureX;
        this.textureY = type.textureY;
    }
    
    public GuiSlot with(final SlotOverlay overlay) {
        this.overlay = overlay;
        return this;
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + this.xLocation, guiHeight + this.yLocation, this.width, this.height);
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiSlot.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + this.xLocation, guiHeight + this.yLocation, this.textureX, this.textureY, this.width, this.height);
        if (this.overlay != null) {
            final int w = this.overlay.width;
            final int h = this.overlay.height;
            final int xLocationOverlay = this.xLocation + (this.width - w) / 2;
            final int yLocationOverlay = this.yLocation + (this.height - h) / 2;
            this.guiObj.drawTexturedRect(guiWidth + xLocationOverlay, guiHeight + yLocationOverlay, this.overlay.textureX, this.overlay.textureY, w, h);
        }
        GuiSlot.mc.field_71446_o.func_110577_a(this.defaultLocation);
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
    
    public enum SlotType
    {
        NORMAL(18, 18, 0, 0), 
        POWER(18, 18, 18, 0), 
        INPUT(18, 18, 36, 0), 
        EXTRA(18, 18, 54, 0), 
        OUTPUT(18, 18, 72, 0), 
        OUTPUT_LARGE(26, 26, 90, 0), 
        OUTPUT_WIDE(42, 26, 116, 0);
        
        public final int width;
        public final int height;
        public final int textureX;
        public final int textureY;
        
        private SlotType(final int w, final int h, final int x, final int y) {
            this.width = w;
            this.height = h;
            this.textureX = x;
            this.textureY = y;
        }
    }
    
    public enum SlotOverlay
    {
        MINUS(18, 18, 0, 18), 
        PLUS(18, 18, 18, 18), 
        POWER(18, 18, 36, 18), 
        INPUT(18, 18, 54, 18), 
        OUTPUT(18, 18, 72, 18), 
        CHECK(18, 18, 0, 36);
        
        public final int width;
        public final int height;
        public final int textureX;
        public final int textureY;
        
        private SlotOverlay(final int w, final int h, final int x, final int y) {
            this.width = w;
            this.height = h;
            this.textureX = x;
            this.textureY = y;
        }
    }
}
