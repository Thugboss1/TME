// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.machine;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.machine.ContainerTransposer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementButton;
import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementSimple;
import cofh.core.gui.element.ElementFluid;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.machine.TileTransposer;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiTransposer extends GuiPoweredBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/machine/transposer.png";
    public static final ResourceLocation TEXTURE;
    private TileTransposer myTile;
    private ElementBase slotInput;
    private ElementSlotOverlay[] slotOutput;
    private ElementBase slotTank;
    private ElementSlotOverlay[] slotTankRev;
    private ElementFluid progressFluid;
    private ElementSimple progressBackgroundRev;
    private ElementDualScaled progressOverlay;
    private ElementDualScaled progressOverlayRev;
    private ElementDualScaled speed;
    private ElementButton modeSel;
    
    public GuiTransposer(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerTransposer(inventory, tile), tile, inventory.field_70458_d, GuiTransposer.TEXTURE);
        this.slotOutput = new ElementSlotOverlay[2];
        this.slotTankRev = new ElementSlotOverlay[2];
        this.generateInfo("tab.thermalexpansion.machine.transposer");
        this.myTile = (TileTransposer)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 44, 19).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput[0] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 76, 45).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput[1] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 76, 45).setSlotInfo(ElementSlotOverlay.SlotColor.RED, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.BOTTOM));
        this.slotTank = this.addElement((ElementBase)new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL));
        this.slotTankRev[0] = (ElementSlotOverlay)this.addElement(new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL).setVisible(false));
        this.slotTankRev[1] = (ElementSlotOverlay)this.addElement(new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.YELLOW, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.BOTTOM).setVisible(false));
        if (!this.myTile.smallStorage()) {
            this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 8, 8, this.myTile.getEnergyStorage()));
        }
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.myTile.getTank()).setGauge(1).setAlwaysShow(true));
        this.progressBackgroundRev = (ElementSimple)this.addElement(new ElementSimple((GuiContainerCore)this, 112, 19).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_fluid_right.png", 64, 16));
        this.progressFluid = (ElementFluid)this.addElement(new ElementFluid((GuiContainerCore)this, 112, 19).setFluid(this.myTile.getTankFluid()).setSize(24, 16));
        this.progressOverlay = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 112, 19).setMode(2).setBackground(false).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_fluid_left.png", 64, 16));
        this.progressOverlayRev = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 112, 19).setMode(1).setBackground(false).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_fluid_right.png", 64, 16));
        this.speed = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 44, 49).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_bubble.png", 32, 16));
        this.modeSel = (ElementButton)this.addElement((ElementBase)new ElementButton((GuiContainerCore)this, 116, 49, "Mode", 176, 0, 176, 16, 176, 32, 16, 16, "thermalexpansion:textures/gui/machine/transposer.png"));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.myTile.hasSideType(1) || this.myTile.hasSideType(8));
        this.slotOutput[0].setVisible(this.myTile.hasSideType(4) || this.myTile.hasSideType(8));
        this.slotOutput[1].setVisible(this.myTile.hasSideType(2));
        this.slotTank.setVisible(!this.myTile.extractFlag && (this.myTile.hasSideType(1) || this.myTile.hasSideType(8)));
        this.slotTankRev[0].setVisible(this.myTile.extractFlag && (this.myTile.hasSideType(4) || this.myTile.hasSideType(8)));
        this.slotTankRev[1].setVisible(this.myTile.extractFlag && this.myTile.hasSideType(3));
        this.progressBackgroundRev.setVisible(this.myTile.extractFlag);
        this.progressFluid.setFluid(this.myTile.getTankFluid());
        this.progressFluid.setSize((this.myTile.getEnergyStored((EnumFacing)null) > 0) ? this.myTile.getScaledProgress(24) : 0, 16);
        if (!this.myTile.hasSideType(4) && !this.baseTile.hasSideType(8)) {
            this.slotOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
            this.slotTankRev[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
        }
        else {
            this.slotOutput[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
            this.slotTankRev[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
        }
        if (this.myTile.extractFlag) {
            this.progressFluid.setPosition(112, 19);
        }
        else {
            this.progressFluid.setPosition(136 - this.myTile.getScaledProgress(24), 19);
        }
        this.progressOverlay.setVisible(!this.myTile.extractFlag);
        this.progressOverlay.setQuantity((this.myTile.getEnergyStored((EnumFacing)null) > 0) ? this.myTile.getScaledProgress(24) : 0);
        this.progressOverlayRev.setVisible(this.myTile.extractFlag);
        this.progressOverlayRev.setQuantity((this.myTile.getEnergyStored((EnumFacing)null) > 0) ? this.myTile.getScaledProgress(24) : 0);
        this.speed.setQuantity((this.myTile.getEnergyStored((EnumFacing)null) > 0) ? this.myTile.getScaledSpeed(16) : 0);
        if (this.myTile.isActive) {
            this.modeSel.setToolTip("gui.thermalexpansion.machine.transposer.modeLocked");
            this.modeSel.setDisabled();
        }
        else if (this.myTile.extractFlag) {
            this.modeSel.setToolTip("gui.thermalexpansion.machine.transposer.modeEmpty");
            this.modeSel.setSheetX(192);
            this.modeSel.setHoverX(192);
            this.modeSel.setActive();
        }
        else {
            this.modeSel.setToolTip("gui.thermalexpansion.machine.transposer.modeFill");
            this.modeSel.setSheetX(176);
            this.modeSel.setHoverX(176);
            this.modeSel.setActive();
        }
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        if (buttonName.equalsIgnoreCase("Mode")) {
            if (this.myTile.extractFlag) {
                playClickSound(0.8f);
            }
            else {
                playClickSound(0.6f);
            }
            this.myTile.setMode(!this.myTile.extractFlag);
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/machine/transposer.png");
    }
}
