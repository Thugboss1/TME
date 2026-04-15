// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import cofh.core.util.helpers.StringHelper;
import net.minecraftforge.fluids.IFluidTank;
import cofh.core.gui.element.ElementFluidTank;
import cofh.core.gui.element.ElementBase;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.device.ContainerDiffuser;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementDualScaled;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import cofh.thermalexpansion.block.device.TileDiffuser;
import net.minecraft.util.ResourceLocation;

public class GuiDiffuser extends GuiDeviceBase
{
    public static final ResourceLocation TEXTURE;
    private TileDiffuser myTile;
    private ElementSlotOverlay[] slotInput;
    private ElementSlotOverlay[] slotTankInput;
    private ElementDualScaled duration;
    
    public GuiDiffuser(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerDiffuser(inventory, tile), tile, inventory.field_70458_d, GuiDiffuser.TEXTURE);
        this.slotInput = new ElementSlotOverlay[2];
        this.slotTankInput = new ElementSlotOverlay[2];
        this.generateInfo("tab.thermalexpansion.device.diffuser");
        this.myTile = (TileDiffuser)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput[0] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 35, 35).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotInput[1] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 35, 35).setSlotInfo(ElementSlotOverlay.SlotColor.GREEN, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.BOTTOM));
        this.slotTankInput[0] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.FULL));
        this.slotTankInput[1] = (ElementSlotOverlay)this.addElement((ElementBase)new ElementSlotOverlay(this, 152, 9).setSlotInfo(ElementSlotOverlay.SlotColor.PURPLE, ElementSlotOverlay.SlotType.TANK, ElementSlotOverlay.SlotRender.BOTTOM));
        this.duration = (ElementDualScaled)this.addElement(new ElementDualScaled((GuiContainerCore)this, 62, 35).setSize(16, 16).setTexture("cofh:textures/gui/elements/scale_alchemy.png", 32, 16));
        this.addElement((ElementBase)new ElementFluidTank((GuiContainerCore)this, 152, 9, (IFluidTank)this.baseTile.getTank()).setAlwaysShow(true));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput[0].setVisible(this.myTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotInput[1].setVisible(this.myTile.hasSideType(5));
        this.slotTankInput[0].setVisible(this.myTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotTankInput[1].setVisible(this.myTile.hasSideType(6));
        if (!this.baseTile.hasSideType(1)) {
            this.slotInput[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
            this.slotTankInput[1].setSlotRender(ElementSlotOverlay.SlotRender.FULL);
        }
        else {
            this.slotInput[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
            this.slotTankInput[1].setSlotRender(ElementSlotOverlay.SlotRender.BOTTOM);
        }
        this.duration.setQuantity(this.myTile.getScaledSpeed(16));
    }
    
    protected void func_146979_b(final int x, final int y) {
        if (this.myTile.getBoostAmp() > 0) {
            this.field_146289_q.func_78276_b("+" + this.myTile.getBoostAmp() + " " + StringHelper.localize("info.cofh.potency"), 82, (this.myTile.getBoostDur() > 0) ? 35 : 40, 4210752);
        }
        if (this.myTile.getBoostDur() > 0) {
            this.field_146289_q.func_78276_b("x" + (1 + this.myTile.getBoostDur()) + " " + StringHelper.localize("info.cofh.duration"), 82, (this.myTile.getBoostAmp() > 0) ? 45 : 40, 4210752);
        }
        super.func_146979_b(x, y);
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/device/diffuser.png");
    }
}
