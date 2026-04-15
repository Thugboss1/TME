// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.event.PlayerSetSpawnEvent;

public class MCPlayerSetSpawnEvent implements PlayerSetSpawnEvent
{
    private final net.minecraftforge.event.entity.player.PlayerSetSpawnEvent event;
    
    public MCPlayerSetSpawnEvent(final net.minecraftforge.event.entity.player.PlayerSetSpawnEvent event) {
        this.event = event;
    }
    
    @Override
    public IBlockPos getNewSpawn() {
        return CraftTweakerMC.getIBlockPos(this.event.getNewSpawn());
    }
    
    @Override
    public boolean getIsForced() {
        return this.event.isForced();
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
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
