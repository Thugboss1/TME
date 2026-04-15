// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.tab;

import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.IGuiWrapper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.client.gui.element.GuiTileEntityElement;
import net.minecraft.tileentity.TileEntity;

@SideOnly(Side.CLIENT)
public abstract class GuiTabElement<TILE extends TileEntity> extends GuiTileEntityElement<TILE>
{
    protected final int yPos;
    
    public GuiTabElement(final ResourceLocation resource, final IGuiWrapper gui, final ResourceLocation def, final TILE tile, final int y) {
        super(resource, gui, def, tile);
        this.yPos = y;
    }
    
    public abstract void displayForegroundTooltip(final int p0, final int p1);
    
    public abstract void buttonClicked();
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth - 26, guiHeight + this.yPos, 26, 26);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= -21 && xAxis <= -3 && yAxis >= this.yPos + 4 && yAxis <= this.yPos + 22;
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        if (button == 0 && this.inBounds(xAxis, yAxis)) {
            this.buttonClicked();
            SoundHandler.playSound(SoundEvents.field_187909_gi);
        }
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiTabElement.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth - 26, guiHeight + this.yPos, 0, 0, 26, 26);
        this.guiObj.drawTexturedRect(guiWidth - 21, guiHeight + this.yPos + 4, 26, this.inBounds(xAxis, yAxis) ? 0 : 18, 18, 18);
        GuiTabElement.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        GuiTabElement.mc.field_71446_o.func_110577_a(this.RESOURCE);
        if (this.inBounds(xAxis, yAxis)) {
            this.displayForegroundTooltip(xAxis, yAxis);
        }
        GuiTabElement.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
}
