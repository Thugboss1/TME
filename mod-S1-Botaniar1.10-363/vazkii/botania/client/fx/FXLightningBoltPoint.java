// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.fx;

import vazkii.botania.common.core.helper.Vector3;

public class FXLightningBoltPoint
{
    public final Vector3 point;
    public final Vector3 basepoint;
    public final Vector3 offsetvec;
    
    public FXLightningBoltPoint(final Vector3 basepoint, final Vector3 offsetvec) {
        this.point = basepoint.add(offsetvec);
        this.basepoint = basepoint;
        this.offsetvec = offsetvec;
    }
}
