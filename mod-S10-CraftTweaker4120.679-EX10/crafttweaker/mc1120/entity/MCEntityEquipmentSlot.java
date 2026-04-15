// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import java.util.Objects;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.inventory.EntityEquipmentSlot;
import crafttweaker.api.entity.IEntityEquipmentSlot;

public class MCEntityEquipmentSlot implements IEntityEquipmentSlot
{
    private final EntityEquipmentSlot slot;
    
    public MCEntityEquipmentSlot(final EntityEquipmentSlot slot) {
        this.slot = slot;
    }
    
    @Override
    public int getIndex() {
        return this.slot.func_188454_b();
    }
    
    @Override
    public int getSlotIndex() {
        return this.slot.func_188452_c();
    }
    
    @Override
    public String getName() {
        return this.slot.func_188450_d();
    }
    
    @Override
    public int compareTo(final IEntityEquipmentSlot other) {
        return this.slot.compareTo((Enum)CraftTweakerMC.getEntityEquipmentSlot(other));
    }
    
    @Override
    public Object getInternal() {
        return this.slot;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCEntityEquipmentSlot that = (MCEntityEquipmentSlot)o;
        return this.slot == that.slot;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.slot);
    }
}
