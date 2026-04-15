// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IFacing;
import net.minecraftforge.event.world.BlockEvent;
import crafttweaker.api.event.BlockNeighborNotifyEvent;

public class MCBlockNeighborNotifyEvent extends MCBlockEvent implements BlockNeighborNotifyEvent
{
    private final BlockEvent.NeighborNotifyEvent event;
    
    public MCBlockNeighborNotifyEvent(final BlockEvent.NeighborNotifyEvent event) {
        super((BlockEvent)event);
        this.event = event;
    }
    
    @Override
    public boolean getForceRedstoneUpdate() {
        return this.event.getForceRedstoneUpdate();
    }
    
    @Override
    public IFacing[] notifiedSides() {
        return (IFacing[])this.event.getNotifiedSides().stream().map(CraftTweakerMC::getIFacing).toArray(IFacing[]::new);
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
