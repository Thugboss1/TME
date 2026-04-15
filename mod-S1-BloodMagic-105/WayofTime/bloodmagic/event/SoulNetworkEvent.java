// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.event;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import net.minecraftforge.fml.common.eventhandler.Event;

public class SoulNetworkEvent extends Event
{
    private final SoulNetwork network;
    private SoulTicket ticket;
    
    public SoulNetworkEvent(final SoulNetwork network, final SoulTicket ticket) {
        this.network = network;
        this.ticket = ticket;
    }
    
    public SoulNetwork getNetwork() {
        return this.network;
    }
    
    public SoulTicket getTicket() {
        return this.ticket;
    }
    
    public void setTicket(final SoulTicket ticket) {
        this.ticket = ticket;
    }
    
    @Cancelable
    public static class Syphon extends SoulNetworkEvent
    {
        private boolean shouldDamage;
        
        public Syphon(final SoulNetwork network, final SoulTicket ticket) {
            super(network, ticket);
        }
        
        public boolean shouldDamage() {
            return this.shouldDamage;
        }
        
        public void setShouldDamage(final boolean shouldDamage) {
            this.shouldDamage = shouldDamage;
        }
        
        public static class Item extends Syphon
        {
            private final ItemStack stack;
            
            public Item(final SoulNetwork network, final SoulTicket ticket, final ItemStack stack) {
                super(network, ticket);
                this.stack = stack;
            }
            
            public ItemStack getStack() {
                return this.stack;
            }
        }
        
        public static class User extends Syphon
        {
            private final EntityPlayer user;
            
            public User(final SoulNetwork network, final SoulTicket ticket, final EntityPlayer user) {
                super(network, ticket);
                this.user = user;
            }
            
            public EntityPlayer getUser() {
                return this.user;
            }
        }
    }
    
    @Cancelable
    public static class Fill extends SoulNetworkEvent
    {
        private int maximum;
        
        public Fill(final SoulNetwork network, final SoulTicket ticket, final int maximum) {
            super(network, ticket);
            this.maximum = maximum;
        }
        
        public int getMaximum() {
            return this.maximum;
        }
        
        public void setMaximum(final int maximum) {
            this.maximum = maximum;
        }
    }
}
