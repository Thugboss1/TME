// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.gui;

import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.gui.ContainerForestry;
import forestry.core.gui.ContainerNaturalistInventory;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.gui.IGuiSelectable;
import forestry.storage.inventory.ItemInventoryBackpackPaged;
import forestry.core.gui.ContainerItemInventory;

public class ContainerNaturalistBackpack extends ContainerItemInventory<ItemInventoryBackpackPaged> implements IGuiSelectable
{
    public ContainerNaturalistBackpack(final EntityPlayer player, final ItemInventoryBackpackPaged inventory, final int selectedPage) {
        super(inventory, player.field_71071_by, 18, 120);
        ContainerNaturalistInventory.addInventory(this, inventory, selectedPage);
    }
    
    @Override
    public void handleSelectionRequest(final EntityPlayerMP player, final int primary, final int secondary) {
        ((ItemInventoryBackpackPaged)this.inventory).flipPage((EntityPlayer)player, (short)primary);
    }
}
