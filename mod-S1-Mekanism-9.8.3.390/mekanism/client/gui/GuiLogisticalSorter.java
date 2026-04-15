// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.api.EnumColor;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;
import mekanism.common.network.PacketTileEntity;
import mekanism.client.gui.button.GuiColorButton;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.sound.SoundHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import javax.annotation.Nullable;
import net.minecraft.util.SoundEvent;
import java.io.IOException;
import mekanism.common.content.filter.IModIDFilter;
import mekanism.common.content.filter.IMaterialFilter;
import mekanism.common.content.filter.IOreDictFilter;
import net.minecraft.init.SoundEvents;
import mekanism.common.network.PacketLogisticalSorterGui;
import mekanism.common.content.filter.IItemStackFilter;
import mekanism.api.TileNetworkList;
import mekanism.common.content.filter.IFilter;
import mekanism.common.HashList;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerNull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.content.transporter.TransporterFilter;
import mekanism.common.tile.TileEntityLogisticalSorter;

@SideOnly(Side.CLIENT)
public class GuiLogisticalSorter extends GuiFilterHolder<TileEntityLogisticalSorter, TransporterFilter>
{
    private GuiButton singleItemButton;
    private GuiButton roundRobinButton;
    private GuiButton autoEjectButton;
    private GuiButton colorButton;
    
    public GuiLogisticalSorter(final EntityPlayer player, final TileEntityLogisticalSorter tile) {
        super(tile, new ContainerNull(player, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
    }
    
    private boolean overUpArrow(final int xAxis, final int yAxis, final int arrowX, final int yStart) {
        return xAxis >= arrowX && xAxis <= arrowX + 10 && yAxis >= yStart + 14 && yAxis <= yStart + 20;
    }
    
    private boolean overDownArrow(final int xAxis, final int yAxis, final int arrowX, final int yStart) {
        return xAxis >= arrowX && xAxis <= arrowX + 10 && yAxis >= yStart + 21 && yAxis <= yStart + 27;
    }
    
    @Override
    protected HashList<TransporterFilter> getFilters() {
        return ((TileEntityLogisticalSorter)this.tileEntity).filters;
    }
    
    public void func_73864_a(final int mouseX, final int mouseY, final int mouseBtn) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseBtn);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (mouseBtn == 0) {
            if (xAxis >= 154 && xAxis <= 166 && yAxis >= this.getScroll() + 18 && yAxis <= this.getScroll() + 18 + 15) {
                if (this.needsScrollBars()) {
                    this.dragOffset = yAxis - (this.getScroll() + 18);
                    this.isDragging = true;
                }
                else {
                    this.scroll = 0.0f;
                }
            }
            for (int i = 0; i < 4; ++i) {
                final int index = this.getFilterIndex() + i;
                final IFilter filter = ((TileEntityLogisticalSorter)this.tileEntity).filters.get(index);
                if (filter != null) {
                    final int yStart = i * 29 + 18;
                    if (xAxis >= 56 && xAxis <= 152 && yAxis >= yStart && yAxis <= yStart + 29) {
                        final int arrowX = 140;
                        if (index > 0 && this.overUpArrow(xAxis, yAxis, arrowX, yStart)) {
                            this.sendDataFromClick(TileNetworkList.withContents(3, index));
                            return;
                        }
                        if (index < ((TileEntityLogisticalSorter)this.tileEntity).filters.size() - 1 && this.overDownArrow(xAxis, yAxis, arrowX, yStart)) {
                            this.sendDataFromClick(TileNetworkList.withContents(4, index));
                            return;
                        }
                        if (filter instanceof IItemStackFilter) {
                            this.sendPacket(PacketLogisticalSorterGui.SorterGuiPacket.SERVER_INDEX, 1, index, SoundEvents.field_187909_gi);
                        }
                        else if (filter instanceof IOreDictFilter) {
                            this.sendPacket(PacketLogisticalSorterGui.SorterGuiPacket.SERVER_INDEX, 2, index, SoundEvents.field_187909_gi);
                        }
                        else if (filter instanceof IMaterialFilter) {
                            this.sendPacket(PacketLogisticalSorterGui.SorterGuiPacket.SERVER_INDEX, 3, index, SoundEvents.field_187909_gi);
                        }
                        else if (filter instanceof IModIDFilter) {
                            this.sendPacket(PacketLogisticalSorterGui.SorterGuiPacket.SERVER_INDEX, 5, index, SoundEvents.field_187909_gi);
                        }
                    }
                }
            }
        }
        if (this.colorButton.func_146115_a() && mouseBtn == 1) {
            this.sendDataFromClick(TileNetworkList.withContents(0, 1));
        }
    }
    
    private void sendPacket(final PacketLogisticalSorterGui.SorterGuiPacket type, final int guiID, final int extra, @Nullable final SoundEvent sound) {
        Mekanism.packetHandler.sendToServer((IMessage)new PacketLogisticalSorterGui.LogisticalSorterGuiMessage(type, Coord4D.get(this.tileEntity), guiID, extra, 0));
        if (sound != null) {
            SoundHandler.playSound(sound);
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiLogisticalSorter.png");
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(new GuiButton(0, this.field_147003_i + 56, this.field_147009_r + 136, 96, 20, LangUtils.localize("gui.newFilter")));
        this.field_146292_n.add(this.singleItemButton = new GuiButtonDisableableImage(1, this.field_147003_i + 12, this.field_147009_r + 58, 14, 14, 204, 14, -14, this.getGuiLocation()));
        this.field_146292_n.add(this.roundRobinButton = new GuiButtonDisableableImage(2, this.field_147003_i + 12, this.field_147009_r + 84, 14, 14, 190, 14, -14, this.getGuiLocation()));
        this.field_146292_n.add(this.autoEjectButton = new GuiButtonDisableableImage(3, this.field_147003_i + 12, this.field_147009_r + 110, 14, 14, 176, 14, -14, this.getGuiLocation()));
        this.field_146292_n.add(this.colorButton = new GuiColorButton(4, this.field_147003_i + 13, this.field_147009_r + 137, 16, 16, () -> ((TileEntityLogisticalSorter)this.tileEntity).color));
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == 0) {
            this.sendPacket(PacketLogisticalSorterGui.SorterGuiPacket.SERVER, 4, 0, null);
        }
        else if (guibutton.field_146127_k == this.singleItemButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(5)));
        }
        else if (guibutton.field_146127_k == this.roundRobinButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(2)));
        }
        else if (guibutton.field_146127_k == this.autoEjectButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(1)));
        }
        else if (guibutton.field_146127_k == this.colorButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(0, Keyboard.isKeyDown(42) ? 2 : 0)));
        }
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 43, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.filters") + ":", 11, 19, 52480);
        this.field_146289_q.func_78276_b("T: " + ((TileEntityLogisticalSorter)this.tileEntity).filters.size(), 11, 28, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("mekanism.gui.logisticalSorter.singleItem") + ":", 12, 48, 52480);
        this.field_146289_q.func_78276_b(LangUtils.transOnOff(((TileEntityLogisticalSorter)this.tileEntity).singleItem), 27, 60, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("mekanism.gui.logisticalSorter.roundRobin") + ":", 12, 74, 52480);
        this.field_146289_q.func_78276_b(LangUtils.transOnOff(((TileEntityLogisticalSorter)this.tileEntity).roundRobin), 27, 86, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("mekanism.gui.logisticalSorter.autoEject") + ":", 12, 100, 52480);
        this.field_146289_q.func_78276_b(LangUtils.transOnOff(((TileEntityLogisticalSorter)this.tileEntity).autoEject), 27, 112, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("mekanism.gui.logisticalSorter.default") + ":", 12, 126, 52480);
        for (int i = 0; i < 4; ++i) {
            if (((TileEntityLogisticalSorter)this.tileEntity).filters.get(this.getFilterIndex() + i) != null) {
                final TransporterFilter filter = ((TileEntityLogisticalSorter)this.tileEntity).filters.get(this.getFilterIndex() + i);
                final int yStart = i * 29 + 18;
                if (filter instanceof IItemStackFilter) {
                    final IItemStackFilter itemFilter = (IItemStackFilter)filter;
                    this.renderItem(itemFilter.getItemStack(), 59, yStart + 3);
                    this.field_146289_q.func_78276_b(LangUtils.localize("gui.itemFilter"), 78, yStart + 2, 4210752);
                    this.field_146289_q.func_78276_b((filter.color != null) ? filter.color.getColoredName() : LangUtils.localize("gui.none"), 78, yStart + 11, 4210752);
                }
                else if (filter instanceof IOreDictFilter) {
                    final IOreDictFilter oreFilter = (IOreDictFilter)filter;
                    if (!this.oreDictStacks.containsKey(oreFilter)) {
                        this.updateStackList(oreFilter);
                    }
                    this.renderItem(this.oreDictStacks.get(filter).renderStack, 59, yStart + 3);
                    this.field_146289_q.func_78276_b(LangUtils.localize("gui.oredictFilter"), 78, yStart + 2, 4210752);
                    this.field_146289_q.func_78276_b((filter.color != null) ? filter.color.getColoredName() : LangUtils.localize("gui.none"), 78, yStart + 11, 4210752);
                }
                else if (filter instanceof IMaterialFilter) {
                    final IMaterialFilter itemFilter2 = (IMaterialFilter)filter;
                    this.renderItem(itemFilter2.getMaterialItem(), 59, yStart + 3);
                    this.field_146289_q.func_78276_b(LangUtils.localize("gui.materialFilter"), 78, yStart + 2, 4210752);
                    this.field_146289_q.func_78276_b((filter.color != null) ? filter.color.getColoredName() : LangUtils.localize("gui.none"), 78, yStart + 11, 4210752);
                }
                else if (filter instanceof IModIDFilter) {
                    final IModIDFilter modFilter = (IModIDFilter)filter;
                    if (!this.modIDStacks.containsKey(modFilter)) {
                        this.updateStackList(modFilter);
                    }
                    this.renderItem(this.modIDStacks.get(filter).renderStack, 59, yStart + 3);
                    this.field_146289_q.func_78276_b(LangUtils.localize("gui.modIDFilter"), 78, yStart + 2, 4210752);
                    this.field_146289_q.func_78276_b((filter.color != null) ? filter.color.getColoredName() : LangUtils.localize("gui.none"), 78, yStart + 11, 4210752);
                }
                final int arrowX = 140;
                if (this.getFilterIndex() + i > 0 && this.overUpArrow(xAxis, yAxis, arrowX, yStart)) {
                    this.displayTooltip(LangUtils.localize("gui.moveUp"), xAxis, yAxis);
                }
                if (this.getFilterIndex() + i < ((TileEntityLogisticalSorter)this.tileEntity).filters.size() - 1 && this.overDownArrow(xAxis, yAxis, arrowX, yStart)) {
                    this.displayTooltip(LangUtils.localize("gui.moveDown"), xAxis, yAxis);
                }
            }
        }
        if (this.colorButton.func_146115_a()) {
            if (((TileEntityLogisticalSorter)this.tileEntity).color != null) {
                this.displayTooltip(((TileEntityLogisticalSorter)this.tileEntity).color.getColoredName(), xAxis, yAxis);
            }
            else {
                this.displayTooltip(LangUtils.localize("gui.none"), xAxis, yAxis);
            }
        }
        else if (this.autoEjectButton.func_146115_a()) {
            this.displayTooltips(MekanismUtils.splitTooltip(LangUtils.localize("mekanism.gui.logisticalSorter.autoEject.tooltip"), ItemStack.field_190927_a), xAxis, yAxis);
        }
        else if (this.roundRobinButton.func_146115_a()) {
            this.displayTooltips(MekanismUtils.splitTooltip(LangUtils.localize("mekanism.gui.logisticalSorter.roundRobin.tooltip"), ItemStack.field_190927_a), xAxis, yAxis);
        }
        else if (this.singleItemButton.func_146115_a()) {
            this.displayTooltips(MekanismUtils.splitTooltip(LangUtils.localize("mekanism.gui.logisticalSorter.singleItem.tooltip"), ItemStack.field_190927_a), xAxis, yAxis);
        }
        super.func_146979_b(mouseX, mouseY);
    }
}
