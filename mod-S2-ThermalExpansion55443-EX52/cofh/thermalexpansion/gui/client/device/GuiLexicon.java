// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import cofh.core.gui.GuiContainerCore;
import cofh.thermalexpansion.gui.element.ElementSlotOverlay;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.device.ContainerLexicon;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementBase;
import cofh.thermalexpansion.block.device.TileLexicon;
import net.minecraft.util.ResourceLocation;

public class GuiLexicon extends GuiDeviceBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/device/lexicon.png";
    public static final ResourceLocation TEXTURE;
    private TileLexicon myTile;
    private ElementBase slotInput;
    private ElementBase slotOutput;
    
    public GuiLexicon(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerLexicon(inventory, tile), tile, inventory.field_70458_d, GuiLexicon.TEXTURE);
        this.generateInfo("tab.thermalexpansion.device.lexicon");
        this.myTile = (TileLexicon)tile;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.slotInput = this.addElement((ElementBase)new ElementSlotOverlay(this, 26, 35).setSlotInfo(ElementSlotOverlay.SlotColor.BLUE, ElementSlotOverlay.SlotType.STANDARD, ElementSlotOverlay.SlotRender.FULL));
        this.slotOutput = this.addElement((ElementBase)new ElementSlotOverlay(this, 130, 31).setSlotInfo(ElementSlotOverlay.SlotColor.ORANGE, ElementSlotOverlay.SlotType.OUTPUT, ElementSlotOverlay.SlotRender.FULL));
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        this.slotInput.setVisible(this.baseTile.hasSideType(1) || this.baseTile.hasSideType(8));
        this.slotOutput.setVisible(this.baseTile.hasSideType(4) || this.baseTile.hasSideType(8));
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/device/lexicon.png");
    }
}
