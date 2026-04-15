// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util.maze;

import net.minecraft.util.EnumFacing;
import java.util.Arrays;

public class MazeCell
{
    protected boolean[] walls;
    protected int wallCount;
    
    public MazeCell() {
        Arrays.fill(this.walls = new boolean[4], true);
        this.wallCount = 4;
    }
    
    public void setWall(final EnumFacing dir, final boolean hasWall) {
        if (hasWall != this.hasWall(dir)) {
            this.walls[dir.func_176736_b()] = hasWall;
            this.wallCount += (hasWall ? 1 : -1);
        }
    }
    
    public boolean hasWall(final EnumFacing dir) {
        return this.walls[dir.func_176736_b()];
    }
    
    public int getNumWalls() {
        return this.wallCount;
    }
    
    public boolean isCorner() {
        if (this.getNumWalls() == 2) {
            for (final EnumFacing dir : EnumFacing.field_176754_o) {
                if (this.hasWall(dir)) {
                    return !this.hasWall(dir.func_176734_d());
                }
            }
        }
        return false;
    }
}
