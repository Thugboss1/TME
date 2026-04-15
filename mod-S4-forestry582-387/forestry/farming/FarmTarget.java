// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming;

import forestry.api.farming.IFarmHousing;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;

public class FarmTarget
{
    private final BlockPos start;
    private final FarmDirection direction;
    private final int limit;
    private int yOffset;
    private int extent;
    
    public FarmTarget(final BlockPos start, final FarmDirection direction, final int limit) {
        this.start = start;
        this.direction = direction;
        this.limit = limit;
    }
    
    public BlockPos getStart() {
        return this.start;
    }
    
    public int getYOffset() {
        return this.yOffset;
    }
    
    public int getExtent() {
        return this.extent;
    }
    
    public FarmDirection getDirection() {
        return this.direction;
    }
    
    public void setExtentAndYOffset(final World world, @Nullable final BlockPos platformPosition, final IFarmHousing housing) {
        if (platformPosition == null) {
            this.extent = 0;
            return;
        }
        final BlockPos.MutableBlockPos position = new BlockPos.MutableBlockPos(platformPosition);
        this.extent = 0;
        while (this.extent < this.limit) {
            if (!world.func_175667_e((BlockPos)position)) {
                break;
            }
            if (!housing.isValidPlatform(world, (BlockPos)position)) {
                break;
            }
            position.func_189536_c(this.getDirection().getFacing());
            ++this.extent;
        }
        this.yOffset = platformPosition.func_177956_o() + 1 - this.getStart().func_177956_o();
    }
}
