// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.machine;

import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementButton;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementFluid;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementSimple;
import cofh.core.gui.element.ElementDualScaled;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.gui.element.ElementSlotOverlayCrafter;
import cofh.thermalexpansion.gui.container.machine.ContainerCrafter;
import cofh.thermalexpansion.block.machine.TileCrafter;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiCrafter extends GuiPoweredBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/machine/crafter.png";
    public static final ResourceLocation TEXTURE;
    private TileCrafter myTile;
    private ContainerCrafter myContainer;
    ElementSlotOverlayCrafter slotInput;
    ElementBase slotOutput;
    ElementBase slotTank;
    private ElementDualScaled progress;
    private ElementSimple tankBackground;
    private ElementFluidTank tank;
    private ElementFluid progressFluid;
    private ElementDualScaled progressOverlay;
    
    public GuiCrafter(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerCrafter(inventory, tile), tile, inventory.field_70458_d, GuiCrafter.TEXTURE);
        this.generateInfo("tab.thermalexpansion.machine.crafter");
        this.myTile = (TileCrafter)tile;
        this.myContainer = (ContainerCrafter)this.field_147002_h;
        this.field_147000_g = 208;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.tankBackground = (ElementSimple)this.addElement(new ElementSimple((GuiContainerCore)this, 151, 8).setTextureOffsets(176, 104).setSize(18, 62).setTexture("thermalexpansion:textures/gui/machine/crafter.png", 256, 256));
        this.slotInput = (ElementSlotOverlayCrafter)this.addElement((ElementBase)new ElementSlotOverlayCrafter(this, 8, 77));
        this.slotOutput = this.addElement((ElementBase)new ElementSlotOverlay(this, 121, 17).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.FULL));
        if (!this.myTile.smallStorage()) {
            this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 8, 8, this.myTile.getEnergyStorage()));
        }
        this.progress = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 92, 21).setMode(1).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_arrow_right.png", 64, 16));
        this.addElement((ElementBase)new ElementButton((GuiContainerCore)this, 96, 48, "SetRecipe", 176, 0, 176, 16, 176, 32, 16, 16, "thermalexpansion:textures/gui/machine/crafter.png").setToolTip("gui.thermalexpansion.machine.crafter.setRecipe"));
        this.tank = (ElementFluidTank)this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.myTile.getTank()).setGauge(1).setAlwaysShow(true));
        this.progressFluid = (ElementFluid)this.addElement(new ElementFluid((GuiContainerCore)this, 92, 21).setFluid(this.myTile.getTankFluid()).setSize(24, 16));
        this.progressOverlay = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 92, 21).setBackground(false).setMode(1).setSize(24, 16).setTexture("cofh:textures/gui/elements/progress_arrow_fluid_right.png", 64, 16));
        this.tankBackground.setVisible(this.myTile.augmentTank());
        this.tank.setVisible(this.myTile.augmentTank());
        this.progressFluid.setVisible(this.myTile.fluidArrow());
        this.progressOverlay.setVisible(this.myTile.fluidArrow());
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotOutput.setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.progress.setQuantity(this.baseTile.getScaledProgress(24));
        this.progressFluid.setSize(this.baseTile.getScaledProgress(24), 16);
        this.progressOverlay.setQuantity(this.baseTile.getScaledProgress(24));
        this.progress.setVisible(!this.myTile.fluidArrow());
        this.tankBackground.setVisible(this.myTile.augmentTank());
        this.tank.setVisible(this.myTile.augmentTank());
        this.progressFluid.setVisible(this.myTile.fluidArrow());
        this.progressOverlay.setVisible(this.myTile.fluidArrow());
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        if (buttonName.equalsIgnoreCase("SetRecipe")) {
            this.myContainer.setRecipe();
            playClickSound(0.8f);
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/machine/crafter.png");
    }
}
