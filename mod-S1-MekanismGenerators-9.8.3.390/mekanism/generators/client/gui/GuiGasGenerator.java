// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import java.util.Arrays;
import java.util.List;
import mekanism.api.gas.GasTank;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.gauge.GuiGasGauge;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.client.gui.element.GuiEnergyInfo;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.generators.common.inventory.container.ContainerGasGenerator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.TileEntityGasGenerator;
import mekanism.client.gui.GuiMekanismTile;

@SideOnly(Side.CLIENT)
public class GuiGasGenerator extends GuiMekanismTile<TileEntityGasGenerator>
{
    public GuiGasGenerator(final InventoryPlayer inventory, final TileEntityGasGenerator tile) {
        super((TileEntityContainerBlock)tile, (Container)new ContainerGasGenerator(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement((GuiElement)new GuiRedstoneControl((IGuiWrapper)this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement((GuiElement)new GuiSecurityTab((IGuiWrapper)this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement((GuiElement)new GuiEnergyInfo(() -> Arrays.asList(LangUtils.localize("gui.producing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityGasGenerator)this.tileEntity).generationRate * ((TileEntityGasGenerator)this.tileEntity).clientUsed) + "/t", LangUtils.localize("gui.maxOutput") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityGasGenerator)this.tileEntity).getMaxOutput()) + "/t"), (IGuiWrapper)this, resource));
        this.addGuiElement((GuiElement)new GuiGasGauge(() -> ((TileEntityGasGenerator)this.tileEntity).fuelTank, GuiGauge.Type.WIDE, (IGuiWrapper)this, resource, 55, 18));
        this.addGuiElement((GuiElement)new GuiPowerBar((IGuiWrapper)this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 15));
        this.addGuiElement((GuiElement)new GuiSlot(GuiSlot.SlotType.NORMAL, (IGuiWrapper)this, resource, 16, 34).with(GuiSlot.SlotOverlay.MINUS));
        this.addGuiElement((GuiElement)new GuiSlot(GuiSlot.SlotType.NORMAL, (IGuiWrapper)this, resource, 142, 34).with(GuiSlot.SlotOverlay.POWER));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityGasGenerator)this.tileEntity).func_70005_c_(), this.field_146999_f / 2 - this.field_146289_q.func_78256_a(((TileEntityGasGenerator)this.tileEntity).func_70005_c_()) / 2, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        final String s = LangUtils.localize("gui.burnRate") + ": " + ((TileEntityGasGenerator)this.tileEntity).clientUsed;
        this.field_146289_q.func_78276_b(s, this.field_146999_f - 8 - this.field_146289_q.func_78256_a(s), this.field_147000_g - 96 + 2, 4210752);
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiGasGenerator.png");
    }
}
