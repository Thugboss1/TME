// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.farming;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.farming.ICrop;

public class FlowerCrop implements ICrop
{
    private final NonNullList<ItemStack> drops;
    private final BlockPos position;
    
    public FlowerCrop(final BlockPos pos, final ItemStack... drops) {
        Collections.addAll((Collection<? super ItemStack>)(this.drops = (NonNullList<ItemStack>)NonNullList.func_191196_a()), drops);
        this.position = pos;
    }
    
    @Nullable
    public NonNullList<ItemStack> harvest() {
        return this.drops;
    }
    
    public BlockPos getPosition() {
        return this.position;
    }
}
