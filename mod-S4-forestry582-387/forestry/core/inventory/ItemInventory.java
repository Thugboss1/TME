// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import net.minecraft.inventory.ItemStackHelper;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import javax.annotation.Nullable;
import net.minecraft.util.EnumHand;
import net.minecraft.nbt.NBTTagCompound;
import com.google.common.base.Preconditions;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import java.util.Random;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import forestry.core.tiles.IFilterSlotDelegate;
import net.minecraft.inventory.IInventory;

public abstract class ItemInventory implements IInventory, IFilterSlotDelegate, ICapabilityProvider
{
    private static final String KEY_SLOTS = "Slots";
    private static final String KEY_UID = "UID";
    private static final Random rand;
    private final IItemHandler itemHandler;
    protected final EntityPlayer player;
    private final ItemStack parent;
    private final NonNullList<ItemStack> inventoryStacks;
    
    public ItemInventory(final EntityPlayer player, final int size, final ItemStack parent) {
        this.itemHandler = (IItemHandler)new InvWrapper((IInventory)this);
        Preconditions.checkArgument(!parent.func_190926_b(), (Object)"Parent cannot be empty.");
        this.player = player;
        this.parent = parent;
        this.inventoryStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        NBTTagCompound nbt = parent.func_77978_p();
        if (nbt == null) {
            nbt = new NBTTagCompound();
            parent.func_77982_d(nbt);
        }
        this.setUID(nbt);
        final NBTTagCompound nbtSlots = nbt.func_74775_l("Slots");
        for (int i = 0; i < this.inventoryStacks.size(); ++i) {
            final String slotKey = getSlotNBTKey(i);
            if (nbtSlots.func_74764_b(slotKey)) {
                final NBTTagCompound itemNbt = nbtSlots.func_74775_l(slotKey);
                final ItemStack itemStack = new ItemStack(itemNbt);
                this.inventoryStacks.set(i, (Object)itemStack);
            }
            else {
                this.inventoryStacks.set(i, (Object)ItemStack.field_190927_a);
            }
        }
    }
    
    public static int getOccupiedSlotCount(final ItemStack itemStack) {
        final NBTTagCompound nbt = itemStack.func_77978_p();
        if (nbt == null) {
            return 0;
        }
        final NBTTagCompound slotNbt = nbt.func_74775_l("Slots");
        return slotNbt.func_150296_c().size();
    }
    
    private void setUID(final NBTTagCompound nbt) {
        if (!nbt.func_74764_b("UID")) {
            nbt.func_74768_a("UID", ItemInventory.rand.nextInt());
        }
    }
    
    public boolean isParentItemInventory(final ItemStack itemStack) {
        final ItemStack parent = this.getParent();
        return isSameItemInventory(parent, itemStack);
    }
    
    protected ItemStack getParent() {
        for (final EnumHand hand : EnumHand.values()) {
            final ItemStack held = this.player.func_184586_b(hand);
            if (isSameItemInventory(held, this.parent)) {
                return held;
            }
        }
        return this.parent;
    }
    
    @Nullable
    protected EnumHand getHand() {
        for (final EnumHand hand : EnumHand.values()) {
            final ItemStack held = this.player.func_184586_b(hand);
            if (isSameItemInventory(held, this.parent)) {
                return hand;
            }
        }
        return null;
    }
    
    private static boolean isSameItemInventory(final ItemStack base, final ItemStack comparison) {
        if (base.func_190926_b() || comparison.func_190926_b()) {
            return false;
        }
        if (base.func_77973_b() != comparison.func_77973_b()) {
            return false;
        }
        final NBTTagCompound baseTagCompound = base.func_77978_p();
        final NBTTagCompound comparisonTagCompound = comparison.func_77978_p();
        if (baseTagCompound == null || comparisonTagCompound == null) {
            return false;
        }
        if (!baseTagCompound.func_74764_b("UID") || !comparisonTagCompound.func_74764_b("UID")) {
            return false;
        }
        final int baseUID = baseTagCompound.func_74762_e("UID");
        final int comparisonUID = comparisonTagCompound.func_74762_e("UID");
        return baseUID == comparisonUID;
    }
    
    private void writeToParentNBT() {
        final ItemStack parent = this.getParent();
        NBTTagCompound nbt = parent.func_77978_p();
        if (nbt == null) {
            nbt = new NBTTagCompound();
            parent.func_77982_d(nbt);
        }
        final NBTTagCompound slotsNbt = new NBTTagCompound();
        for (int i = 0; i < this.func_70302_i_(); ++i) {
            final ItemStack itemStack = this.func_70301_a(i);
            if (!itemStack.func_190926_b()) {
                final String slotKey = getSlotNBTKey(i);
                final NBTTagCompound itemNbt = new NBTTagCompound();
                itemStack.func_77955_b(itemNbt);
                slotsNbt.func_74782_a(slotKey, (NBTBase)itemNbt);
            }
        }
        nbt.func_74782_a("Slots", (NBTBase)slotsNbt);
        this.onWriteNBT(nbt);
    }
    
    private static String getSlotNBTKey(final int i) {
        return Integer.toString(i, 36);
    }
    
    protected void onWriteNBT(final NBTTagCompound nbt) {
    }
    
    public void onSlotClick(final int slotIndex, final EntityPlayer player) {
    }
    
    public boolean func_191420_l() {
        for (final ItemStack itemstack : this.inventoryStacks) {
            if (!itemstack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack itemstack = ItemStackHelper.func_188382_a((List)this.inventoryStacks, index, count);
        if (!itemstack.func_190926_b()) {
            this.func_70296_d();
        }
        return itemstack;
    }
    
    public void func_70299_a(final int index, final ItemStack itemstack) {
        this.inventoryStacks.set(index, (Object)itemstack);
        final ItemStack parent = this.getParent();
        NBTTagCompound nbt = parent.func_77978_p();
        if (nbt == null) {
            nbt = new NBTTagCompound();
            parent.func_77982_d(nbt);
        }
        NBTTagCompound slotNbt;
        if (!nbt.func_74764_b("Slots")) {
            slotNbt = new NBTTagCompound();
            nbt.func_74782_a("Slots", (NBTBase)slotNbt);
        }
        else {
            slotNbt = nbt.func_74775_l("Slots");
        }
        final String slotKey = getSlotNBTKey(index);
        if (itemstack.func_190926_b()) {
            slotNbt.func_82580_o(slotKey);
        }
        else {
            final NBTTagCompound itemNbt = new NBTTagCompound();
            itemstack.func_77955_b(itemNbt);
            slotNbt.func_74782_a(slotKey, (NBTBase)itemNbt);
        }
    }
    
    public ItemStack func_70301_a(final int i) {
        return (ItemStack)this.inventoryStacks.get(i);
    }
    
    public int func_70302_i_() {
        return this.inventoryStacks.size();
    }
    
    public String func_70005_c_() {
        return "BeeBag";
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public final void func_70296_d() {
        this.writeToParentNBT();
    }
    
    public boolean func_70300_a(final EntityPlayer entityplayer) {
        return true;
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    public boolean func_94041_b(final int slotIndex, final ItemStack itemStack) {
        return this.canSlotAccept(slotIndex, itemStack);
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public ItemStack func_70304_b(final int slot) {
        final ItemStack toReturn = this.func_70301_a(slot);
        if (!toReturn.func_190926_b()) {
            this.func_70299_a(slot, ItemStack.field_190927_a);
        }
        return toReturn;
    }
    
    public boolean canSlotAccept(final int slotIndex, final ItemStack itemStack) {
        return true;
    }
    
    public boolean isLocked(final int slotIndex) {
        return false;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.itemHandler);
        }
        return null;
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
    }
    
    public IItemHandler getItemHandler() {
        return this.itemHandler;
    }
    
    static {
        rand = new Random();
    }
}
