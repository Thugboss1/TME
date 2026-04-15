// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.iface;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public interface IActivatable
{
    default boolean getActivated(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77942_o() && stack.func_77978_p().func_74767_n("activated");
    }
    
    @Nonnull
    default ItemStack setActivatedState(final ItemStack stack, final boolean activated) {
        if (!stack.func_190926_b()) {
            if (!stack.func_77942_o()) {
                stack.func_77982_d(new NBTTagCompound());
            }
            stack.func_77978_p().func_74757_a("activated", activated);
        }
        return stack;
    }
}
