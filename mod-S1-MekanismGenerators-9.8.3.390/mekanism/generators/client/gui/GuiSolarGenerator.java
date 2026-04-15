// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiEnergyInfo;
import java.util.Collections;
import mekanism.client.gui.element.tab.GuiSecurityTab;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.tileentity.TileEntity;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiRedstoneControl;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.generators.common.inventory.container.ContainerSolarGenerator;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.TileEntitySolarGenerator;
import mekanism.client.gui.GuiMekanismTile;

@SideOnly(Side.CLIENT)
public class GuiSolarGenerator extends GuiMekanismTile<TileEntitySolarGenerator>
{
    public GuiSolarGenerator(final InventoryPlayer inventory, final TileEntitySolarGenerator tile) {
        super((TileEntityContainerBlock)tile, (Container)new ContainerSolarGenerator(inventory, tile));
        final ResourceLocation resource = this.getGuiLocation();
        this.addGuiElement((GuiElement)new GuiRedstoneControl((IGuiWrapper)this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement((GuiElement)new GuiSecurityTab((IGuiWrapper)this, (TileEntity)this.tileEntity, resource));
        this.addGuiElement((GuiElement)new GuiEnergyInfo(Collections::emptyList, (IGuiWrapper)this, resource));
        this.addGuiElement((GuiElement)new GuiSlot(GuiSlot.SlotType.NORMAL, (IGuiWrapper)this, resource, 142, 34).with(GuiSlot.SlotOverlay.POWER));
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntitySolarGenerator)this.tileEntity).func_70005_c_(), ((TileEntitySolarGenerator)this.tileEntity).fullName.contains("Advanced") ? 30 : 45, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
        this.renderCenteredText(48, 80, 28, 52480, LangUtils.localize("gui.producing"));
        this.renderCenteredText(48, 80, 42, 52480, MekanismUtils.getEnergyDisplay(((TileEntitySolarGenerator)this.tileEntity).getProduction()) + "/t");
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.func_73729_b(this.field_147003_i + 20, this.field_147009_r + 37, 176, ((TileEntitySolarGenerator)this.tileEntity).canSeeSun() ? 52 : 64, 12, 12);
    }
    
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiSolarGenerator.png");
    }
}
