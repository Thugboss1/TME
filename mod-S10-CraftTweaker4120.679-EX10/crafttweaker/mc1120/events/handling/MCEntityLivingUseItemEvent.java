// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import crafttweaker.api.event.EntityLivingUseItemEvent;

public class MCEntityLivingUseItemEvent implements EntityLivingUseItemEvent
{
    private final LivingEntityUseItemEvent event;
    
    public MCEntityLivingUseItemEvent(final LivingEntityUseItemEvent event) {
        this.event = event;
    }
    
    @Override
    public IItemStack getItem() {
        return CraftTweakerMC.getIItemStack(this.event.getItem());
    }
    
    @Override
    public IEntityLivingBase getEntityLivingBase() {
        return CraftTweakerMC.getIEntityLivingBase(this.event.getEntityLiving());
    }
    
    @Override
    public boolean isPlayer() {
        return this.event.getEntityLiving() instanceof EntityPlayer;
    }
    
    @Override
    public IPlayer getPlayer() {
        return (this.event.getEntityLiving() instanceof EntityPlayer) ? CraftTweakerMC.getIPlayer((EntityPlayer)this.event.getEntityLiving()) : null;
    }
    
    @Override
    public int getDuration() {
        return this.event.getDuration();
    }
    
    @Override
    public void setDuration(final int duration) {
        this.event.setDuration(duration);
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
    
    public static class Start extends MCEntityLivingUseItemEvent implements EntityLivingUseItemEvent.Start
    {
        public Start(final LivingEntityUseItemEvent.Start event) {
            super((LivingEntityUseItemEvent)event);
        }
    }
    
    public static class Stop extends MCEntityLivingUseItemEvent implements EntityLivingUseItemEvent.Stop
    {
        public Stop(final LivingEntityUseItemEvent.Stop event) {
            super((LivingEntityUseItemEvent)event);
        }
    }
    
    public static class Tick extends MCEntityLivingUseItemEvent implements EntityLivingUseItemEvent.Tick
    {
        public Tick(final LivingEntityUseItemEvent.Tick event) {
            super((LivingEntityUseItemEvent)event);
        }
    }
    
    public static class Finish extends MCEntityLivingUseItemEvent implements EntityLivingUseItemEvent.Finish
    {
        public Finish(final LivingEntityUseItemEvent.Finish event) {
            super((LivingEntityUseItemEvent)event);
        }
    }
}
