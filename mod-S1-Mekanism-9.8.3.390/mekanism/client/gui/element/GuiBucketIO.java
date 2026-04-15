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
public class GuiBucketIO extends GuiElement
{
    public GuiBucketIO(final IGuiWrapper gui, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiBucket.png"), gui, def);
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + 176, guiHeight + 66, 26, 57);
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiBucketIO.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + 176, guiHeight + 66, 0, 0, 26, 57);
        GuiBucketIO.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        GuiBucketIO.mc.field_71446_o.func_110577_a(this.RESOURCE);
        GuiBucketIO.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return (xAxis >= 180 && xAxis <= 196 && yAxis >= 71 && yAxis <= 87) || (xAxis >= 180 && xAxis <= 196 && yAxis >= 102 && yAxis <= 118);
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
        if (this.inBounds(xAxis, yAxis)) {
            this.offsetX(26);
        }
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        if (this.inBounds(xAxis, yAxis)) {
            this.offsetX(-26);
        }
    }
}
