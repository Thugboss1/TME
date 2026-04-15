// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import net.minecraftforge.fluids.FluidTank;
import mekanism.api.gas.GasTank;
import mekanism.common.tile.TileEntityGasTank;
import java.io.IOException;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.tab.GuiUpgradeTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerElectrolyticSeparator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityElectrolyticSeparator;

@SideOnly(Side.CLIENT)
public class GuiElectrolyticSeparator extends GuiMekanismTile<TileEntityElectrolyticSeparator>
{
    public GuiElectrolyticSeparator(final InventoryPlayer inventory, final TileEntityElectrolyticSeparator tile) {
        super(tile, new ContainerElectrolyticSeparator(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiUpgradeTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String usage = MekanismUtils.getEnergyDisplay(((TileEntityElectrolyticSeparator)this.tileEntity).clientEnergyUsed);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + usage + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityElectrolyticSeparator)this.tileEntity).getMaxEnergy() - ((TileEntityElectrolyticSeparator)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiFluidGauge(() -> ((TileEntityElectrolyticSeparator)this.tileEntity).fluidTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 5, 10));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityElectrolyticSeparator)this.tileEntity).leftTank, GuiGauge.Type.SMALL, (IGuiWrapper)this, resource, 58, 18));
        this.addGuiElement(new GuiGasGauge(() -> ((TileEntityElectrolyticSeparator)this.tileEntity).rightTank, GuiGauge.Type.SMALL, (IGuiWrapper)this, resource, 100, 18));
        this.addGuiElement(new GuiPowerBar(this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 15));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 25, 34));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 58, 51));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 100, 51));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 142, 34).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiProgress(new GuiProgress.IProgressInfoHandler() {
            @Override
            public double getProgress() {
                return ((TileEntityElectrolyticSeparator)GuiElectrolyticSeparator.this.tileEntity).getActive() ? 1.0 : 0.0;
            }
        }, GuiProgress.ProgressBar.BI, this, resource, 78, 29));
    }
    
    @Override
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        super.func_73864_a(x, y, button);
        final int xAxis = x - this.field_147003_i;
        final int yAxis = y - this.field_147009_r;
        if (xAxis > 8 && xAxis < 17 && yAxis > 73 && yAxis < 82) {
            final TileNetworkList data = TileNetworkList.withContents(0);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
            SoundHandler.playSound(SoundEvents.field_187909_gi);
        }
        else if (xAxis > 160 && xAxis < 169 && yAxis > 73 && yAxis < 82) {
            final TileNetworkList data = TileNetworkList.withContents(1);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
            SoundHandler.playSound(SoundEvents.field_187909_gi);
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiElectrolyticSeparator.png");
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 45, 6, 4210752);
        String name = LangUtils.localize(((TileEntityElectrolyticSeparator)this.tileEntity).dumpLeft.getLangKey());
        this.renderScaledText(name, 21, 73, 4210752, 66);
        name = LangUtils.localize(((TileEntityElectrolyticSeparator)this.tileEntity).dumpRight.getLangKey());
        this.renderScaledText(name, 156 - (int)(this.field_146289_q.func_78256_a(name) * this.getNeededScale(name, 66)), 73, 4210752, 66);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.func_73729_b(this.field_147003_i + 8, this.field_147009_r + 73, 176, (int)TileEntityGasTank.GasMode.chooseByMode(((TileEntityElectrolyticSeparator)this.tileEntity).dumpLeft, 52, 60, 68), 8, 8);
        this.func_73729_b(this.field_147003_i + 160, this.field_147009_r + 73, 176, (int)TileEntityGasTank.GasMode.chooseByMode(((TileEntityElectrolyticSeparator)this.tileEntity).dumpRight, 52, 60, 68), 8, 8);
    }
}
