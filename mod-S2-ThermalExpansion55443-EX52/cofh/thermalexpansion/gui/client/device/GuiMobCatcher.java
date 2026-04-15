// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import cofh.core.gui.GuiContainerCore;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.device.ContainerMobCatcher;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementButton;
import cofh.thermalexpansion.gui.element.ElementSlotOverlayQuad;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.device.TileMobCatcher;
import net.minecraft.util.ResourceLocation;

public class GuiMobCatcher extends GuiDeviceBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/device/mob_catcher.png";
    public static final ResourceLocation TEXTURE;
    public static final String[] TOOLTIPS;
    private TileMobCatcher myTile;
    private ElementBase slotInput;
    private ElementSlotOverlayQuad slotOutput;
    private ElementButton modeSel;
    
    public GuiMobCatcher(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerMobCatcher(inventory, tile), tile, inventory.field_70458_d, GuiMobCatcher.TEXTURE);
        this.generateInfo("tab.thermalexpansion.device.mob_catcher");
        this.myTile = (TileMobCatcher)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 35, 35).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput = (ElementSlotOverlayQuad)this.addElement((ElementBase)new ElementSlotOverlayQuad(this, 107, 26).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotRender.FULL));
        this.modeSel = (ElementButton)this.addElement((ElementBase)new ElementButton((GuiContainerCore)this, 80, 53, "Mode", 176, 0, 176, 16, 176, 32, 16, 16, "thermalexpansion:textures/gui/device/mob_catcher.png"));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotOutput.setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
        this.modeSel.setToolTip(GuiMobCatcher.TOOLTIPS[this.myTile.modeFlag]);
        this.modeSel.setSheetX(176 + this.myTile.modeFlag * 16);
        this.modeSel.setHoverX(176 + this.myTile.modeFlag * 16);
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        if (buttonName.equalsIgnoreCase("Mode")) {
            playClickSound(0.6f + this.myTile.mode * 0.1f);
            this.myTile.toggleMode(mouseButton == 1);
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/device/mob_catcher.png");
        TOOLTIPS = new String[] { "gui.thermalexpansion.device.mob_catcher.modeAll", "gui.thermalexpansion.device.mob_catcher.modeHostile", "gui.thermalexpansion.device.mob_catcher.modeFriendly" };
    }
}
