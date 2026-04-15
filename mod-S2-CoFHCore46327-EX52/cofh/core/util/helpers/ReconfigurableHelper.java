// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import net.minecraft.item.ItemStack;
import cofh.core.block.TileReconfigurable;
import net.minecraft.nbt.NBTTagCompound;

public class ReconfigurableHelper
{
    public static final byte DEFAULT_FACING = 3;
    public static final byte[] DEFAULT_SIDES;
    
    private ReconfigurableHelper() {
    }
    
    public static NBTTagCompound setItemStackTagReconfig(NBTTagCompound tag, final TileReconfigurable tile) {
        if (tile == null) {
            return null;
        }
        if (tag == null) {
            tag = new NBTTagCompound();
        }
        tag.func_74774_a("Facing", (byte)tile.getFacing());
        tag.func_74773_a("SideCache", tile.sideCache);
        return tag;
    }
    
    public static byte getFacingFromNBT(final NBTTagCompound tag) {
        return (byte)(tag.func_74764_b("Facing") ? tag.func_74771_c("Facing") : 3);
    }
    
    public static byte[] getSideCacheFromNBT(final NBTTagCompound tag, final byte[] defaultSides) {
        if (tag == null) {
            return defaultSides.clone();
        }
        final byte[] retSides = tag.func_74770_j("SideCache");
        return (retSides.length < 6) ? defaultSides.clone() : retSides;
    }
    
    public static boolean hasReconfigInfo(final ItemStack stack) {
        return stack.func_77978_p() != null && stack.func_77978_p().func_74764_b("Facing") && stack.func_77978_p().func_74764_b("SideCache");
    }
    
    public static boolean setFacing(final ItemStack stack, final int facing) {
        if (facing < 0 || facing > 5) {
            return false;
        }
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74774_a("Facing", (byte)facing);
        return true;
    }
    
    public static boolean setSideCache(final ItemStack stack, final byte[] sideCache) {
        if (sideCache.length < 6) {
            return false;
        }
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74773_a("SideCache", sideCache);
        return true;
    }
    
    public static byte getFacing(final ItemStack stack) {
        return (byte)((stack.func_77978_p() == null || !stack.func_77978_p().func_74764_b("Facing")) ? 3 : stack.func_77978_p().func_74771_c("Facing"));
    }
    
    public static byte[] getSideCache(final ItemStack stack) {
        if (stack.func_77978_p() == null) {
            return ReconfigurableHelper.DEFAULT_SIDES.clone();
        }
        final byte[] retSides = stack.func_77978_p().func_74770_j("SideCache");
        return (retSides.length < 6) ? ReconfigurableHelper.DEFAULT_SIDES.clone() : retSides;
    }
    
    public static byte[] getSideCache(final ItemStack stack, final byte[] defaultSides) {
        if (stack.func_77978_p() == null) {
            return defaultSides.clone();
        }
        final byte[] retSides = stack.func_77978_p().func_74770_j("SideCache");
        return (retSides.length < 6) ? defaultSides.clone() : retSides;
    }
    
    static {
        DEFAULT_SIDES = new byte[] { 0, 0, 0, 0, 0, 0 };
    }
}
