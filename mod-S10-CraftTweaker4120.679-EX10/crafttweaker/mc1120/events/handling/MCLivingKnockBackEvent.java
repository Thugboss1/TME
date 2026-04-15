// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.event.LivingKnockBackEvent;

public class MCLivingKnockBackEvent implements LivingKnockBackEvent
{
    private final net.minecraftforge.event.entity.living.LivingKnockBackEvent event;
    
    public MCLivingKnockBackEvent(final net.minecraftforge.event.entity.living.LivingKnockBackEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntity getAttacker() {
        return CraftTweakerMC.getIEntity(this.event.getAttacker());
    }
    
    @Override
    public void setAttacker(final IEntity attacker) {
        this.event.setAttacker(CraftTweakerMC.getEntity(attacker));
    }
    
    @Override
    public float getStrength() {
        return this.event.getStrength();
    }
    
    @Override
    public void setStrength(final float strength) {
        this.event.setStrength(strength);
    }
    
    @Override
    public double getRatioX() {
        return this.event.getRatioX();
    }
    
    @Override
    public void setRatioX(final double ratioX) {
        this.event.setRatioX(ratioX);
    }
    
    @Override
    public double getRatioZ() {
        return this.event.getRatioZ();
    }
    
    @Override
    public void setRatioZ(final double ratioZ) {
        this.event.setRatioZ(ratioZ);
    }
    
    @Override
    public IEntity getOriginalAttacker() {
        return CraftTweakerMC.getIEntity(this.event.getOriginalAttacker());
    }
    
    @Override
    public float getOriginalStrength() {
        return this.event.getOriginalStrength();
    }
    
    @Override
    public double getOriginalRatioX() {
        return this.event.getOriginalRatioX();
    }
    
    @Override
    public double getOriginalRatioZ() {
        return this.event.getOriginalRatioZ();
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
