// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.tab;

import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.network.PacketTileEntity;
import mekanism.api.TileNetworkList;
import mekanism.common.Mekanism;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiElement;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityLaserAmplifier;
import mekanism.client.gui.element.GuiTileEntityElement;

@SideOnly(Side.CLIENT)
public class GuiAmplifierTab extends GuiTileEntityElement<TileEntityLaserAmplifier>
{
    public GuiAmplifierTab(final IGuiWrapper gui, final TileEntityLaserAmplifier tile, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiAmplifierTab.png"), gui, def, tile);
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth - 26, guiHeight + 138, 26, 26);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= -21 && xAxis <= -3 && yAxis >= 142 && yAxis <= 160;
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiAmplifierTab.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth - 26, guiHeight + 138, 0, 0, 26, 26);
        final int outputOrdinal = ((TileEntityLaserAmplifier)this.tileEntity).outputMode.ordinal();
        this.guiObj.drawTexturedRect(guiWidth - 21, guiHeight + 142, 26 + 18 * outputOrdinal, this.inBounds(xAxis, yAxis) ? 0 : 18, 18, 18);
        GuiAmplifierTab.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        GuiAmplifierTab.mc.field_71446_o.func_110577_a(this.RESOURCE);
        if (this.inBounds(xAxis, yAxis)) {
            this.displayTooltip(LangUtils.localize("gui.redstoneOutput") + ": " + ((TileEntityLaserAmplifier)this.tileEntity).outputMode.getName(), xAxis, yAxis);
        }
        GuiAmplifierTab.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        if (button == 0 && this.inBounds(xAxis, yAxis)) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(3)));
            SoundHandler.playSound(SoundEvents.field_187909_gi);
        }
    }
}
