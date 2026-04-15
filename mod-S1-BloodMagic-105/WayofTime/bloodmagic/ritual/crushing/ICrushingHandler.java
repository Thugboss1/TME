// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.crushing;

import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface ICrushingHandler
{
    @Nonnull
    ItemStack getRecipeOutput(final ItemStack p0, final World p1, final BlockPos p2);
    
    int getLpDrain();
    
    double getWillDrain();
}
