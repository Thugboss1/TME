// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.block.IBlock;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IWorld;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.BonemealEvent;
import crafttweaker.api.event.PlayerBonemealEvent;

public class MCPlayerBonemealEvent implements PlayerBonemealEvent
{
    private final BonemealEvent event;
    
    public MCPlayerBonemealEvent(final BonemealEvent event) {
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
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.event.getWorld());
    }
    
    @Override
    public IBlock getBlock() {
        return this.getBlockState().getBlock();
    }
    
    @Override
    public IBlockState getBlockState() {
        return CraftTweakerMC.getBlockState(this.event.getBlock());
    }
    
    @Override
    public IBlockPos getPosition() {
        return CraftTweakerMC.getIBlockPos(this.event.getPos());
    }
    
    @Override
    public int getDimension() {
        return this.getWorld().getDimension();
    }
    
    @Override
    public IItemStack getItem() {
        return CraftTweakerMC.getIItemStack(this.event.getStack());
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
