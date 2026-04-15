// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;
import mekanism.common.content.miner.MinerFilter;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.network.PacketDigitalMinerGui;
import mekanism.common.Mekanism;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import net.minecraft.client.gui.GuiButton;
import mekanism.common.util.LangUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityDigitalMiner;
import mekanism.common.content.miner.MMaterialFilter;

@SideOnly(Side.CLIENT)
public class GuiMMaterialFilter extends GuiMaterialFilter<MMaterialFilter, TileEntityDigitalMiner>
{
    public GuiMMaterialFilter(final EntityPlayer player, final TileEntityDigitalMiner tile, final int index) {
        super(player, tile);
        this.origFilter = (FILTER)((TileEntityDigitalMiner)this.tileEntity).filters.get(index);
        this.filter = (FILTER)((TileEntityDigitalMiner)this.tileEntity).filters.get(index).clone();
    }
    
    public GuiMMaterialFilter(final EntityPlayer player, final TileEntityDigitalMiner tile) {
        super(player, tile);
        this.isNew = true;
        this.filter = (FILTER)new MMaterialFilter();
    }
    
    @Override
    protected void addButtons() {
        this.field_146292_n.add(this.saveButton = new GuiButton(0, this.field_147003_i + 27, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.save")));
        this.field_146292_n.add(this.deleteButton = new GuiButton(1, this.field_147003_i + 89, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.delete")));
        this.field_146292_n.add(this.backButton = new GuiButtonDisableableImage(2, this.field_147003_i + 5, this.field_147009_r + 5, 11, 11, 176, 11, -11, this.getGuiLocation()));
        this.field_146292_n.add(this.replaceButton = new GuiButtonDisableableImage(3, this.field_147003_i + 148, this.field_147009_r + 45, 14, 14, 199, 14, -14, this.getGuiLocation()));
    }
    
    @Override
    protected void sendPacketToServer(final int guiID) {
        Mekanism.packetHandler.sendToServer((IMessage)new PacketDigitalMinerGui.DigitalMinerGuiMessage(PacketDigitalMinerGui.MinerGuiPacket.SERVER, Coord4D.get(this.tileEntity), guiID, 0, 0));
    }
    
    @Override
    protected void drawForegroundLayer(final int mouseX, final int mouseY) {
        if (!((MMaterialFilter)this.filter).getMaterialItem().func_190926_b()) {
            this.renderScaledText(((MMaterialFilter)this.filter).getMaterialItem().func_82833_r(), 35, 41, 52480, 107);
        }
        this.drawMinerForegroundLayer(mouseX, mouseY, ((MMaterialFilter)this.filter).getMaterialItem());
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        if (button == 0) {
            final int xAxis = mouseX - this.field_147003_i;
            final int yAxis = mouseY - this.field_147009_r;
            if (this.overTypeInput(xAxis, yAxis)) {
                this.materialMouseClicked();
            }
            else {
                this.minerFilterClickCommon(xAxis, yAxis, (MinerFilter)this.filter);
            }
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiMMaterialFilter.png");
    }
}
