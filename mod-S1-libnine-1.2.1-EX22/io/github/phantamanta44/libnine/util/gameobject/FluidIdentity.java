// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.gameobject;

import java.util.Objects;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;

public class FluidIdentity
{
    public static final FluidIdentity EMPTY;
    @Nullable
    private final String fluidName;
    @Nullable
    private final NBTTagCompound dataTag;
    
    public static FluidIdentity getForStack(@Nullable final FluidStack stack) {
        return (stack == null || stack.amount <= 0) ? FluidIdentity.EMPTY : new FluidIdentity(stack.getFluid(), stack.tag);
    }
    
    public FluidIdentity(@Nullable final String fluidName, @Nullable final NBTTagCompound dataTag) {
        this.fluidName = fluidName;
        this.dataTag = dataTag;
    }
    
    public FluidIdentity(@Nullable final Fluid fluid, @Nullable final NBTTagCompound dataTag) {
        this((fluid != null) ? fluid.getName() : null, dataTag);
    }
    
    public FluidIdentity(@Nullable final String fluidName) {
        this(fluidName, null);
    }
    
    public FluidIdentity(@Nullable final Fluid fluid) {
        this((fluid != null) ? fluid.getName() : null);
    }
    
    @Nullable
    public String getFluidName() {
        return this.fluidName;
    }
    
    @Nullable
    public Fluid getFluid() {
        return (this.fluidName != null) ? FluidRegistry.getFluid(this.fluidName) : null;
    }
    
    @Nullable
    public NBTTagCompound getDataTag() {
        return (this.dataTag != null) ? this.dataTag.func_74737_b() : null;
    }
    
    public boolean isEmpty() {
        return this.fluidName == null;
    }
    
    @Nullable
    public FluidStack createStack(final int amount) {
        if (amount <= 0 || this.fluidName == null) {
            return null;
        }
        return new FluidStack((Fluid)Objects.requireNonNull(this.getFluid()), amount, this.dataTag);
    }
    
    public boolean matches(@Nullable final FluidStack stack) {
        if (this.fluidName == null) {
            return stack == null || stack.amount <= 0;
        }
        return stack != null && stack.amount > 0 && stack.getFluid().getName().equals(this.fluidName) && Objects.equals(this.dataTag, stack.tag);
    }
    
    @Override
    public int hashCode() {
        if (this.fluidName == null) {
            return 0;
        }
        return this.fluidName.hashCode() * 523 ^ ((this.dataTag == null) ? -559038737 : this.dataTag.hashCode());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof FluidIdentity)) {
            return false;
        }
        final FluidIdentity o = (FluidIdentity)obj;
        if (this.fluidName == null) {
            return o.fluidName == null;
        }
        return this.fluidName.equals(o.fluidName) && Objects.equals(this.dataTag, o.dataTag);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(this.fluidName);
        if (this.dataTag != null) {
            sb.append(" ").append(this.dataTag);
        }
        return sb.toString();
    }
    
    static {
        EMPTY = new FluidIdentity((String)null);
    }
}
