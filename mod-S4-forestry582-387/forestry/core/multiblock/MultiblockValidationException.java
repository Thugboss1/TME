// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;

public class MultiblockValidationException extends Exception
{
    @Nullable
    private BlockPos position;
    
    public MultiblockValidationException(final String reason) {
        super(reason);
    }
    
    public MultiblockValidationException(final String reason, final BlockPos position) {
        super(reason);
        this.position = position;
    }
    
    public BlockPos getPosition() {
        return this.position;
    }
}
