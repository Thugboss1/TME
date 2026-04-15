// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import mekanism.api.EnumColor;
import mekanism.common.OreDictCache;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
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
import mekanism.common.content.transporter.TOreDictFilter;

@SideOnly(Side.CLIENT)
public class GuiTOreDictFilter extends GuiOreDictFilter<TOreDictFilter, TileEntityLogisticalSorter>
{
    public GuiTOreDictFilter(final EntityPlayer player, final TileEntityLogisticalSorter tile, final int index) {
        super(player, tile);
        this.origFilter = (FILTER)((TileEntityLogisticalSorter)this.tileEntity).filters.get(index);
        this.filter = (FILTER)((TileEntityLogisticalSorter)this.tileEntity).filters.get(index).clone();
        this.updateStackList(((TOreDictFilter)this.filter).getOreDictName());
    }
    
    public GuiTOreDictFilter(final EntityPlayer player, final TileEntityLogisticalSorter tile) {
        super(player, tile);
        this.isNew = true;
        this.filter = (FILTER)new TOreDictFilter();
    }
    
    @Override
    protected void addButtons() {
        this.field_146292_n.add(this.saveButton = new GuiButton(0, this.field_147003_i + 47, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.save")));
        this.field_146292_n.add(this.deleteButton = new GuiButton(1, this.field_147003_i + 109, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.delete")));
        this.field_146292_n.add(this.backButton = new GuiButtonDisableableImage(2, this.field_147003_i + 5, this.field_147009_r + 5, 11, 11, 176, 11, -11, this.getGuiLocation()));
        this.field_146292_n.add(this.defaultButton = new GuiButtonDisableableImage(3, this.field_147003_i + 11, this.field_147009_r + 64, 11, 11, 199, 11, -11, this.getGuiLocation()));
        this.field_146292_n.add(this.checkboxButton = new GuiButtonDisableableImage(4, this.field_147003_i + 131, this.field_147009_r + 47, 12, 12, 187, 12, -12, this.getGuiLocation()));
        this.field_146292_n.add(this.colorButton = new GuiColorButton(5, this.field_147003_i + 12, this.field_147009_r + 44, 16, 16, () -> ((TOreDictFilter)this.filter).color));
    }
    
    @Override
    protected void sendPacketToServer(final int guiID) {
        Mekanism.packetHandler.sendToServer((IMessage)new PacketLogisticalSorterGui.LogisticalSorterGuiMessage(PacketLogisticalSorterGui.SorterGuiPacket.SERVER, Coord4D.get(this.tileEntity), guiID, 0, 0));
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiTOreDictFilter.png");
    }
    
    @Override
    protected void updateStackList(final String oreName) {
        this.iterStacks = OreDictCache.getOreDictStacks(oreName, false);
        this.stackSwitch = 0;
        this.stackIndex = -1;
    }
}
