// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.List;

public final class PlaneConnections
{
    private final boolean up;
    private final boolean right;
    private final boolean down;
    private final boolean left;
    private static final int BITMASK_UP = 8;
    private static final int BITMASK_RIGHT = 4;
    private static final int BITMASK_DOWN = 2;
    private static final int BITMASK_LEFT = 1;
    public static final List<PlaneConnections> PERMUTATIONS;
    
    private static List<PlaneConnections> generatePermutations() {
        final List<PlaneConnections> connections = new ArrayList<PlaneConnections>(16);
        for (int i = 0; i < 16; ++i) {
            final boolean up = (i & 0x8) != 0x0;
            final boolean right = (i & 0x4) != 0x0;
            final boolean down = (i & 0x2) != 0x0;
            final boolean left = (i & 0x1) != 0x0;
            connections.add(new PlaneConnections(up, right, down, left));
        }
        return connections;
    }
    
    private PlaneConnections(final boolean up, final boolean right, final boolean down, final boolean left) {
        this.up = up;
        this.right = right;
        this.down = down;
        this.left = left;
    }
    
    public static PlaneConnections of(final boolean up, final boolean right, final boolean down, final boolean left) {
        return PlaneConnections.PERMUTATIONS.get(getIndex(up, right, down, left));
    }
    
    public boolean isUp() {
        return this.up;
    }
    
    public boolean isRight() {
        return this.right;
    }
    
    public boolean isDown() {
        return this.down;
    }
    
    public boolean isLeft() {
        return this.left;
    }
    
    public int getIndex() {
        return getIndex(this.up, this.right, this.down, this.left);
    }
    
    private static int getIndex(final boolean up, final boolean right, final boolean down, final boolean left) {
        return (up ? 8 : 0) + (right ? 4 : 0) + (left ? 1 : 0) + (down ? 2 : 0);
    }
    
    public String getFilenameSuffix() {
        final String suffix = Integer.toBinaryString(this.getIndex());
        return Strings.padStart(suffix, 4, '0');
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PlaneConnections that = (PlaneConnections)o;
        return this.up == that.up && this.right == that.right && this.down == that.down && this.left == that.left;
    }
    
    @Override
    public int hashCode() {
        int result = this.up ? 1 : 0;
        result = 31 * result + (this.right ? 1 : 0);
        result = 31 * result + (this.down ? 1 : 0);
        result = 31 * result + (this.left ? 1 : 0);
        return result;
    }
    
    static {
        PERMUTATIONS = generatePermutations();
    }
}
