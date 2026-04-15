// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.lib.lib.util.UtilLib;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.items.IItemWithTier;

public interface IItemWithTierNBTImpl extends IItemWithTier
{
    default TIER getTierStatic(@Nonnull final ItemStack stack) {
        final NBTTagCompound tag = UtilLib.checkNBT(stack);
        if (tag.func_74764_b("tier")) {
            try {
                return TIER.valueOf(tag.func_74779_i("tier"));
            }
            catch (final IllegalArgumentException e) {
                VampirismMod.log.e(stack.func_77973_b().getRegistryName().toString(), e, "Unknown item tier %s", tag.func_74779_i("tier"));
            }
        }
        return TIER.NORMAL;
    }
    
    @Nonnull
    default ItemStack setTierStatic(@Nonnull final ItemStack stack, final TIER tier) {
        final NBTTagCompound tag = UtilLib.checkNBT(stack);
        tag.func_74778_a("tier", tier.name());
        return stack;
    }
    
    @SideOnly(Side.CLIENT)
    default void addTierInformation(final ItemStack stack, final List<String> tooltip) {
        final TIER t = this.getTier(stack);
        if (t != TIER.NORMAL) {
            tooltip.add(TextFormatting.AQUA + UtilLib.translate("text.vampirism.item_tier." + t.name().toLowerCase()));
        }
    }
    
    default TIER getTier(@Nonnull final ItemStack stack) {
        return getTierStatic(stack);
    }
    
    @Nonnull
    default ItemStack setTier(@Nonnull final ItemStack stack, final TIER tier) {
        return setTierStatic(stack, tier);
    }
}
