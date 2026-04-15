// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.machine;

import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.machine.ContainerRefinery;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementFluid;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.machine.TileRefinery;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiRefinery extends GuiPoweredBase
{
    public static final ResourceLocation TEXTURE;
    private TileRefinery myTile;
    private ElementBase slotInput;
    private ElementSlotOverlay[] slotOutput;
    private ElementSlotOverlay[] slotTankOutput;
    private ElementFluid progressFluid;
    private ElementDualScaled progressOverlay;
    private ElementDualScaled speed;
    
    public GuiRefinery(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerRefinery(inventory, tile), tile, inventory.field_70458_d, GuiRefinery.TEXTURE);
        this.slotOutput = new ElementSlotOverlay[2];
        this.slotTankOutput = new ElementSlotOverlay[2];
        this.generateInfo("tab.thermalexpansion.machine.refinery");
        this.myTile = (TileRefinery)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 44, 19).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.TANK_SHORT, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput[0] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 112, 31).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput[1] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 112, 31).setSlotInfo(ElementSlotOverlay.SlotColor.YELLOW, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.BOTTOM));
        this.slotTankOutput[0] = (ElementSlotOverlay)this.addElement(new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL).setVisible(false));
        this.slotTankOutput[1] = (ElementSlotOverlay)this.addElement(new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.RED, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.BOTTOM).setVisible(false));
        if (!this.myTile.smallStorage()) {
            this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 8, 8, this.myTile.getEnergyStorage()));
        }
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 44, 19, (IFluidTank)this.myTile.getTank(0)).setGauge(0).setAlwaysShow(true).setSmall());
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.myTile.getTank(1)).setGauge(1).setAlwaysShow(true));
        this.progressFluid = (ElementFluid)this.addElement(new ElementFluid((GuiContainerCore)this, 76, 34).setFluid(this.myTile.getTankFluid(0)).setSize(24, 16));
        this.progressOverlay = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 76, 34).setMode(1).setBackground(false).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_fluid_right.png", 64, 16));
        this.speed = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 44, 52).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_flame.png", 32, 16));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotOutput[0].setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.slotOutput[1].setVisible(this.baseTile.hasSideType(3));
        this.slotTankOutput[0].setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.slotTankOutput[1].setVisible(this.baseTile.hasSideType(2));
        if (!this.baseTile.hasSideType(4) && !this.baseTile.hasSideType(8)) {
            this.slotOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
            this.slotTankOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
        }
        else {
            this.slotOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
            this.slotTankOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
        }
        this.progressFluid.setFluid(this.myTile.getTankFluid(0));
        this.progressFluid.setSize(this.baseTile.getScaledProgress(24), 16);
        this.progressOverlay.setQuantity(this.baseTile.getScaledProgress(24));
        this.speed.setQuantity(this.baseTile.getScaledSpeed(16));
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/machine/refinery.png");
    }
}
