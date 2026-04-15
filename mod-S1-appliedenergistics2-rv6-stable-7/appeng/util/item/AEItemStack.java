// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.item;

import appeng.api.storage.data.IAEStack;
import appeng.util.Platform;
import java.util.Objects;
import net.minecraft.item.Item;
import net.minecraftforge.items.ItemHandlerHelper;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import appeng.api.config.FuzzyMode;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Optional;
import appeng.api.storage.data.IAEItemStack;

public final class AEItemStack extends AEStack<IAEItemStack> implements IAEItemStack
{
    private AESharedItemStack sharedStack;
    private Optional<OreReference> oreReference;
    @SideOnly(Side.CLIENT)
    private String displayName;
    @SideOnly(Side.CLIENT)
    private List<String> tooltip;
    @SideOnly(Side.CLIENT)
    private ResourceLocation uniqueID;
    
    private AEItemStack(final AEItemStack is) {
        this.setStackSize(is.getStackSize());
        this.setCraftable(is.isCraftable());
        this.setCountRequestable(is.getCountRequestable());
        this.sharedStack = is.sharedStack;
        this.oreReference = is.oreReference;
    }
    
    private AEItemStack(final AESharedItemStack is, final long size) {
        this.sharedStack = is;
        this.setStackSize(size);
        this.setCraftable(false);
        this.setCountRequestable(0L);
        this.oreReference = OreHelper.INSTANCE.getOre(is.getDefinition());
    }
    
    @Nullable
    public static AEItemStack fromItemStack(@Nonnull final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        return new AEItemStack(AEItemStackRegistry.getRegisteredStack(stack), stack.func_190916_E());
    }
    
    public static IAEItemStack fromNBT(final NBTTagCompound i) {
        if (i == null) {
            return null;
        }
        final ItemStack itemstack = new ItemStack(i);
        if (itemstack.func_190926_b()) {
            return null;
        }
        final AEItemStack item = fromItemStack(itemstack);
        item.setStackSize(i.func_74763_f("Cnt"));
        item.setCountRequestable(i.func_74763_f("Req"));
        item.setCraftable(i.func_74767_n("Craft"));
        return item;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound i) {
        this.getDefinition().func_77955_b(i);
        i.func_74772_a("Cnt", this.getStackSize());
        i.func_74772_a("Req", this.getCountRequestable());
        i.func_74757_a("Craft", this.isCraftable());
    }
    
    public static AEItemStack fromPacket(final ByteBuf data) {
        final byte mask = data.readByte();
        final byte stackType = (byte)((mask & 0xC) >> 2);
        final byte countReqType = (byte)((mask & 0x30) >> 4);
        final boolean isCraftable = (mask & 0x40) > 0;
        final ItemStack itemstack = new ItemStack(ByteBufUtils.readTag(data));
        final long stackSize = AEStack.getPacketValue(stackType, data);
        final long countRequestable = AEStack.getPacketValue(countReqType, data);
        if (itemstack.func_190926_b()) {
            return null;
        }
        final AEItemStack item = new AEItemStack(AEItemStackRegistry.getRegisteredStack(itemstack), stackSize);
        item.setCountRequestable(countRequestable);
        item.setCraftable(isCraftable);
        return item;
    }
    
    @Override
    public void writeToPacket(final ByteBuf i) {
        final byte mask = (byte)(this.getType(this.getStackSize()) << 2 | this.getType(this.getCountRequestable()) << 4 | (byte)(this.isCraftable() ? 1 : 0) << 6 | (this.hasTagCompound() ? 1 : 0) << 7);
        i.writeByte((int)mask);
        ByteBufUtils.writeTag(i, this.getDefinition().serializeNBT());
        this.putPacketValue(i, this.getStackSize());
        this.putPacketValue(i, this.getCountRequestable());
    }
    
    @Override
    public void add(final IAEItemStack option) {
        if (option == null) {
            return;
        }
        this.incStackSize(option.getStackSize());
        this.setCountRequestable(this.getCountRequestable() + option.getCountRequestable());
        this.setCraftable(this.isCraftable() || option.isCraftable());
    }
    
    @Override
    public boolean fuzzyComparison(final IAEItemStack other, final FuzzyMode mode) {
        if (mode == FuzzyMode.IGNORE_ALL && OreHelper.INSTANCE.sameOre(this, other)) {
            return true;
        }
        final ItemStack itemStack = this.getDefinition();
        final ItemStack otherStack = other.getDefinition();
        return this.fuzzyItemStackComparison(itemStack, otherStack, mode);
    }
    
    @Override
    public IAEItemStack copy() {
        return new AEItemStack(this);
    }
    
    @Override
    public boolean isItem() {
        return true;
    }
    
    @Override
    public boolean isFluid() {
        return false;
    }
    
    @Override
    public IStorageChannel<IAEItemStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
    
    @Override
    public ItemStack createItemStack() {
        return ItemHandlerHelper.copyStackWithSize(this.getDefinition(), (int)Math.min(2147483647L, this.getStackSize()));
    }
    
    @Override
    public Item getItem() {
        return this.getDefinition().func_77973_b();
    }
    
    @Override
    public int getItemDamage() {
        return this.sharedStack.getItemDamage();
    }
    
    @Override
    public boolean sameOre(final IAEItemStack is) {
        return OreHelper.INSTANCE.sameOre(this, is);
    }
    
    @Override
    public boolean isSameType(final IAEItemStack otherStack) {
        return otherStack != null && Objects.equals(this.sharedStack, ((AEItemStack)otherStack).sharedStack);
    }
    
    @Override
    public boolean isSameType(final ItemStack otherStack) {
        if (otherStack.func_190926_b()) {
            return false;
        }
        final int oldSize = otherStack.func_190916_E();
        otherStack.func_190920_e(1);
        final boolean ret = ItemStack.func_77989_b(this.getDefinition(), otherStack);
        otherStack.func_190920_e(oldSize);
        return ret;
    }
    
    @Override
    public int hashCode() {
        return this.sharedStack.hashCode();
    }
    
    @Override
    public boolean equals(final Object ia) {
        if (ia instanceof AEItemStack) {
            return this.isSameType((IAEItemStack)ia);
        }
        return ia instanceof ItemStack && this.isSameType((ItemStack)ia);
    }
    
    @Override
    public String toString() {
        return this.getStackSize() + "x" + this.getDefinition().func_77973_b().func_77658_a() + "@" + this.getDefinition().func_77952_i();
    }
    
    @SideOnly(Side.CLIENT)
    public List<String> getToolTip() {
        if (this.tooltip == null) {
            this.tooltip = Platform.getTooltip(this.asItemStackRepresentation());
        }
        return this.tooltip;
    }
    
    @SideOnly(Side.CLIENT)
    public String getDisplayName() {
        if (this.displayName == null) {
            this.displayName = Platform.getItemDisplayName(this.asItemStackRepresentation());
        }
        return this.displayName;
    }
    
    @SideOnly(Side.CLIENT)
    public String getModID() {
        if (this.uniqueID == null) {
            this.uniqueID = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)this.getDefinition().func_77973_b());
        }
        if (this.uniqueID == null) {
            return "** Null";
        }
        return (this.uniqueID.func_110624_b() == null) ? "** Null" : this.uniqueID.func_110624_b();
    }
    
    public Optional<OreReference> getOre() {
        return this.oreReference;
    }
    
    @Override
    public boolean hasTagCompound() {
        return this.getDefinition().func_77942_o();
    }
    
    @Override
    public ItemStack asItemStackRepresentation() {
        return this.getDefinition().func_77946_l();
    }
    
    @Override
    public ItemStack getDefinition() {
        return this.sharedStack.getDefinition();
    }
    
    AESharedItemStack getSharedStack() {
        return this.sharedStack;
    }
    
    private boolean fuzzyItemStackComparison(final ItemStack a, final ItemStack b, final FuzzyMode mode) {
        if (a.func_77973_b() != b.func_77973_b()) {
            return false;
        }
        if (!a.func_77973_b().func_77645_m()) {
            return a.func_77960_j() == b.func_77960_j();
        }
        if (mode == FuzzyMode.IGNORE_ALL) {
            return true;
        }
        if (mode == FuzzyMode.PERCENT_99) {
            return a.func_77952_i() > 1 == b.func_77952_i() > 1;
        }
        final float percentDamageOfA = a.func_77952_i() / (float)a.func_77958_k();
        final float percentDamageOfB = b.func_77952_i() / (float)b.func_77958_k();
        return percentDamageOfA > mode.breakPoint == percentDamageOfB > mode.breakPoint;
    }
}
