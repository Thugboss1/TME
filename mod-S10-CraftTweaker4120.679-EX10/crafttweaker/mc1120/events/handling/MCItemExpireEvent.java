// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntity;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.api.event.ItemExpireEvent;

public class MCItemExpireEvent implements ItemExpireEvent
{
    private final net.minecraftforge.event.entity.item.ItemExpireEvent event;
    
    public MCItemExpireEvent(final net.minecraftforge.event.entity.item.ItemExpireEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntityItem getItem() {
        return CraftTweakerMC.getIEntityItem(this.event.getEntityItem());
    }
    
    @Override
    public int getExtraLife() {
        return this.event.getExtraLife();
    }
    
    @Override
    public void setExtraLife(final int extraLife) {
        this.event.setExtraLife(extraLife);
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
