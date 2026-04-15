// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;

public class ComparableItemStack
{
    public ItemStack stack;
    public boolean useNBT;
    public int oreID;
    
    public ComparableItemStack(final ItemStack stack) {
        this(stack, true);
    }
    
    public ComparableItemStack(final ItemStack stack, final boolean matchOre) {
        this(stack, matchOre, true);
    }
    
    public ComparableItemStack(final ItemStack stack, final boolean matchOre, final boolean copy) {
        this.oreID = -1;
        if (stack == null) {
            throw new RuntimeException("You cannot instantiate a ComparableItemStack with null for an Item!");
        }
        this.stack = stack;
        if (copy) {
            this.copy();
        }
        if (matchOre) {
            final int[] oids = OreDictionary.getOreIDs(stack);
            if (oids != null && oids.length > 0) {
                this.oreID = oids[0];
            }
        }
    }
    
    public void copy() {
        this.stack = this.stack.func_77946_l();
    }
    
    public ComparableItemStack(final String oreName) {
        this(IEApi.getPreferredOreStack(oreName), true, false);
        this.oreID = OreDictionary.getOreID(oreName);
    }
    
    public ComparableItemStack setUseNBT(final boolean useNBT) {
        this.useNBT = useNBT;
        return this;
    }
    
    public ComparableItemStack setOreID(final int oid) {
        this.oreID = oid;
        return this;
    }
    
    @Override
    public String toString() {
        return "ComparableStack: {" + this.stack.toString() + "}; oreID: " + this.oreID + "; checkNBT: " + this.useNBT;
    }
    
    @Override
    public int hashCode() {
        if (this.oreID != -1) {
            return this.oreID;
        }
        int hash = (this.stack.func_77952_i() & 0xFFFF) * 31 + this.stack.func_77973_b().hashCode() * 31;
        if (this.useNBT && this.stack.func_77942_o()) {
            hash += this.stack.func_77978_p().hashCode() * 31;
        }
        return hash;
    }
    
    @Override
    public boolean equals(final Object object) {
        if (!(object instanceof ComparableItemStack)) {
            return false;
        }
        if (this.oreID != -1 && ((ComparableItemStack)object).oreID != -1) {
            return this.oreID == ((ComparableItemStack)object).oreID;
        }
        final ItemStack otherStack = ((ComparableItemStack)object).stack;
        return OreDictionary.itemMatches(this.stack, otherStack, false) && (!this.useNBT || ItemStack.func_77970_a(this.stack, otherStack));
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.oreID != -1) {
            nbt.func_74778_a("oreID", OreDictionary.getOreName(this.oreID));
        }
        else {
            nbt.func_74782_a("stack", (NBTBase)this.stack.func_77955_b(new NBTTagCompound()));
            nbt.func_74757_a("useNBT", this.useNBT);
        }
        return nbt;
    }
    
    public static ComparableItemStack readFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("oreID")) {
            return new ComparableItemStack(nbt.func_74779_i("oreID"));
        }
        if (nbt.func_74764_b("stack")) {
            final ComparableItemStack comp = new ComparableItemStack(new ItemStack(nbt.func_74775_l("stack")), true, false);
            comp.useNBT = nbt.func_74767_n("useNBT");
            return comp;
        }
        return null;
    }
}
