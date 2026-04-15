// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.iface;

import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import WayofTime.bloodmagic.core.data.Binding;
import net.minecraft.item.ItemStack;

public interface IBindable
{
    @Nullable
    default Binding getBinding(final ItemStack stack) {
        final Binding binding = Binding.fromStack(stack);
        return (!stack.func_190926_b() && binding != null) ? binding : null;
    }
    
    default boolean onBind(final EntityPlayer player, final ItemStack stack) {
        return true;
    }
}
