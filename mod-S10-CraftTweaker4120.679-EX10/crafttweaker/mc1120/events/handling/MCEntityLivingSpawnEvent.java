// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.mc1120.tileentity.MCMobSpawnerBaseLogic;
import crafttweaker.api.tileentity.IMobSpawnerBaseLogic;
import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraftforge.fml.common.eventhandler.Event;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IWorld;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import crafttweaker.api.event.EntityLivingSpawnEvent;

public class MCEntityLivingSpawnEvent implements EntityLivingSpawnEvent
{
    protected final LivingSpawnEvent event;
    
    public MCEntityLivingSpawnEvent(final LivingSpawnEvent event) {
        this.event = event;
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.event.getWorld());
    }
    
    @Override
    public float getX() {
        return this.event.getX();
    }
    
    @Override
    public float getY() {
        return this.event.getY();
    }
    
    @Override
    public float getZ() {
        return this.event.getZ();
    }
    
    @Override
    public void allow() {
        this.event.setResult(Event.Result.ALLOW);
    }
    
    @Override
    public void deny() {
        this.event.setResult(Event.Result.DENY);
    }
    
    @Override
    public void pass() {
        this.event.setResult(Event.Result.DEFAULT);
    }
    
    @Override
    public IEntityLivingBase getEntityLivingBase() {
        return CraftTweakerMC.getIEntityLivingBase(this.event.getEntityLiving());
    }
    
    public static class MCEntityLivingExtendedSpawnEvent extends MCEntityLivingSpawnEvent implements EntityLivingExtendedSpawnEvent
    {
        private final IMobSpawnerBaseLogic spawnerBaseLogic;
        
        public MCEntityLivingExtendedSpawnEvent(final LivingSpawnEvent.CheckSpawn event) {
            super((LivingSpawnEvent)event);
            this.spawnerBaseLogic = ((event.getSpawner() == null) ? null : new MCMobSpawnerBaseLogic(event.getSpawner()));
        }
        
        public MCEntityLivingExtendedSpawnEvent(final LivingSpawnEvent.SpecialSpawn event) {
            super((LivingSpawnEvent)event);
            this.spawnerBaseLogic = ((event.getSpawner() == null) ? null : new MCMobSpawnerBaseLogic(event.getSpawner()));
        }
        
        @Override
        public IMobSpawnerBaseLogic getSpawner() {
            return this.spawnerBaseLogic;
        }
    }
    
    public static class MCEntityLivingSpecialSpawnEvent extends MCEntityLivingExtendedSpawnEvent
    {
        public MCEntityLivingSpecialSpawnEvent(final LivingSpawnEvent.SpecialSpawn event) {
            super(event);
        }
        
        @Override
        public void allow() {
            this.event.setCanceled(false);
        }
        
        @Override
        public void deny() {
            this.event.setCanceled(true);
        }
        
        @Override
        public void pass() {
        }
    }
}
