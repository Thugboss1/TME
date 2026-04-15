// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import net.minecraftforge.fluids.FluidTank;
import mekanism.api.gas.GasTank;
import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketTileEntity;
import mekanism.api.TileNetworkList;
import mekanism.common.Mekanism;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiRedstoneControl;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerRotaryCondensentrator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityRotaryCondensentrator;

@SideOnly(Side.CLIENT)
public class GuiRotaryCondensentrator extends GuiMekanismTile<TileEntityRotaryCondensentrator>
{
    private GuiButton toggleButton;
    
    public GuiRotaryCondensentrator(final InventoryPlayer inventory, final TileEntityRotaryCondensentrator tile) {
        super(tile, new ContainerRotaryCondensentrator(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 4, 24).with(GuiSlot.SlotOverlay.PLUS));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 4, 55).with(GuiSlot.SlotOverlay.MINUS));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 24));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 55));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 154, 4).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String usage = MekanismUtils.getEnergyDisplay(((TileEntityRotaryCondensentrator)this.tileEntity).clientEnergyUsed);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + usage + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityRotaryCondensentrator)this.tileEntity).getMaxEnergy() - ((TileEntityRotaryCondensentrator)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiFluidGauge(() -> ((TileEntityRotaryCondensentrator)this.tileEntity).fluidTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 133, 13));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityRotaryCondensentrator)this.tileEntity).gasTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 25, 13));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityRotaryCondensentrator)GuiRotaryCondensentrator.this.tileEntity).getActive() ? 1.0 : 0.0;
            }
            
            @Override
            public boolean isActive() {
                return ((TileEntityRotaryCondensentrator)GuiRotaryCondensentrator.this.tileEntity).mode == 0;
            }
        }, GuiProgress.ProgressBar.LARGE_RIGHT, this, resource, 62, 38));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityRotaryCondensentrator)GuiRotaryCondensentrator.this.tileEntity).getActive() ? 1.0 : 0.0;
            }
            
            @Override
            public boolean isActive() {
                return ((TileEntityRotaryCondensentrator)GuiRotaryCondensentrator.this.tileEntity).mode == 1;
            }
        }, GuiProgress.ProgressBar.LARGE_LEFT, this, resource, 62, 38));
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(this.toggleButton = new GuiButtonDisableableImage(0, this.field_147003_i + 4, this.field_147009_r + 4, 18, 18, 176, 18, -18, this.getGuiLocation()));
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == this.toggleButton.field_146127_k) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, TileNetworkList.withContents(0)));
        }
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(this.tileEntity.func_70005_c_()) / 2, 4, 4210752);
        this.field_146289_q.func_78276_b((((TileEntityRotaryCondensentrator)this.tileEntity).mode == 0) ? LangUtils.localize("gui.condensentrating") : LangUtils.localize("gui.decondensentrating"), 6, this.field_147000_g - 94 + 2, 4210752);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (this.toggleButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.rotaryCondensentrator.toggleOperation"), xAxis, yAxis);
        }
        else if (xAxis >= 116 && xAxis <= 168 && yAxis >= 76 && yAxis <= 80) {
            this.displayTooltip(MekanismUtils.getEnergyDisplay(((TileEntityRotaryCondensentrator)this.tileEntity).getEnergy(), ((TileEntityRotaryCondensentrator)this.tileEntity).getMaxEnergy()), xAxis, yAxis);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        final int displayInt = ((TileEntityRotaryCondensentrator)this.tileEntity).getScaledEnergyLevel(52);
        this.func_73729_b(this.field_147003_i + 116, this.field_147009_r + 76, 176, 36, displayInt, 4);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiRotaryCondensentrator.png");
    }
}
