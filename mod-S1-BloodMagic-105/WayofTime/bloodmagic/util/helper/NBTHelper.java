// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class NBTHelper
{
    public static ItemStack checkNBT(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        return stack;
    }
}
