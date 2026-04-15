// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.util.inventory;

import java.util.Collection;
import java.util.Collections;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.inventory.IInventory;

public class ThEInternalInventory implements IInventory, INBTSerializable<NBTTagList>, Iterable<ItemStack>
{
    private final int stackLimit;
    private final NonNullList<ItemStack> slots;
    private final String customName;
    
    public ThEInternalInventory(final String customName, final int size, final int stackLimit) {
        this.slots = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
        this.customName = customName;
        this.stackLimit = stackLimit;
    }
    
    public int func_70302_i_() {
        return this.slots.size();
    }
    
    public boolean func_191420_l() {
        for (final ItemStack stack : this.slots) {
            if (stack != null) {
                return false;
            }
        }
        return true;
    }
    
    public ItemStack func_70301_a(final int index) {
        return (ItemStack)this.slots.get(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack stack = this.func_70301_a(index);
        if (stack.func_190926_b()) {
            return stack;
        }
        final ItemStack toReturn = stack.func_77979_a(count);
        this.func_70299_a(index, stack);
        return toReturn;
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack stack = this.func_70301_a(index);
        this.func_70299_a(index, ItemStack.field_190927_a);
        this.func_70296_d();
        return (stack != null) ? stack : ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        if (stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.slots.set(index, (Object)stack);
        this.func_70296_d();
    }
    
    public int func_70297_j_() {
        return this.stackLimit;
    }
    
    public void func_70296_d() {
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
        this.slots.clear();
    }
    
    public String func_70005_c_() {
        return this.customName;
    }
    
    public boolean func_145818_k_() {
        return this.customName != null;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public NBTTagList serializeNBT() {
        final NBTTagList nbt = new NBTTagList();
        this.slots.forEach(slot -> nbt.func_74742_a((NBTBase)slot.serializeNBT()));
        return nbt;
    }
    
    public void deserializeNBT(final NBTTagList nbt) {
        for (int i = 0; i < nbt.func_74745_c(); ++i) {
            this.slots.set(i, (Object)new ItemStack((NBTTagCompound)nbt.func_179238_g(i)));
        }
        this.func_70296_d();
    }
    
    public Iterator<ItemStack> iterator() {
        return Collections.unmodifiableCollection((Collection<? extends ItemStack>)this.slots).iterator();
    }
}
