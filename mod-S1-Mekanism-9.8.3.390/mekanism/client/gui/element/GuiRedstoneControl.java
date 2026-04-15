// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketRedstoneControl;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;

@SideOnly(Side.CLIENT)
public class GuiRedstoneControl extends GuiTileEntityElement<TileEntity>
{
    public GuiRedstoneControl(final IGuiWrapper gui, final TileEntity tile, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiRedstoneControl.png"), gui, def, tile);
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + 176, guiHeight + 138, 26, 26);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= 179 && xAxis <= 197 && yAxis >= 142 && yAxis <= 160;
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiRedstoneControl.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + 176, guiHeight + 138, 0, 0, 26, 26);
        final IRedstoneControl control = (IRedstoneControl)this.tileEntity;
        final int renderX = 26 + 18 * control.getControlType().ordinal();
        this.guiObj.drawTexturedRect(guiWidth + 179, guiHeight + 142, renderX, this.inBounds(xAxis, yAxis) ? 0 : 18, 18, 18);
        GuiRedstoneControl.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        GuiRedstoneControl.mc.field_71446_o.func_110577_a(this.RESOURCE);
        final IRedstoneControl control = (IRedstoneControl)this.tileEntity;
        if (this.inBounds(xAxis, yAxis)) {
            this.displayTooltip(control.getControlType().getDisplay(), xAxis, yAxis);
        }
        GuiRedstoneControl.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        final IRedstoneControl control = (IRedstoneControl)this.tileEntity;
        if (button == 0 && this.inBounds(xAxis, yAxis)) {
            final IRedstoneControl.RedstoneControl current = control.getControlType();
            int ordinalToSet = (current.ordinal() < IRedstoneControl.RedstoneControl.values().length - 1) ? (current.ordinal() + 1) : 0;
            if (ordinalToSet == IRedstoneControl.RedstoneControl.PULSE.ordinal() && !control.canPulse()) {
                ordinalToSet = 0;
            }
            SoundHandler.playSound(SoundEvents.field_187909_gi);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketRedstoneControl.RedstoneControlMessage(Coord4D.get(this.tileEntity), IRedstoneControl.RedstoneControl.values()[ordinalToSet]));
        }
    }
}
