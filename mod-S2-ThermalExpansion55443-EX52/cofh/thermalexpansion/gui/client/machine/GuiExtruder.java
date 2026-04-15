// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.machine;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.core.gui.GuiContainerCore;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.machine.ContainerExtruder;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementButton;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementFluid;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.machine.TileExtruder;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiExtruder extends GuiPoweredBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/machine/extruder.png";
    public static final ResourceLocation TEXTURE;
    private TileExtruder myTile;
    private ElementBase slotInputHot;
    private ElementBase slotInputCold;
    private ElementBase slotOutput;
    private ElementFluid progressHot;
    private ElementFluid progressCold;
    private ElementDualScaled progressOverlay;
    private ElementDualScaled speed;
    private ElementFluidTank hotTank;
    private ElementFluidTank coldTank;
    private ElementButton prevOutput;
    private ElementButton nextOutput;
    
    public GuiExtruder(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerExtruder(inventory, tile), tile, inventory.field_70458_d, GuiExtruder.TEXTURE);
        this.generateInfo("tab.thermalexpansion.machine.extruder");
        this.myTile = (TileExtruder)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInputHot = this.addElement((ElementBase)new ElementSlotOverlay(this, 32, 19).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.TANK_SHORT, ElementSlotOverlay.SlotRender.FULL));
        this.slotInputCold = this.addElement((ElementBase)new ElementSlotOverlay(this, 56, 19).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.TANK_SHORT, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput = this.addElement((ElementBase)new ElementSlotOverlay(this, 130, 22).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.FULL));
        if (!this.myTile.smallStorage()) {
            this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 8, 8, this.myTile.getEnergyStorage()));
        }
        this.hotTank = (ElementFluidTank)this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 32, 19, (IFluidTank)this.myTile.getTank(0)).setAlwaysShow(true).setSmall());
        this.coldTank = (ElementFluidTank)this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 56, 19, (IFluidTank)this.myTile.getTank(1)).setAlwaysShow(true).setSmall());
        this.progressHot = (ElementFluid)this.addElement(new ElementFluid((GuiContainerCore)this, 85, 26).setFluid(FluidRegistry.LAVA).setSize(24, 8));
        this.progressCold = (ElementFluid)this.addElement(new ElementFluid((GuiContainerCore)this, 85, 34).setFluid(FluidRegistry.WATER).setSize(24, 8));
        this.progressOverlay = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 85, 26).setMode(1).setBackground(false).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_fluid_right.png", 64, 16));
        this.speed = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 44, 53).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_compact.png", 32, 16));
        this.prevOutput = new ElementButton((GuiContainerCore)this, 72, 54, "PrevOutput", 176, 0, 176, 14, 176, 28, 14, 14, "thermalexpansion:textures/gui/machine/extruder.png").setToolTipLocalized(true);
        this.nextOutput = new ElementButton((GuiContainerCore)this, 108, 54, "NextOutput", 190, 0, 190, 14, 190, 28, 14, 14, "thermalexpansion:textures/gui/machine/extruder.png").setToolTipLocalized(true);
        this.addElement((ElementBase)this.prevOutput);
        this.addElement((ElementBase)this.nextOutput);
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInputHot.setVisible(this.myTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotInputCold.setVisible(this.myTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotOutput.setVisible(this.myTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.progressHot.setSize(this.myTile.getScaledProgress(24), this.myTile.augmentNoWater() ? 16 : 8);
        this.progressCold.setSize(this.myTile.getScaledProgress(24), this.myTile.augmentNoWater() ? 0 : 8);
        this.progressOverlay.setQuantity(this.myTile.getScaledProgress(24));
        this.speed.setQuantity(this.myTile.getScaledSpeed(16));
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        byte direction = 0;
        float pitch = 0.7f;
        if (buttonName.equalsIgnoreCase("PrevOutput")) {
            --direction;
            pitch -= 0.1f;
        }
        else if (buttonName.equalsIgnoreCase("NextOutput")) {
            pitch += 0.1f;
            ++direction;
        }
        playClickSound(pitch);
        this.myTile.setMode(direction);
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/machine/extruder.png");
    }
}
