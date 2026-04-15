// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.util;

import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class TagHelper
{
    public static int TAG_TYPE_STRING;
    public static int TAG_TYPE_COMPOUND;
    
    private TagHelper() {
    }
    
    public static NBTTagCompound getTagSafe(final ItemStack stack) {
        if (stack.func_190926_b() || !stack.func_77942_o()) {
            return new NBTTagCompound();
        }
        return stack.func_77978_p();
    }
    
    public static NBTTagCompound getTagSafe(final NBTTagCompound tag, final String key) {
        if (tag == null || !tag.func_74764_b(key)) {
            return new NBTTagCompound();
        }
        return tag.func_74775_l(key);
    }
    
    public static NBTTagList getTagListSafe(final NBTTagCompound tag, final String key, final int type) {
        if (tag == null || !tag.func_74764_b(key)) {
            return new NBTTagList();
        }
        return tag.func_150295_c(key, type);
    }
    
    static {
        TagHelper.TAG_TYPE_STRING = new NBTTagString().func_74732_a();
        TagHelper.TAG_TYPE_COMPOUND = new NBTTagCompound().func_74732_a();
    }
}
