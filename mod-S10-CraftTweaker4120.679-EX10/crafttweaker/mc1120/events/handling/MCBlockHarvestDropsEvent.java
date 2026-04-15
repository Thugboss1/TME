// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.WeightedItemStack;
import java.util.List;
import crafttweaker.api.block.IBlock;
import net.minecraftforge.event.world.BlockEvent;
import crafttweaker.api.event.BlockHarvestDropsEvent;

public class MCBlockHarvestDropsEvent extends MCBlockEvent implements BlockHarvestDropsEvent
{
    private final BlockEvent.HarvestDropsEvent event;
    
    public MCBlockHarvestDropsEvent(final BlockEvent.HarvestDropsEvent event) {
        super((BlockEvent)event);
        this.event = event;
    }
    
    @Override
    public float getDropChance() {
        return this.event.getDropChance();
    }
    
    @Override
    public void setDropChance(final float dropChance) {
        this.event.setDropChance(dropChance);
    }
    
    @Override
    public int getFortuneLevel() {
        return this.event.getFortuneLevel();
    }
    
    @Override
    public IBlock getBlock() {
        return this.getBlockState().getBlock();
    }
    
    @Override
    public List<WeightedItemStack> getDrops() {
        return CraftTweakerMC.getWeightedItemStackList(this.event.getDrops());
    }
    
    @Override
    public void setDrops(final List<WeightedItemStack> drops) {
        this.event.getDrops().clear();
        for (final WeightedItemStack drop : drops) {
            this.addItem(drop);
        }
    }
    
    @Override
    public void addItem(final WeightedItemStack itemStack) {
        if (this.event.getWorld().field_73012_v.nextFloat() <= itemStack.getChance()) {
            this.event.getDrops().add(CraftTweakerMC.getItemStack(itemStack.getStack()));
        }
    }
    
    @Override
    public boolean isSilkTouch() {
        return this.event.isSilkTouching();
    }
    
    @Override
    public boolean isPlayer() {
        return this.event.getHarvester() instanceof EntityPlayerMP || this.event.getHarvester() instanceof EntityPlayerSP;
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getHarvester());
    }
}
