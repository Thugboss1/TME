// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.tiles;

import forestry.database.gui.ContainerDatabase;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.database.gui.GuiDatabase;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.IInventoryAdapter;
import forestry.database.inventory.InventoryDatabase;
import forestry.core.tiles.TileBase;

public class TileDatabase extends TileBase
{
    public TileDatabase() {
        this.setInternalInventory(new InventoryDatabase(this));
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiDatabase(this, player);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerDatabase(this, player.field_71071_by);
    }
}
