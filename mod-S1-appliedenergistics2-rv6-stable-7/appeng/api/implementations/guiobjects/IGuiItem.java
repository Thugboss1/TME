// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.guiobjects;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface IGuiItem
{
    IGuiItemObject getGuiObject(final ItemStack p0, final World p1, final BlockPos p2);
}
