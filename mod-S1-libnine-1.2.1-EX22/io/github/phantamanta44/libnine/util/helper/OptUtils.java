// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.helper;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Optional;
import net.minecraft.item.ItemStack;

public class OptUtils
{
    public static Optional<NBTTagCompound> stackTag(final ItemStack stack) {
        return stack.func_77942_o() ? Optional.of(stack.func_77978_p()) : Optional.empty();
    }
    
    public static <T> Optional<T> capability(final ICapabilityProvider provider, final Capability<T> cap) {
        if (provider.hasCapability((Capability)cap, (EnumFacing)null)) {
            return Optional.of(provider.getCapability((Capability)cap, (EnumFacing)null));
        }
        return Optional.empty();
    }
}
