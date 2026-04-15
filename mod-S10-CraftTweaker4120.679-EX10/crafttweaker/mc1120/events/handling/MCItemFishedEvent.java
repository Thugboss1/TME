// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityFishHook;
import crafttweaker.api.player.IPlayer;
import crafttweaker.CraftTweakerAPI;
import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.event.ItemFishedEvent;

public class MCItemFishedEvent implements ItemFishedEvent
{
    private final net.minecraftforge.event.entity.player.ItemFishedEvent event;
    private final IItemStack[] drops;
    
    public MCItemFishedEvent(final net.minecraftforge.event.entity.player.ItemFishedEvent event) {
        this.event = event;
        this.drops = (IItemStack[])event.getDrops().stream().map(CraftTweakerMC::getIItemStack).toArray(IItemStack[]::new);
    }
    
    @Override
    public int getRodDamage() {
        return this.event.getRodDamage();
    }
    
    @Override
    public void additionalDamage(final int damage) {
        if (damage < 0) {
            CraftTweakerAPI.logError("ItemFishedEvent: additional damage applied must be non-negative");
        }
        else {
            this.event.damageRodBy(damage);
        }
    }
    
    @Override
    public IItemStack[] getDrops() {
        return this.drops;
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
    
    @Override
    public IEntityFishHook getFishHook() {
        return CraftTweakerMC.getIEntityFishHook(this.event.getHookEntity());
    }
}
