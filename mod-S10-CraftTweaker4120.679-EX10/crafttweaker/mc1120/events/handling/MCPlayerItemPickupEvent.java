// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import crafttweaker.api.event.PlayerItemPickupEvent;

public class MCPlayerItemPickupEvent implements PlayerItemPickupEvent
{
    private PlayerEvent.ItemPickupEvent event;
    
    public MCPlayerItemPickupEvent(final PlayerEvent.ItemPickupEvent event) {
        this.event = event;
    }
    
    @Override
    public IItemStack getStackCopy() {
        return CraftTweakerMC.getIItemStack(this.event.getStack());
    }
    
    @Override
    public IEntityItem getOriginalEntity() {
        return CraftTweakerMC.getIEntityItem(this.event.getOriginalEntity());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.player);
    }
}
