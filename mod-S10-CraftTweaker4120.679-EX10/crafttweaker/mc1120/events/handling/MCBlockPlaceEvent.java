// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.block.IBlock;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraftforge.event.world.BlockEvent;
import crafttweaker.api.event.BlockPlaceEvent;

public class MCBlockPlaceEvent extends MCBlockEvent implements BlockPlaceEvent
{
    private BlockEvent.PlaceEvent event;
    
    public MCBlockPlaceEvent(final BlockEvent.PlaceEvent event) {
        super((BlockEvent)event);
        this.event = event;
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getPlayer());
    }
    
    @Override
    public IBlockState getCurrent() {
        return CraftTweakerMC.getBlockState(this.event.getPlacedBlock());
    }
    
    @Override
    public IBlockState getPlacedAgainst() {
        return CraftTweakerMC.getBlockState(this.event.getPlacedAgainst());
    }
    
    @Override
    public IBlock getBlock() {
        return this.getBlockState().getBlock();
    }
    
    @Override
    public String getHand() {
        return String.valueOf(this.event.getHand());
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
