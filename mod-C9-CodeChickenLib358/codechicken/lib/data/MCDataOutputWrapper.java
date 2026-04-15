// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.data;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import java.io.IOException;
import io.netty.handler.codec.EncoderException;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.io.DataOutput;

public class MCDataOutputWrapper implements MCDataOutput
{
    public DataOutput dataout;
    
    public MCDataOutputWrapper(final DataOutput out) {
        this.dataout = out;
    }
    
    public MCDataOutputWrapper(final OutputStream out) {
        this.dataout = new DataOutputStream(out);
    }
    
    @Override
    public MCDataOutputWrapper writeBoolean(final boolean b) {
        try {
            this.dataout.writeBoolean(b);
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeByte(final int b) {
        try {
            this.dataout.writeByte(b);
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeShort(final int s) {
        try {
            this.dataout.writeShort(s);
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeInt(final int i) {
        try {
            this.dataout.writeInt(i);
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeFloat(final float f) {
        try {
            this.dataout.writeFloat(f);
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeDouble(final double d) {
        try {
            this.dataout.writeDouble(d);
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeLong(final long l) {
        try {
            this.dataout.writeLong(l);
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeChar(final char c) {
        try {
            this.dataout.writeChar(c);
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
        return this;
    }
    
    @Override
    public MCDataOutput writeVarInt(final int i) {
        MCDataUtils.writeVarInt(this, i);
        return this;
    }
    
    @Override
    public MCDataOutput writeVarShort(final int s) {
        MCDataUtils.writeVarShort(this, s);
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeArray(final byte[] barray) {
        try {
            this.dataout.write(barray);
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writePos(final BlockPos pos) {
        this.writeInt(pos.func_177958_n());
        this.writeInt(pos.func_177956_o());
        this.writeInt(pos.func_177952_p());
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeString(final String s) {
        MCDataUtils.writeString(this, s);
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeItemStack(final ItemStack stack) {
        MCDataUtils.writeItemStack(this, stack);
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeNBTTagCompound(final NBTTagCompound nbt) {
        MCDataUtils.writeNBTTagCompount(this, nbt);
        return this;
    }
    
    @Override
    public MCDataOutputWrapper writeFluidStack(final FluidStack fluid) {
        MCDataUtils.writeFluidStack(this, fluid);
        return this;
    }
}
