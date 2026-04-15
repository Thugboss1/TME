// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import java.util.Arrays;
import java.util.List;
import java.io.IOException;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import mekanism.common.tile.TileEntityGasTank;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiEnergyInfo;
import mekanism.common.config.MekanismConfig;
import mekanism.generators.common.content.turbine.SynchronizedTurbineData;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.GuiRateBar;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.IGuiWrapper;
import mekanism.generators.client.gui.element.GuiTurbineTab;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerFilter;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.turbine.TileEntityTurbineCasing;
import mekanism.client.gui.GuiEmbeddedGaugeTile;

@SideOnly(Side.CLIENT)
public class GuiIndustrialTurbine extends GuiEmbeddedGaugeTile<TileEntityTurbineCasing>
{
    public GuiIndustrialTurbine(final InventoryPlayer inventory, final TileEntityTurbineCasing tile) {
        super((TileEntityContainerBlock)tile, (Container)new ContainerFilter(inventory, (TileEntityContainerBlock)tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement((GuiElement)new GuiTurbineTab((IGuiWrapper)this, (TileEntityTurbineCasing)this.tileEntity, GuiTurbineTab.TurbineTab.STAT, resource));
        this.addGuiElement((GuiElement)new GuiPowerBar((IGuiWrapper)this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 16));
        this.addGuiElement((GuiElement)new GuiRateBar((IGuiWrapper)this, (GuiRateBar.IRateInfoHandler)new GuiRateBar.IRateInfoHandler() {
            public String getTooltip() {
                return LangUtils.localize("gui.steamInput") + ": " + ((((TileEntityTurbineCasing)GuiIndustrialTurbine.this.tileEntity).structure == null) ? 0 : ((SynchronizedTurbineData)((TileEntityTurbineCasing)GuiIndustrialTurbine.this.tileEntity).structure).lastSteamInput) + " mB/t";
            }
            
            public double getLevel() {
                if (((TileEntityTurbineCasing)GuiIndustrialTurbine.this.tileEntity).structure == null) {
                    return 0.0;
                }
                final double rate = Math.min(((SynchronizedTurbineData)((TileEntityTurbineCasing)GuiIndustrialTurbine.this.tileEntity).structure).lowerVolume * ((SynchronizedTurbineData)((TileEntityTurbineCasing)GuiIndustrialTurbine.this.tileEntity).structure).clientDispersers * MekanismConfig.current().generators.turbineDisperserGasFlow.val(), ((SynchronizedTurbineData)((TileEntityTurbineCasing)GuiIndustrialTurbine.this.tileEntity).structure).vents * MekanismConfig.current().generators.turbineVentGasFlow.val());
                if (rate == 0.0) {
                    return 0.0;
                }
                return ((SynchronizedTurbineData)((TileEntityTurbineCasing)GuiIndustrialTurbine.this.tileEntity).structure).lastSteamInput / rate;
            }
        }, resource, 40, 13));
        this.addGuiElement((GuiElement)new GuiEnergyInfo(() -> {
            final double producing = (((TileEntityTurbineCasing)this.tileEntity).structure == null) ? 0.0 : (((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).clientFlow * (MekanismConfig.current().general.maxEnergyPerSteam.val() / 28.0) * Math.min(((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).blades, ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).coils * MekanismConfig.current().generators.turbineBladesPerCoil.val()));
            return Arrays.asList(LangUtils.localize("gui.storing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityTurbineCasing)this.tileEntity).getEnergy(), ((TileEntityTurbineCasing)this.tileEntity).getMaxEnergy()), LangUtils.localize("gui.producing") + ": " + MekanismUtils.getEnergyDisplay(producing) + "/t");
        }, (IGuiWrapper)this, resource));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 4, 4210752);
        this.field_146289_q.func_78276_b(((TileEntityTurbineCasing)this.tileEntity).func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(((TileEntityTurbineCasing)this.tileEntity).func_70005_c_()) / 2, 5, 4210752);
        if (((TileEntityTurbineCasing)this.tileEntity).structure != null) {
            final double energyMultiplier = MekanismConfig.current().general.maxEnergyPerSteam.val() / 28.0 * Math.min(((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).blades, ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).coils * MekanismConfig.current().generators.turbineBladesPerCoil.val());
            double rate = ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).lowerVolume * (((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).clientDispersers * MekanismConfig.current().generators.turbineDisperserGasFlow.val());
            rate = Math.min(rate, ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).vents * MekanismConfig.current().generators.turbineVentGasFlow.val());
            this.renderScaledText(LangUtils.localize("gui.production") + ": " + MekanismUtils.getEnergyDisplay(((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).clientFlow * energyMultiplier), 53, 26, 52480, 106);
            this.renderScaledText(LangUtils.localize("gui.flowRate") + ": " + ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).clientFlow + " mB/t", 53, 35, 52480, 106);
            this.renderScaledText(LangUtils.localize("gui.capacity") + ": " + ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).getFluidCapacity() + " mB", 53, 44, 52480, 106);
            this.renderScaledText(LangUtils.localize("gui.maxFlow") + ": " + rate + " mB/t", 53, 53, 52480, 106);
            final String name = LangUtils.localize(((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).dumpMode.getLangKey());
            this.renderScaledText(name, 156 - (int)(this.field_146289_q.func_78256_a(name) * this.getNeededScale(name, 66)), 73, 4210752, 66);
            final int xAxis = mouseX - this.field_147003_i;
            final int yAxis = mouseY - this.field_147009_r;
            if (xAxis >= 7 && xAxis <= 39 && yAxis >= 14 && yAxis <= 72) {
                this.displayTooltip((((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).fluidStored != null) ? (LangUtils.localizeFluidStack(((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).fluidStored) + ": " + ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).fluidStored.amount + "mB") : LangUtils.localize("gui.empty"), xAxis, yAxis);
            }
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        if (((TileEntityTurbineCasing)this.tileEntity).structure != null) {
            final int displayInt = (int)TileEntityGasTank.GasMode.chooseByMode(((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).dumpMode, (Object)142, (Object)150, (Object)158);
            this.func_73729_b(this.field_147003_i + 160, this.field_147009_r + 73, 176, displayInt, 8, 8);
            final int scaledFluidLevel = ((TileEntityTurbineCasing)this.tileEntity).getScaledFluidLevel(58L);
            if (scaledFluidLevel > 0) {
                this.displayGauge(7, 14, scaledFluidLevel, ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).fluidStored, 0);
                this.displayGauge(23, 14, scaledFluidLevel, ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).fluidStored, 1);
            }
        }
    }
    
    protected ResourceLocation getGaugeResource() {
        return this.getGuiLocation();
    }
    
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        super.func_73864_a(x, y, button);
        final int xAxis = x - this.field_147003_i;
        final int yAxis = y - this.field_147009_r;
        if (xAxis > 160 && xAxis < 169 && yAxis > 73 && yAxis < 82) {
            final TileNetworkList data = TileNetworkList.withContents(new Object[] { 0 });
            Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage((TileEntity)this.tileEntity, data));
            SoundHandler.playSound(SoundEvents.field_187909_gi);
        }
    }
    
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiIndustrialTurbine.png");
    }
}
