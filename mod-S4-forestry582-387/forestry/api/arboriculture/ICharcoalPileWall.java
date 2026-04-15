// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.state.IBlockState;

public interface ICharcoalPileWall
{
    int getCharcoalAmount();
    
    boolean matches(final IBlockState p0);
    
    @Deprecated
    default NonNullList<ItemStack> getDisplyItems() {
        return this.getDisplayItems();
    }
    
    NonNullList<ItemStack> getDisplayItems();
}
