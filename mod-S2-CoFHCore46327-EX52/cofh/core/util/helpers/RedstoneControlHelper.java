// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import java.util.List;
import net.minecraft.item.ItemStack;
import cofh.api.tileentity.IRedstoneControl;
import net.minecraft.nbt.NBTTagCompound;

public class RedstoneControlHelper
{
    private RedstoneControlHelper() {
    }
    
    public static NBTTagCompound setItemStackTagRS(NBTTagCompound tag, final IRedstoneControl tile) {
        if (tile == null) {
            return null;
        }
        if (tag == null) {
            tag = new NBTTagCompound();
        }
        tag.func_74774_a("RSControl", (byte)tile.getControl().ordinal());
        return tag;
    }
    
    public static IRedstoneControl.ControlMode getControlFromNBT(final NBTTagCompound tag) {
        return (tag == null) ? IRedstoneControl.ControlMode.DISABLED : IRedstoneControl.ControlMode.values()[tag.func_74771_c("RSControl")];
    }
    
    public static void addRSControlInformation(final ItemStack stack, final List<String> list) {
        if (hasRSControl(stack)) {
            switch (stack.func_77978_p().func_74771_c("RSControl")) {
                case 0: {
                    list.add(StringHelper.localize("info.cofh.signalDisabled"));
                    return;
                }
                case 1: {
                    list.add(StringHelper.localize("info.cofh.signalEnabledLow"));
                    return;
                }
                case 2: {
                    list.add(StringHelper.localize("info.cofh.signalEnabledHigh"));
                }
            }
        }
    }
    
    public static boolean hasRSControl(final ItemStack stack) {
        return stack.func_77978_p() != null && stack.func_77978_p().func_74764_b("RSControl");
    }
    
    public static boolean setControl(final ItemStack stack, final IRedstoneControl.ControlMode control) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74774_a("RSControl", (byte)control.ordinal());
        return true;
    }
    
    public static IRedstoneControl.ControlMode getControl(final ItemStack stack) {
        return (stack.func_77978_p() == null) ? IRedstoneControl.ControlMode.DISABLED : IRedstoneControl.ControlMode.values()[stack.func_77978_p().func_74771_c("RSControl")];
    }
}
