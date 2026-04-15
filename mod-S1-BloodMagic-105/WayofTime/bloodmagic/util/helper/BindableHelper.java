// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.core.data.Binding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class BindableHelper
{
    public static void applyBinding(final ItemStack stack, final EntityPlayer player) {
        final Binding binding = new Binding(player.func_146103_bH().getId(), player.func_146103_bH().getName());
        applyBinding(stack, binding);
    }
    
    public static void applyBinding(final ItemStack stack, final Binding binding) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74782_a("binding", (NBTBase)binding.serializeNBT());
    }
    
    public static void setItemOwnerName(ItemStack stack, final String ownerName) {
        stack = NBTHelper.checkNBT(stack);
        stack.func_77978_p().func_74778_a("ownerNAME", ownerName);
    }
    
    public static void setItemOwnerUUID(ItemStack stack, final String ownerUUID) {
        stack = NBTHelper.checkNBT(stack);
        stack.func_77978_p().func_74778_a("ownerUUID", ownerUUID);
    }
}
