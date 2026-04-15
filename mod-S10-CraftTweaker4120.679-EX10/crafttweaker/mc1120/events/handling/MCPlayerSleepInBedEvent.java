// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.event.PlayerSleepInBedEvent;

public class MCPlayerSleepInBedEvent implements PlayerSleepInBedEvent
{
    private final net.minecraftforge.event.entity.player.PlayerSleepInBedEvent event;
    
    public MCPlayerSleepInBedEvent(final net.minecraftforge.event.entity.player.PlayerSleepInBedEvent event) {
        this.event = event;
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
    public String getResult() {
        return this.event.getResultStatus().name();
    }
    
    @Override
    public void setResult(final String result) {
        this.event.setResult(EntityPlayer.SleepResult.valueOf(result));
    }
}
