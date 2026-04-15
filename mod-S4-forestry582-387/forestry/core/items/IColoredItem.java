// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;

public interface IColoredItem
{
    @SideOnly(Side.CLIENT)
    int getColorFromItemstack(final ItemStack p0, final int p1);
}
