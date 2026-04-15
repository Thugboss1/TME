// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import mekanism.client.render.MekanismRenderer;
import java.io.IOException;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiHeatInfo;
import java.util.Collections;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.UnitDisplayUtils;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerResistiveHeater;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityResistiveHeater;

@SideOnly(Side.CLIENT)
public class GuiResistiveHeater extends GuiMekanismTile<TileEntityResistiveHeater>
{
    private GuiTextField energyUsageField;
    private GuiButton checkboxButton;
    
    public GuiResistiveHeater(final InventoryPlayer inventory, final TileEntityResistiveHeater tile) {
        super(tile, new ContainerResistiveHeater(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiPowerBar(this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 15));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.POWER, this, resource, 14, 34).with(GuiSlot.SlotOverlay.POWER));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String multiplier = MekanismUtils.getEnergyDisplay(((TileEntityResistiveHeater)this.tileEntity).energyUsage);
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + multiplier + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityResistiveHeater)this.tileEntity).getMaxEnergy() - ((TileEntityResistiveHeater)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiHeatInfo(() -> {
            final UnitDisplayUtils.TemperatureUnit unit = UnitDisplayUtils.TemperatureUnit.values()[MekanismConfig.current().general.tempUnit.val().ordinal()];
            final String environment = UnitDisplayUtils.getDisplayShort(((TileEntityResistiveHeater)this.tileEntity).lastEnvironmentLoss * unit.intervalSize, false, unit);
            return Collections.singletonList(LangUtils.localize("gui.dissipated") + ": " + environment + "/t");
        }, this, resource));
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        final String prevEnergyUsage = (this.energyUsageField != null) ? this.energyUsageField.func_146179_b() : "";
        (this.energyUsageField = new GuiTextField(0, this.field_146289_q, this.field_147003_i + 49, this.field_147009_r + 52, 66, 11)).func_146203_f(7);
        this.energyUsageField.func_146185_a(false);
        this.energyUsageField.func_146180_a(prevEnergyUsage);
        this.field_146292_n.add(this.checkboxButton = new GuiButtonDisableableImage(1, this.field_147003_i + 116, this.field_147009_r + 51, 11, 11, this.field_146999_f, 11, -11, this.getGuiLocation()));
    }
    
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == this.checkboxButton.field_146127_k) {
            this.setEnergyUsage();
        }
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(this.tileEntity.func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 94 + 2, 4210752);
        this.renderScaledText(LangUtils.localize("gui.temp") + ": " + MekanismUtils.getTemperatureDisplay(((TileEntityResistiveHeater)this.tileEntity).temperature, UnitDisplayUtils.TemperatureUnit.AMBIENT), 50, 25, 52480, 76);
        this.renderScaledText(LangUtils.localize("gui.usage") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityResistiveHeater)this.tileEntity).energyUsage) + "/t", 50, 41, 52480, 76);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.energyUsageField.func_146194_f();
        MekanismRenderer.resetColor();
    }
    
    private void setEnergyUsage() {
        if (!this.energyUsageField.func_146179_b().isEmpty()) {
            final int toUse = Integer.parseInt(this.energyUsageField.func_146179_b());
            final TileNetworkList data = TileNetworkList.withContents(toUse);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
            this.energyUsageField.func_146180_a("");
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.energyUsageField.func_146178_a();
    }
    
    public void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        this.energyUsageField.func_146192_a(mouseX, mouseY, button);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiResistiveHeater.png");
    }
    
    public void func_73869_a(final char c, final int i) throws IOException {
        if (!this.energyUsageField.func_146206_l() || i == 1) {
            super.func_73869_a(c, i);
        }
        if (this.energyUsageField.func_146206_l() && i == 28) {
            this.setEnergyUsage();
            return;
        }
        if (Character.isDigit(c) || GuiMekanism.isTextboxKey(c, i)) {
            this.energyUsageField.func_146201_a(c, i);
        }
    }
}
