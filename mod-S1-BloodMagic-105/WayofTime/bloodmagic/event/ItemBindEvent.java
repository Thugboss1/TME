// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.event;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;

@Cancelable
public class ItemBindEvent extends Event
{
    private final EntityPlayer player;
    private final ItemStack itemStack;
    
    public ItemBindEvent(final EntityPlayer player, final ItemStack itemStack) {
        this.player = player;
        this.itemStack = itemStack;
    }
    
    public EntityPlayer getNewOwner() {
        return this.player;
    }
    
    public ItemStack getBindingStack() {
        return this.itemStack;
    }
}
