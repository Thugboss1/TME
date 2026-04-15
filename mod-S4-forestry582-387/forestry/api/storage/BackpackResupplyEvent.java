// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.storage;

import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class BackpackResupplyEvent extends BackpackEvent
{
    public BackpackResupplyEvent(final EntityPlayer player, final IBackpackDefinition backpackDefinition, final IInventory backpackInventory) {
        super(player, backpackDefinition, backpackInventory);
    }
}
