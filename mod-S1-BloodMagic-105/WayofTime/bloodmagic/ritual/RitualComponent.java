// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;

public class RitualComponent
{
    private final BlockPos offset;
    private final EnumRuneType runeType;
    
    public RitualComponent(final BlockPos offset, final EnumRuneType runeType) {
        this.offset = offset;
        this.runeType = runeType;
    }
    
    public int getX(final EnumFacing direction) {
        switch (direction) {
            case EAST: {
                return -this.getOffset().func_177952_p();
            }
            case SOUTH: {
                return -this.getOffset().func_177958_n();
            }
            case WEST: {
                return this.getOffset().func_177952_p();
            }
            default: {
                return this.getOffset().func_177958_n();
            }
        }
    }
    
    public int getY() {
        return this.getOffset().func_177956_o();
    }
    
    public int getZ(final EnumFacing direction) {
        switch (direction) {
            case EAST: {
                return this.getOffset().func_177958_n();
            }
            case SOUTH: {
                return -this.getOffset().func_177952_p();
            }
            case WEST: {
                return -this.getOffset().func_177958_n();
            }
            default: {
                return this.getOffset().func_177952_p();
            }
        }
    }
    
    public BlockPos getOffset(final EnumFacing direction) {
        return new BlockPos(this.getX(direction), this.offset.func_177956_o(), this.getZ(direction));
    }
    
    public BlockPos getOffset() {
        return this.offset;
    }
    
    public EnumRuneType getRuneType() {
        return this.runeType;
    }
}
