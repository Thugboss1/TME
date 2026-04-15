// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.event;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.event.entity.living.LivingEvent;

public class ClientLivingEquipmentChangeEvent extends LivingEvent
{
    protected EntityEquipmentSlot slot;
    protected ItemStack to;
    
    public ClientLivingEquipmentChangeEvent(final EntityLivingBase entity, final EntityEquipmentSlot equipmentSlot, final ItemStack toStack) {
        super(entity);
        this.slot = equipmentSlot;
        this.to = toStack;
    }
    
    public EntityEquipmentSlot getSlot() {
        return this.slot;
    }
    
    public ItemStack getTo() {
        return this.to;
    }
}
