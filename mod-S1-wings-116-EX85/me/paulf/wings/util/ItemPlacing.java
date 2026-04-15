// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public interface ItemPlacing<T extends ICapabilityProvider>
{
    void enumerate(final T p0, final ImmutableList.Builder<HandlerSlot> p1);
    
    default <T extends EntityLivingBase> ItemPlacing<T> forArmor(final EntityEquipmentSlot slot) {
        return (provider, handlers) -> handlers.add((Object)HandlerSlot.create((IItemHandler)provider.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.NORTH), slot.func_188454_b()));
    }
}
