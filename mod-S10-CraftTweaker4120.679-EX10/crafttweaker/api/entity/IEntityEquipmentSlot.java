// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.entity;

import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenGetter;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.entity.IEntityEquipmentSlot")
@ZenRegister
public interface IEntityEquipmentSlot
{
    @ZenGetter("index")
    int getIndex();
    
    @ZenGetter("slotIndex")
    int getSlotIndex();
    
    @ZenGetter("name")
    String getName();
    
    @ZenOperator(OperatorType.COMPARE)
    int compareTo(final IEntityEquipmentSlot p0);
    
    Object getInternal();
}
