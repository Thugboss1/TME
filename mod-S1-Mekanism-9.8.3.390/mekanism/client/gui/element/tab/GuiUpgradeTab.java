// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.tab;

import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketSimpleGui;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiElement;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiTileEntityElement;

@SideOnly(Side.CLIENT)
public class GuiUpgradeTab extends GuiTileEntityElement<TileEntity>
{
    public GuiUpgradeTab(final IGuiWrapper gui, final TileEntity tile, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiUpgradeTab.png"), gui, def, tile);
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + 176, guiHeight + 6, 26, 26);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= 179 && xAxis <= 197 && yAxis >= 10 && yAxis <= 28;
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiUpgradeTab.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + 176, guiHeight + 6, 0, 0, 26, 26);
        this.guiObj.drawTexturedRect(guiWidth + 179, guiHeight + 10, 26, this.inBounds(xAxis, yAxis) ? 0 : 18, 18, 18);
        GuiUpgradeTab.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        GuiUpgradeTab.mc.field_71446_o.func_110577_a(this.RESOURCE);
        if (this.inBounds(xAxis, yAxis)) {
            this.displayTooltip(LangUtils.localize("gui.upgrades"), xAxis, yAxis);
        }
        GuiUpgradeTab.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        if (button == 0 && this.inBounds(xAxis, yAxis)) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketSimpleGui.SimpleGuiMessage(Coord4D.get(this.tileEntity), 0, 43));
            SoundHandler.playSound(SoundEvents.field_187909_gi);
        }
    }
}
