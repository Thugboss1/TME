// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraft.util.EnumActionResult;
import net.minecraftforge.fml.common.eventhandler.Event;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IVector3d;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import crafttweaker.api.event.PlayerRightClickBlockEvent;

public class MCPlayerRightClickBlockEvent extends MCPlayerInteractEvent implements PlayerRightClickBlockEvent
{
    private final net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock event;
    
    public MCPlayerRightClickBlockEvent(final net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock event) {
        super((net.minecraftforge.event.entity.player.PlayerInteractEvent)event);
        this.event = event;
    }
    
    @Override
    public IVector3d getHitVector() {
        return CraftTweakerMC.getIVector3d(this.event.getHitVec());
    }
    
    @Override
    public String getUseBlock() {
        return this.event.getUseBlock().name();
    }
    
    @Override
    public void setUseBlock(final String useBlock) {
        this.event.setUseBlock(Event.Result.valueOf(useBlock));
    }
    
    @Override
    public String getUseItem() {
        return this.event.getUseItem().name();
    }
    
    @Override
    public void setUseItem(final String useItem) {
        this.event.setUseItem(Event.Result.valueOf(useItem));
    }
    
    @Override
    public String getCancellationResult() {
        return this.event.getCancellationResult().name();
    }
    
    @Override
    public void setCancellationResult(final String value) {
        this.event.setCancellationResult(EnumActionResult.valueOf(value));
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
