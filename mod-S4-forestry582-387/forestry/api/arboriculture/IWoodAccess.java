// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;

public interface IWoodAccess
{
    ItemStack getStack(final IWoodType p0, final WoodBlockKind p1, final boolean p2);
    
    IBlockState getBlock(final IWoodType p0, final WoodBlockKind p1, final boolean p2);
    
    List<IWoodType> getRegisteredWoodTypes();
    
    void register(final IWoodType p0, final WoodBlockKind p1, final boolean p2, final IBlockState p3, final ItemStack p4);
}
