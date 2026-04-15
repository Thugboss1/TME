// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import net.minecraftforge.event.world.BlockEvent;
import crafttweaker.api.event.BlockFarmlandTrampleEvent;

public class MCBlockFarmlandTrampleEvent extends MCBlockEvent implements BlockFarmlandTrampleEvent
{
    private final BlockEvent.FarmlandTrampleEvent event;
    
    public MCBlockFarmlandTrampleEvent(final BlockEvent.FarmlandTrampleEvent event) {
        super((BlockEvent)event);
        this.event = event;
    }
    
    @Override
    public IEntity getEntity() {
        return CraftTweakerMC.getIEntity(this.event.getEntity());
    }
    
    @Override
    public float getFallDistance() {
        return this.event.getFallDistance();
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
