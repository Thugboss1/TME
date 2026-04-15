// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.utils;

import net.minecraft.nbt.NBTTagCompound;
import slimeknights.tconstruct.library.utils.TagUtil;
import c4.conarm.lib.armor.ArmorNBT;
import net.minecraft.item.ItemStack;

public class ArmorTagUtil
{
    public static final String DEFENSE = "Defense";
    public static final String TOUGHNESS = "Toughness";
    
    public static ArmorNBT getArmorStats(final ItemStack stack) {
        return getArmorStats(TagUtil.getTagSafe(stack));
    }
    
    public static ArmorNBT getArmorStats(final NBTTagCompound root) {
        return new ArmorNBT(TagUtil.getToolTag(root));
    }
    
    public static ArmorNBT getOriginalArmorStats(final ItemStack stack) {
        return getOriginalArmorStats(TagUtil.getTagSafe(stack));
    }
    
    public static ArmorNBT getOriginalArmorStats(final NBTTagCompound root) {
        return new ArmorNBT(TagUtil.getTagSafe(root, "StatsOriginal"));
    }
}
