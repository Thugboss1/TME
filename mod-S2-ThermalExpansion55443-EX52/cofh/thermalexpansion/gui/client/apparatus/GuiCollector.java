// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.apparatus;

import net.minecraft.inventory.Container;
import cofh.core.gui.container.ContainerTileAugmentable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import cofh.thermalexpansion.gui.client.GuiPoweredBase;

public class GuiCollector extends GuiPoweredBase
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/apparatus/breaker.png";
    public static final ResourceLocation TEXTURE;
    
    public GuiCollector(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerTileAugmentable(inventory, tile), tile, inventory.field_70458_d, GuiCollector.TEXTURE);
        this.generateInfo("tab.thermalexpansion.apparatus.collector");
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/apparatus/breaker.png");
    }
}
