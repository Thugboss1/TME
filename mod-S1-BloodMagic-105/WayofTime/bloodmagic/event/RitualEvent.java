// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.event;

import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;
import WayofTime.bloodmagic.ritual.imperfect.IImperfectRitualStone;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import WayofTime.bloodmagic.ritual.Ritual;
import java.util.UUID;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import net.minecraftforge.fml.common.eventhandler.Event;

public class RitualEvent extends Event
{
    private final IMasterRitualStone mrs;
    private final UUID ownerId;
    private final Ritual ritual;
    
    private RitualEvent(final IMasterRitualStone mrs, final UUID ownerId, final Ritual ritual) {
        this.mrs = mrs;
        this.ownerId = ownerId;
        this.ritual = ritual;
    }
    
    public IMasterRitualStone getRitualStone() {
        return this.mrs;
    }
    
    public UUID getOwnerId() {
        return this.ownerId;
    }
    
    public Ritual getRitual() {
        return this.ritual;
    }
    
    @Cancelable
    public static class RitualActivatedEvent extends RitualEvent
    {
        private final EntityPlayer player;
        private final ItemStack crystalStack;
        private final int crystalTier;
        
        public RitualActivatedEvent(final IMasterRitualStone mrs, final UUID ownerId, final Ritual ritual, final EntityPlayer player, final ItemStack activationCrystal, final int crystalTier) {
            super(mrs, ownerId, ritual, null);
            this.player = player;
            this.crystalStack = activationCrystal;
            this.crystalTier = crystalTier;
        }
        
        public EntityPlayer getPlayer() {
            return this.player;
        }
        
        public ItemStack getCrystalStack() {
            return this.crystalStack;
        }
        
        public int getCrystalTier() {
            return this.crystalTier;
        }
    }
    
    @Cancelable
    public static class RitualRunEvent extends RitualEvent
    {
        public RitualRunEvent(final IMasterRitualStone mrs, final UUID ownerId, final Ritual ritual) {
            super(mrs, ownerId, ritual, null);
        }
    }
    
    public static class RitualStopEvent extends RitualEvent
    {
        private final Ritual.BreakType method;
        
        public RitualStopEvent(final IMasterRitualStone mrs, final UUID ownerId, final Ritual ritual, final Ritual.BreakType method) {
            super(mrs, ownerId, ritual, null);
            this.method = method;
        }
        
        public Ritual.BreakType getMethod() {
            return this.method;
        }
    }
    
    @Cancelable
    public static class ImperfectRitualActivatedEvent extends Event
    {
        private final IImperfectRitualStone ims;
        private final EntityPlayer activator;
        private final ImperfectRitual imperfectRitual;
        
        public ImperfectRitualActivatedEvent(final IImperfectRitualStone ims, final EntityPlayer activator, final ImperfectRitual imperfectRitual) {
            this.ims = ims;
            this.activator = activator;
            this.imperfectRitual = imperfectRitual;
        }
        
        public IImperfectRitualStone getRitualStone() {
            return this.ims;
        }
        
        public EntityPlayer getActivator() {
            return this.activator;
        }
        
        public ImperfectRitual getImperfectRitual() {
            return this.imperfectRitual;
        }
    }
}
