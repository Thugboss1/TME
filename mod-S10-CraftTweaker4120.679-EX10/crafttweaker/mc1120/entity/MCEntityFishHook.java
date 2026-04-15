// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityFishHook;
import crafttweaker.api.entity.IEntityFishHook;

public class MCEntityFishHook extends MCEntity implements IEntityFishHook
{
    private final EntityFishHook entityFishHook;
    
    public MCEntityFishHook(final EntityFishHook entityFishHook) {
        super((Entity)entityFishHook);
        this.entityFishHook = entityFishHook;
    }
    
    @Override
    public String getState() {
        return this.entityFishHook.field_190627_av.name().toUpperCase();
    }
    
    @Override
    public void setState(final String state) {
        this.entityFishHook.field_190627_av = EntityFishHook.State.valueOf(state.toUpperCase());
    }
    
    @Override
    public IEntity getCaughtEntity() {
        return CraftTweakerMC.getIEntity(this.entityFishHook.field_146043_c);
    }
    
    @Override
    public void setCaughtEntity(final IEntity entity) {
        this.entityFishHook.field_146043_c = CraftTweakerMC.getEntity(entity);
    }
    
    @Override
    public IPlayer getAngler() {
        return CraftTweakerMC.getIPlayer(this.entityFishHook.func_190619_l());
    }
    
    @Override
    public void setLureSpeed(final int lureSpeed) {
        this.entityFishHook.func_191516_a(lureSpeed);
    }
    
    @Override
    public void setLuck(final int luck) {
        this.entityFishHook.func_191517_b(luck);
    }
}
