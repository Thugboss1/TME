// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.machine;

import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.machine.ContainerSawmill;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementFluid;
import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementSimple;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.machine.TileSawmill;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiSawmill extends GuiPoweredBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/machine/sawmill.png";
    public static final ResourceLocation TEXTURE;
    private TileSawmill myTile;
    private ElementBase slotInput;
    private ElementSlotOverlay[] slotPrimaryOutput;
    private ElementSlotOverlay[] slotSecondaryOutput;
    private ElementSlotOverlay[] slotTank;
    private ElementSimple tankBackground;
    private ElementFluidTank tank;
    private ElementDualScaled progress;
    private ElementDualScaled speed;
    private ElementFluid progressFluid;
    private ElementDualScaled progressOverlay;
    
    public GuiSawmill(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerSawmill(inventory, tile), tile, inventory.field_70458_d, GuiSawmill.TEXTURE);
        this.slotPrimaryOutput = new ElementSlotOverlay[2];
        this.slotSecondaryOutput = new ElementSlotOverlay[2];
        this.slotTank = new ElementSlotOverlay[2];
        this.generateInfo("tab.thermalexpansion.machine.sawmill");
        this.myTile = (TileSawmill)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.tankBackground = (ElementSimple)this.addElement(new ElementSimple((GuiContainerCore)this, 151, 8).setTextureOffsets(176, 104).setSize(18, 62).setTexture("thermalexpansion:textures/gui/machine/sawmill.png", 256, 256));
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 53, 26).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotPrimaryOutput[0] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 112, 22).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.FULL));
        this.slotPrimaryOutput[1] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 112, 22).setSlotInfo(ElementSlotOverlay.SlotColor.RED, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.BOTTOM));
        this.slotSecondaryOutput[0] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 116, 53).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotSecondaryOutput[1] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 116, 53).setSlotInfo(ElementSlotOverlay.SlotColor.YELLOW, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.BOTTOM));
        this.slotTank[0] = (ElementSlotOverlay)this.addElement(new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL).setVisible(false));
        this.slotTank[1] = (ElementSlotOverlay)this.addElement(new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.YELLOW, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.BOTTOM).setVisible(false));
        if (!this.myTile.smallStorage()) {
            this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 8, 8, this.myTile.getEnergyStorage()));
        }
        this.progress = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 79, 34).setMode(1).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_arrow_right.png", 64, 16));
        this.speed = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 53, 44).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_saw.png", 32, 16));
        this.tank = (ElementFluidTank)this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.myTile.getTank()).setGauge(0).setAlwaysShow(true));
        this.progressFluid = (ElementFluid)this.addElement(new ElementFluid((GuiContainerCore)this, 79, 34).setFluid(this.myTile.getRenderFluid()).setSize(24, 16));
        this.progressOverlay = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 79, 34).setBackground(false).setMode(1).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_arrow_fluid_right.png", 64, 16));
        this.slotTank[0].setVisible(this.myTile.augmentTapper());
        this.slotTank[1].setVisible(this.myTile.augmentTapper());
        this.tankBackground.setVisible(this.myTile.augmentTapper());
        this.tank.setVisible(this.myTile.augmentTapper());
        this.progressFluid.setVisible(this.myTile.fluidArrow());
        this.progressOverlay.setVisible(this.myTile.fluidArrow());
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotPrimaryOutput[0].setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.slotPrimaryOutput[1].setVisible(this.baseTile.hasSideType(2));
        this.slotSecondaryOutput[0].setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.slotSecondaryOutput[1].setVisible(this.baseTile.hasSideType(3));
        this.slotTank[0].setVisible(this.myTile.augmentTapper() && (this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8)));
        this.slotTank[1].setVisible(this.myTile.augmentTapper() && this.baseTile.hasSideType(3));
        if (!this.baseTile.hasSideType(4) && !this.baseTile.hasSideType(8)) {
            this.slotPrimaryOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
            this.slotSecondaryOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
            this.slotTank[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
        }
        else {
            this.slotPrimaryOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
            this.slotSecondaryOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
            this.slotTank[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
        }
        this.progress.setQuantity(this.baseTile.getScaledProgress(24));
        this.speed.setQuantity(this.baseTile.getScaledSpeed(16));
        this.progressFluid.setSize(this.baseTile.getScaledProgress(24), 16);
        this.progressOverlay.setQuantity(this.baseTile.getScaledProgress(24));
        this.progress.setVisible(!this.myTile.fluidArrow());
        this.tankBackground.setVisible(this.myTile.augmentTapper());
        this.tank.setVisible(this.myTile.augmentTapper());
        this.progressFluid.setVisible(this.myTile.fluidArrow());
        this.progressOverlay.setVisible(this.myTile.fluidArrow());
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/machine/sawmill.png");
    }
}
