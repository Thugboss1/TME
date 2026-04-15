// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.common.content.boiler.SynchronizedBoilerData;
import mekanism.client.gui.element.GuiHeatInfo;
import java.util.Collections;
import mekanism.common.util.LangUtils;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.UnitDisplayUtils;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.element.tab.GuiBoilerTab;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerNull;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.client.gui.element.GuiGraph;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityBoilerCasing;

@SideOnly(Side.CLIENT)
public class GuiBoilerStats extends GuiMekanismTile<TileEntityBoilerCasing>
{
    private final GuiGraph boilGraph;
    private final GuiGraph maxGraph;
    
    public GuiBoilerStats(final InventoryPlayer inventory, final TileEntityBoilerCasing tile) {
        super(tile, new ContainerNull(inventory.field_70458_d, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiBoilerTab(this, (TileEntityBoilerCasing)this.tileEntity, GuiBoilerTab.BoilerTab.MAIN, resource));
        this.addGuiElement(new GuiHeatInfo(() -> {
            final UnitDisplayUtils.TemperatureUnit unit = UnitDisplayUtils.TemperatureUnit.values()[MekanismConfig.current().general.tempUnit.val().ordinal()];
            final String environment = UnitDisplayUtils.getDisplayShort(((TileEntityBoilerCasing)this.tileEntity).getLastEnvironmentLoss() * unit.intervalSize, false, unit);
            return Collections.singletonList(LangUtils.localize("gui.dissipated") + ": " + environment + "/t");
        }, this, resource));
        this.addGuiElement(this.boilGraph = new GuiGraph(this, resource, 8, 83, 160, 36, data -> LangUtils.localize("gui.boilRate") + ": " + data + " mB/t"));
        this.addGuiElement(this.maxGraph = new GuiGraph(this, resource, 8, 122, 160, 36, data -> LangUtils.localize("gui.maxBoil") + ": " + data + " mB/t"));
        this.maxGraph.enableFixedScale((int)(((TileEntityBoilerCasing)this.tileEntity).getSuperheatingElements() * MekanismConfig.current().general.superheatingHeatTransfer.val() / SynchronizedBoilerData.getHeatEnthalpy()));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String stats = LangUtils.localize("gui.boilerStats");
        this.field_146289_q.func_78276_b(stats, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(stats) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.maxWater") + ": " + ((TileEntityBoilerCasing)this.tileEntity).clientWaterCapacity + " mB", 8, 26, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.maxSteam") + ": " + ((TileEntityBoilerCasing)this.tileEntity).clientSteamCapacity + " mB", 8, 35, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.heatTransfer"), 8, 49, 7960953);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.superheaters") + ": " + ((TileEntityBoilerCasing)this.tileEntity).getSuperheatingElements(), 14, 58, 4210752);
        final int boilCapacity = (int)(((TileEntityBoilerCasing)this.tileEntity).getSuperheatingElements() * MekanismConfig.current().general.superheatingHeatTransfer.val() / SynchronizedBoilerData.getHeatEnthalpy());
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.boilCapacity") + ": " + boilCapacity + " mB/t", 8, 72, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.boilGraph.addData(((TileEntityBoilerCasing)this.tileEntity).getLastBoilRate());
        this.maxGraph.addData(((TileEntityBoilerCasing)this.tileEntity).getLastMaxBoil());
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiBoilerStats.png");
    }
}
