// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.tab;

import mekanism.common.util.LangUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketSimpleGui;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;

@SideOnly(Side.CLIENT)
public class GuiTransporterConfigTab extends GuiTabElement<TileEntity>
{
    public GuiTransporterConfigTab(final IGuiWrapper gui, final int y, final TileEntity tile, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiTransporterConfigTab.png"), gui, def, tile, y);
    }
    
    @Override
    public void buttonClicked() {
        Mekanism.packetHandler.sendToServer((IMessage)new PacketSimpleGui.SimpleGuiMessage(Coord4D.get(this.tileEntity), 0, 51));
    }
    
    @Override
    public void displayForegroundTooltip(final int xAxis, final int yAxis) {
        this.displayTooltip(LangUtils.localize("gui.configuration.transporter"), xAxis, yAxis);
    }
}
