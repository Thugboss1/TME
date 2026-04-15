// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.iface;

import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ISigil
{
    default boolean performArrayEffect(final World world, final BlockPos pos) {
        return false;
    }
    
    default boolean hasArrayEffect() {
        return false;
    }
    
    public interface Holding
    {
        @Nonnull
        ItemStack getHeldItem(final ItemStack p0, final EntityPlayer p1);
    }
}
