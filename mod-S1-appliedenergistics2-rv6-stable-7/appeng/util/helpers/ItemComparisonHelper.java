// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.helpers;

import appeng.util.item.OreHelper;
import appeng.util.item.OreReference;
import appeng.api.config.FuzzyMode;
import net.minecraft.nbt.NBTBase;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ItemComparisonHelper
{
    public boolean isEqualItemType(@Nonnull final ItemStack that, @Nonnull final ItemStack other) {
        return !that.func_190926_b() && !other.func_190926_b() && that.func_77973_b() == other.func_77973_b() && (that.func_77984_f() || that.func_77952_i() == other.func_77952_i());
    }
    
    public boolean isSameItem(@Nonnull final ItemStack is, @Nonnull final ItemStack filter) {
        return ItemStack.func_179545_c(is, filter) && this.isNbtTagEqual((NBTBase)is.func_77978_p(), (NBTBase)filter.func_77978_p());
    }
    
    public boolean isFuzzyEqualItem(final ItemStack a, final ItemStack b, final FuzzyMode mode) {
        if (a.func_190926_b() && b.func_190926_b()) {
            return true;
        }
        if (a.func_190926_b() || b.func_190926_b()) {
            return false;
        }
        if (a.func_77973_b() != b.func_77973_b() || !a.func_77973_b().func_77645_m()) {
            final OreReference aOR = OreHelper.INSTANCE.getOre(a).orElse(null);
            final OreReference bOR = OreHelper.INSTANCE.getOre(b).orElse(null);
            return OreHelper.INSTANCE.sameOre(aOR, bOR) || a.func_77969_a(b);
        }
        if (mode == FuzzyMode.IGNORE_ALL) {
            return true;
        }
        if (mode == FuzzyMode.PERCENT_99) {
            return a.func_77952_i() > 1 == b.func_77952_i() > 1;
        }
        final float percentDamagedOfA = a.func_77952_i() / (float)a.func_77958_k();
        final float percentDamagedOfB = b.func_77952_i() / (float)b.func_77958_k();
        return percentDamagedOfA > mode.breakPoint == percentDamagedOfB > mode.breakPoint;
    }
    
    public boolean isNbtTagEqual(final NBTBase left, final NBTBase right) {
        if (left == right) {
            return true;
        }
        final boolean isLeftEmpty = left == null || left.func_82582_d();
        final boolean isRightEmpty = right == null || right.func_82582_d();
        return (isLeftEmpty && isRightEmpty) || (isLeftEmpty == isRightEmpty && left != null && left.equals((Object)right));
    }
}
