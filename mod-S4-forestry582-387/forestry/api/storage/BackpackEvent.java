// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.storage;

import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;

public abstract class BackpackEvent extends Event
{
    public final EntityPlayer player;
    public final IBackpackDefinition backpackDefinition;
    public final IInventory backpackInventory;
    
    public BackpackEvent(final EntityPlayer player, final IBackpackDefinition backpackDefinition, final IInventory backpackInventory) {
        this.player = player;
        this.backpackDefinition = backpackDefinition;
        this.backpackInventory = backpackInventory;
    }
}
