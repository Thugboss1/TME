// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import java.io.IOException;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.tab.GuiAmplifierTab;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import mekanism.client.gui.element.gauge.GuiNumberGauge;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerLaserAmplifier;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.gui.GuiTextField;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityLaserAmplifier;

@SideOnly(Side.CLIENT)
public class GuiLaserAmplifier extends GuiMekanismTile<TileEntityLaserAmplifier>
{
    private GuiTextField minField;
    private GuiTextField maxField;
    private GuiTextField timerField;
    
    public GuiLaserAmplifier(final InventoryPlayer inventory, final TileEntityLaserAmplifier tile) {
        super(tile, new ContainerLaserAmplifier(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiNumberGauge(new GuiNumberGauge.INumberInfoHandler() {
            @Override
            public TextureAtlasSprite getIcon() {
                return MekanismRenderer.energyIcon;
            }
            
            @Override
            public double getLevel() {
                return ((TileEntityLaserAmplifier)GuiLaserAmplifier.this.tileEntity).collectedEnergy;
            }
            
            @Override
            public double getMaxLevel() {
                return 5.0E9;
            }
            
            @Override
            public String getText(final double level) {
                return LangUtils.localize("gui.storing") + ": " + MekanismUtils.getEnergyDisplay(level, ((TileEntityLaserAmplifier)GuiLaserAmplifier.this.tileEntity).getMaxEnergy());
            }
        }, GuiGauge.Type.STANDARD, this, resource, 6, 10));
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiAmplifierTab(this, (TileEntityLaserAmplifier)this.tileEntity, resource));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 55, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        this.field_146289_q.func_78276_b((((TileEntityLaserAmplifier)this.tileEntity).time > 0) ? (LangUtils.localize("gui.delay") + ": " + ((TileEntityLaserAmplifier)this.tileEntity).time + "t") : LangUtils.localize("gui.noDelay"), 26, 30, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.min") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityLaserAmplifier)this.tileEntity).minThreshold), 26, 45, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.max") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityLaserAmplifier)this.tileEntity).maxThreshold), 26, 60, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.minField.func_146194_f();
        this.maxField.func_146194_f();
        this.timerField.func_146194_f();
        MekanismRenderer.resetColor();
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.minField.func_146178_a();
        this.maxField.func_146178_a();
        this.timerField.func_146178_a();
    }
    
    public void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        this.minField.func_146192_a(mouseX, mouseY, button);
        this.maxField.func_146192_a(mouseX, mouseY, button);
        this.timerField.func_146192_a(mouseX, mouseY, button);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiBlank.png");
    }
    
    public void func_73869_a(final char c, final int i) throws IOException {
        if ((!this.minField.func_146206_l() && !this.maxField.func_146206_l() && !this.timerField.func_146206_l()) || i == 1) {
            super.func_73869_a(c, i);
        }
        if (i == 28) {
            if (this.minField.func_146206_l()) {
                this.setMinThreshold();
            }
            if (this.maxField.func_146206_l()) {
                this.setMaxThreshold();
            }
            if (this.timerField.func_146206_l()) {
                this.setTime();
            }
        }
        if (Character.isDigit(c) || c == '.' || c == 'E' || GuiMekanism.isTextboxKey(c, i)) {
            this.minField.func_146201_a(c, i);
            this.maxField.func_146201_a(c, i);
            if (c != '.' && c != 'E') {
                this.timerField.func_146201_a(c, i);
            }
        }
    }
    
    private void setMinThreshold() {
        if (!this.minField.func_146179_b().isEmpty()) {
            double toUse;
            try {
                toUse = Math.max(0.0, Double.parseDouble(this.minField.func_146179_b()));
            }
            catch (final Exception e) {
                this.minField.func_146180_a("");
                return;
            }
            final TileNetworkList data = TileNetworkList.withContents(0, toUse);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
            this.minField.func_146180_a("");
        }
    }
    
    private void setMaxThreshold() {
        if (!this.maxField.func_146179_b().isEmpty()) {
            double toUse;
            try {
                toUse = Math.max(0.0, Double.parseDouble(this.maxField.func_146179_b()));
            }
            catch (final Exception e) {
                this.maxField.func_146180_a("");
                return;
            }
            final TileNetworkList data = TileNetworkList.withContents(1, toUse);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
            this.maxField.func_146180_a("");
        }
    }
    
    private void setTime() {
        if (!this.timerField.func_146179_b().isEmpty()) {
            final int toUse = Math.max(0, Integer.parseInt(this.timerField.func_146179_b()));
            final TileNetworkList data = TileNetworkList.withContents(2, toUse);
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
            this.timerField.func_146180_a("");
        }
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final String prevTime = (this.timerField != null) ? this.timerField.func_146179_b() : "";
        (this.timerField = new GuiTextField(0, this.field_146289_q, this.field_147003_i + 96, this.field_147009_r + 28, 36, 11)).func_146203_f(4);
        this.timerField.func_146180_a(prevTime);
        final String prevMin = (this.minField != null) ? this.minField.func_146179_b() : "";
        (this.minField = new GuiTextField(1, this.field_146289_q, this.field_147003_i + 96, this.field_147009_r + 43, 72, 11)).func_146203_f(10);
        this.minField.func_146180_a(prevMin);
        final String prevMax = (this.maxField != null) ? this.maxField.func_146179_b() : "";
        (this.maxField = new GuiTextField(2, this.field_146289_q, this.field_147003_i + 96, this.field_147009_r + 58, 72, 11)).func_146203_f(10);
        this.maxField.func_146180_a(prevMax);
    }
}
