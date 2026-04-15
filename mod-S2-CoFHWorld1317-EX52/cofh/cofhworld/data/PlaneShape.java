// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data;

public enum PlaneShape
{
    SQUARE {
        @Override
        public boolean inArea(final int x, final int z, final int radius) {
            return true;
        }
    }, 
    CIRCLE {
        @Override
        public boolean inArea(final int x, final int z, final int radius) {
            return x * x + z * z <= radius * radius;
        }
    };
    
    public abstract boolean inArea(final int p0, final int p1, final int p2);
}
