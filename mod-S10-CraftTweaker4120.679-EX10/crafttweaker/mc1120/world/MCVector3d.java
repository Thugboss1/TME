// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world;

import java.util.Objects;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.util.math.Vec3d;
import crafttweaker.api.world.IVector3d;

public class MCVector3d implements IVector3d
{
    private final Vec3d vec;
    
    public MCVector3d(final Vec3d vec) {
        this.vec = vec;
    }
    
    @Override
    public double getX() {
        return this.vec.field_72450_a;
    }
    
    @Override
    public double getY() {
        return this.vec.field_72448_b;
    }
    
    @Override
    public double getZ() {
        return this.vec.field_72449_c;
    }
    
    @Override
    public IVector3d getNormalized() {
        return new MCVector3d(this.vec.func_72432_b());
    }
    
    @Override
    public double dotProduct(final IVector3d other) {
        return this.vec.func_72430_b(CraftTweakerMC.getVec3d(other));
    }
    
    @Override
    public IVector3d crossProduct(final IVector3d other) {
        return CraftTweakerMC.getIVector3d(this.vec.func_72431_c(CraftTweakerMC.getVec3d(other)));
    }
    
    @Override
    public IVector3d subtract(final IVector3d other) {
        return CraftTweakerMC.getIVector3d(this.vec.func_178788_d(CraftTweakerMC.getVec3d(other)));
    }
    
    @Override
    public IVector3d subtractReverse(final IVector3d other) {
        return CraftTweakerMC.getIVector3d(this.vec.func_72444_a(CraftTweakerMC.getVec3d(other)));
    }
    
    @Override
    public IVector3d add(final IVector3d other) {
        return CraftTweakerMC.getIVector3d(this.vec.func_178787_e(CraftTweakerMC.getVec3d(other)));
    }
    
    @Override
    public double distanceTo(final IVector3d other) {
        return this.vec.func_72438_d(CraftTweakerMC.getVec3d(other));
    }
    
    @Override
    public IVector3d scale(final double factor) {
        return CraftTweakerMC.getIVector3d(this.vec.func_186678_a(factor));
    }
    
    @Override
    public Vec3d getInternal() {
        return this.vec;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCVector3d that = (MCVector3d)o;
        return Objects.equals(this.vec, that.vec);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.vec);
    }
}
