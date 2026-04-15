// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.network;

import net.minecraft.entity.player.EntityPlayer;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import java.io.DataInput;
import net.minecraft.tileentity.TileEntity;
import java.io.DataOutput;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.UUID;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;

public abstract class PacketBase
{
    private ByteArrayOutputStream arrayout;
    private DataOutputStream dataout;
    public DataInputStream datain;
    
    public PacketBase() {
        this.arrayout = new ByteArrayOutputStream();
        this.dataout = new DataOutputStream(this.arrayout);
    }
    
    public PacketBase(final byte[] data) {
        this.datain = new DataInputStream(new ByteArrayInputStream(data));
    }
    
    public PacketBase addString(final String theString) {
        try {
            this.dataout.writeUTF(theString);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addUUID(final UUID theUUID) {
        try {
            this.dataout.writeLong(theUUID.getMostSignificantBits());
            this.dataout.writeLong(theUUID.getLeastSignificantBits());
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addLong(final long theLong) {
        try {
            this.dataout.writeLong(theLong);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addInt(final int theInteger) {
        try {
            this.dataout.writeInt(theInteger);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addVarInt(int theInteger) {
        try {
            int v = 0;
            if (theInteger < 0) {
                v |= 0x40;
                theInteger ^= -1;
            }
            if ((theInteger & 0xFFFFFFC0) != 0x0) {
                v |= 0x80;
            }
            this.dataout.writeByte(v | (theInteger & 0x3F));
            for (theInteger >>>= 6; theInteger != 0; theInteger >>>= 7) {
                this.dataout.writeByte((theInteger & 0x7F) | (((theInteger & 0xFFFFFF80) != 0x0) ? 128 : 0));
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addBool(final boolean theBoolean) {
        try {
            this.dataout.writeBoolean(theBoolean);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addByte(final byte theByte) {
        try {
            this.dataout.writeByte(theByte);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addByte(final int theByte) {
        return this.addByte((byte)theByte);
    }
    
    public PacketBase addShort(final short theShort) {
        try {
            this.dataout.writeShort(theShort);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addShort(final int theShort) {
        return this.addShort((short)theShort);
    }
    
    public PacketBase addByteArray(final byte[] theByteArray) {
        try {
            this.dataout.write(theByteArray);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addFloat(final float theFloat) {
        try {
            this.dataout.writeFloat(theFloat);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addItemStack(final ItemStack theStack) {
        try {
            this.writeItemStack(theStack);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addFluidStack(final FluidStack theStack) {
        try {
            FluidHelper.writeFluidStackToPacket(theStack, this.dataout);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public PacketBase addCoords(final TileEntity theTile) {
        this.addInt(theTile.func_174877_v().func_177958_n());
        this.addInt(theTile.func_174877_v().func_177956_o());
        return this.addInt(theTile.func_174877_v().func_177952_p());
    }
    
    public PacketBase addCoords(final int x, final int y, final int z) {
        this.addInt(x);
        this.addInt(y);
        return this.addInt(z);
    }
    
    public String getString() {
        try {
            return this.datain.readUTF();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public UUID getUUID() {
        try {
            final long msb = this.datain.readLong();
            final long lsb = this.datain.readLong();
            return new UUID(msb, lsb);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public long getLong() {
        try {
            return this.datain.readLong();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return 0L;
        }
    }
    
    public int getInt() {
        try {
            return this.datain.readInt();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public int getVarInt() {
        try {
            int v = this.datain.readByte();
            int r = v & 0x3F;
            final boolean n = (v & 0x40) != 0x0;
            for (int i = 6; (v & 0x80) != 0x0; v = this.datain.readByte(), r |= (v & 0x7F) << i, i += 7) {}
            return n ? (~r) : r;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public boolean getBool() {
        try {
            return this.datain.readBoolean();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public byte getByte() {
        try {
            return this.datain.readByte();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public short getShort() {
        try {
            return this.datain.readShort();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public void getByteArray(final byte[] theByteArray) {
        try {
            this.datain.readFully(theByteArray);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public float getFloat() {
        try {
            return this.datain.readFloat();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return 0.0f;
        }
    }
    
    public ItemStack getItemStack() {
        try {
            return this.readItemStack();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return ItemStack.field_190927_a;
        }
    }
    
    public FluidStack getFluidStack() {
        try {
            return FluidHelper.readFluidStackFromPacket(this.datain);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public BlockPos getCoords() {
        return new BlockPos(this.getInt(), this.getInt(), this.getInt());
    }
    
    private void writeItemStack(final ItemStack theStack) throws IOException {
        if (theStack.func_190926_b()) {
            this.addShort(-1);
        }
        else {
            this.addShort(Item.func_150891_b(theStack.func_77973_b()));
            this.addByte(theStack.func_190916_E());
            this.addShort(ItemHelper.getItemDamage(theStack));
            this.writeNBT(theStack.func_77978_p());
        }
    }
    
    public ItemStack readItemStack() throws IOException {
        ItemStack stack = ItemStack.field_190927_a;
        final short itemID = this.getShort();
        if (itemID >= 0) {
            final byte stackSize = this.getByte();
            final short damage = this.getShort();
            stack = new ItemStack(Item.func_150899_d((int)itemID), (int)stackSize, (int)damage);
            stack.func_77982_d(this.readNBT());
        }
        return stack;
    }
    
    public void writeNBT(final NBTTagCompound nbt) throws IOException {
        if (nbt == null) {
            this.addShort(-1);
        }
        else {
            final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CompressedStreamTools.func_74799_a(nbt, (OutputStream)byteArrayOutputStream);
            final byte[] abyte = byteArrayOutputStream.toByteArray();
            this.addShort((short)abyte.length);
            this.addByteArray(abyte);
        }
    }
    
    public NBTTagCompound readNBT() throws IOException {
        final short nbtLength = this.getShort();
        if (nbtLength < 0) {
            return null;
        }
        final byte[] abyte = new byte[nbtLength];
        this.getByteArray(abyte);
        return CompressedStreamTools.func_74796_a((InputStream)new ByteArrayInputStream(abyte));
    }
    
    public void encodeInto(final ChannelHandlerContext ctx, final ByteBuf buffer) {
        buffer.writeBytes(this.arrayout.toByteArray());
    }
    
    public void decodeInto(final ChannelHandlerContext ctx, final ByteBuf buffer) {
        final byte[] bytes = new byte[buffer.capacity()];
        buffer.getBytes(0, bytes);
        this.datain = new DataInputStream(new ByteArrayInputStream(bytes));
    }
    
    public void handleClientSide(final EntityPlayer player) {
        if (player == null) {
            return;
        }
        this.handlePacket(player, false);
    }
    
    public void handleServerSide(final EntityPlayer player) {
        if (player == null) {
            return;
        }
        this.handlePacket(player, true);
    }
    
    public abstract void handlePacket(final EntityPlayer p0, final boolean p1);
}
