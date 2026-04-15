// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.world.BlockEvent;
import crafttweaker.api.event.CropGrowPreEvent;

public class MCCropGrowPreEvent extends MCBlockEvent implements CropGrowPreEvent
{
    private BlockEvent.CropGrowEvent.Pre event;
    
    public MCCropGrowPreEvent(final BlockEvent.CropGrowEvent.Pre event) {
        super((BlockEvent)event);
        this.event = event;
    }
    
    @Override
    public String getResult() {
        return String.valueOf(this.event.getResult());
    }
    
    @Override
    public void setDenied() {
        this.event.setResult(Event.Result.DENY);
    }
    
    @Override
    public void setDefault() {
        this.event.setResult(Event.Result.DEFAULT);
    }
    
    @Override
    public void setAllowed() {
        this.event.setResult(Event.Result.ALLOW);
    }
}
