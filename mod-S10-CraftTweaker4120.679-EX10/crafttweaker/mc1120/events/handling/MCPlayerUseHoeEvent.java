// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.block.IBlock;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.UseHoeEvent;
import crafttweaker.api.event.PlayerUseHoeEvent;

public class MCPlayerUseHoeEvent implements PlayerUseHoeEvent
{
    private final UseHoeEvent event;
    
    public MCPlayerUseHoeEvent(final UseHoeEvent event) {
        this.event = event;
    }
    
    @Override
    public void process() {
        this.event.setResult(Event.Result.ALLOW);
    }
    
    @Override
    public boolean isProcessed() {
        return this.event.getResult() == Event.Result.ALLOW;
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
    
    @Override
    public IItemStack getItem() {
        return CraftTweakerMC.getIItemStack(this.event.getCurrent());
    }
    
    @Override
    public IWorld getBlocks() {
        return CraftTweakerMC.getIWorld(this.event.getWorld());
    }
    
    @Override
    public int getDimension() {
        return this.getBlocks().getDimension();
    }
    
    @Override
    public IBlock getBlock() {
        return this.getBlockState().getBlock();
    }
    
    @Override
    public IBlockState getBlockState() {
        return CraftTweakerMC.getBlockState(this.event.getWorld().func_180495_p(this.event.getPos()));
    }
    
    @Override
    public IBlockPos getPosition() {
        return CraftTweakerMC.getIBlockPos(this.event.getPos());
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
