// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.tab;

import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiElement;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityFactory;
import mekanism.client.gui.element.GuiTileEntityElement;

@SideOnly(Side.CLIENT)
public class GuiSortingTab extends GuiTileEntityElement<TileEntityFactory>
{
    public GuiSortingTab(final IGuiWrapper gui, final TileEntityFactory tile, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiSortingTab.png"), gui, def, tile);
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth - 26, guiHeight + 62, 26, 35);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= -21 && xAxis <= -3 && yAxis >= 66 && yAxis <= 84;
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiSortingTab.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth - 26, guiHeight + 62, 0, 0, 26, 35);
        this.guiObj.drawTexturedRect(guiWidth - 21, guiHeight + 66, 26, this.inBounds(xAxis, yAxis) ? 0 : 18, 18, 18);
        GuiSortingTab.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        GuiSortingTab.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.getFontRenderer().func_78276_b(LangUtils.transOnOff(((TileEntityFactory)this.tileEntity).sorting), -21, 86, 4210752);
        if (this.inBounds(xAxis, yAxis)) {
            this.displayTooltip(LangUtils.localize("gui.factory.autoSort"), xAxis, yAxis);
        }
        GuiSortingTab.mc.field_71446_o.func_110577_a(this.defaultLocation);
        MekanismRenderer.resetColor();
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        if (button == 0 && this.inBounds(xAxis, yAxis)) {
            final TileNetworkList data = TileNetworkList.withContents(0);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
            SoundHandler.playSound(SoundEvents.field_187909_gi);
        }
    }
}
