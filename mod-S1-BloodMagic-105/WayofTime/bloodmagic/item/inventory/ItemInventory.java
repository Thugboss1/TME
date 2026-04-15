// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.inventory;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class ItemInventory implements IInventory
{
    protected int[] syncedSlots;
    protected ItemStack masterStack;
    private NonNullList<ItemStack> inventory;
    private int size;
    private String name;
    
    public ItemInventory(final ItemStack masterStack, final int size, final String name) {
        this.syncedSlots = new int[0];
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        this.size = size;
        this.name = name;
        this.masterStack = masterStack;
        if (!masterStack.func_190926_b()) {
            this.readFromStack(masterStack);
        }
    }
    
    public void initializeInventory(final ItemStack masterStack) {
        this.masterStack = masterStack;
        this.func_174888_l();
        this.readFromStack(masterStack);
    }
    
    private boolean isSyncedSlot(final int slot) {
        for (final int s : this.syncedSlots) {
            if (s == slot) {
                return true;
            }
        }
        return false;
    }
    
    public void readFromNBT(final NBTTagCompound tagCompound) {
        final NBTTagList tags = tagCompound.func_150295_c("Items", 10);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < tags.func_74745_c(); ++i) {
            if (!this.isSyncedSlot(i)) {
                final NBTTagCompound data = tags.func_150305_b(i);
                final byte j = data.func_74771_c("Slot");
                if (j >= 0 && j < this.inventory.size()) {
                    this.inventory.set(i, (Object)new ItemStack(data));
                }
            }
        }
    }
    
    public void writeToNBT(final NBTTagCompound tagCompound) {
        final NBTTagList tags = new NBTTagList();
        for (int i = 0; i < this.inventory.size(); ++i) {
            if (!((ItemStack)this.inventory.get(i)).func_190926_b() && !this.isSyncedSlot(i)) {
                final NBTTagCompound data = new NBTTagCompound();
                data.func_74774_a("Slot", (byte)i);
                ((ItemStack)this.inventory.get(i)).func_77955_b(data);
                tags.func_74742_a((NBTBase)data);
            }
        }
        tagCompound.func_74782_a("Items", (NBTBase)tags);
    }
    
    public void readFromStack(final ItemStack masterStack) {
        if (masterStack != null) {
            NBTHelper.checkNBT(masterStack);
            final NBTTagCompound tag = masterStack.func_77978_p();
            this.readFromNBT(tag.func_74775_l("itemInventory"));
        }
    }
    
    public void writeToStack(final ItemStack masterStack) {
        if (masterStack != null) {
            NBTHelper.checkNBT(masterStack);
            final NBTTagCompound tag = masterStack.func_77978_p();
            final NBTTagCompound invTag = new NBTTagCompound();
            this.writeToNBT(invTag);
            tag.func_74782_a("itemInventory", (NBTBase)invTag);
        }
    }
    
    public int func_70302_i_() {
        return this.size;
    }
    
    public ItemStack func_70301_a(final int index) {
        return (ItemStack)this.inventory.get(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        if (((ItemStack)this.inventory.get(index)).func_190926_b()) {
            return null;
        }
        if (((ItemStack)this.inventory.get(index)).func_190916_E() <= count) {
            final ItemStack itemStack = (ItemStack)this.inventory.get(index);
            this.inventory.set(index, (Object)ItemStack.field_190927_a);
            this.func_70296_d();
            return itemStack;
        }
        final ItemStack itemStack = ((ItemStack)this.inventory.get(index)).func_77979_a(count);
        if (((ItemStack)this.inventory.get(index)).func_190926_b()) {
            this.inventory.set(index, (Object)ItemStack.field_190927_a);
        }
        this.func_70296_d();
        return itemStack;
    }
    
    public ItemStack func_70304_b(final int slot) {
        if (!((ItemStack)this.inventory.get(slot)).func_190926_b()) {
            final ItemStack itemStack = (ItemStack)this.inventory.get(slot);
            this.func_70299_a(slot, ItemStack.field_190927_a);
            return itemStack;
        }
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        this.inventory.set(slot, (Object)stack);
        if (stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return true;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
    }
    
    public String func_70005_c_() {
        return this.name;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public void func_70296_d() {
        if (this.masterStack != null) {
            this.writeToStack(this.masterStack);
        }
    }
    
    public boolean func_191420_l() {
        return false;
    }
    
    public boolean canInventoryBeManipulated() {
        return this.masterStack != null;
    }
}
