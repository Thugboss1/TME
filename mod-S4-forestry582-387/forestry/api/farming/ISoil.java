// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;

public interface ISoil
{
    ItemStack getResource();
    
    IBlockState getSoilState();
    
    boolean hasMetaData();
}
