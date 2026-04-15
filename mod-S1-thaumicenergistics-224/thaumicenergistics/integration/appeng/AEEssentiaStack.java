// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng;

import appeng.api.storage.data.IAEStack;
import appeng.api.config.FuzzyMode;
import thaumicenergistics.item.ItemDummyAspect;
import thaumicenergistics.api.ThEApi;
import net.minecraft.item.ItemStack;
import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import thaumicenergistics.api.EssentiaStack;
import thaumcraft.api.aspects.Aspect;
import thaumicenergistics.api.storage.IAEEssentiaStack;

public class AEEssentiaStack implements IAEEssentiaStack, Comparable<AEEssentiaStack>
{
    private Aspect aspect;
    private long stackSize;
    private long countRequestable;
    private boolean isCraftable;
    private int hash;
    
    private AEEssentiaStack(final Aspect aspect, final long amount) {
        this.aspect = aspect;
        if (this.aspect == null) {
            throw new IllegalArgumentException("Aspect is null");
        }
        this.setStackSize(amount);
        this.setCraftable(false);
        this.setCountRequestable(0L);
        this.hash = this.aspect.hashCode();
    }
    
    private AEEssentiaStack(final AEEssentiaStack stack) {
        this.aspect = stack.getAspect();
        if (this.aspect == null) {
            throw new IllegalArgumentException("Aspect is null");
        }
        this.setStackSize(stack.getStackSize());
        this.setCraftable(false);
        this.setCountRequestable(0L);
        this.hash = stack.hash;
    }
    
    public static AEEssentiaStack fromEssentiaStack(final EssentiaStack stack) {
        if (stack == null) {
            return null;
        }
        return new AEEssentiaStack(stack.getAspect(), stack.getAmount());
    }
    
    public static IAEEssentiaStack fromNBT(final NBTTagCompound t) {
        final EssentiaStack stack = EssentiaStack.readFromNBT(t);
        if (stack == null) {
            return null;
        }
        final AEEssentiaStack ae = fromEssentiaStack(stack);
        ae.setStackSize(t.func_74763_f("AspectAmount"));
        ae.setCountRequestable(t.func_74763_f("Req"));
        ae.setCraftable(t.func_74767_n("Craft"));
        return new AEEssentiaStack(stack.getAspect(), stack.getAmount());
    }
    
    public static IAEEssentiaStack fromPacket(final ByteBuf buf) {
        return fromNBT(ByteBufUtils.readTag(buf));
    }
    
    public long getStackSize() {
        return this.stackSize;
    }
    
    public IAEEssentiaStack setStackSize(final long l) {
        this.stackSize = l;
        return this;
    }
    
    public long getCountRequestable() {
        return this.countRequestable;
    }
    
    public IAEEssentiaStack setCountRequestable(final long l) {
        this.countRequestable = l;
        return this;
    }
    
    public boolean isCraftable() {
        return this.isCraftable;
    }
    
    public IAEEssentiaStack setCraftable(final boolean b) {
        this.isCraftable = b;
        return this;
    }
    
    public IAEEssentiaStack reset() {
        this.setStackSize(0L);
        this.setCountRequestable(0L);
        this.setCraftable(false);
        return this;
    }
    
    public boolean isMeaningful() {
        return (this.getAspect() != null && this.getStackSize() != 0L) || this.countRequestable > 0L || this.isCraftable;
    }
    
    public void incStackSize(final long l) {
        this.setStackSize(this.getStackSize() + l);
    }
    
    public void decStackSize(final long l) {
        this.setStackSize(this.getStackSize() - l);
    }
    
    public void incCountRequestable(final long l) {
        this.setCountRequestable(this.getCountRequestable() + l);
    }
    
    public void decCountRequestable(final long l) {
        this.setCountRequestable(this.getCountRequestable() - l);
    }
    
    @Override
    public Aspect getAspect() {
        return this.aspect;
    }
    
    @Override
    public EssentiaStack getStack() {
        return new EssentiaStack(this.getAspect(), (int)Math.min(2147483647L, this.stackSize));
    }
    
    public void add(final IAEEssentiaStack option) {
        if (option == null) {
            return;
        }
        this.incStackSize(option.getStackSize());
        this.setCountRequestable(this.getCountRequestable() + option.getCountRequestable());
        this.setCraftable(this.isCraftable() || option.isCraftable());
    }
    
    public void writeToNBT(final NBTTagCompound t) {
        t.func_74778_a("Aspect", this.getAspect().getTag());
        t.func_74774_a("Count", (byte)0);
        t.func_74772_a("Amount", this.getStackSize());
        t.func_74772_a("Req", this.getCountRequestable());
        t.func_74757_a("Craft", this.isCraftable());
    }
    
    public void writeToPacket(final ByteBuf buf) {
        final NBTTagCompound tag = new NBTTagCompound();
        this.writeToNBT(tag);
        ByteBufUtils.writeTag(buf, tag);
    }
    
    public IAEEssentiaStack copy() {
        return new AEEssentiaStack(this);
    }
    
    public IAEEssentiaStack empty() {
        final IAEEssentiaStack copy = this.copy();
        copy.reset();
        return copy;
    }
    
    public boolean isItem() {
        return false;
    }
    
    public boolean isFluid() {
        return false;
    }
    
    public IStorageChannel<IAEEssentiaStack> getChannel() {
        return (IStorageChannel<IAEEssentiaStack>)AEApi.instance().storage().getStorageChannel((Class)IEssentiaStorageChannel.class);
    }
    
    public ItemStack asItemStackRepresentation() {
        final ItemStack stack = ThEApi.instance().items().dummyAspect().maybeStack(1).orElse(ItemStack.field_190927_a);
        if (!stack.func_190926_b()) {
            ((ItemDummyAspect)stack.func_77973_b()).setAspect(stack, this.aspect);
        }
        return stack;
    }
    
    public boolean fuzzyComparison(final IAEEssentiaStack other, final FuzzyMode mode) {
        return this.aspect == other.getAspect();
    }
    
    @Override
    public int compareTo(final AEEssentiaStack o) {
        final int diff = this.hashCode() - o.hashCode();
        return Integer.compare(diff, 0);
    }
    
    @Override
    public int hashCode() {
        return this.hash;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof AEEssentiaStack) {
            return ((AEEssentiaStack)obj).getAspect().getTag().equalsIgnoreCase(this.getAspect().getTag());
        }
        return obj instanceof EssentiaStack && ((EssentiaStack)obj).getAspect().getTag().equalsIgnoreCase(this.getAspect().getTag());
    }
}
