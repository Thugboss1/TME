// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Arrays;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.common.config.MekanismConfig;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.GuiRedstoneControl;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import net.minecraft.inventory.Container;
import mekanism.common.inventory.container.ContainerSeismicVibrator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntitySeismicVibrator;

@SideOnly(Side.CLIENT)
public class GuiSeismicVibrator extends GuiMekanismTile<TileEntitySeismicVibrator>
{
    public GuiSeismicVibrator(final InventoryPlayer inventory, final TileEntitySeismicVibrator tile) {
        super(tile, new ContainerSeismicVibrator(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement(new GuiSecurityTab(this, this.tileEntity, resource));
        this.addGuiElement(new GuiRedstoneControl(this, this.tileEntity, resource));
        this.addGuiElement(new GuiPowerBar(this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 15));
        this.addGuiElement(new GuiEnergyInfo(() -> {
            final String multiplier = MekanismUtils.getEnergyDisplay(MekanismConfig.current().usage.seismicVibrator.val());
            return Arrays.asList(LangUtils.localize("gui.using") + ": " + multiplier + "/t", LangUtils.localize("gui.needed") + ": " + MekanismUtils.getEnergyDisplay(((TileEntitySeismicVibrator)this.tileEntity).getMaxEnergy() - ((TileEntitySeismicVibrator)this.tileEntity).getEnergy()));
        }, this, resource));
        this.addGuiElement(new GuiSlot(GuiSlot.SlotType.NORMAL, this, resource, 142, 34).with(GuiSlot.SlotOverlay.POWER));
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.tileEntity.func_70005_c_(), 45, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        this.field_146289_q.func_78276_b(((TileEntitySeismicVibrator)this.tileEntity).isActive ? LangUtils.localize("gui.vibrating") : LangUtils.localize("gui.idle"), 19, 26, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.chunk") + ": " + (((TileEntitySeismicVibrator)this.tileEntity).func_174877_v().func_177958_n() >> 4) + ", " + (((TileEntitySeismicVibrator)this.tileEntity).func_174877_v().func_177952_p() >> 4), 19, 35, 52480);
        super.func_146979_b(mouseX, mouseY);
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiSeismicVibrator.png");
    }
}
