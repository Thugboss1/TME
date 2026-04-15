// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.potions.IPotionEffect;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraftforge.event.entity.living.PotionEvent;
import crafttweaker.api.event.PotionEffectAddedEvent;

public class MCPotionEffectAddedEvent extends MCPotionEffectEvent implements PotionEffectAddedEvent
{
    private final PotionEvent.PotionAddedEvent event;
    
    public MCPotionEffectAddedEvent(final PotionEvent.PotionAddedEvent event) {
        super(event);
        this.event = event;
    }
    
    @Override
    public IEntityLivingBase getEntityLivingBase() {
        return CraftTweakerMC.getIEntityLivingBase(this.event.getEntityLiving());
    }
    
    @Override
    public IPotionEffect getOldEffect() {
        return CraftTweakerMC.getIPotionEffect(this.event.getOldPotionEffect());
    }
}
