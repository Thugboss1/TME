// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.machine;

import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.machine.ContainerCharger;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementSimple;
import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.machine.TileCharger;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiCharger extends GuiPoweredBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/machine/charger.png";
    public static final ResourceLocation TEXTURE;
    private TileCharger myTile;
    private ElementBase slotInput;
    private ElementBase slotOutput;
    private ElementDualScaled progress;
    private ElementSimple tankBackground;
    private ElementFluidTank tank;
    private ElementSimple modeOverlay;
    
    public GuiCharger(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerCharger(inventory, tile), tile, inventory.field_70458_d, GuiCharger.TEXTURE);
        this.generateInfo("tab.thermalexpansion.machine.charger");
        this.myTile = (TileCharger)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.tankBackground = (ElementSimple)this.addElement(new ElementSimple((GuiContainerCore)this, 151, 8).setTextureOffsets(176, 104).setSize(18, 62).setTexture("thermalexpansion:textures/gui/machine/charger.png", 256, 256));
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 44, 35).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput = this.addElement((ElementBase)new ElementSlotOverlay(this, 121, 31).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.FULL));
        if (!this.myTile.smallStorage()) {
            this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 8, 8, this.myTile.getEnergyStorage()));
        }
        this.progress = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 80, 53).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_flux.png", 32, 16));
        this.tank = (ElementFluidTank)this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.myTile.getTank()).setGauge(0).setAlwaysShow(true));
        this.modeOverlay = (ElementSimple)this.addElement(new ElementSimple((GuiContainerCore)this, 44, 35).setTextureOffsets(176, 80).setSize(16, 16).setTexture("thermalexpansion:textures/gui/machine/charger.png", 256, 256));
        this.tankBackground.setVisible(this.myTile.augmentRepair());
        this.tank.setVisible(this.myTile.augmentRepair());
        this.modeOverlay.setVisible(this.myTile.augmentWireless());
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotOutput.setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.progress.setQuantity(this.baseTile.getScaledProgress(16));
        this.tankBackground.setVisible(this.myTile.augmentRepair());
        this.tank.setVisible(this.myTile.augmentRepair());
        this.modeOverlay.setVisible(this.myTile.augmentWireless());
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/machine/charger.png");
    }
}
