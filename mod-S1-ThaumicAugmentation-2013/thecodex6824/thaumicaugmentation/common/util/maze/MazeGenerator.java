// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util.maze;

import net.minecraft.util.EnumFacing;
import java.util.Collection;
import java.util.ArrayDeque;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import java.util.Random;

public class MazeGenerator
{
    protected int width;
    protected int length;
    
    public MazeGenerator() {
        this.width = 3;
        this.length = 3;
    }
    
    public MazeGenerator withSize(final int mazeWidth, final int mazeLength) {
        this.width = mazeWidth;
        this.length = mazeLength;
        return this;
    }
    
    public Maze generate(final Random rand) {
        final MazeCell[] cells = new MazeCell[this.width * this.length];
        for (int i = 0; i < cells.length; ++i) {
            cells[i] = new MazeCell();
        }
        final ImmutableList<Integer> directionOffsets = (ImmutableList<Integer>)ImmutableList.of((Object)(-this.length), (Object)1, (Object)this.length, (Object)(-1));
        final ArrayList<Integer> dirChoices = new ArrayList<Integer>();
        final IntOpenHashSet visited = new IntOpenHashSet();
        final ArrayDeque<Integer> stack = new ArrayDeque<Integer>();
        final int initial = rand.nextInt(cells.length);
        visited.add(initial);
        stack.push(initial);
        while (!stack.isEmpty()) {
            final int current = stack.pop();
            int neighborDir = 0;
            dirChoices.clear();
            dirChoices.addAll((Collection<? extends Integer>)directionOffsets);
            while (!dirChoices.isEmpty()) {
                final int j = rand.nextInt(dirChoices.size());
                final int dir = dirChoices.get(j);
                final int check = current + dir;
                if (dir == -1 || dir == 1) {
                    if (check > -1 && check < cells.length && check / this.length == current / this.length && !visited.contains(check)) {
                        neighborDir = dir;
                        break;
                    }
                }
                else if (check > -1 && check < cells.length && check % this.length == current % this.length && !visited.contains(check)) {
                    neighborDir = dir;
                    break;
                }
                dirChoices.remove(j);
            }
            if (neighborDir != 0) {
                final int otherIndex = current + neighborDir;
                final MazeCell cell = cells[current];
                final MazeCell other = cells[otherIndex];
                if (neighborDir == -1) {
                    cell.setWall(EnumFacing.WEST, false);
                    other.setWall(EnumFacing.EAST, false);
                }
                else if (neighborDir == 1) {
                    cell.setWall(EnumFacing.EAST, false);
                    other.setWall(EnumFacing.WEST, false);
                }
                else if (neighborDir == -this.length) {
                    cell.setWall(EnumFacing.NORTH, false);
                    other.setWall(EnumFacing.SOUTH, false);
                }
                else {
                    cell.setWall(EnumFacing.SOUTH, false);
                    other.setWall(EnumFacing.NORTH, false);
                }
                stack.push(current);
                stack.push(otherIndex);
                visited.add(otherIndex);
            }
        }
        return new Maze(this.width, this.length, cells);
    }
}
