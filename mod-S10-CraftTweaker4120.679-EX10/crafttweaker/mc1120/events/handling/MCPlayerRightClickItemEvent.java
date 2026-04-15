// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraft.util.EnumActionResult;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import crafttweaker.api.event.PlayerRightClickItemEvent;

public class MCPlayerRightClickItemEvent extends MCPlayerInteractEvent implements PlayerRightClickItemEvent
{
    private net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickItem event;
    
    public MCPlayerRightClickItemEvent(final net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickItem event) {
        super((net.minecraftforge.event.entity.player.PlayerInteractEvent)event);
        this.event = event;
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
    public String getCancellationResult() {
        return this.event.getCancellationResult().name();
    }
    
    @Override
    public void setCancellationResult(final String value) {
        this.event.setCancellationResult(EnumActionResult.valueOf(value));
    }
}
