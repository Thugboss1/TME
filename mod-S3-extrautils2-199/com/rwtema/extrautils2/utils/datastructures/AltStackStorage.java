// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import net.minecraft.nbt.NBTBase;
import java.io.IOException;
import javax.annotation.Nonnull;
import io.netty.buffer.ByteBuf;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import io.netty.buffer.Unpooled;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public class AltStackStorage
{
    static final byte FLAG_HASMETA = 1;
    static final byte FLAG_HASNBT = 2;
    static final byte FLAG_HASFORGECAPS = 4;
    static final byte FLAG_COUNT_ONE = 8;
    static final byte FLAG_COUNT_SIXTYFOUR = 16;
    static final byte[] EMPTY_ARRAY;
    private static final int mineCraftPrefixLength;
    
    @Nonnull
    public static byte[] storeData(@Nullable final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return AltStackStorage.EMPTY_ARRAY;
        }
        final NBTTagCompound nbt = stack.func_77955_b(new NBTTagCompound());
        final String id = nbt.func_74779_i("id");
        if ("minecraft:air".equals(id)) {
            return AltStackStorage.EMPTY_ARRAY;
        }
        final int count = nbt.func_74771_c("Count");
        if (count == 0) {
            return AltStackStorage.EMPTY_ARRAY;
        }
        final short damage = nbt.func_74765_d("Damage");
        final boolean isVanilla = id.startsWith("minecraft:") && id.indexOf(58, AltStackStorage.mineCraftPrefixLength) < 0;
        final NBTTagCompound tag = nbt.func_74764_b("tag") ? nbt.func_74775_l("tag") : null;
        final NBTTagCompound forgeCaps = nbt.func_74764_b("ForgeCaps") ? nbt.func_74775_l("ForgeCaps") : null;
        byte type = 0;
        if (damage != 0) {
            type |= 0x1;
        }
        if (tag != null) {
            type |= 0x2;
        }
        if (forgeCaps != null) {
            type |= 0x4;
        }
        if (count == 1) {
            type |= 0x8;
        }
        if (count == 64) {
            type |= 0x10;
        }
        final ByteBuf data = Unpooled.buffer();
        final XUPacketBuffer buffer = new XUPacketBuffer(data);
        data.writeByte((int)type);
        if (isVanilla) {
            buffer.writeSmallString(id.substring(AltStackStorage.mineCraftPrefixLength));
        }
        else {
            buffer.writeSmallString(id);
        }
        if (count != 1 && count != 64) {
            buffer.writeByte(count);
        }
        if (damage != 0) {
            buffer.writeShort(damage);
        }
        if (tag != null) {
            buffer.writeNBT(tag);
        }
        if (forgeCaps != null) {
            buffer.writeNBT(forgeCaps);
        }
        final int readableBytes = data.readableBytes();
        final byte[] b = new byte[readableBytes];
        data.readBytes(b);
        return b;
    }
    
    @Nullable
    public static ItemStack loadData(@Nonnull final byte[] bytes) {
        if (bytes.length == 0) {
            return StackHelper.empty();
        }
        final ByteBuf data = Unpooled.wrappedBuffer(bytes);
        final XUPacketBuffer buffer = new XUPacketBuffer(data);
        final byte type = buffer.readByte();
        String id = buffer.readSmallString();
        if (id.indexOf(58) < 0) {
            id = "minecraft:" + id;
        }
        byte count;
        if ((type & 0x8) != 0x0) {
            count = 1;
        }
        else if ((type & 0x10) != 0x0) {
            count = 64;
        }
        else {
            count = buffer.readByte();
        }
        short damage;
        if ((type & 0x1) != 0x0) {
            damage = buffer.readShort();
        }
        else {
            damage = 0;
        }
        NBTTagCompound tags = null;
        Label_0141: {
            if ((type & 0x2) != 0x0) {
                try {
                    tags = buffer.readNBTChecked();
                    break Label_0141;
                }
                catch (final IOException e) {
                    return StackHelper.empty();
                }
            }
            tags = null;
        }
        NBTTagCompound forgeCaps = null;
        Label_0165: {
            if ((type & 0x4) != 0x0) {
                try {
                    forgeCaps = buffer.readNBTChecked();
                    break Label_0165;
                }
                catch (final IOException e2) {
                    return StackHelper.empty();
                }
            }
            forgeCaps = null;
        }
        if (data.readableBytes() > 0) {
            return StackHelper.empty();
        }
        final NBTTagCompound finalTag = new NBTTagCompound();
        finalTag.func_74778_a("id", id);
        finalTag.func_74774_a("Count", count);
        finalTag.func_74777_a("Damage", damage);
        if (tags != null) {
            finalTag.func_74782_a("tag", (NBTBase)tags);
        }
        if (forgeCaps != null) {
            finalTag.func_74782_a("ForgeCaps", (NBTBase)forgeCaps);
        }
        return StackHelper.loadFromNBT(finalTag);
    }
    
    public static void test() {
    }
    
    static {
        EMPTY_ARRAY = new byte[0];
        mineCraftPrefixLength = "minecraft:".length();
    }
}
