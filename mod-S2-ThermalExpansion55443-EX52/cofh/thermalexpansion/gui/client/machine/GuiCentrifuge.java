// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.machine;

import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.machine.ContainerCentrifuge;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementDualScaled;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import cofh.thermalexpansion.gui.element.ElementSlotOverlayQuad;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.machine.TileCentrifuge;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiCentrifuge extends GuiPoweredBase
{
    public static final ResourceLocation TEXTURE;
    private TileCentrifuge myTile;
    private ElementBase slotInput;
    private ElementSlotOverlayQuad[] slotOutput;
    private ElementSlotOverlay[] slotTank;
    private ElementDualScaled progress;
    private ElementDualScaled speed;
    
    public GuiCentrifuge(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerCentrifuge(inventory, tile), tile, inventory.field_70458_d, GuiCentrifuge.TEXTURE);
        this.slotOutput = new ElementSlotOverlayQuad[2];
        this.slotTank = new ElementSlotOverlay[2];
        this.generateInfo("tab.thermalexpansion.machine.centrifuge");
        this.myTile = (TileCentrifuge)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 44, 26).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput[0] = (ElementSlotOverlayQuad)this.addElement((ElementBase)new ElementSlotOverlayQuad(this, 107, 26).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput[1] = (ElementSlotOverlayQuad)this.addElement((ElementBase)new ElementSlotOverlayQuad(this, 107, 26).setSlotInfo(ElementSlotOverlay.SlotColor.RED, ElementSlotOverlay.SlotRender.BOTTOM));
        this.slotTank[0] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL));
        this.slotTank[1] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.YELLOW, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.BOTTOM));
        if (!this.myTile.smallStorage()) {
            this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 8, 8, this.myTile.getEnergyStorage()));
        }
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.baseTile.getTank()).setGauge(0).setAlwaysShow(true));
        this.progress = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 72, 34).setMode(1).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_arrow_right.png", 64, 16));
        this.speed = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 44, 44).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_spin.png", 32, 16));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotOutput[0].setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.slotOutput[1].setVisible(this.baseTile.hasSideType(2));
        this.slotTank[0].setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.slotTank[1].setVisible(this.baseTile.hasSideType(3));
        if (!this.baseTile.hasSideType(4) && !this.baseTile.hasSideType(8)) {
            this.slotOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
            this.slotTank[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
        }
        else {
            this.slotOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
            this.slotTank[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
        }
        this.progress.setQuantity(this.baseTile.getScaledProgress(24));
        this.speed.setQuantity(this.baseTile.getScaledSpeed(16));
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/machine/centrifuge.png");
    }
}
