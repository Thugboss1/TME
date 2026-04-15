// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.world.IFacing;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.block.IBlockState;
import crafttweaker.api.block.IBlock;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IWorld;
import net.minecraft.entity.EntityLivingBase;
import crafttweaker.api.event.PlayerInteractEvent;

public class MCPlayerInteractEvent implements PlayerInteractEvent
{
    private final net.minecraftforge.event.entity.player.PlayerInteractEvent event;
    
    public MCPlayerInteractEvent(final net.minecraftforge.event.entity.player.PlayerInteractEvent event) {
        this.event = event;
    }
    
    @Override
    public void damageItem(final int amount) {
        this.event.getItemStack().func_77972_a(amount, (EntityLivingBase)this.event.getEntityPlayer());
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.event.getWorld());
    }
    
    @Override
    public IBlock getBlock() {
        return this.getWorld().getBlock(this.getPosition());
    }
    
    @Override
    public IBlockState getBlockState() {
        return CraftTweakerMC.getBlockState(this.event.getWorld().func_180495_p(this.event.getPos()));
    }
    
    @Override
    public int getDimension() {
        return this.getWorld().getDimension();
    }
    
    @Override
    public String getHand() {
        return String.valueOf(this.event.getHand());
    }
    
    @Override
    public IItemStack getUsedItem() {
        return CraftTweakerMC.getIItemStack(this.event.getItemStack());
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
    public IFacing getFace() {
        return CraftTweakerMC.getIFacing(this.event.getFace());
    }
}
