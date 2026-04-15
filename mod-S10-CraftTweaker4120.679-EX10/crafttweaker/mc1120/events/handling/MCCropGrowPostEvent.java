// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.block.IBlockState;
import net.minecraftforge.event.world.BlockEvent;
import crafttweaker.api.event.CropGrowPostEvent;

public class MCCropGrowPostEvent extends MCBlockEvent implements CropGrowPostEvent
{
    private BlockEvent.CropGrowEvent.Post event;
    
    public MCCropGrowPostEvent(final BlockEvent.CropGrowEvent.Post event) {
        super((BlockEvent)event);
        this.event = event;
    }
    
    @Override
    public IBlockState getOriginalBlockState() {
        return CraftTweakerMC.getBlockState(this.event.getOriginalState());
    }
}
