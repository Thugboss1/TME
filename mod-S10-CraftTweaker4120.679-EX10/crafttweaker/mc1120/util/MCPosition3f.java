// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.util;

import java.util.Objects;
import crafttweaker.mc1120.world.MCBlockPos;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.util.Position3f;

public class MCPosition3f implements Position3f
{
    private float x;
    private float y;
    private float z;
    
    public MCPosition3f(final float x, final float y, final float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @Override
    public float getX() {
        return this.x;
    }
    
    @Override
    public float getY() {
        return this.y;
    }
    
    @Override
    public float getZ() {
        return this.z;
    }
    
    @Override
    public void setX(final float x) {
        this.x = x;
    }
    
    @Override
    public void setY(final float y) {
        this.y = y;
    }
    
    @Override
    public void setZ(final float z) {
        this.z = z;
    }
    
    @Override
    public IBlockPos asBlockPos() {
        return new MCBlockPos((int)this.x, (int)this.y, (int)this.z);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCPosition3f that = (MCPosition3f)o;
        return Float.compare(that.x, this.x) == 0 && Float.compare(that.y, this.y) == 0 && Float.compare(that.z, this.z) == 0;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y, this.z);
    }
}
