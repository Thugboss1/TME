// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.inventory;

import forestry.core.gui.IGuiHandlerItem;
import forestry.core.gui.GuiHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.storage.items.ItemBackpackNaturalist;
import forestry.core.gui.IPagedInventory;

public class ItemInventoryBackpackPaged extends ItemInventoryBackpack implements IPagedInventory
{
    private final ItemBackpackNaturalist backpackNaturalist;
    
    public ItemInventoryBackpackPaged(final EntityPlayer player, final int size, final ItemStack itemstack, final ItemBackpackNaturalist backpackNaturalist) {
        super(player, size, itemstack);
        this.backpackNaturalist = backpackNaturalist;
    }
    
    @Override
    public void flipPage(final EntityPlayer player, final short page) {
        GuiHandler.openGui(player, this.backpackNaturalist, page);
    }
}
