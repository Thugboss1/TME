// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.inventory;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import lain.mods.cos.api.inventory.CAStacksBase;
import net.minecraft.inventory.IInventory;

public class InventoryCosArmor implements IInventory
{
    public static final int MinSize = 11;
    CAStacksBase stacks;
    boolean isDirty;
    
    public InventoryCosArmor() {
        this.stacks = new CAStacksBase() {
            @Override
            protected void onContentsChanged(final int slot) {
                InventoryCosArmor.this.func_70296_d();
            }
            
            @Override
            protected void onLoad() {
                InventoryCosArmor.this.func_70296_d();
            }
            
            @Override
            public void setSize(int size) {
                if (size < 11) {
                    size = 11;
                }
                super.setSize(size);
            }
        };
        this.isDirty = false;
    }
    
    public void func_174888_l() {
        for (int i = 0; i < this.stacks.getSlots(); ++i) {
            this.stacks.setStackInSlot(i, ItemStack.field_190927_a);
        }
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public ItemStack func_70298_a(final int slot, final int num) {
        return this.stacks.extractItem(slot, num, false);
    }
    
    public ITextComponent func_145748_c_() {
        if (this.func_145818_k_()) {
            return (ITextComponent)new TextComponentString(this.func_70005_c_());
        }
        return (ITextComponent)new TextComponentTranslation(this.func_70005_c_(), new Object[0]);
    }
    
    public int func_174887_a_(final int arg0) {
        return 0;
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public String func_70005_c_() {
        return "";
    }
    
    public int func_70302_i_() {
        return this.stacks.getSlots();
    }
    
    public ItemStack func_70301_a(final int slot) {
        return this.stacks.getStackInSlot(slot);
    }
    
    public CAStacksBase getStacks() {
        return this.stacks;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public boolean isDirty() {
        return this.isDirty;
    }
    
    public boolean func_191420_l() {
        for (int i = 0; i < this.stacks.getSlots(); ++i) {
            if (!this.stacks.getStackInSlot(i).func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return true;
    }
    
    public boolean isSkinArmor(final int slot) {
        return this.stacks.isSkinArmor(slot);
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void markClean() {
        this.isDirty = false;
    }
    
    public void func_70296_d() {
        this.isDirty = true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        this.stacks.deserializeNBT(compound);
    }
    
    public ItemStack func_70304_b(final int slot) {
        return this.stacks.extractItem(slot, Integer.MAX_VALUE, false);
    }
    
    public void func_174885_b(final int arg0, final int arg1) {
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        this.stacks.setStackInSlot(slot, stack);
    }
    
    public void setSkinArmor(final int slot, final boolean enabled) {
        this.stacks.setSkinArmor(slot, enabled);
    }
    
    public void writeToNBT(final NBTTagCompound compound) {
        compound.func_179237_a(this.stacks.serializeNBT());
    }
}
