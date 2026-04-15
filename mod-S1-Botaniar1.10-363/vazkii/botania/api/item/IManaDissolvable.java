// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaPool;

public interface IManaDissolvable
{
    void onDissolveTick(final IManaPool p0, final ItemStack p1, final EntityItem p2);
}
