// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.device.ContainerItemCollector;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.device.TileItemCollector;
import net.minecraft.util.ResourceLocation;

public class GuiItemCollector extends GuiDeviceBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/device/item_collector.png";
    public static final ResourceLocation TEXTURE;
    private TileItemCollector myTile;
    
    public GuiItemCollector(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerItemCollector(inventory, tile), tile, inventory.field_70458_d, GuiItemCollector.TEXTURE);
        this.generateInfo("tab.thermalexpansion.device.item_collector");
        this.myTile = (TileItemCollector)tile;
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/device/item_collector.png");
    }
}
