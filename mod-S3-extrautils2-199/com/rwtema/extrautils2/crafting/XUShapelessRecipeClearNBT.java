// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import net.minecraft.inventory.InventoryCrafting;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import java.util.HashSet;

public class XUShapelessRecipeClearNBT extends AlwaysLast.XUShapelessRecipeAlwaysLast
{
    HashSet<String> keys;
    
    public XUShapelessRecipeClearNBT(final ResourceLocation location, final ItemStack result, final String... keys) {
        super(location, result, new Object[] { result });
        Collections.addAll(this.keys = new HashSet<String>(), keys);
    }
    
    @Override
    public boolean itemsMatch(final ItemStack slot, @Nonnull final ItemStack target) {
        if (super.itemsMatch(slot, target)) {
            if (StackHelper.isNull(slot)) {
                return false;
            }
            final NBTTagCompound nbt = slot.func_77978_p();
            if (nbt == null) {
                return false;
            }
            for (final String key : this.keys) {
                if (nbt.func_74764_b(key)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting var1) {
        for (int i = 0; i < var1.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = var1.func_70301_a(i);
            if (StackHelper.isNonNull(stackInSlot)) {
                final ItemStack copy = stackInSlot.func_77946_l();
                StackHelper.setStackSize(copy, 1);
                final NBTTagCompound nbt = copy.func_77978_p();
                if (nbt != null) {
                    for (final String key : this.keys) {
                        nbt.func_82580_o(key);
                    }
                    copy.func_77982_d(nbt);
                }
                return copy;
            }
        }
        return StackHelper.empty();
    }
}
