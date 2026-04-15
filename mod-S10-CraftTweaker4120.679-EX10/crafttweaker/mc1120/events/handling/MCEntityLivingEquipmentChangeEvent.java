// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityEquipmentSlot;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import crafttweaker.api.event.EntityLivingEquipmentChangeEvent;

public class MCEntityLivingEquipmentChangeEvent implements EntityLivingEquipmentChangeEvent
{
    private final LivingEquipmentChangeEvent event;
    
    public MCEntityLivingEquipmentChangeEvent(final LivingEquipmentChangeEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntityLivingBase getEntityLivingBase() {
        return CraftTweakerMC.getIEntityLivingBase(this.event.getEntityLiving());
    }
    
    @Override
    public IItemStack getFrom() {
        return CraftTweakerMC.getIItemStack(this.event.getFrom());
    }
    
    @Override
    public IItemStack getTo() {
        return CraftTweakerMC.getIItemStack(this.event.getTo());
    }
    
    @Override
    public IEntityEquipmentSlot getSlot() {
        return CraftTweakerMC.getIEntityEquipmentSlot(this.event.getSlot());
    }
}
