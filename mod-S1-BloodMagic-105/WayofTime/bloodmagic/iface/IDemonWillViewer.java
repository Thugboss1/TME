// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.iface;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public interface IDemonWillViewer
{
    boolean canSeeDemonWillAura(final World p0, final ItemStack p1, final EntityPlayer p2);
    
    int getDemonWillAuraResolution(final World p0, final ItemStack p1, final EntityPlayer p2);
}
