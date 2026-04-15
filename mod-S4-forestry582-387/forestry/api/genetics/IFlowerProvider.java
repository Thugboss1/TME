// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IFlowerProvider
{
    boolean isAcceptedPollinatable(final World p0, final ICheckPollinatable p1);
    
    String getFlowerType();
    
    String getDescription();
    
    NonNullList<ItemStack> affectProducts(final World p0, final IIndividual p1, final BlockPos p2, final NonNullList<ItemStack> p3);
}
