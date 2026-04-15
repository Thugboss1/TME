// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import java.util.Arrays;
import java.util.List;
import mekanism.api.EnumColor;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiPowerBar;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.client.gui.element.GuiEnergyInfo;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.generators.common.inventory.container.ContainerWindGenerator;
import net.minecraft.entity.player.InventoryPlayer;
import java.text.DecimalFormat;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.TileEntityWindGenerator;
import mekanism.client.gui.GuiMekanismTile;

@SideOnly(Side.CLIENT)
public class GuiWindGenerator extends GuiMekanismTile<TileEntityWindGenerator>
{
    private final DecimalFormat powerFormat;
    
    public GuiWindGenerator(final InventoryPlayer inventory, final TileEntityWindGenerator tile) {
        super((TileEntityContainerBlock)tile, (Container)new ContainerWindGenerator(inventory, tile));
        this.powerFormat = new DecimalFormat("0.##");
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement((GuiElement)new GuiRedstoneControl((IGuiWrapper)this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement((GuiElement)new GuiSecurityTab((IGuiWrapper)this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement((GuiElement)new GuiEnergyInfo(() -> Arrays.asList(LangUtils.localize("gui.producing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityWindGenerator)this.tileEntity).getActive() ? (MekanismConfig.current().generators.windGenerationMin.val() * ((TileEntityWindGenerator)this.tileEntity).getCurrentMultiplier()) : 0.0) + "/t", LangUtils.localize("gui.maxOutput") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityWindGenerator)this.tileEntity).getMaxOutput()) + "/t"), (IGuiWrapper)this, resource));
        this.addGuiElement((GuiElement)new GuiPowerBar((IGuiWrapper)this, (IStrictEnergyStorage)this.tileEntity, resource, 164, 15));
        this.addGuiElement((GuiElement)new GuiSlot(GuiSlot.SlotType.NORMAL, (IGuiWrapper)this, resource, 142, 34).with(GuiSlot.SlotOverlay.POWER));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityWindGenerator)this.tileEntity).func_70005_c_(), 45, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        this.field_146289_q.func_78276_b(MekanismUtils.getEnergyDisplay(((TileEntityWindGenerator)this.tileEntity).getEnergy(), ((TileEntityWindGenerator)this.tileEntity).getMaxEnergy()), 51, 26, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.power") + ": " + this.powerFormat.format(MekanismUtils.convertToDisplay(MekanismConfig.current().generators.windGenerationMin.val() * ((TileEntityWindGenerator)this.tileEntity).getCurrentMultiplier())), 51, 35, 52480);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.out") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityWindGenerator)this.tileEntity).getMaxOutput()) + "/t", 51, 44, 52480);
        int size = 44;
        if (!((TileEntityWindGenerator)this.tileEntity).getActive()) {
            size += 9;
            String reason = "gui.skyBlocked";
            if (((TileEntityWindGenerator)this.tileEntity).isBlacklistDimension()) {
                reason = "gui.noWind";
            }
            this.field_146289_q.func_78276_b(EnumColor.DARK_RED + LangUtils.localize(reason), 51, size, 52480);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.func_73729_b(this.field_147003_i + 20, this.field_147009_r + 37, 176, ((TileEntityWindGenerator)this.tileEntity).getActive() ? 52 : 64, 12, 12);
    }
    
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiWindTurbine.png");
    }
}
