// 
// Decompiled by Procyon v0.6.0
// 

package appeng.decorative.solid;

import java.util.Collection;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;

public final class GlassState
{
    private final int x;
    private final int y;
    private final int z;
    private final EnumSet<EnumFacing> flushWith;
    
    public GlassState(final int x, final int y, final int z, final EnumSet<EnumFacing> flushWith) {
        this.flushWith = EnumSet.noneOf(EnumFacing.class);
        this.x = x;
        this.y = y;
        this.z = z;
        this.flushWith.addAll((Collection<?>)flushWith);
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public boolean isFlushWith(final EnumFacing side) {
        return this.flushWith.contains(side);
    }
}
