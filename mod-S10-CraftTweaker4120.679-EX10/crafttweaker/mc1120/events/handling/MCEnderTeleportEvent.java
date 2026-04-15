// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.event.EnderTeleportEvent;

public class MCEnderTeleportEvent implements EnderTeleportEvent
{
    private final net.minecraftforge.event.entity.living.EnderTeleportEvent event;
    
    public MCEnderTeleportEvent(final net.minecraftforge.event.entity.living.EnderTeleportEvent event) {
        this.event = event;
    }
    
    @Override
    public double getTargetX() {
        return this.event.getTargetX();
    }
    
    @Override
    public void setTargetX(final double targetX) {
        this.event.setTargetX(targetX);
    }
    
    @Override
    public double getTargetY() {
        return this.event.getTargetY();
    }
    
    @Override
    public void setTargetY(final double targetY) {
        this.event.setTargetY(targetY);
    }
    
    @Override
    public double getTargetZ() {
        return this.event.getTargetZ();
    }
    
    @Override
    public void setTargetZ(final double targetZ) {
        this.event.setTargetZ(targetZ);
    }
    
    @Override
    public float getAttackDamage() {
        return this.event.getAttackDamage();
    }
    
    @Override
    public void setAttackDamage(final float attackDamage) {
        this.event.setAttackDamage(attackDamage);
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
