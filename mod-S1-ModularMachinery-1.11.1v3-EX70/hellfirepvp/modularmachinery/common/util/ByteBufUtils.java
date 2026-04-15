// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import java.io.InputStream;
import java.io.DataInputStream;
import io.netty.buffer.ByteBufInputStream;
import java.io.DataOutput;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.OutputStream;
import java.io.DataOutputStream;
import io.netty.buffer.ByteBufOutputStream;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import io.netty.buffer.ByteBuf;

public class ByteBufUtils
{
    public static void writeItemStack(final ByteBuf byteBuf, @Nonnull final ItemStack stack) {
        final boolean defined = !stack.func_190926_b();
        byteBuf.writeBoolean(defined);
        if (defined) {
            final NBTTagCompound tag = new NBTTagCompound();
            stack.func_77955_b(tag);
            writeNBTTag(byteBuf, tag);
        }
    }
    
    @Nonnull
    public static ItemStack readItemStack(final ByteBuf byteBuf) {
        final boolean defined = byteBuf.readBoolean();
        if (defined) {
            return new ItemStack(readNBTTag(byteBuf));
        }
        return ItemStack.field_190927_a;
    }
    
    public static void writeNBTTag(final ByteBuf byteBuf, @Nonnull final NBTTagCompound tag) {
        try (final DataOutputStream dos = new DataOutputStream((OutputStream)new ByteBufOutputStream(byteBuf))) {
            CompressedStreamTools.func_74800_a(tag, (DataOutput)dos);
        }
        catch (final Exception ex) {}
    }
    
    @Nonnull
    public static NBTTagCompound readNBTTag(final ByteBuf byteBuf) {
        try (final DataInputStream dis = new DataInputStream((InputStream)new ByteBufInputStream(byteBuf))) {
            return CompressedStreamTools.func_74794_a(dis);
        }
        catch (final Exception ex) {
            throw new IllegalStateException("Could not load NBT Tag from incoming byte buffer!");
        }
    }
}
