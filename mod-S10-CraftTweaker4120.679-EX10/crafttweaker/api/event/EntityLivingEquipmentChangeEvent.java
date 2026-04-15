// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.api.entity.IEntityEquipmentSlot;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.event.EntityLivingEquipmentChangeEvent")
@ZenRegister
public interface EntityLivingEquipmentChangeEvent extends ILivingEvent
{
    @ZenMethod
    @ZenGetter("oldItem")
    IItemStack getFrom();
    
    @ZenMethod
    @ZenGetter("newItem")
    IItemStack getTo();
    
    @ZenMethod
    @ZenGetter("slot")
    IEntityEquipmentSlot getSlot();
}
