// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.block.IBlock;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.world.BlockEvent;
import crafttweaker.api.event.BlockBreakEvent;

public class MCBlockBreakEvent extends MCBlockEvent implements BlockBreakEvent
{
    private final BlockEvent.BreakEvent event;
    
    public MCBlockBreakEvent(final BlockEvent.BreakEvent event) {
        super((BlockEvent)event);
        this.event = event;
    }
    
    @Override
    public boolean getIsPlayer() {
        return this.event.getPlayer() instanceof EntityPlayerMP || this.event.getPlayer() instanceof EntityPlayerSP;
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getPlayer());
    }
    
    @Override
    public IBlock getBlock() {
        return this.getBlockState().getBlock();
    }
    
    @Override
    public int getExperience() {
        return this.event.getExpToDrop();
    }
    
    @Override
    public void setExperience(final int experience) {
        this.event.setExpToDrop(experience);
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
