// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.api;

import net.minecraft.world.biome.Biome;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ITransmutationHandler
{
    boolean transmute(final World p0, final BlockPos p1, final ItemStack p2, final Biome p3);
}
