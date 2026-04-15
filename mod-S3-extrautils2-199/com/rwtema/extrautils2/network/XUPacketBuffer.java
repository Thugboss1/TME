// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network;

import java.util.function.Function;
import org.apache.commons.lang3.Validate;
import java.util.function.BiConsumer;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import org.apache.commons.lang3.StringUtils;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import com.google.common.base.Throwables;
import java.nio.charset.Charset;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.math.Vec3d;
import java.nio.channels.ScatteringByteChannel;
import java.nio.ByteBuffer;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.ByteArrayOutputStream;
import net.minecraft.nbt.NBTTagCompound;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;

public class XUPacketBuffer
{
    public ByteBuf data;
    
    public XUPacketBuffer() {
        this.data = Unpooled.buffer();
    }
    
    public XUPacketBuffer(final ByteBuf data) {
        this.data = data;
    }
    
    public static byte[] compress(final NBTTagCompound p_74798_0_) throws IOException {
        final ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        CompressedStreamTools.func_74799_a(p_74798_0_, (OutputStream)bytearrayoutputstream);
        return bytearrayoutputstream.toByteArray();
    }
    
    public static NBTTagCompound readCompressed(final byte[] p_152457_0_) throws IOException {
        return CompressedStreamTools.func_74796_a((InputStream)new ByteArrayInputStream(p_152457_0_));
    }
    
    public ByteBuf writeBoolean(final boolean value) {
        return this.data.writeBoolean(value);
    }
    
    public ByteBuf writeByte(final int value) {
        return this.data.writeByte(value);
    }
    
    public ByteBuf writeShort(final int value) {
        return this.data.writeShort(value);
    }
    
    public ByteBuf writeMedium(final int value) {
        return this.data.writeMedium(value);
    }
    
    public ByteBuf writeInt(final int value) {
        return this.data.writeInt(value);
    }
    
    public ByteBuf writeLong(final long value) {
        return this.data.writeLong(value);
    }
    
    public ByteBuf writeChar(final int value) {
        return this.data.writeChar(value);
    }
    
    public ByteBuf writeFloat(final float value) {
        return this.data.writeFloat(value);
    }
    
    public ByteBuf writeDouble(final double value) {
        return this.data.writeDouble(value);
    }
    
    public ByteBuf writeBytes(final ByteBuf src) {
        return this.data.writeBytes(src);
    }
    
    public ByteBuf writeBytes(final ByteBuf src, final int length) {
        return this.data.writeBytes(src, length);
    }
    
    public ByteBuf writeBytes(final ByteBuf src, final int srcIndex, final int length) {
        return this.data.writeBytes(src, srcIndex, length);
    }
    
    public ByteBuf writeBytes(final byte[] src) {
        return this.data.writeBytes(src);
    }
    
    public ByteBuf writeBytes(final byte[] src, final int srcIndex, final int length) {
        return this.data.writeBytes(src, srcIndex, length);
    }
    
    public ByteBuf writeBytes(final ByteBuffer src) {
        return this.data.writeBytes(src);
    }
    
    public int writeBytes(final InputStream in, final int length) throws IOException {
        return this.data.writeBytes(in, length);
    }
    
    public int writeBytes(final ScatteringByteChannel in, final int length) throws IOException {
        return this.data.writeBytes(in, length);
    }
    
    public ByteBuf writeZero(final int length) {
        return this.data.writeZero(length);
    }
    
    public boolean readBoolean() {
        return this.data.readBoolean();
    }
    
    public byte readByte() {
        return this.data.readByte();
    }
    
    public short readUnsignedByte() {
        return this.data.readUnsignedByte();
    }
    
    public short readShort() {
        return this.data.readShort();
    }
    
    public int readUnsignedShort() {
        return this.data.readUnsignedShort();
    }
    
    public int readMedium() {
        return this.data.readMedium();
    }
    
    public int readUnsignedMedium() {
        return this.data.readUnsignedMedium();
    }
    
    public int readInt() {
        return this.data.readInt();
    }
    
    public long readUnsignedInt() {
        return this.data.readUnsignedInt();
    }
    
    public long readLong() {
        return this.data.readLong();
    }
    
    public char readChar() {
        return this.data.readChar();
    }
    
    public float readFloat() {
        return this.data.readFloat();
    }
    
    public double readDouble() {
        return this.data.readDouble();
    }
    
    public ByteBuf readBytes(final int length) {
        return this.data.readBytes(length);
    }
    
    public void writeVec(final Vec3d vec3) {
        this.data.writeFloat((float)vec3.field_72450_a);
        this.data.writeFloat((float)vec3.field_72448_b);
        this.data.writeFloat((float)vec3.field_72449_c);
    }
    
    public void writeChatComponent(final ITextComponent chatComponent) {
        this.writeString(ITextComponent.Serializer.func_150696_a(chatComponent));
    }
    
    public ITextComponent readChatComponent() {
        return ITextComponent.Serializer.func_150699_a(this.readString());
    }
    
    public Vec3d readVec() {
        return new Vec3d((double)this.data.readFloat(), (double)this.data.readFloat(), (double)this.data.readFloat());
    }
    
    public void writeSmallString(final String string) {
        if (string == null) {
            this.data.writeByte(0);
        }
        else {
            final byte[] stringData = string.getBytes(Charset.forName("UTF-8"));
            this.data.writeByte(stringData.length);
            this.data.writeBytes(stringData);
        }
    }
    
    public String readSmallString() {
        final short length = this.data.readUnsignedByte();
        if (length == 0) {
            return "";
        }
        final byte[] bytes = new byte[length];
        this.data.readBytes(bytes);
        return new String(bytes, Charset.forName("UTF-8"));
    }
    
    public void writeString(final String string) {
        if (string == null) {
            this.data.writeShort(0);
        }
        else {
            final byte[] stringData = string.getBytes(Charset.forName("UTF-8"));
            this.data.writeShort(stringData.length);
            this.data.writeBytes(stringData);
        }
    }
    
    public String readString() {
        final short length = this.data.readShort();
        if (length == 0) {
            return "";
        }
        final byte[] bytes = new byte[length];
        this.data.readBytes(bytes);
        return new String(bytes, Charset.forName("UTF-8"));
    }
    
    public void writeNBT(final NBTTagCompound tag) {
        if (tag == null) {
            this.data.writeShort(0);
            return;
        }
        try {
            final byte[] compressed = compress(tag);
            this.data.writeShort(compressed.length);
            this.data.writeBytes(compressed);
        }
        catch (final IOException e) {
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    @Nullable
    public NBTTagCompound readNBT() {
        try {
            return this.readNBTChecked();
        }
        catch (final IOException e) {
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    @Nullable
    public NBTTagCompound readNBTChecked() throws IOException {
        final int length = this.data.readUnsignedShort();
        if (length <= 0) {
            return null;
        }
        final byte[] bytes = new byte[length];
        this.data.readBytes(bytes);
        return readCompressed(bytes);
    }
    
    public void writeItemStack(final ItemStack item) {
        if (StackHelper.isNull(item) || item.func_77973_b() == StackHelper.nullItem()) {
            this.data.writeByte(0);
        }
        else {
            this.data.writeByte(StackHelper.getStacksize(item));
            this.data.writeShort(Item.func_150891_b(item.func_77973_b()));
            this.data.writeShort(item.func_77952_i());
            NBTTagCompound nbttagcompound = null;
            if (item.func_77973_b().func_77651_p() || item.func_77973_b().func_77645_m()) {
                nbttagcompound = item.func_77978_p();
            }
            this.writeNBT(nbttagcompound);
        }
    }
    
    public ItemStack readItemStack() {
        final short stackSize = this.data.readUnsignedByte();
        if (stackSize == 0) {
            return StackHelper.empty();
        }
        final short id = this.data.readShort();
        final short metadata = this.data.readShort();
        final Item itemById = Item.func_150899_d((int)id);
        if (itemById == StackHelper.nullItem()) {
            return StackHelper.empty();
        }
        final ItemStack itemstack = new ItemStack(itemById, (int)stackSize, (int)metadata);
        itemstack.func_77982_d(this.readNBT());
        return itemstack;
    }
    
    public void writeBlockPos(final BlockPos pos) {
        this.data.writeInt(pos.func_177958_n());
        this.data.writeByte(pos.func_177956_o());
        this.data.writeInt(pos.func_177952_p());
    }
    
    public BlockPos readBlockPos() {
        return new BlockPos(this.data.readInt(), (int)this.data.readUnsignedByte(), this.data.readInt());
    }
    
    public void writeSide(final EnumFacing e) {
        this.data.writeByte(e.ordinal());
    }
    
    public EnumFacing readSide() {
        return EnumFacing.values()[this.data.readByte()];
    }
    
    public void writePacketBuffer(final XUPacketBuffer packetBuffer) {
        this.writeInt(packetBuffer.data.readableBytes());
        this.data.writeBytes(packetBuffer.data);
    }
    
    public XUPacketBuffer readPacketBuffer() {
        final int len = this.readInt();
        final ByteBuf buffer = Unpooled.buffer(len);
        this.data.readBytes(buffer, len);
        return new XUPacketBuffer(buffer);
    }
    
    public GameProfile readProfile() {
        final byte b = this.readByte();
        if (b == 0) {
            return null;
        }
        String name;
        if ((b & 0x1) != 0x0) {
            name = this.readString();
        }
        else {
            name = null;
        }
        UUID id;
        if ((b & 0x2) != 0x0) {
            final long low = this.readLong();
            final long upp = this.readLong();
            id = new UUID(upp, low);
        }
        else {
            id = null;
        }
        return new GameProfile(id, name);
    }
    
    public void writeProfile(final GameProfile profile) {
        final UUID id = profile.getId();
        final String name = profile.getName();
        if (id == null) {
            if (StringUtils.isBlank((CharSequence)name)) {
                this.writeByte(0);
            }
            else {
                this.writeByte(1);
                this.writeString(name);
            }
        }
        else {
            final long low = id.getLeastSignificantBits();
            final long upp = id.getMostSignificantBits();
            if (StringUtils.isBlank((CharSequence)name)) {
                this.writeByte(2);
                this.writeLong(low);
                this.writeLong(upp);
            }
            else {
                this.writeByte(3);
                this.writeString(name);
                this.writeLong(low);
                this.writeLong(upp);
            }
        }
    }
    
    public void writeFluidStack(final FluidStack fluid) {
        if (fluid == null || fluid.getFluid() == null) {
            this.writeString(null);
        }
        else {
            this.writeString(FluidRegistry.getFluidName(fluid));
            this.writeInt(fluid.amount);
            this.writeNBT(fluid.tag);
        }
    }
    
    public FluidStack readFluidStack() {
        final String s = this.readString();
        if (s == null || "".equals(s)) {
            return null;
        }
        final Fluid fluid = FluidRegistry.getFluid(s);
        final int amount = this.readInt();
        final NBTTagCompound tag = this.readNBT();
        return new FluidStack(fluid, amount, tag);
    }
    
    public <T> void writeType(final Class<T> clazz, final T object) {
        this.writeTypeUnchecked(clazz, object);
    }
    
    public void writeTypeUnchecked(final Class<?> clazz, final Object object) {
        ((BiConsumer)Validate.notNull((Object)PacketTypeHandlers.writers.get(clazz))).accept(this, object);
    }
    
    public <T> T readType(final Class<T> clazz) {
        return (T)this.readTypeUnchecked((Class<Object>)clazz);
    }
    
    public <T> Object readTypeUnchecked(final Class<T> clazz) {
        return ((Function)Validate.notNull((Object)PacketTypeHandlers.readers.get(clazz))).apply(this);
    }
    
    public int readVarInt() {
        int i = 0;
        int j = 0;
        while (true) {
            final byte b0 = this.readByte();
            i |= (b0 & 0x7F) << j++ * 7;
            if (j > 5) {
                throw new RuntimeException("VarInt too big");
            }
            if ((b0 & 0x80) != 0x80) {
                return i;
            }
        }
    }
    
    public void writeVarInt(int input) {
        while ((input & 0xFFFFFF80) != 0x0) {
            this.writeByte((input & 0x7F) | 0x80);
            input >>>= 7;
        }
        this.writeByte(input);
    }
}
