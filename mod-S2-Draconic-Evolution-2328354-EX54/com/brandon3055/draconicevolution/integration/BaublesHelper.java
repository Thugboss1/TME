// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration;

import net.minecraftforge.fml.common.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import baubles.api.BaublesApi;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.capabilities.CapabilityInject;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraftforge.common.capabilities.Capability;

public class BaublesHelper
{
    @CapabilityInject(IBaublesItemHandler.class)
    public static Capability<IBaublesItemHandler> CAPABILITY_BAUBLES;
    
    @Optional.Method(modid = "baubles")
    public static List<ItemStack> getBaubles(final EntityPlayer entity) {
        if (BaublesHelper.CAPABILITY_BAUBLES == null) {
            return new ArrayList<ItemStack>();
        }
        final IBaublesItemHandler handler = BaublesApi.getBaublesHandler(entity);
        if (handler == null) {
            return new ArrayList<ItemStack>();
        }
        return IntStream.range(0, handler.getSlots()).mapToObj((IntFunction<?>)handler::getStackInSlot).filter(stack -> !stack.func_190926_b()).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
    }
    
    static {
        BaublesHelper.CAPABILITY_BAUBLES = null;
    }
}
