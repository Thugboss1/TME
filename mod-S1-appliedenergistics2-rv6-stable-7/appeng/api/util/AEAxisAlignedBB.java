// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

import net.minecraft.util.math.AxisAlignedBB;

public class AEAxisAlignedBB
{
    public double minX;
    public double minY;
    public double minZ;
    public double maxX;
    public double maxY;
    public double maxZ;
    
    public AxisAlignedBB getBoundingBox() {
        return new AxisAlignedBB(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
    }
    
    public AEAxisAlignedBB(final double a, final double b, final double c, final double d, final double e, final double f) {
        this.minX = a;
        this.minY = b;
        this.minZ = c;
        this.maxX = d;
        this.maxY = e;
        this.maxZ = f;
    }
    
    public static AEAxisAlignedBB fromBounds(final double a, final double b, final double c, final double d, final double e, final double f) {
        return new AEAxisAlignedBB(a, b, c, d, e, f);
    }
    
    public static AEAxisAlignedBB fromBounds(final AxisAlignedBB bb) {
        return new AEAxisAlignedBB(bb.field_72340_a, bb.field_72338_b, bb.field_72339_c, bb.field_72336_d, bb.field_72337_e, bb.field_72334_f);
    }
}
