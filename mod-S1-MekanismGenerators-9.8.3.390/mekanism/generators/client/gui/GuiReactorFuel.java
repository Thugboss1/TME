// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import java.util.ArrayList;
import java.util.Arrays;
import mekanism.common.util.MekanismUtils;
import java.util.List;
import mekanism.api.gas.GasTank;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import java.io.IOException;
import mekanism.client.render.MekanismRenderer;
import mekanism.common.util.LangUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.generators.client.gui.element.GuiReactorTab;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiEnergyInfo;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerNull;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiTextField;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiReactorFuel extends GuiReactorInfo
{
    private GuiTextField injectionRateField;
    
    public GuiReactorFuel(final InventoryPlayer inventory, final TileEntityReactorController tile) {
        super(tile, (Container)new ContainerNull(inventory.field_70458_d, (TileEntityContainerBlock)tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement((GuiElement)new GuiEnergyInfo(() -> ((TileEntityReactorController)this.tileEntity).isFormed() ? Arrays.asList(LangUtils.localize("gui.storing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityReactorController)this.tileEntity).getEnergy(), ((TileEntityReactorController)this.tileEntity).getMaxEnergy()), LangUtils.localize("gui.producing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getPassiveGeneration(false, true)) + "/t") : new ArrayList<String>(), (IGuiWrapper)this, resource));
        this.addGuiElement((GuiElement)new GuiGasGauge(() -> ((TileEntityReactorController)this.tileEntity).deuteriumTank, GuiGauge.Type.SMALL, (IGuiWrapper)this, resource, 25, 64));
        this.addGuiElement((GuiElement)new GuiGasGauge(() -> ((TileEntityReactorController)this.tileEntity).fuelTank, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 79, 50));
        this.addGuiElement((GuiElement)new GuiGasGauge(() -> ((TileEntityReactorController)this.tileEntity).tritiumTank, GuiGauge.Type.SMALL, (IGuiWrapper)this, resource, 133, 64));
        this.addGuiElement((GuiElement)new GuiProgress((GuiProgress.IProgressInfoHandler)new GuiProgress.IProgressInfoHandler() {
            public double getProgress() {
                return ((TileEntityReactorController)GuiReactorFuel.this.tileEntity).getActive() ? 1.0 : 0.0;
            }
        }, GuiProgress.ProgressBar.SMALL_RIGHT, (IGuiWrapper)this, resource, 45, 75));
        this.addGuiElement((GuiElement)new GuiProgress((GuiProgress.IProgressInfoHandler)new GuiProgress.IProgressInfoHandler() {
            public double getProgress() {
                return ((TileEntityReactorController)GuiReactorFuel.this.tileEntity).getActive() ? 1.0 : 0.0;
            }
        }, GuiProgress.ProgressBar.SMALL_LEFT, (IGuiWrapper)this, resource, 99, 75));
        this.addGuiElement((GuiElement)new GuiReactorTab((IGuiWrapper)this, (TileEntityReactorController)this.tileEntity, GuiReactorTab.ReactorTab.HEAT, resource));
        this.addGuiElement((GuiElement)new GuiReactorTab((IGuiWrapper)this, (TileEntityReactorController)this.tileEntity, GuiReactorTab.ReactorTab.STAT, resource));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.field_146289_q.func_78276_b(((TileEntityReactorController)this.tileEntity).func_70005_c_(), 46, 6, 4210752);
        final String str = LangUtils.localize("gui.reactor.injectionRate") + ": " + ((((TileEntityReactorController)this.tileEntity).getReactor() == null) ? "None" : Integer.valueOf(((TileEntityReactorController)this.tileEntity).getReactor().getInjectionRate()));
        this.field_146289_q.func_78276_b(str, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(str) / 2, 35, 4210752);
        this.field_146289_q.func_78276_b("Edit Rate:", 50, 117, 4210752);
    }
    
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.injectionRateField.func_146194_f();
        MekanismRenderer.resetColor();
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.injectionRateField.func_146178_a();
    }
    
    public void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        this.injectionRateField.func_146192_a(mouseX, mouseY, button);
    }
    
    public void func_73869_a(final char c, final int i) throws IOException {
        if (!this.injectionRateField.func_146206_l() || i == 1) {
            super.func_73869_a(c, i);
        }
        if (i == 28 && this.injectionRateField.func_146206_l()) {
            this.setInjection();
        }
        if (Character.isDigit(c) || isTextboxKey(c, i)) {
            this.injectionRateField.func_146201_a(c, i);
        }
    }
    
    private void setInjection() {
        if (!this.injectionRateField.func_146179_b().isEmpty()) {
            int toUse = Math.max(0, Integer.parseInt(this.injectionRateField.func_146179_b()));
            toUse -= toUse % 2;
            final TileNetworkList data = TileNetworkList.withContents(new Object[] { 0, toUse });
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage((TileEntity)this.tileEntity, data));
            this.injectionRateField.func_146180_a("");
        }
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final String prevRad = (this.injectionRateField != null) ? this.injectionRateField.func_146179_b() : "";
        (this.injectionRateField = new GuiTextField(0, this.field_146289_q, this.field_147003_i + 98, this.field_147009_r + 115, 26, 11)).func_146203_f(2);
        this.injectionRateField.func_146180_a(prevRad);
    }
}
