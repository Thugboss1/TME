// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import cofh.core.gui.GuiContainerCore;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.device.ContainerFisher;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementDualScaled;
import cofh.thermalexpansion.gui.element.ElementSlotOverlayQuad;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.device.TileFisher;
import net.minecraft.util.ResourceLocation;

public class GuiFisher extends GuiDeviceBase
{
    public static final ResourceLocation TEXTURE;
    private TileFisher myTile;
    private ElementBase slotInput;
    private ElementSlotOverlayQuad slotOutput;
    private ElementDualScaled duration;
    
    public GuiFisher(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerFisher(inventory, tile), tile, inventory.field_70458_d, GuiFisher.TEXTURE);
        this.generateInfo("tab.thermalexpansion.device.fisher");
        this.myTile = (TileFisher)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 35, 35).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput = (ElementSlotOverlayQuad)this.addElement((ElementBase)new ElementSlotOverlayQuad(this, 107, 26).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotRender.FULL));
        this.duration = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 62, 35).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_alchemy.png", 32, 16));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotOutput.setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.duration.setQuantity(this.baseTile.getScaledSpeed(16));
    }
    
    protected void func_146979_b(final int x, final int y) {
        if (this.myTile.getBoostMult() > 0) {
            this.field_146289_q.func_78276_b("x" + this.myTile.getBoostMult(), 82, 42, 4210752);
        }
        super.func_146979_b(x, y);
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/device/fisher.png");
    }
}
