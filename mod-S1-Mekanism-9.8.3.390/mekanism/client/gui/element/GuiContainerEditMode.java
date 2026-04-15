// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketContainerEditMode;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import mekanism.common.util.FluidContainerUtils;
import mekanism.common.base.IFluidContainerManager;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

@SideOnly(Side.CLIENT)
public class GuiContainerEditMode extends GuiTileEntityElement<TileEntityContainerBlock>
{
    public GuiContainerEditMode(final IGuiWrapper gui, final TileEntityContainerBlock tile, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiContainerEditMode.png"), gui, def, tile);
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
        GuiContainerEditMode.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + 176, guiHeight + 138, 0, 0, 26, 26);
        final IFluidContainerManager control = (IFluidContainerManager)this.tileEntity;
        final int renderX = 26 + 18 * control.getContainerEditMode().ordinal();
        this.guiObj.drawTexturedRect(guiWidth + 179, guiHeight + 142, renderX, this.inBounds(xAxis, yAxis) ? 0 : 18, 18, 18);
        GuiContainerEditMode.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        GuiContainerEditMode.mc.field_71446_o.func_110577_a(this.RESOURCE);
        if (this.inBounds(xAxis, yAxis)) {
            this.displayTooltip(((IFluidContainerManager)this.tileEntity).getContainerEditMode().getDisplay(), xAxis, yAxis);
        }
        GuiContainerEditMode.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        final IFluidContainerManager manager = (IFluidContainerManager)this.tileEntity;
        if (button == 0 && this.inBounds(xAxis, yAxis)) {
            final FluidContainerUtils.ContainerEditMode current = manager.getContainerEditMode();
            final int ordinalToSet = (current.ordinal() < FluidContainerUtils.ContainerEditMode.values().length - 1) ? (current.ordinal() + 1) : 0;
            SoundHandler.playSound(SoundEvents.field_187909_gi);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketContainerEditMode.ContainerEditModeMessage(Coord4D.get(this.tileEntity), FluidContainerUtils.ContainerEditMode.values()[ordinalToSet]));
        }
    }
}
