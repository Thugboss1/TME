// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.data;

import net.minecraftforge.fluids.FluidRegistry;
import java.io.DataInput;
import net.minecraft.nbt.NBTSizeTracker;
import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;
import io.github.phantamanta44.libnine.util.math.Vec2i;
import net.minecraft.util.math.Vec3d;
import io.github.phantamanta44.libnine.util.world.WorldBlockPos;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.google.common.io.ByteArrayDataOutput;
import java.io.IOException;
import io.github.phantamanta44.libnine.util.ImpossibilityRealizedException;
import java.io.DataOutput;
import net.minecraft.nbt.CompressedStreamTools;
import com.google.common.io.ByteStreams;
import net.minecraft.nbt.NBTTagCompound;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;

public class ByteUtils
{
    public static Writer writer() {
        return new Writer();
    }
    
    public static Reader reader(final byte[] data) {
        return new Reader(data);
    }
    
    public static class Writer
    {
        private final LinkedList<byte[]> data;
        private int length;
        
        Writer() {
            this.data = new LinkedList<byte[]>();
            this.length = 0;
        }
        
        public Writer writeBytes(final byte[] b) {
            this.data.add(b);
            this.length += b.length;
            return this;
        }
        
        public Writer writeByte(final byte i) {
            this.data.add(new byte[] { i });
            ++this.length;
            return this;
        }
        
        public Writer writeInt(final int i) {
            final byte[] bytes = new byte[4];
            for (int k = 0; k < bytes.length; ++k) {
                bytes[k] = (byte)((i & 255 << k * 8) >> k * 8);
            }
            return this.writeBytes(bytes);
        }
        
        public Writer writeFloat(final float f) {
            return this.writeInt(Float.floatToRawIntBits(f));
        }
        
        public Writer writeDouble(final double f) {
            return this.writeLong(Double.doubleToRawLongBits(f));
        }
        
        public Writer writeShort(final short i) {
            final byte[] bytes = new byte[2];
            for (int k = 0; k < bytes.length; ++k) {
                bytes[k] = (byte)((i & 255 << k * 8) >> k * 8);
            }
            return this.writeBytes(bytes);
        }
        
        public Writer writeLong(final long i) {
            final byte[] bytes = new byte[8];
            for (int k = 0; k < bytes.length; ++k) {
                bytes[k] = (byte)((i & 255L << k * 8) >> k * 8);
            }
            return this.writeBytes(bytes);
        }
        
        public Writer writeBool(final boolean b) {
            return this.writeByte((byte)(b ? 1 : 0));
        }
        
        public Writer writeVarPrecision(int i) {
            while (true) {
                final int afterShift = i >>> 7;
                if (afterShift == 0) {
                    break;
                }
                this.writeByte((byte)(i & 0x7F));
                i = afterShift;
            }
            this.writeByte((byte)((i & 0x7F) | 0x80));
            return this;
        }
        
        public Writer writeString(final String s) {
            final byte[] bytes = s.getBytes(StandardCharsets.UTF_8);
            return this.writeVarPrecision(bytes.length).writeBytes(bytes);
        }
        
        public Writer writeTagCompound(final NBTTagCompound tag) {
            try {
                final ByteArrayDataOutput buf = ByteStreams.newDataOutput();
                CompressedStreamTools.func_74800_a(tag, (DataOutput)buf);
                final byte[] bytes = buf.toByteArray();
                return this.writeVarPrecision(bytes.length).writeBytes(bytes);
            }
            catch (final IOException e) {
                throw new ImpossibilityRealizedException(e);
            }
        }
        
        public Writer writeItemStack(final ItemStack stack) {
            if (stack.func_190926_b()) {
                return this.writeShort((short)(-1));
            }
            this.writeShort((short)Item.func_150891_b(stack.func_77973_b())).writeByte((byte)stack.func_190916_E()).writeShort((short)stack.func_77960_j());
            if (stack.func_77973_b().func_77645_m() || stack.func_77973_b().func_77651_p()) {
                final NBTTagCompound tag = stack.func_77973_b().getNBTShareTag(stack);
                if (tag != null) {
                    return this.writeBool(true).writeTagCompound(tag);
                }
            }
            return this.writeBool(false);
        }
        
        public Writer writeFluid(final Fluid fluid) {
            return this.writeString(fluid.getName());
        }
        
        public Writer writeFluidStack(final FluidStack stack) {
            this.writeFluid(stack.getFluid()).writeInt(stack.amount);
            return (stack.tag != null) ? this.writeBool(true).writeTagCompound(stack.tag) : this.writeBool(false);
        }
        
        public Writer writeBlockPos(final BlockPos pos) {
            return this.writeInt(pos.func_177958_n()).writeInt(pos.func_177956_o()).writeInt(pos.func_177952_p());
        }
        
        public Writer writeWorldBlockPos(final WorldBlockPos pos) {
            return this.writeInt(pos.getDimId()).writeBlockPos(pos.getPos());
        }
        
        public Writer writeVec3d(final Vec3d vec) {
            return this.writeDouble(vec.field_72450_a).writeDouble(vec.field_72448_b).writeDouble(vec.field_72449_c);
        }
        
        public Writer writeVec2i(final Vec2i vec) {
            return this.writeInt(vec.getX()).writeInt(vec.getY());
        }
        
        public Writer writeUuid(final UUID id) {
            return this.writeString(id.toString());
        }
        
        public byte[] toArray() {
            final byte[] buf = new byte[this.length];
            int pointer = 0;
            for (final byte[] chunk : this.data) {
                System.arraycopy(chunk, 0, buf, pointer, chunk.length);
                pointer += chunk.length;
            }
            return buf;
        }
    }
    
    public static class Reader
    {
        private final byte[] data;
        private int pointer;
        
        Reader(final byte[] data) {
            this.data = data;
            this.pointer = 0;
        }
        
        public Reader backUp(final int bytes) {
            this.pointer = Math.max(this.pointer - bytes, 0);
            return this;
        }
        
        public Reader advance(final int bytes) {
            this.pointer += bytes;
            return this;
        }
        
        public byte[] readBytes(final int length) {
            this.pointer += length;
            return Arrays.copyOfRange(this.data, this.pointer - length, this.pointer);
        }
        
        public byte readByte() {
            return this.data[this.pointer++];
        }
        
        public int readInt() {
            int value = 0;
            for (int i = 0; i < 4; ++i) {
                value |= Byte.toUnsignedInt(this.data[this.pointer + i]) << i * 8;
            }
            this.pointer += 4;
            return value;
        }
        
        public float readFloat() {
            return Float.intBitsToFloat(this.readInt());
        }
        
        public double readDouble() {
            return Double.longBitsToDouble(this.readLong());
        }
        
        public short readShort() {
            short value = 0;
            for (int i = 0; i < 2; ++i) {
                value |= (short)(Byte.toUnsignedInt(this.data[this.pointer + i]) << i * 8);
            }
            this.pointer += 2;
            return value;
        }
        
        public long readLong() {
            long value = 0L;
            for (int i = 0; i < 8; ++i) {
                value |= Byte.toUnsignedLong(this.data[this.pointer + i]) << i * 8;
            }
            this.pointer += 8;
            return value;
        }
        
        public boolean readBool() {
            return this.readByte() != 0;
        }
        
        public int readVarPrecision() {
            int value = 0;
            int i = 0;
            byte chunk;
            do {
                chunk = this.readByte();
                value |= (chunk & 0x7F) << 7 * i++;
            } while ((chunk & 0x80) == 0x0);
            return value;
        }
        
        public String readString() {
            final int length = this.readVarPrecision();
            this.pointer += length;
            return new String(this.data, this.pointer - length, length, StandardCharsets.UTF_8);
        }
        
        public NBTTagCompound readTagCompound() {
            try {
                final int length = this.readVarPrecision();
                return CompressedStreamTools.func_152456_a((DataInput)ByteStreams.newDataInput(this.readBytes(length)), NBTSizeTracker.field_152451_a);
            }
            catch (final Exception e) {
                throw new ImpossibilityRealizedException(e);
            }
        }
        
        public ItemStack readItemStack() {
            final short id = this.readShort();
            if (id == -1) {
                return ItemStack.field_190927_a;
            }
            final Item item = Item.func_150899_d((int)id);
            final byte amount = this.readByte();
            final short meta = this.readShort();
            final ItemStack stack = new ItemStack(item, (int)amount, (int)meta);
            if (this.readBool()) {
                stack.func_77982_d(this.readTagCompound());
            }
            return stack;
        }
        
        public Fluid readFluid() {
            return FluidRegistry.getFluid(this.readString());
        }
        
        public FluidStack readFluidStack() {
            final Fluid fluid = this.readFluid();
            final int amount = this.readInt();
            final FluidStack stack = new FluidStack(fluid, amount);
            if (this.readBool()) {
                stack.tag = this.readTagCompound();
            }
            return stack;
        }
        
        public BlockPos readBlockPos() {
            return new BlockPos(this.readInt(), this.readInt(), this.readInt());
        }
        
        public WorldBlockPos readWorldBlockPos() {
            return new WorldBlockPos(this.readInt(), this.readBlockPos());
        }
        
        public Vec3d readVec3d() {
            return new Vec3d(this.readDouble(), this.readDouble(), this.readDouble());
        }
        
        public Vec2i readVec2i() {
            return new Vec2i(this.readInt(), this.readInt());
        }
        
        public UUID readUuid() {
            return UUID.fromString(this.readString());
        }
    }
}
