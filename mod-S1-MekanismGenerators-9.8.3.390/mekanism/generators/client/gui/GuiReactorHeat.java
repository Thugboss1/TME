// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import java.util.ArrayList;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import java.util.List;
import net.minecraftforge.fluids.FluidTank;
import mekanism.api.energy.IStrictEnergyStorage;
import net.minecraft.util.ResourceLocation;
import mekanism.generators.client.gui.element.GuiReactorTab;
import mekanism.client.gui.element.gauge.GuiEnergyGauge;
import mekanism.client.gui.element.gauge.GuiFluidGauge;
import mekanism.client.gui.element.GuiProgress;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.UnitDisplayUtils;
import mekanism.client.render.MekanismRenderer;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import mekanism.client.gui.element.gauge.GuiNumberGauge;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiEnergyInfo;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerNull;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiReactorHeat extends GuiReactorInfo
{
    public GuiReactorHeat(final InventoryPlayer inventory, final TileEntityReactorController tile) {
        super(tile, (Container)new ContainerNull(inventory.field_70458_d, (TileEntityContainerBlock)tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement((GuiElement)new GuiEnergyInfo(() -> ((TileEntityReactorController)this.tileEntity).isFormed() ? Arrays.asList(LangUtils.localize("gui.storing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityReactorController)this.tileEntity).getEnergy(), ((TileEntityReactorController)this.tileEntity).getMaxEnergy()), LangUtils.localize("gui.producing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getPassiveGeneration(false, true)) + "/t") : new ArrayList<String>(), (IGuiWrapper)this, resource));
        this.addGuiElement((GuiElement)new GuiNumberGauge((GuiNumberGauge.INumberInfoHandler)new GuiNumberGauge.INumberInfoHandler() {
            public TextureAtlasSprite getIcon() {
                return MekanismRenderer.getBaseFluidTexture(FluidRegistry.LAVA, MekanismRenderer.FluidType.STILL);
            }
            
            public double getLevel() {
                return UnitDisplayUtils.TemperatureUnit.AMBIENT.convertToK(((TileEntityReactorController)GuiReactorHeat.this.tileEntity).getPlasmaTemp(), true);
            }
            
            public double getMaxLevel() {
                return 5.0E8;
            }
            
            public String getText(final double level) {
                return "Plasma: " + MekanismUtils.getTemperatureDisplay(level, UnitDisplayUtils.TemperatureUnit.KELVIN);
            }
        }, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 7, 50));
        this.addGuiElement((GuiElement)new GuiProgress((GuiProgress.IProgressInfoHandler)new GuiProgress.IProgressInfoHandler() {
            public double getProgress() {
                return (((TileEntityReactorController)GuiReactorHeat.this.tileEntity).getPlasmaTemp() > ((TileEntityReactorController)GuiReactorHeat.this.tileEntity).getCaseTemp()) ? 1.0 : 0.0;
            }
        }, GuiProgress.ProgressBar.SMALL_RIGHT, (IGuiWrapper)this, resource, 27, 75));
        this.addGuiElement((GuiElement)new GuiNumberGauge((GuiNumberGauge.INumberInfoHandler)new GuiNumberGauge.INumberInfoHandler() {
            public TextureAtlasSprite getIcon() {
                return MekanismRenderer.getBaseFluidTexture(FluidRegistry.LAVA, MekanismRenderer.FluidType.STILL);
            }
            
            public double getLevel() {
                return UnitDisplayUtils.TemperatureUnit.AMBIENT.convertToK(((TileEntityReactorController)GuiReactorHeat.this.tileEntity).getCaseTemp(), true);
            }
            
            public double getMaxLevel() {
                return 5.0E8;
            }
            
            public String getText(final double level) {
                return "Case: " + MekanismUtils.getTemperatureDisplay(level, UnitDisplayUtils.TemperatureUnit.KELVIN);
            }
        }, GuiGauge.Type.STANDARD, (IGuiWrapper)this, resource, 61, 50));
        this.addGuiElement((GuiElement)new GuiProgress((GuiProgress.IProgressInfoHandler)new GuiProgress.IProgressInfoHandler() {
            public double getProgress() {
                return (((TileEntityReactorController)GuiReactorHeat.this.tileEntity).getCaseTemp() > 0.0) ? 1.0 : 0.0;
            }
        }, GuiProgress.ProgressBar.SMALL_RIGHT, (IGuiWrapper)this, resource, 81, 60));
        this.addGuiElement((GuiElement)new GuiProgress((GuiProgress.IProgressInfoHandler)new GuiProgress.IProgressInfoHandler() {
            public double getProgress() {
                return (((TileEntityReactorController)GuiReactorHeat.this.tileEntity).getCaseTemp() > 0.0 && ((TileEntityReactorController)GuiReactorHeat.this.tileEntity).waterTank.getFluidAmount() > 0 && ((TileEntityReactorController)GuiReactorHeat.this.tileEntity).steamTank.getFluidAmount() < ((TileEntityReactorController)GuiReactorHeat.this.tileEntity).steamTank.getCapacity()) ? 1.0 : 0.0;
            }
        }, GuiProgress.ProgressBar.SMALL_RIGHT, (IGuiWrapper)this, resource, 81, 90));
        this.addGuiElement((GuiElement)new GuiFluidGauge(() -> ((TileEntityReactorController)this.tileEntity).waterTank, GuiGauge.Type.SMALL, (IGuiWrapper)this, resource, 115, 84));
        this.addGuiElement((GuiElement)new GuiFluidGauge(() -> ((TileEntityReactorController)this.tileEntity).steamTank, GuiGauge.Type.SMALL, (IGuiWrapper)this, resource, 151, 84));
        this.addGuiElement((GuiElement)new GuiEnergyGauge(() -> (TileEntityReactorController)this.tileEntity, GuiGauge.Type.SMALL, (IGuiWrapper)this, resource, 115, 46));
        this.addGuiElement((GuiElement)new GuiReactorTab((IGuiWrapper)this, (TileEntityReactorController)this.tileEntity, GuiReactorTab.ReactorTab.FUEL, resource));
        this.addGuiElement((GuiElement)new GuiReactorTab((IGuiWrapper)this, (TileEntityReactorController)this.tileEntity, GuiReactorTab.ReactorTab.STAT, resource));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.field_146289_q.func_78276_b(((TileEntityReactorController)this.tileEntity).func_70005_c_(), 46, 6, 4210752);
    }
}
