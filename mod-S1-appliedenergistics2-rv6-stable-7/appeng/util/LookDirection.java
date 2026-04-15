// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import net.minecraft.util.math.Vec3d;

public class LookDirection
{
    private final Vec3d a;
    private final Vec3d b;
    
    public LookDirection(final Vec3d a, final Vec3d b) {
        this.a = a;
        this.b = b;
    }
    
    public Vec3d getA() {
        return this.a;
    }
    
    public Vec3d getB() {
        return this.b;
    }
}
