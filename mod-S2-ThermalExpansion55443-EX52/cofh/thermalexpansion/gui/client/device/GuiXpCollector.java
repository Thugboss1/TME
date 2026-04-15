// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.GuiContainerCore;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.device.ContainerXpCollector;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.device.TileXpCollector;
import net.minecraft.util.ResourceLocation;

public class GuiXpCollector extends GuiDeviceBase
{
    public static final ResourceLocation TEXTURE;
    private TileXpCollector myTile;
    private ElementBase slotInput;
    private ElementBase tankOverlay;
    private ElementDualScaled duration;
    
    public GuiXpCollector(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerXpCollector(inventory, tile), tile, inventory.field_70458_d, GuiXpCollector.TEXTURE);
        this.generateInfo("tab.thermalexpansion.device.xp_collector");
        this.myTile = (TileXpCollector)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 35, 35).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.tankOverlay = this.addElement((ElementBase)new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL));
        this.duration = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 62, 35).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_alchemy.png", 32, 16));
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.baseTile.getTank()).setAlwaysShow(true));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.tankOverlay.setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.duration.setQuantity(this.baseTile.getScaledSpeed(16));
    }
    
    protected void func_146979_b(final int x, final int y) {
        if (this.myTile.getBoostFactor() > 0) {
            this.field_146289_q.func_78276_b("+" + this.myTile.getBoostFactor() + "%", 82, 42, 4210752);
        }
        super.func_146979_b(x, y);
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/device/xp_collector.png");
    }
}
