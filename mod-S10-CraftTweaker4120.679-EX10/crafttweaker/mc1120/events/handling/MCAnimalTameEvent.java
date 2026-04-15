// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityAnimal;
import crafttweaker.api.event.AnimalTameEvent;

public class MCAnimalTameEvent implements AnimalTameEvent
{
    private final net.minecraftforge.event.entity.living.AnimalTameEvent event;
    
    public MCAnimalTameEvent(final net.minecraftforge.event.entity.living.AnimalTameEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntityAnimal getAnimal() {
        return CraftTweakerMC.getIEntityAnimal(this.event.getAnimal());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getTamer());
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
}
