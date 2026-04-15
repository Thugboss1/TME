// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.geo;

import com.creativemd.creativecore.common.utils.math.RotationUtils;
import net.minecraft.util.EnumFacing;
import javax.vecmath.Tuple3f;
import javax.vecmath.Vector3f;

public class Ray3d
{
    public final Vector3f origin;
    public final Vector3f direction;
    
    public Ray3d(final Vector3f start, final Vector3f end) {
        this.origin = start;
        (this.direction = new Vector3f(end)).sub((Tuple3f)this.origin);
        this.direction.normalize();
    }
    
    public Ray3d(final Vector3f origin, final EnumFacing facing) {
        this.origin = origin;
        RotationUtils.setValue((Tuple3f)(this.direction = new Vector3f()), (float)facing.func_176743_c().func_179524_a(), facing.func_176740_k());
    }
}
