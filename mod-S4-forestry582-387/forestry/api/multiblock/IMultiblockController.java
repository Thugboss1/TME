// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.multiblock;

import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;

public interface IMultiblockController
{
    boolean isAssembled();
    
    void reassemble();
    
    @Nullable
    String getLastValidationError();
    
    @Nullable
    BlockPos getLastValidationErrorPosition();
    
    Collection<IMultiblockComponent> getComponents();
}
