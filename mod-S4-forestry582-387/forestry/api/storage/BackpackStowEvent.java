// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.storage;

import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class BackpackStowEvent extends BackpackEvent
{
    public final ItemStack stackToStow;
    
    public BackpackStowEvent(final EntityPlayer player, final IBackpackDefinition backpackDefinition, final IInventory backpackInventory, final ItemStack stackToStow) {
        super(player, backpackDefinition, backpackInventory);
        this.stackToStow = stackToStow;
    }
}
