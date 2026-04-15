// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.UnitDisplayUtils;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.util.ResourceLocation;
import mekanism.generators.client.gui.element.GuiReactorTab;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiEnergyInfo;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerNull;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import net.minecraft.entity.player.InventoryPlayer;
import java.text.NumberFormat;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiReactorStats extends GuiReactorInfo
{
    private static final NumberFormat nf;
    
    public GuiReactorStats(final InventoryPlayer inventory, final TileEntityReactorController tile) {
        super(tile, (Container)new ContainerNull(inventory.field_70458_d, (TileEntityContainerBlock)tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement((GuiElement)new GuiEnergyInfo(() -> ((TileEntityReactorController)this.tileEntity).isFormed() ? Arrays.asList(LangUtils.localize("gui.storing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityReactorController)this.tileEntity).getEnergy(), ((TileEntityReactorController)this.tileEntity).getMaxEnergy()), LangUtils.localize("gui.producing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getPassiveGeneration(false, true)) + "/t") : new ArrayList<String>(), (IGuiWrapper)this, resource));
        this.addGuiElement((GuiElement)new GuiReactorTab((IGuiWrapper)this, (TileEntityReactorController)this.tileEntity, GuiReactorTab.ReactorTab.HEAT, resource));
        this.addGuiElement((GuiElement)new GuiReactorTab((IGuiWrapper)this, (TileEntityReactorController)this.tileEntity, GuiReactorTab.ReactorTab.FUEL, resource));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityReactorController)this.tileEntity).func_70005_c_(), 46, 6, 4210752);
        if (((TileEntityReactorController)this.tileEntity).isFormed()) {
            this.field_146289_q.func_78276_b(EnumColor.DARK_GREEN + LangUtils.localize("gui.passive"), 6, 26, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.minInject") + ": " + ((TileEntityReactorController)this.tileEntity).getReactor().getMinInjectionRate(false), 16, 36, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.ignition") + ": " + MekanismUtils.getTemperatureDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getIgnitionTemperature(false), UnitDisplayUtils.TemperatureUnit.AMBIENT), 16, 46, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.maxPlasma") + ": " + MekanismUtils.getTemperatureDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getMaxPlasmaTemperature(false), UnitDisplayUtils.TemperatureUnit.AMBIENT), 16, 56, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.maxCasing") + ": " + MekanismUtils.getTemperatureDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getMaxCasingTemperature(false), UnitDisplayUtils.TemperatureUnit.AMBIENT), 16, 66, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.passiveGeneration") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getPassiveGeneration(false, false)) + "/t", 16, 76, 4210752);
            this.field_146289_q.func_78276_b(EnumColor.DARK_BLUE + LangUtils.localize("gui.active"), 6, 92, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.minInject") + ": " + ((TileEntityReactorController)this.tileEntity).getReactor().getMinInjectionRate(true), 16, 102, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.ignition") + ": " + MekanismUtils.getTemperatureDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getIgnitionTemperature(true), UnitDisplayUtils.TemperatureUnit.AMBIENT), 16, 112, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.maxPlasma") + ": " + MekanismUtils.getTemperatureDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getMaxPlasmaTemperature(true), UnitDisplayUtils.TemperatureUnit.AMBIENT), 16, 122, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.maxCasing") + ": " + MekanismUtils.getTemperatureDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getMaxCasingTemperature(true), UnitDisplayUtils.TemperatureUnit.AMBIENT), 16, 132, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.passiveGeneration") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getPassiveGeneration(true, false)) + "/t", 16, 142, 4210752);
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.steamProduction") + ": " + GuiReactorStats.nf.format(((TileEntityReactorController)this.tileEntity).getReactor().getSteamPerTick(false)) + "mB/t", 16, 152, 4210752);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    static {
        nf = NumberFormat.getIntegerInstance();
    }
}
