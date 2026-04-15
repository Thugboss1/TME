// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.damage.IDamageSource;
import crafttweaker.api.event.LootingLevelEvent;

public class MCLootingLevelEvent implements LootingLevelEvent
{
    private net.minecraftforge.event.entity.living.LootingLevelEvent event;
    
    public MCLootingLevelEvent(final net.minecraftforge.event.entity.living.LootingLevelEvent event) {
        this.event = event;
    }
    
    @Override
    public int getLootingLevel() {
        return this.event.getLootingLevel();
    }
    
    @Override
    public void setLootingLevel(final int level) {
        this.event.setLootingLevel(level);
    }
    
    @Override
    public IDamageSource getDamageSource() {
        return CraftTweakerMC.getIDamageSource(this.event.getDamageSource());
    }
    
    @Override
    public IEntityLivingBase getEntityLivingBase() {
        return CraftTweakerMC.getIEntityLivingBase(this.event.getEntityLiving());
    }
}
