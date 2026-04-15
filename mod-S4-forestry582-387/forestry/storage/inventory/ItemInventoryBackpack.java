// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.inventory;

import net.minecraft.item.Item;
import com.google.common.base.Preconditions;
import forestry.storage.items.ItemBackpack;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.storage.IBackpackDefinition;
import forestry.core.inventory.ItemInventory;

public class ItemInventoryBackpack extends ItemInventory
{
    private final IBackpackDefinition backpackDefinition;
    
    public ItemInventoryBackpack(final EntityPlayer player, final int size, final ItemStack parent) {
        super(player, size, parent);
        final Item item = parent.func_77973_b();
        Preconditions.checkArgument(item instanceof ItemBackpack, (Object)"Parent must be a backpack.");
        this.backpackDefinition = ((ItemBackpack)item).getDefinition();
    }
    
    @Override
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return this.backpackDefinition.getFilter().test(itemStack);
    }
}
