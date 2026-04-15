// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import mekanism.api.EnumColor;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;
import mekanism.common.content.transporter.TransporterFilter;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.network.PacketLogisticalSorterGui;
import mekanism.common.Mekanism;
import mekanism.client.gui.button.GuiColorButton;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import net.minecraft.client.gui.GuiButton;
import mekanism.common.util.LangUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityLogisticalSorter;
import mekanism.common.content.transporter.TMaterialFilter;

@SideOnly(Side.CLIENT)
public class GuiTMaterialFilter extends GuiMaterialFilter<TMaterialFilter, TileEntityLogisticalSorter>
{
    public GuiTMaterialFilter(final EntityPlayer player, final TileEntityLogisticalSorter tile, final int index) {
        super(player, tile);
        this.origFilter = (FILTER)((TileEntityLogisticalSorter)this.tileEntity).filters.get(index);
        this.filter = (FILTER)((TileEntityLogisticalSorter)this.tileEntity).filters.get(index).clone();
    }
    
    public GuiTMaterialFilter(final EntityPlayer player, final TileEntityLogisticalSorter tile) {
        super(player, tile);
        this.isNew = true;
        this.filter = (FILTER)new TMaterialFilter();
    }
    
    @Override
    protected void addButtons() {
        this.field_146292_n.add(this.saveButton = new GuiButton(0, this.field_147003_i + 47, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.save")));
        this.field_146292_n.add(this.deleteButton = new GuiButton(1, this.field_147003_i + 109, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.delete")));
        this.field_146292_n.add(this.backButton = new GuiButtonDisableableImage(2, this.field_147003_i + 5, this.field_147009_r + 5, 11, 11, 176, 11, -11, this.getGuiLocation()));
        this.field_146292_n.add(this.defaultButton = new GuiButtonDisableableImage(3, this.field_147003_i + 11, this.field_147009_r + 64, 11, 11, 198, 11, -11, this.getGuiLocation()));
        this.field_146292_n.add(this.colorButton = new GuiColorButton(4, this.field_147003_i + 12, this.field_147009_r + 44, 16, 16, () -> ((TMaterialFilter)this.filter).color));
    }
    
    @Override
    protected void sendPacketToServer(final int guiID) {
        Mekanism.packetHandler.sendToServer((IMessage)new PacketLogisticalSorterGui.LogisticalSorterGuiMessage(PacketLogisticalSorterGui.SorterGuiPacket.SERVER, Coord4D.get(this.tileEntity), guiID, 0, 0));
    }
    
    @Override
    protected void drawForegroundLayer(final int mouseX, final int mouseY) {
        if (!((TMaterialFilter)this.filter).getMaterialItem().func_190926_b()) {
            this.renderScaledText(((TMaterialFilter)this.filter).getMaterialItem().func_82833_r(), 35, 41, 52480, 107);
        }
        this.drawTransporterForegroundLayer(mouseX, mouseY, ((TMaterialFilter)this.filter).getMaterialItem());
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        if (button == 0 && this.overTypeInput(mouseX - this.field_147003_i, mouseY - this.field_147009_r)) {
            this.materialMouseClicked();
        }
        else {
            this.transporterMouseClicked(button, (TransporterFilter)this.filter);
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiTMaterialFilter.png");
    }
}
