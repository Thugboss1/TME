// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import mekanism.common.OreDictCache;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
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
import mekanism.common.content.miner.MOreDictFilter;

@SideOnly(Side.CLIENT)
public class GuiMOreDictFilter extends GuiOreDictFilter<MOreDictFilter, TileEntityDigitalMiner>
{
    public GuiMOreDictFilter(final EntityPlayer player, final TileEntityDigitalMiner tile, final int index) {
        super(player, tile);
        this.origFilter = (FILTER)((TileEntityDigitalMiner)this.tileEntity).filters.get(index);
        this.filter = (FILTER)((TileEntityDigitalMiner)this.tileEntity).filters.get(index).clone();
        this.updateStackList(((MOreDictFilter)this.filter).getOreDictName());
    }
    
    public GuiMOreDictFilter(final EntityPlayer player, final TileEntityDigitalMiner tile) {
        super(player, tile);
        this.isNew = true;
        this.filter = (FILTER)new MOreDictFilter();
    }
    
    @Override
    protected void addButtons() {
        this.field_146292_n.add(this.saveButton = new GuiButton(0, this.field_147003_i + 27, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.save")));
        this.field_146292_n.add(this.deleteButton = new GuiButton(1, this.field_147003_i + 89, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.delete")));
        this.field_146292_n.add(this.backButton = new GuiButtonDisableableImage(2, this.field_147003_i + 5, this.field_147009_r + 5, 11, 11, 176, 11, -11, this.getGuiLocation()));
        this.field_146292_n.add(this.replaceButton = new GuiButtonDisableableImage(3, this.field_147003_i + 148, this.field_147009_r + 45, 14, 14, 199, 14, -14, this.getGuiLocation()));
        this.field_146292_n.add(this.checkboxButton = new GuiButtonDisableableImage(4, this.field_147003_i + 131, this.field_147009_r + 47, 12, 12, 187, 12, -12, this.getGuiLocation()));
    }
    
    @Override
    protected void sendPacketToServer(final int guiID) {
        Mekanism.packetHandler.sendToServer((IMessage)new PacketDigitalMinerGui.DigitalMinerGuiMessage(PacketDigitalMinerGui.MinerGuiPacket.SERVER, Coord4D.get(this.tileEntity), guiID, 0, 0));
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiMOreDictFilter.png");
    }
    
    @Override
    protected void updateStackList(final String oreName) {
        this.iterStacks = OreDictCache.getOreDictStacks(oreName, true);
        this.stackSwitch = 0;
        this.stackIndex = -1;
    }
}
