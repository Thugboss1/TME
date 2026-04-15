// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;

public interface IItemStackDisplay
{
    @SideOnly(Side.CLIENT)
    void handleItemStackForDisplay(final ItemStack p0);
}
