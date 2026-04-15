// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.machine;

import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.machine.ContainerBrewer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementFluid;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import cofh.thermalexpansion.block.machine.TileBrewer;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiBrewer extends GuiPoweredBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/machine/brewer.png";
    public static final ResourceLocation TEXTURE;
    private TileBrewer myTile;
    private ElementSlotOverlay[] slotInput;
    private ElementSlotOverlay[] slotTankInput;
    private ElementBase slotTankOutput;
    private ElementFluid progressFluid;
    private ElementDualScaled progressOverlay;
    private ElementDualScaled speed;
    
    public GuiBrewer(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerBrewer(inventory, tile), tile, inventory.field_70458_d, GuiBrewer.TEXTURE);
        this.slotInput = new ElementSlotOverlay[2];
        this.slotTankInput = new ElementSlotOverlay[2];
        this.generateInfo("tab.thermalexpansion.machine.brewer");
        this.myTile = (TileBrewer)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput[0] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 80, 34).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotInput[1] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 80, 34).setSlotInfo(ElementSlotOverlay.SlotColor.GREEN, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.BOTTOM));
        this.slotTankInput[0] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 32, 27).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.TANK_SHORT, ElementSlotOverlay.SlotRender.FULL));
        this.slotTankInput[1] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 32, 27).setSlotInfo(ElementSlotOverlay.SlotColor.PURPLE, ElementSlotOverlay.SlotType.TANK_SHORT, ElementSlotOverlay.SlotRender.BOTTOM));
        this.slotTankOutput = this.addElement((ElementBase)new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL));
        if (!this.myTile.smallStorage()) {
            this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 8, 8, this.myTile.getEnergyStorage()));
        }
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 32, 27, (IFluidTank)this.myTile.getTank(0)).setGauge(0).setAlwaysShow(true).setSmall());
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.myTile.getTank(1)).setGauge(1).setAlwaysShow(true));
        this.progressFluid = (ElementFluid)this.addElement(new ElementFluid((GuiContainerCore)this, 112, 34).setFluid(this.myTile.getTankFluid(1)).setSize(24, 16));
        this.progressOverlay = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 112, 34).setMode(1).setBackground(false).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_fluid_right.png", 64, 16));
        this.speed = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 57, 34).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_alchemy.png", 32, 16));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput[0].setVisible(this.myTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotInput[1].setVisible(this.myTile.hasSideType(5));
        this.slotTankInput[0].setVisible(this.myTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotTankInput[1].setVisible(this.myTile.hasSideType(6));
        this.slotTankOutput.setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        if (!this.baseTile.hasSideType(1) && !this.baseTile.hasSideType(8)) {
            this.slotInput[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
            this.slotTankInput[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
        }
        else {
            this.slotInput[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
            this.slotTankInput[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
        }
        this.progressFluid.setFluid(this.myTile.getTankFluid(0));
        this.progressFluid.setSize(this.baseTile.getScaledProgress(24), 16);
        this.progressOverlay.setQuantity(this.baseTile.getScaledProgress(24));
        this.speed.setQuantity(this.baseTile.getScaledSpeed(16));
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/machine/brewer.png");
    }
}
