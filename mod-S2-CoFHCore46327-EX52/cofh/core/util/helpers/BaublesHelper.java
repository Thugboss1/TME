// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import net.minecraft.util.EnumFacing;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraftforge.common.capabilities.CapabilityInject;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraftforge.common.capabilities.Capability;

public class BaublesHelper
{
    @CapabilityInject(IBaublesItemHandler.class)
    public static Capability<IBaublesItemHandler> CAPABILITY_BAUBLES;
    
    public static Iterable<ItemStack> getBaubles(final Entity entity) {
        if (BaublesHelper.CAPABILITY_BAUBLES == null) {
            return (Iterable<ItemStack>)Collections.emptyList();
        }
        final IBaublesItemHandler handler = (IBaublesItemHandler)entity.getCapability((Capability)BaublesHelper.CAPABILITY_BAUBLES, (EnumFacing)null);
        if (handler == null) {
            return (Iterable<ItemStack>)Collections.emptyList();
        }
        return IntStream.range(0, handler.getSlots()).mapToObj((IntFunction<?>)handler::getStackInSlot).filter(stack -> !stack.func_190926_b()).collect((Collector<? super Object, ?, Iterable<ItemStack>>)Collectors.toList());
    }
    
    static {
        BaublesHelper.CAPABILITY_BAUBLES = null;
    }
}
