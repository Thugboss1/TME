// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.demonAura;

import org.apache.commons.lang3.builder.ToStringBuilder;

public class PosXY implements Comparable<PosXY>
{
    public int x;
    public int y;
    
    public PosXY() {
    }
    
    public PosXY(final int x, final int y) {
        this.x = x;
        this.y = y;
    }
    
    @Override
    public int compareTo(final PosXY c) {
        return (this.y == c.y) ? (this.x - c.x) : (this.y - c.y);
    }
    
    public float getDistanceSquared(final int x, final int z) {
        final float f = (float)(this.x - x);
        final float f2 = (float)(this.y - z);
        return f * f + f2 * f2;
    }
    
    public float getDistanceSquaredToChunkCoordinates(final PosXY c) {
        return this.getDistanceSquared(c.x, c.y);
    }
    
    public void setX(final int x) {
        this.x = x;
    }
    
    public void setY(final int y) {
        this.y = y;
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder((Object)this).append("x", this.x).append("y", this.y).toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PosXY)) {
            return false;
        }
        final PosXY posXY = (PosXY)o;
        return this.x == posXY.x && this.y == posXY.y;
    }
    
    @Override
    public int hashCode() {
        int result = this.x;
        result = 31 * result + this.y;
        return result;
    }
}
