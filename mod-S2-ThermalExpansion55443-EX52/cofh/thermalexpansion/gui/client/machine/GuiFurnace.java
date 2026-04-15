// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.machine;

import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.machine.ContainerFurnace;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementFluid;
import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementSimple;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.machine.TileFurnace;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiFurnace extends GuiPoweredBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/machine/furnace.png";
    public static final ResourceLocation TEXTURE;
    private TileFurnace myTile;
    private ElementBase slotInput;
    private ElementBase slotOutput;
    private ElementSlotOverlay slotTank;
    private ElementSimple tankBackground;
    private ElementFluidTank tank;
    private ElementDualScaled progress;
    private ElementDualScaled speed;
    private ElementFluid progressFluid;
    private ElementDualScaled progressOverlay;
    
    public GuiFurnace(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerFurnace(inventory, tile), tile, inventory.field_70458_d, GuiFurnace.TEXTURE);
        this.generateInfo("tab.thermalexpansion.machine.furnace");
        this.myTile = (TileFurnace)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.tankBackground = (ElementSimple)this.addElement(new ElementSimple((GuiContainerCore)this, 151, 8).setTextureOffsets(176, 104).setSize(18, 62).setTexture("thermalexpansion:textures/gui/machine/furnace.png", 256, 256));
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 53, 26).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput = this.addElement((ElementBase)new ElementSlotOverlay(this, 112, 31).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.FULL));
        this.slotTank = (ElementSlotOverlay)this.addElement(new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL).setVisible(false));
        if (!this.myTile.smallStorage()) {
            this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 8, 8, this.myTile.getEnergyStorage()));
        }
        this.progress = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 79, 34).setMode(1).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_arrow_right.png", 64, 16));
        this.speed = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 53, 44).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_flame.png", 32, 16));
        this.tank = (ElementFluidTank)this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.myTile.getTank()).setGauge(0).setAlwaysShow(true));
        this.progressFluid = (ElementFluid)this.addElement(new ElementFluid((GuiContainerCore)this, 79, 34).setFluid(this.myTile.getTankFluid()).setSize(24, 16));
        this.progressOverlay = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 79, 34).setBackground(false).setMode(1).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_arrow_fluid_right.png", 64, 16));
        this.tankBackground.setVisible(this.myTile.augmentPyrolysisClient());
        this.tank.setVisible(this.myTile.augmentPyrolysisClient());
        this.progressFluid.setVisible(this.myTile.augmentPyrolysisClient());
        this.progressOverlay.setVisible(this.myTile.augmentPyrolysisClient());
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotOutput.setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.slotTank.setVisible(this.myTile.augmentPyrolysisClient() && (this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8)));
        this.progress.setQuantity(this.baseTile.getScaledProgress(24));
        this.speed.setQuantity(this.baseTile.getScaledSpeed(16));
        this.progressFluid.setSize(this.baseTile.getScaledProgress(24), 16);
        this.progressOverlay.setQuantity(this.baseTile.getScaledProgress(24));
        this.progress.setVisible(!this.myTile.augmentPyrolysisClient());
        this.tankBackground.setVisible(this.myTile.augmentPyrolysisClient());
        this.tank.setVisible(this.myTile.augmentPyrolysisClient());
        this.progressFluid.setVisible(this.myTile.augmentPyrolysisClient());
        this.progressOverlay.setVisible(this.myTile.augmentPyrolysisClient());
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/machine/furnace.png");
    }
}
