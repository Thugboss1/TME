// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface IGuiItem
{
    void openGuiOnRightClick(final ItemStack p0, final World p1, final EntityPlayer p2);
}
