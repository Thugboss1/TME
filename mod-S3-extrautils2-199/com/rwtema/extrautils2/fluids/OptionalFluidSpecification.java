// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fluids;

import com.rwtema.extrautils2.utils.helpers.NBTCopyHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.MinecraftForge;
import org.apache.commons.lang3.Validate;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.Map;
import net.minecraftforge.fluids.FluidRegistry;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.Fluid;
import java.util.HashMap;

public class OptionalFluidSpecification implements IOptionalFluid
{
    private static HashMap<String, OptionalFluidSpecification> cache;
    @Nullable
    Fluid fluid;
    
    @SubscribeEvent
    public static void registerFluid(final FluidRegistry.FluidRegisterEvent event) {
        for (final Map.Entry<String, Fluid> entry : FluidRegistry.getRegisteredFluids().entrySet()) {
            final OptionalFluidSpecification specification = OptionalFluidSpecification.cache.get(entry.getKey());
            if (specification != null) {
                specification.fluid = entry.getValue();
            }
        }
    }
    
    public static IOptionalFluid getInstance(final Fluid fluid) {
        return doCreate(fluid.getName());
    }
    
    public static IOptionalFluid getInstance(final String fluid) {
        return doCreate(fluid);
    }
    
    private static IOptionalFluid doCreate(final String name) {
        return OptionalFluidSpecification.cache.computeIfAbsent(name, s -> {
            final OptionalFluidSpecification specification = new OptionalFluidSpecification();
            specification.fluid = FluidRegistry.getFluid(s);
            return specification;
        });
    }
    
    public static IOptionalFluid create(final FluidStack stack) {
        if (stack.tag == null) {
            return getInstance(stack.getFluid());
        }
        return new NBTVariant(getInstance(stack.getFluid()), stack.tag);
    }
    
    @Override
    public boolean isPresent() {
        return this.fluid != null;
    }
    
    @Override
    public FluidStack createStack(final int amount) {
        return new FluidStack((Fluid)Validate.notNull((Object)this.fluid), amount);
    }
    
    @Override
    public boolean matches(final FluidStack stack) {
        return stack != null && this.fluid != null && this.fluid == stack.getFluid();
    }
    
    static {
        OptionalFluidSpecification.cache = new HashMap<String, OptionalFluidSpecification>();
        MinecraftForge.EVENT_BUS.register((Object)OptionalFluidSpecification.class);
    }
    
    public static class NBTVariant extends OptionalFluidSpecification
    {
        final IOptionalFluid parent;
        final NBTTagCompound tag;
        
        public NBTVariant(final IOptionalFluid parent, final NBTTagCompound tag) {
            this.parent = parent;
            this.tag = NBTCopyHelper.copyAndHashNBT(tag).copy;
        }
        
        @Override
        public boolean isPresent() {
            return this.parent.isPresent();
        }
        
        @Override
        public boolean matches(final FluidStack stack) {
            return this.parent.matches(stack) && NBTCopyHelper.equalNBT(this.tag, stack.tag);
        }
        
        @Override
        public FluidStack createStack(final int amount) {
            final FluidStack stack = this.parent.createStack(amount);
            stack.tag = NBTCopyHelper.copyAndHashNBT(this.tag).copy;
            return stack;
        }
    }
}
