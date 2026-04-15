// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.block.IBlockState;
import net.minecraftforge.event.entity.player.PlayerEvent;
import crafttweaker.api.event.PlayerBreakSpeedEvent;

public class MCPlayerBreakSpeedEvent implements PlayerBreakSpeedEvent
{
    private final PlayerEvent.BreakSpeed event;
    
    public MCPlayerBreakSpeedEvent(final PlayerEvent.BreakSpeed event) {
        this.event = event;
    }
    
    @Override
    public IBlockState getBlockState() {
        return CraftTweakerMC.getBlockState(this.event.getState());
    }
    
    @Override
    public float getOriginalSpeed() {
        return this.event.getOriginalSpeed();
    }
    
    @Override
    public float getNewSpeed() {
        return this.event.getNewSpeed();
    }
    
    @Override
    public void setNewSpeed(final float newSpeed) {
        this.event.setNewSpeed(newSpeed);
    }
    
    @Override
    public IBlockPos getPosition() {
        return CraftTweakerMC.getIBlockPos(this.event.getPos());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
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
