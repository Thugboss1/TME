// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface ICrop
{
    @Nullable
    NonNullList<ItemStack> harvest();
    
    BlockPos getPosition();
}
