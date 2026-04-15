// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IRitualStone
{
    boolean isRuneType(final World p0, final BlockPos p1, final EnumRuneType p2);
    
    void setRuneType(final World p0, final BlockPos p1, final EnumRuneType p2);
    
    public interface Tile
    {
        boolean isRuneType(final EnumRuneType p0);
        
        EnumRuneType getRuneType();
        
        void setRuneType(final EnumRuneType p0);
    }
}
