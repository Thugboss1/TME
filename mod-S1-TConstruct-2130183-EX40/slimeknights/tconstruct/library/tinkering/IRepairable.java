// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tinkering;

import javax.annotation.Nonnull;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;

public interface IRepairable
{
    @Nonnull
    ItemStack repair(final ItemStack p0, final NonNullList<ItemStack> p1);
}
