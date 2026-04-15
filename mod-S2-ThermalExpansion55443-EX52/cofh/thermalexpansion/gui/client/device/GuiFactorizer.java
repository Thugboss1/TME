// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import cofh.core.gui.GuiContainerCore;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.device.ContainerFactorizer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementButton;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.device.TileFactorizer;
import net.minecraft.util.ResourceLocation;

public class GuiFactorizer extends GuiDeviceBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/device/factorizer.png";
    public static final ResourceLocation TEXTURE;
    private TileFactorizer myTile;
    private ElementBase slotInput;
    private ElementBase slotOutput;
    private ElementButton mode;
    
    public GuiFactorizer(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerFactorizer(inventory, tile), tile, inventory.field_70458_d, GuiFactorizer.TEXTURE);
        this.generateInfo("tab.thermalexpansion.device.factorizer");
        this.myTile = (TileFactorizer)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 44, 26).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput = this.addElement((ElementBase)new ElementSlotOverlay(this, 112, 22).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.FULL));
        this.mode = (ElementButton)this.addElement((ElementBase)new ElementButton((GuiContainerCore)this, 80, 53, "Mode", 176, 0, 176, 16, 176, 32, 16, 16, "thermalexpansion:textures/gui/device/factorizer.png"));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotOutput.setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        if (this.myTile.recipeMode) {
            this.mode.setToolTip("gui.thermalexpansion.device.factorizer.modeSplit");
            this.mode.setSheetX(176);
            this.mode.setHoverX(176);
        }
        else {
            this.mode.setToolTip("gui.thermalexpansion.device.factorizer.modeCombine");
            this.mode.setSheetX(192);
            this.mode.setHoverX(192);
        }
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        if (buttonName.equalsIgnoreCase("Mode")) {
            if (this.myTile.recipeMode) {
                playClickSound(0.6f);
            }
            else {
                playClickSound(0.8f);
            }
            this.myTile.setMode(!this.myTile.recipeMode);
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/device/factorizer.png");
    }
}
