// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.key;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IKeybindable
{
    void onKeyPressed(final ItemStack p0, final EntityPlayer p1, final KeyBindings p2, final boolean p3);
}
