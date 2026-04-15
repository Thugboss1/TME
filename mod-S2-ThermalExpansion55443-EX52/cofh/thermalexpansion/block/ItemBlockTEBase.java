// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block;

import net.minecraft.item.EnumRarity;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.item.ItemStack;
import cofh.core.block.BlockCore;
import cofh.api.item.INBTCopyIngredient;
import cofh.api.item.ICreativeItem;
import cofh.core.block.ItemBlockCore;

public abstract class ItemBlockTEBase extends ItemBlockCore implements ICreativeItem, INBTCopyIngredient
{
    public ItemBlockTEBase(final BlockCore block) {
        super(block);
    }
    
    public int getMaxLevel(final ItemStack stack) {
        return 4;
    }
    
    public abstract ItemStack setDefaultTag(final ItemStack p0, final int p1);
    
    public String func_77653_i(final ItemStack stack) {
        return StringHelper.localize(this.func_77667_c(stack)) + " (" + StringHelper.localize("info.thermalexpansion.level." + (this.isCreative(stack) ? "creative" : Integer.valueOf(this.getLevel(stack)))) + ")";
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        if (this.isCreative(stack)) {
            return EnumRarity.EPIC;
        }
        switch (this.getLevel(stack)) {
            case 4: {
                return EnumRarity.RARE;
            }
            case 2:
            case 3: {
                return EnumRarity.UNCOMMON;
            }
            default: {
                return EnumRarity.COMMON;
            }
        }
    }
}
