// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;

public class IncenseHelper
{
    public static double getCurrentIncense(final EntityPlayer player) {
        final NBTTagCompound data = player.getEntityData();
        if (data.func_74764_b("BM:CurrentIncense")) {
            return data.func_74769_h("BM:CurrentIncense");
        }
        return 0.0;
    }
    
    public static void setCurrentIncense(final EntityPlayer player, final double amount) {
        final NBTTagCompound data = player.getEntityData();
        data.func_74780_a("BM:CurrentIncense", amount);
    }
    
    public static void setMaxIncense(final EntityPlayer player, final double amount) {
        final NBTTagCompound data = player.getEntityData();
        data.func_74780_a("BM:MaxIncenseFromLastAltar", amount);
    }
    
    public static double getMaxIncense(final EntityPlayer player) {
        final NBTTagCompound data = player.getEntityData();
        if (data.func_74764_b("BM:MaxIncenseFromLastAltar")) {
            return data.func_74769_h("BM:MaxIncenseFromLastAltar");
        }
        return 0.0;
    }
    
    public static void setHasMaxIncense(ItemStack stack, final EntityPlayer player, final boolean isMax) {
        stack = NBTHelper.checkNBT(stack);
        stack.func_77978_p().func_74757_a("BM:CurrentIsMaxIncense", isMax);
    }
    
    public static boolean getHasMaxIncense(ItemStack stack) {
        stack = NBTHelper.checkNBT(stack);
        return stack.func_77978_p().func_74767_n("BM:CurrentIsMaxIncense");
    }
}
