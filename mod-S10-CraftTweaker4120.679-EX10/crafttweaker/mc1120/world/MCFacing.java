// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world;

import net.minecraft.util.EnumFacing;
import crafttweaker.api.world.IFacing;

public class MCFacing implements IFacing
{
    private final EnumFacing facing;
    
    public MCFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    @Override
    public IFacing opposite() {
        return new MCFacing(this.facing.func_176734_d());
    }
    
    @Override
    public Object getInternal() {
        return this.facing;
    }
    
    @Override
    public String getName() {
        return this.facing.name();
    }
    
    @Override
    public int compare(final IFacing other) {
        return this.facing.compareTo((Enum)other.getInternal());
    }
    
    @Override
    public IFacing rotateY() {
        return new MCFacing(this.facing.func_176746_e());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCFacing mcFacing = (MCFacing)o;
        return this.facing == mcFacing.facing;
    }
    
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 23 * hash + ((this.facing != null) ? this.facing.hashCode() : 0);
        return hash;
    }
}
