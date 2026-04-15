// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class NBTUtil
{
    public static NBTTagCompound getOrCreateStackNBT(final ItemStack stack) {
        if (stack == null) {
            throw new IllegalArgumentException("ItemStack cannot be null!");
        }
        if (!stack.func_77942_o()) {
            final NBTTagCompound stackCompound = new NBTTagCompound();
            stack.func_77982_d(stackCompound);
            return stackCompound;
        }
        return stack.func_77978_p();
    }
}
