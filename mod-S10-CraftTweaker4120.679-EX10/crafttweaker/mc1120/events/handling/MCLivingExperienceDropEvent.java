// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.event.LivingExperienceDropEvent;

public class MCLivingExperienceDropEvent implements LivingExperienceDropEvent
{
    private net.minecraftforge.event.entity.living.LivingExperienceDropEvent event;
    
    public MCLivingExperienceDropEvent(final net.minecraftforge.event.entity.living.LivingExperienceDropEvent event) {
        this.event = event;
    }
    
    @Override
    public int getDroppedExperience() {
        return this.event.getDroppedExperience();
    }
    
    @Override
    public void setDroppedExperience(final int experience) {
        this.event.setDroppedExperience(experience);
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getAttackingPlayer());
    }
    
    @Override
    public int getOriginalExperience() {
        return this.event.getOriginalExperience();
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
    
    @Override
    public IEntityLivingBase getEntityLivingBase() {
        return CraftTweakerMC.getIEntityLivingBase(this.event.getEntityLiving());
    }
}
