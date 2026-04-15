// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import net.minecraft.util.EnumFacing;

public enum FarmDirection
{
    NORTH(EnumFacing.NORTH), 
    EAST(EnumFacing.EAST), 
    SOUTH(EnumFacing.SOUTH), 
    WEST(EnumFacing.WEST);
    
    private final EnumFacing forgeDirection;
    
    private FarmDirection(final EnumFacing forgeDirection) {
        this.forgeDirection = forgeDirection;
    }
    
    public EnumFacing getFacing() {
        return this.forgeDirection;
    }
    
    public static FarmDirection getFarmDirection(final EnumFacing forgeDirection) {
        switch (forgeDirection) {
            case NORTH: {
                return FarmDirection.NORTH;
            }
            case EAST: {
                return FarmDirection.EAST;
            }
            case SOUTH: {
                return FarmDirection.SOUTH;
            }
            case WEST: {
                return FarmDirection.WEST;
            }
            default: {
                throw new IllegalArgumentException("Farm directios can only be NORTH, EAST, SOUTH, or WEST. Got: " + forgeDirection);
            }
        }
    }
}
