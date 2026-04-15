// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util.maze;

import net.minecraft.util.EnumFacing;

public class Maze
{
    protected int width;
    protected int length;
    protected MazeCell[] cells;
    
    public Maze(final int mazeWidth, final int mazeLength, final MazeCell[] mazeCells) {
        this.width = mazeWidth;
        this.length = mazeLength;
        this.cells = mazeCells;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getLength() {
        return this.length;
    }
    
    public MazeCell getCell(final int x, final int z) {
        return this.cells[z * this.width + x];
    }
    
    @Override
    public String toString() {
        final StringBuilder result = new StringBuilder();
        for (int z = 0; z < this.length; ++z) {
            for (int x = 0; x < this.width; ++x) {
                final MazeCell cell = this.cells[z * this.width + x];
                if (cell.getNumWalls() == 4) {
                    result.append(' ');
                }
                else if (cell.getNumWalls() == 3) {
                    EnumFacing open = null;
                    for (final EnumFacing dir : EnumFacing.field_176754_o) {
                        if (!cell.hasWall(dir)) {
                            open = dir;
                            break;
                        }
                    }
                    if (open == EnumFacing.NORTH) {
                        result.append('\u2575');
                    }
                    else if (open == EnumFacing.EAST) {
                        result.append('\u2576');
                    }
                    else if (open == EnumFacing.SOUTH) {
                        result.append('\u2577');
                    }
                    else {
                        result.append('\u2574');
                    }
                }
                else if (cell.getNumWalls() == 2) {
                    EnumFacing open2 = null;
                    EnumFacing open3 = null;
                    for (final EnumFacing dir2 : EnumFacing.field_176754_o) {
                        if (!cell.hasWall(dir2)) {
                            if (open2 != null) {
                                open3 = dir2;
                                break;
                            }
                            open2 = dir2;
                        }
                    }
                    if (open2.func_176734_d() == open3) {
                        if (open2.func_176740_k() == EnumFacing.Axis.X) {
                            result.append('\u2500');
                        }
                        else {
                            result.append('\u2502');
                        }
                    }
                    else {
                        int angle1 = (int)open2.func_185119_l();
                        int angle2 = (int)open3.func_185119_l();
                        final int temp = Math.min(angle1, angle2);
                        if (temp == angle2) {
                            angle2 = angle1;
                            angle1 = temp;
                        }
                        if (angle1 == 0 && angle2 == 90) {
                            result.append('\u2510');
                        }
                        else if (angle1 == 90 && angle2 == 180) {
                            result.append('\u2518');
                        }
                        else if (angle1 == 180 && angle2 == 270) {
                            result.append('\u2514');
                        }
                        else {
                            result.append('\u250c');
                        }
                    }
                }
                else if (cell.getNumWalls() == 1) {
                    EnumFacing closed = null;
                    for (final EnumFacing dir : EnumFacing.field_176754_o) {
                        if (cell.hasWall(dir)) {
                            closed = dir;
                            break;
                        }
                    }
                    if (closed == EnumFacing.NORTH) {
                        result.append('\u252c');
                    }
                    else if (closed == EnumFacing.EAST) {
                        result.append('\u2524');
                    }
                    else if (closed == EnumFacing.SOUTH) {
                        result.append('\u2534');
                    }
                    else {
                        result.append('\u251c');
                    }
                }
                else {
                    result.append('\u253c');
                }
            }
            if (z < this.length - 1) {
                result.append('\n');
            }
        }
        return result.toString();
    }
}
