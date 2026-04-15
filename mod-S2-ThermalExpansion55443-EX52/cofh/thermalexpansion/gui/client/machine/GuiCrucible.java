// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.machine;

import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.core.gui.GuiContainerCore;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.machine.ContainerCrucible;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementFluid;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.machine.TileCrucible;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiCrucible extends GuiPoweredBase
{
    public static final ResourceLocation TEXTURE;
    private TileCrucible myTile;
    private ElementBase slotInput;
    private ElementBase slotTankOutput;
    private ElementFluid progressFluid;
    private ElementDualScaled progressOverlay;
    private ElementDualScaled speed;
    
    public GuiCrucible(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerCrucible(inventory, tile), tile, inventory.field_70458_d, GuiCrucible.TEXTURE);
        this.generateInfo("tab.thermalexpansion.machine.crucible");
        this.myTile = (TileCrucible)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 53, 26).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotTankOutput = this.addElement((ElementBase)new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL));
        if (!this.myTile.smallStorage()) {
            this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 8, 8, this.myTile.getEnergyStorage()));
        }
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.baseTile.getTank()).setGauge(1).setAlwaysShow(true));
        this.progressFluid = (ElementFluid)this.addElement(new ElementFluid((GuiContainerCore)this, 103, 34).setFluid(this.baseTile.getTankFluid()).setSize(24, 16));
        this.progressOverlay = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 103, 34).setMode(1).setBackground(false).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_fluid_right.png", 64, 16));
        this.speed = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 53, 44).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_flame.png", 32, 16));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotTankOutput.setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.progressFluid.setFluid(this.baseTile.getTankFluid());
        this.progressFluid.setSize(this.baseTile.getScaledProgress(24), 16);
        this.progressOverlay.setQuantity(this.baseTile.getScaledProgress(24));
        this.speed.setQuantity(this.baseTile.getScaledSpeed(16));
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/machine/crucible.png");
    }
}
