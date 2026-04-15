// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations;

import appeng.api.networking.crafting.ICraftingPatternDetails;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface ICraftingPatternItem
{
    ICraftingPatternDetails getPatternForItem(final ItemStack p0, final World p1);
}
