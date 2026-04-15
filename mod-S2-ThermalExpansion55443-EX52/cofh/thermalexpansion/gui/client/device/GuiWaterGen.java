// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.GuiContainerCore;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import net.minecraft.inventory.Container;
import cofh.core.gui.container.ContainerTileAugmentable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementBase;
import net.minecraft.util.ResourceLocation;

public class GuiWaterGen extends GuiDeviceBase
{
    public static final ResourceLocation TEXTURE;
    private ElementBase tankOverlay;
    
    public GuiWaterGen(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerTileAugmentable(inventory, tile), tile, inventory.field_70458_d, GuiWaterGen.TEXTURE);
        this.generateInfo("tab.thermalexpansion.device.water_gen");
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.tankOverlay = this.addElement((ElementBase)new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL));
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.baseTile.getTank()).setAlwaysShow(true));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.tankOverlay.setVisible(this.baseTile.hasSideType(4));
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/device/water_gen.png");
    }
}
