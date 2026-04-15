// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.device.ContainerNullifier;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;

public class GuiNullifier extends GuiDeviceBase
{
    public static final ResourceLocation TEXTURE;
    
    public GuiNullifier(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerNullifier(inventory, tile), tile, inventory.field_70458_d, GuiNullifier.TEXTURE);
        this.generateInfo("tab.thermalexpansion.device.nullifier");
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/device/nullifier.png");
    }
}
