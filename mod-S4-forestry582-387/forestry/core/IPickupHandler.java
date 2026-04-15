// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;

public interface IPickupHandler
{
    boolean onItemPickup(final EntityPlayer p0, final EntityItem p1);
}
