// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntity;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.event.ItemTossEvent;

public class MCItemTossEvent implements ItemTossEvent
{
    private final net.minecraftforge.event.entity.item.ItemTossEvent event;
    
    public MCItemTossEvent(final net.minecraftforge.event.entity.item.ItemTossEvent event) {
        this.event = event;
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getPlayer());
    }
    
    @Override
    public IEntityItem getItem() {
        return CraftTweakerMC.getIEntityItem(this.event.getEntityItem());
    }
    
    @Override
    public IEntity getEntity() {
        return this.getItem();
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
