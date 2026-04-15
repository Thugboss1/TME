// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fluids;

import java.io.IOException;
import com.google.common.base.Throwables;
import com.rwtema.extrautils2.utils.helpers.NBTCopyHelper;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.Fluid;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraftforge.fluids.FluidStack;

public abstract class FluidRef
{
    private FluidRef() {
    }
    
    public static FluidRef wrap(final FluidStack fluidStack) {
        if (fluidStack == null) {
            return NullRef.NULL;
        }
        if (fluidStack.tag != null) {
            return new NBT(fluidStack.getFluid(), fluidStack.tag);
        }
        return new Simple(fluidStack.getFluid());
    }
    
    public static FluidRef read(final XUPacketBuffer buffer) {
        final byte b = buffer.readByte();
        switch (b) {
            default: {
                return NullRef.NULL;
            }
            case 1: {
                return Simple.readFromPacket(buffer);
            }
            case 2: {
                return readFromPacket(buffer);
            }
        }
    }
    
    public abstract Fluid getFluid();
    
    public abstract NBTTagCompound getTagCompound();
    
    public abstract int getTagHash();
    
    public void write(final XUPacketBuffer buffer) {
        this.writeToPacket(buffer);
    }
    
    @Override
    public abstract boolean equals(final Object p0);
    
    @Override
    public abstract int hashCode();
    
    protected abstract void writeToPacket(final XUPacketBuffer p0);
    
    public abstract boolean equalsFluidStack(final FluidStack p0);
    
    public String getDisplayName() {
        final FluidStack itemStack = this.createFluidStack(1);
        return itemStack.getLocalizedName();
    }
    
    protected abstract FluidStack createFluidStack(final int p0);
    
    private static class NullRef extends FluidRef
    {
        private static final NullRef NULL;
        
        private NullRef() {
            super(null);
        }
        
        @Override
        public Fluid getFluid() {
            return null;
        }
        
        @Override
        public NBTTagCompound getTagCompound() {
            return null;
        }
        
        @Override
        public int getTagHash() {
            return 0;
        }
        
        @Override
        protected void writeToPacket(final XUPacketBuffer buffer) {
            buffer.writeByte(0);
        }
        
        @Override
        public String getDisplayName() {
            return "[Null]";
        }
        
        @Override
        public boolean equalsFluidStack(final FluidStack stack) {
            return false;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj == this;
        }
        
        @Override
        public int hashCode() {
            return 0;
        }
        
        @Override
        protected FluidStack createFluidStack(final int i) {
            return null;
        }
        
        static {
            NULL = new NullRef();
        }
    }
    
    private static class Simple extends FluidRef
    {
        private final Fluid fluid;
        
        public Simple(final Fluid fluid) {
            super(null);
            this.fluid = fluid;
        }
        
        public static FluidRef readFromPacket(final XUPacketBuffer buffer) {
            final String s = buffer.readString();
            final Fluid fluid = FluidRegistry.getFluid(s);
            if (fluid == null) {
                return NullRef.NULL;
            }
            return new Simple(fluid);
        }
        
        @Override
        public Fluid getFluid() {
            return this.fluid;
        }
        
        @Override
        public NBTTagCompound getTagCompound() {
            return null;
        }
        
        @Override
        public int getTagHash() {
            return 0;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final Simple that = (Simple)o;
            return this.fluid.equals(that.fluid);
        }
        
        @Override
        public int hashCode() {
            return System.identityHashCode(this.fluid);
        }
        
        @Override
        protected void writeToPacket(final XUPacketBuffer buffer) {
            buffer.writeByte(1);
            buffer.writeString(FluidRegistry.getFluidName(this.fluid));
        }
        
        @Override
        public boolean equalsFluidStack(final FluidStack stack) {
            return stack.getFluid() == this.getFluid() && stack.tag == null;
        }
        
        @Override
        protected FluidStack createFluidStack(final int i) {
            return new FluidStack(this.fluid, i, (NBTTagCompound)null);
        }
    }
    
    private static class NBT extends FluidRef
    {
        private final Fluid fluid;
        private final NBTTagCompound tag;
        private final int tagHash;
        byte[] packetBytes;
        
        public NBT(final Fluid fluid, final NBTTagCompound tag) {
            super(null);
            this.packetBytes = null;
            this.fluid = fluid;
            final NBTCopyHelper.ResultNBT resultNBT = NBTCopyHelper.copyAndHashNBT(tag);
            this.tag = resultNBT.copy;
            this.tagHash = resultNBT.hash;
        }
        
        public NBT(final Fluid fluid, final NBTTagCompound tag, final int tagHash) {
            super(null);
            this.packetBytes = null;
            this.fluid = fluid;
            this.tag = tag;
            this.tagHash = tagHash;
        }
        
        private static FluidRef readFromPacket(final XUPacketBuffer buffer) {
            final Fluid fluid = FluidRegistry.getFluid(buffer.readString());
            final int tagHash = buffer.readInt();
            final NBTTagCompound nbt = buffer.readNBT();
            if (fluid == null) {
                return NullRef.NULL;
            }
            return new NBT(fluid, nbt, tagHash);
        }
        
        @Override
        public Fluid getFluid() {
            return this.fluid;
        }
        
        @Override
        public NBTTagCompound getTagCompound() {
            return this.tag;
        }
        
        @Override
        public int getTagHash() {
            return this.tagHash;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final NBT that = (NBT)o;
            return this.fluid.equals(that.fluid) && this.tagHash == that.tagHash && this.tagEquals(that.tag);
        }
        
        public boolean tagEquals(final NBTTagCompound otherTag) {
            return this.tag == otherTag || NBTCopyHelper.equalNBT(this.tag, otherTag);
        }
        
        @Override
        public int hashCode() {
            return System.identityHashCode(this.fluid) * 31 + this.tagHash;
        }
        
        @Override
        protected void writeToPacket(final XUPacketBuffer buffer) {
            buffer.writeByte(2);
            buffer.writeString(FluidRegistry.getFluidName(this.fluid));
            this.writeNBT(buffer);
        }
        
        private void writeNBT(final XUPacketBuffer buffer) {
            buffer.writeInt(this.tagHash);
            if (this.packetBytes == null) {
                try {
                    this.packetBytes = XUPacketBuffer.compress(this.tag);
                }
                catch (final IOException e) {
                    throw Throwables.propagate((Throwable)e);
                }
                if (this.packetBytes == null) {
                    buffer.writeShort(0);
                    return;
                }
            }
            buffer.writeShort(this.packetBytes.length);
            buffer.writeBytes(this.packetBytes);
        }
        
        @Override
        public boolean equalsFluidStack(final FluidStack stack) {
            return false;
        }
        
        @Override
        protected FluidStack createFluidStack(final int i) {
            return null;
        }
    }
}
