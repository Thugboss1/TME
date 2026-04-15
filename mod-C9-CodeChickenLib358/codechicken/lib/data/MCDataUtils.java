// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.data;

import java.io.DataOutput;
import java.io.OutputStream;
import java.io.DataOutputStream;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.io.IOException;
import io.netty.handler.codec.EncoderException;
import java.io.DataInput;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTSizeTracker;
import java.io.InputStream;
import java.io.DataInputStream;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.google.common.base.Charsets;

public class MCDataUtils
{
    public static int readVarInt(final MCDataInput in) {
        int i = 0;
        int j = 0;
        byte b0;
        do {
            b0 = in.readByte();
            i |= (b0 & 0x7F) << j++ * 7;
            if (j > 5) {
                throw new RuntimeException("VarInt too big");
            }
        } while ((b0 & 0x80) == 0x80);
        return i;
    }
    
    public static int readVarShort(final MCDataInput in) {
        int low = in.readUShort();
        int high = 0;
        if ((low & 0x8000) != 0x0) {
            low &= 0x7FFF;
            high = in.readUByte();
        }
        return (high & 0xFF) << 15 | low;
    }
    
    public static long readVarLong(final MCDataInput in) {
        long i = 0L;
        int j = 0;
        while (true) {
            final byte b0 = in.readByte();
            i |= (long)(b0 & 0x7F) << j++ * 7;
            if (j > 10) {
                throw new RuntimeException("VarLong too big");
            }
            if ((b0 & 0x80) != 0x80) {
                return i;
            }
        }
    }
    
    public static String readString(final MCDataInput in) {
        return new String(in.readArray(in.readVarInt()), Charsets.UTF_8);
    }
    
    public static ItemStack readItemStack(final MCDataInput in) {
        ItemStack item = ItemStack.field_190927_a;
        final short itemID = in.readShort();
        if (itemID >= 0) {
            final int stackSize = in.readVarInt();
            final short damage = in.readShort();
            item = new ItemStack(Item.func_150899_d((int)itemID), stackSize, (int)damage);
            item.func_77982_d(in.readNBTTagCompound());
        }
        return item;
    }
    
    public static FluidStack readFluidStack(final MCDataInput in) {
        FluidStack fluid = null;
        final String fluidName = in.readString();
        if (fluidName.length() > 0) {
            fluid = new FluidStack(FluidRegistry.getFluid(fluidName), in.readVarInt(), in.readNBTTagCompound());
        }
        return fluid;
    }
    
    @Nullable
    public static NBTTagCompound readNBTTagCompound(final MCDataInput input) {
        final byte flag = input.readByte();
        if (flag == 0) {
            return null;
        }
        if (flag == 1) {
            try {
                return CompressedStreamTools.func_152456_a((DataInput)new DataInputStream(new MCDataInputStream(input)), new NBTSizeTracker(2097152L));
            }
            catch (final IOException e) {
                throw new EncoderException((Throwable)e);
            }
        }
        throw new EncoderException("Invalid flag for readNBTTagCompound. Expected 0 || 1 Got: " + flag + " Possible incorrect read order?");
    }
    
    public static void writeVarInt(final MCDataOutput out, int i) {
        while ((i & 0xFFFFFF80) != 0x0) {
            out.writeByte((i & 0x7F) | 0x80);
            i >>>= 7;
        }
        out.writeByte(i);
    }
    
    public static void writeVarShort(final MCDataOutput out, final int s) {
        int low = s & 0x7FFF;
        final int high = (s & 0x7F8000) >> 15;
        if (high != 0) {
            low |= 0x8000;
        }
        out.writeShort(low);
        if (high != 0) {
            out.writeByte(high);
        }
    }
    
    public static void writeVarLong(final MCDataOutput out, long value) {
        while ((value & 0xFFFFFFFFFFFFFF80L) != 0x0L) {
            out.writeByte((int)(value & 0x7FL) | 0x80);
            value >>>= 7;
        }
        out.writeByte((int)value);
    }
    
    public static void writeString(final MCDataOutput out, final String string) {
        final byte[] abyte = string.getBytes(Charsets.UTF_8);
        if (abyte.length > 32767) {
            throw new EncoderException("String too big (was " + string.length() + " bytes encoded, max " + 32767 + ")");
        }
        out.writeVarInt(abyte.length);
        out.writeArray(abyte);
    }
    
    public static void writeItemStack(final MCDataOutput out, final ItemStack stack) {
        if (stack.func_190926_b()) {
            out.writeShort(-1);
        }
        else {
            out.writeShort(Item.func_150891_b(stack.func_77973_b()));
            out.writeVarInt(stack.func_190916_E());
            out.writeShort(stack.func_77952_i());
            out.writeNBTTagCompound(stack.func_77973_b().func_77651_p() ? stack.func_77978_p() : null);
        }
    }
    
    public static void writeFluidStack(final MCDataOutput out, final FluidStack fluid) {
        if (fluid == null || FluidRegistry.getFluidName(fluid) == null) {
            out.writeString("");
        }
        else {
            out.writeString(FluidRegistry.getFluidName(fluid));
            out.writeVarInt(fluid.amount);
            out.writeNBTTagCompound(fluid.tag);
        }
    }
    
    public static void writeNBTTagCompount(@Nonnull final MCDataOutput out, @Nullable final NBTTagCompound tag) {
        if (tag == null) {
            out.writeByte(0);
            return;
        }
        try {
            out.writeByte(1);
            CompressedStreamTools.func_74800_a(tag, (DataOutput)new DataOutputStream(new MCDataOutputStream(out)));
        }
        catch (final IOException e) {
            throw new EncoderException((Throwable)e);
        }
    }
}
