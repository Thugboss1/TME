// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import java.util.Arrays;
import java.util.List;
import mekanism.common.util.MekanismUtils;
import mekanism.common.config.MekanismConfig;
import mekanism.generators.common.content.turbine.SynchronizedTurbineData;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiEnergyInfo;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.IGuiWrapper;
import mekanism.generators.client.gui.element.GuiTurbineTab;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerNull;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.turbine.TileEntityTurbineCasing;
import mekanism.client.gui.GuiMekanismTile;

@SideOnly(Side.CLIENT)
public class GuiTurbineStats extends GuiMekanismTile<TileEntityTurbineCasing>
{
    public GuiTurbineStats(final InventoryPlayer inventory, final TileEntityTurbineCasing tile) {
        super((TileEntityContainerBlock)tile, (Container)new ContainerNull(inventory.field_70458_d, (TileEntityContainerBlock)tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement((GuiElement)new GuiTurbineTab((IGuiWrapper)this, (TileEntityTurbineCasing)this.tileEntity, GuiTurbineTab.TurbineTab.MAIN, resource));
        this.addGuiElement((GuiElement)new GuiEnergyInfo(() -> {
            final double producing = (((TileEntityTurbineCasing)this.tileEntity).structure == null) ? 0.0 : (((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).clientFlow * (MekanismConfig.current().general.maxEnergyPerSteam.val() / 28.0) * Math.min(((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).blades, ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).coils * MekanismConfig.current().generators.turbineBladesPerCoil.val()));
            return Arrays.asList(LangUtils.localize("gui.storing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityTurbineCasing)this.tileEntity).getEnergy(), ((TileEntityTurbineCasing)this.tileEntity).getMaxEnergy()), LangUtils.localize("gui.producing") + ": " + MekanismUtils.getEnergyDisplay(producing) + "/t");
        }, (IGuiWrapper)this, resource));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String stats = LangUtils.localize("gui.turbineStats");
        final String limiting = EnumColor.DARK_RED + " (" + LangUtils.localize("gui.limiting") + ")";
        this.field_146289_q.func_78276_b(stats, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(stats) / 2, 6, 4210752);
        if (((TileEntityTurbineCasing)this.tileEntity).structure != null) {
            final int lowerVolume = ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).lowerVolume;
            final int clientDispersers = ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).clientDispersers;
            final int vents = ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).vents;
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.tankVolume") + ": " + lowerVolume, 8, 26, 4210752);
            final boolean dispersersLimiting = lowerVolume * clientDispersers * MekanismConfig.current().generators.turbineDisperserGasFlow.val() < vents * MekanismConfig.current().generators.turbineVentGasFlow.val();
            final boolean ventsLimiting = lowerVolume * clientDispersers * MekanismConfig.current().generators.turbineDisperserGasFlow.val() > vents * MekanismConfig.current().generators.turbineVentGasFlow.val();
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.steamFlow"), 8, 40, 7960953);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.dispersers") + ": " + clientDispersers + (dispersersLimiting ? limiting : ""), 14, 49, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.vents") + ": " + vents + (ventsLimiting ? limiting : ""), 14, 58, 4210752);
            final int coils = ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).coils;
            final int blades = ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).blades;
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.production"), 8, 72, 7960953);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.blades") + ": " + blades + ((coils * 4 > blades) ? limiting : ""), 14, 81, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.coils") + ": " + coils + ((coils * 4 < blades) ? limiting : ""), 14, 90, 4210752);
            final double energyMultiplier = MekanismConfig.current().general.maxEnergyPerSteam.val() / 28.0 * Math.min(blades, coils * MekanismConfig.current().generators.turbineBladesPerCoil.val());
            double rate = lowerVolume * (clientDispersers * MekanismConfig.current().generators.turbineDisperserGasFlow.val());
            rate = Math.min(rate, vents * MekanismConfig.current().generators.turbineVentGasFlow.val());
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.maxProduction") + ": " + MekanismUtils.getEnergyDisplay(rate * energyMultiplier), 8, 104, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.maxWaterOutput") + ": " + ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.tileEntity).structure).condensers * MekanismConfig.current().generators.condenserRate.val() + " mB/t", 8, 113, 4210752);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiNull.png");
    }
}
