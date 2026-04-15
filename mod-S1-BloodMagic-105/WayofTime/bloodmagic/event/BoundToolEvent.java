// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.event;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;

public class BoundToolEvent extends Event
{
    public EntityPlayer player;
    
    public BoundToolEvent(final EntityPlayer player) {
        this.player = player;
    }
    
    @Cancelable
    public static class Charge extends BoundToolEvent
    {
        public ItemStack result;
        
        public Charge(final EntityPlayer player, final ItemStack result) {
            super(player);
            this.result = result;
        }
    }
    
    @Cancelable
    public static class Release extends BoundToolEvent
    {
        public final ItemStack boundTool;
        public int charge;
        
        public Release(final EntityPlayer player, final ItemStack boundTool, final int charge) {
            super(player);
            this.boundTool = boundTool;
            this.charge = charge;
        }
    }
}
