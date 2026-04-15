// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks.properties;

import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.property.IUnlistedProperty;

public final class UnlistedBlockPos implements IUnlistedProperty<BlockPos>
{
    public static final UnlistedBlockPos POS;
    
    public String getName() {
        return "pos";
    }
    
    public boolean isValid(final BlockPos value) {
        return true;
    }
    
    public Class<BlockPos> getType() {
        return BlockPos.class;
    }
    
    public String valueToString(final BlockPos value) {
        return value.toString();
    }
    
    static {
        POS = new UnlistedBlockPos();
    }
}
