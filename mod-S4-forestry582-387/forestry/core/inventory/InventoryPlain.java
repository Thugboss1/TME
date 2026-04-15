// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import forestry.core.utils.InventoryUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;
import net.minecraft.inventory.IInventory;

public class InventoryPlain implements IInventory, INbtWritable, INbtReadable
{
    private final NonNullList<ItemStack> contents;
    private final String name;
    private final int stackLimit;
    
    public InventoryPlain(final int size, final String name, final int stackLimit) {
        this.contents = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        this.name = name;
        this.stackLimit = stackLimit;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack stack : this.contents) {
            if (!stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public NonNullList<ItemStack> getContents() {
        return this.contents;
    }
    
    public int func_70302_i_() {
        return this.contents.size();
    }
    
    public ItemStack func_70301_a(final int slotId) {
        return (ItemStack)this.contents.get(slotId);
    }
    
    public ItemStack func_70298_a(final int slotId, final int count) {
        final ItemStack itemStack = (ItemStack)this.contents.get(slotId);
        if (itemStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return itemStack.func_77979_a(count);
    }
    
    public void func_70299_a(final int slotId, final ItemStack itemstack) {
        this.contents.set(slotId, (Object)itemstack);
    }
    
    public String func_70005_c_() {
        return this.name;
    }
    
    public int func_70297_j_() {
        return this.stackLimit;
    }
    
    public void func_70296_d() {
    }
    
    public boolean func_70300_a(final EntityPlayer entityplayer) {
        return false;
    }
    
    public ItemStack func_70304_b(final int slotIndex) {
        return this.func_70301_a(slotIndex);
    }
    
    public boolean func_145818_k_() {
        return true;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public boolean func_94041_b(final int i, final ItemStack itemstack) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        InventoryUtil.readFromNBT((IInventory)this, nbttagcompound);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        InventoryUtil.writeToNBT((IInventory)this, nbttagcompound);
        return nbttagcompound;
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
    }
}
