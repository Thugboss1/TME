// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ICommonTile
{
    void getDrops(final World p0, final BlockPos p1, final List<ItemStack> p2);
}
