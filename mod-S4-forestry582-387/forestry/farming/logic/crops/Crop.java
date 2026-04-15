// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.crops;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.farming.ICrop;

public abstract class Crop implements ICrop
{
    private final World world;
    protected final BlockPos position;
    
    protected Crop(final World world, final BlockPos position) {
        this.world = world;
        this.position = position;
    }
    
    protected abstract boolean isCrop(final World p0, final BlockPos p1);
    
    protected abstract NonNullList<ItemStack> harvestBlock(final World p0, final BlockPos p1);
    
    @Nullable
    @Override
    public NonNullList<ItemStack> harvest() {
        if (!this.isCrop(this.world, this.position)) {
            return null;
        }
        return this.harvestBlock(this.world, this.position);
    }
    
    @Override
    public BlockPos getPosition() {
        return this.position;
    }
}
