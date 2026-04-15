// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.ItemStack;

public class StringToItemStack
{
    public static ItemStack toItemStack(final String origin, final String nbt) {
        try {
            final String rawId = origin.substring(0, origin.lastIndexOf(":"));
            final int otpMeta = Integer.parseInt(origin.substring(origin.lastIndexOf(":") + 1, origin.lastIndexOf("@")));
            final int otpStackSize = Integer.parseInt(origin.substring(origin.lastIndexOf("@") + 1, origin.length()));
            return GameRegistry.makeItemStack(rawId, otpMeta, otpStackSize, nbt);
        }
        catch (final Throwable t) {
            return InterItemStack.NULL_STACK;
        }
    }
}
