// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.util;

import appeng.api.storage.data.IAEStack;
import java.io.DataOutput;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import appeng.fluids.items.FluidDummyItem;
import appeng.core.Api;
import net.minecraft.item.ItemStack;
import appeng.util.Platform;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import appeng.api.config.FuzzyMode;
import java.io.IOException;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.Fluid;
import appeng.api.storage.data.IAEFluidStack;
import appeng.util.item.AEStack;

public final class AEFluidStack extends AEStack<IAEFluidStack> implements IAEFluidStack, Comparable<AEFluidStack>
{
    private final Fluid fluid;
    private NBTTagCompound tagCompound;
    
    private AEFluidStack(final AEFluidStack fluidStack) {
        this.fluid = fluidStack.fluid;
        this.setStackSize(fluidStack.getStackSize());
        this.setCraftable(fluidStack.isCraftable());
        this.setCountRequestable(fluidStack.getCountRequestable());
        if (fluidStack.hasTagCompound()) {
            this.tagCompound = fluidStack.tagCompound.func_74737_b();
        }
    }
    
    private AEFluidStack(@Nonnull final FluidStack fluidStack) {
        this.fluid = fluidStack.getFluid();
        if (this.fluid == null) {
            throw new IllegalArgumentException("Fluid is null.");
        }
        this.setStackSize(fluidStack.amount);
        this.setCraftable(false);
        this.setCountRequestable(0L);
        if (fluidStack.tag != null) {
            this.tagCompound = fluidStack.tag.func_74737_b();
        }
    }
    
    public static AEFluidStack fromFluidStack(final FluidStack input) {
        if (input == null) {
            return null;
        }
        return new AEFluidStack(input);
    }
    
    public static IAEFluidStack fromNBT(final NBTTagCompound data) {
        final FluidStack fluidStack = FluidStack.loadFluidStackFromNBT(data);
        if (fluidStack == null) {
            return null;
        }
        final AEFluidStack fluid = fromFluidStack(fluidStack);
        fluid.setStackSize(data.func_74763_f("Cnt"));
        fluid.setCountRequestable(data.func_74763_f("Req"));
        fluid.setCraftable(data.func_74767_n("Craft"));
        if (fluid.hasTagCompound()) {
            fluid.tagCompound = fluid.tagCompound.func_74737_b();
        }
        return fluid;
    }
    
    public static IAEFluidStack fromPacket(final ByteBuf buffer) throws IOException {
        final byte mask = buffer.readByte();
        final byte stackType = (byte)((mask & 0xC) >> 2);
        final byte countReqType = (byte)((mask & 0x30) >> 4);
        final boolean isCraftable = (mask & 0x40) > 0;
        final boolean hasTagCompound = (mask & 0x80) > 0;
        final NBTTagCompound d = new NBTTagCompound();
        final byte len2 = buffer.readByte();
        final byte[] name = new byte[len2];
        buffer.readBytes(name, 0, (int)len2);
        d.func_74778_a("FluidName", new String(name, "UTF-8"));
        d.func_74774_a("Count", (byte)0);
        if (hasTagCompound) {
            final int len3 = buffer.readInt();
            final byte[] bd = new byte[len3];
            buffer.readBytes(bd);
            final DataInputStream di = new DataInputStream(new ByteArrayInputStream(bd));
            d.func_74782_a("Tag", (NBTBase)CompressedStreamTools.func_74794_a(di));
        }
        final long stackSize = AEStack.getPacketValue(stackType, buffer);
        final long countRequestable = AEStack.getPacketValue(countReqType, buffer);
        final FluidStack fluidStack = FluidStack.loadFluidStackFromNBT(d);
        if (fluidStack == null) {
            return null;
        }
        final AEFluidStack fluid = fromFluidStack(fluidStack);
        fluid.setStackSize(stackSize);
        fluid.setCountRequestable(countRequestable);
        fluid.setCraftable(isCraftable);
        return fluid;
    }
    
    @Override
    public void add(final IAEFluidStack option) {
        if (option == null) {
            return;
        }
        this.incStackSize(option.getStackSize());
        this.setCountRequestable(this.getCountRequestable() + option.getCountRequestable());
        this.setCraftable(this.isCraftable() || option.isCraftable());
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound data) {
        data.func_74778_a("FluidName", this.fluid.getName());
        data.func_74774_a("Count", (byte)0);
        data.func_74772_a("Cnt", this.getStackSize());
        data.func_74772_a("Req", this.getCountRequestable());
        data.func_74757_a("Craft", this.isCraftable());
        if (this.hasTagCompound()) {
            data.func_74782_a("Tag", (NBTBase)this.tagCompound);
        }
        else {
            data.func_82580_o("Tag");
        }
    }
    
    @Override
    public boolean fuzzyComparison(final IAEFluidStack other, final FuzzyMode mode) {
        return this.fluid == other.getFluid();
    }
    
    @Override
    public IAEFluidStack copy() {
        return new AEFluidStack(this);
    }
    
    @Override
    public IAEFluidStack empty() {
        final IAEFluidStack dup = this.copy();
        dup.reset();
        return dup;
    }
    
    @Override
    public boolean isItem() {
        return false;
    }
    
    @Override
    public boolean isFluid() {
        return true;
    }
    
    @Override
    public IStorageChannel<IAEFluidStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class);
    }
    
    @Override
    public int compareTo(final AEFluidStack other) {
        if (this.fluid != other.fluid) {
            return this.fluid.getName().compareTo(other.fluid.getName());
        }
        if (Platform.itemComparisons().isNbtTagEqual((NBTBase)this.tagCompound, (NBTBase)other.tagCompound)) {
            return 0;
        }
        return this.tagCompound.hashCode() - other.tagCompound.hashCode();
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + ((this.fluid == null) ? 0 : this.fluid.hashCode());
        result = 31 * result + ((this.tagCompound == null) ? 0 : this.tagCompound.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other instanceof AEFluidStack) {
            final AEFluidStack is = (AEFluidStack)other;
            return is.fluid == this.fluid && Platform.itemComparisons().isNbtTagEqual((NBTBase)this.tagCompound, (NBTBase)is.tagCompound);
        }
        if (other instanceof FluidStack) {
            final FluidStack is2 = (FluidStack)other;
            return is2.getFluid() == this.fluid && Platform.itemComparisons().isNbtTagEqual((NBTBase)this.tagCompound, (NBTBase)is2.tag);
        }
        return false;
    }
    
    @Override
    public String toString() {
        return this.getStackSize() + "x" + this.getFluidStack().getFluid().getName() + " " + this.tagCompound;
    }
    
    public boolean hasTagCompound() {
        return this.tagCompound != null;
    }
    
    @Override
    public FluidStack getFluidStack() {
        final int amount = (int)Math.min(2147483647L, this.getStackSize());
        final FluidStack is = new FluidStack(this.fluid, amount, this.tagCompound);
        return is;
    }
    
    @Override
    public Fluid getFluid() {
        return this.fluid;
    }
    
    @Override
    public ItemStack asItemStackRepresentation() {
        final ItemStack is = Api.INSTANCE.definitions().items().dummyFluidItem().maybeStack(1).orElse(ItemStack.field_190927_a);
        if (!is.func_190926_b()) {
            final FluidDummyItem item = (FluidDummyItem)is.func_77973_b();
            item.setFluidStack(is, this.getFluidStack());
            return is;
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public void writeToPacket(final ByteBuf buffer) throws IOException {
        final byte mask = (byte)(this.getType(this.getStackSize()) << 2 | this.getType(this.getCountRequestable()) << 4 | (byte)(this.isCraftable() ? 1 : 0) << 6 | (this.hasTagCompound() ? 1 : 0) << 7);
        buffer.writeByte((int)mask);
        this.writeToStream(buffer);
        this.putPacketValue(buffer, this.getStackSize());
        this.putPacketValue(buffer, this.getCountRequestable());
    }
    
    private void writeToStream(final ByteBuf buffer) throws IOException {
        final byte[] name = this.fluid.getName().getBytes("UTF-8");
        buffer.writeByte((int)(byte)name.length);
        buffer.writeBytes(name);
        if (this.hasTagCompound()) {
            final ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            final DataOutputStream data = new DataOutputStream(bytes);
            CompressedStreamTools.func_74800_a(this.tagCompound, (DataOutput)data);
            final byte[] tagBytes = bytes.toByteArray();
            final int size = tagBytes.length;
            buffer.writeInt(size);
            buffer.writeBytes(tagBytes);
        }
    }
}
