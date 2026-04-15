// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.potions.IPotionEffect;
import net.minecraftforge.event.entity.living.PotionEvent;
import crafttweaker.api.event.IPotionEffectEvent;

public class MCPotionEffectEvent implements IPotionEffectEvent
{
    private final PotionEvent.PotionAddedEvent event;
    
    public MCPotionEffectEvent(final PotionEvent.PotionAddedEvent event) {
        this.event = event;
    }
    
    @Override
    public IPotionEffect getPotionEffect() {
        return CraftTweakerMC.getIPotionEffect(this.event.getPotionEffect());
    }
}
