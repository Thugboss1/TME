// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.gui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.LangUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.generators.client.gui.element.GuiReactorTab;
import mekanism.client.gui.element.GuiSlot;
import mekanism.client.gui.element.GuiElement;
import mekanism.client.gui.IGuiWrapper;
import mekanism.client.gui.element.GuiEnergyInfo;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.generators.common.inventory.container.ContainerReactorController;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;
import mekanism.client.gui.GuiMekanismTile;

@SideOnly(Side.CLIENT)
public class GuiReactorController extends GuiMekanismTile<TileEntityReactorController>
{
    public GuiReactorController(final InventoryPlayer inventory, final TileEntityReactorController tile) {
        super((TileEntityContainerBlock)tile, (Container)new ContainerReactorController(inventory, tile));
        if (((TileEntityReactorController)this.tileEntity).isFormed()) {
            final ResourceLocation resource = this.getGuiLocation();
            this.addGuiElement((GuiElement)new GuiEnergyInfo(() -> ((TileEntityReactorController)this.tileEntity).isFormed() ? Arrays.asList(LangUtils.localize("gui.storing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityReactorController)this.tileEntity).getEnergy(), ((TileEntityReactorController)this.tileEntity).getMaxEnergy()), LangUtils.localize("gui.producing") + ": " + MekanismUtils.getEnergyDisplay(((TileEntityReactorController)this.tileEntity).getReactor().getPassiveGeneration(false, true)) + "/t") : new ArrayList<String>(), (IGuiWrapper)this, resource));
            this.addGuiElement((GuiElement)new GuiSlot(GuiSlot.SlotType.NORMAL, (IGuiWrapper)this, resource, 79, 38));
            this.addGuiElement((GuiElement)new GuiReactorTab((IGuiWrapper)this, (TileEntityReactorController)this.tileEntity, GuiReactorTab.ReactorTab.HEAT, resource));
            this.addGuiElement((GuiElement)new GuiReactorTab((IGuiWrapper)this, (TileEntityReactorController)this.tileEntity, GuiReactorTab.ReactorTab.FUEL, resource));
            this.addGuiElement((GuiElement)new GuiReactorTab((IGuiWrapper)this, (TileEntityReactorController)this.tileEntity, GuiReactorTab.ReactorTab.STAT, resource));
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(((TileEntityReactorController)this.tileEntity).func_70005_c_(), 46, 6, 4210752);
        if (((TileEntityReactorController)this.tileEntity).getActive()) {
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.formed"), 8, 16, 4210752);
        }
        else {
            this.field_146289_q.func_78276_b(LangUtils.localize("gui.incomplete"), 8, 16, 4210752);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiBlank.png");
    }
}
