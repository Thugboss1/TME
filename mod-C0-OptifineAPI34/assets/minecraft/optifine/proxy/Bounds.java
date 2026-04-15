// 
// Decompiled by Procyon v0.6.0
// 

package assets.minecraft.optifine.proxy;

public class Bounds
{
    public final double x;
    public final double z;
    public final double radiusX;
    public final double radiusZ;
    public final boolean round;
    private double minX;
    private double minZ;
    private double maxX;
    private double maxZ;
    private double radiusXSquared;
    private double radiusZSquared;
    private double DefiniteRectangleX;
    private double DefiniteRectangleZ;
    private double radiusSquaredQuotient;
    
    public Bounds(final double x, final double z, final double radiusX, final double radiusZ, final boolean round) {
        this.x = x;
        this.z = z;
        this.round = round;
        this.radiusX = radiusX;
        this.maxX = x + radiusX;
        this.minX = x - radiusX;
        this.radiusXSquared = radiusX * radiusX;
        this.radiusSquaredQuotient = this.radiusXSquared / this.radiusZSquared;
        this.DefiniteRectangleX = Math.sqrt(0.5 * this.radiusXSquared);
        this.radiusZ = radiusZ;
        this.maxZ = z + radiusZ;
        this.minZ = z - radiusZ;
        this.radiusZSquared = radiusZ * radiusZ;
        this.radiusSquaredQuotient = this.radiusXSquared / this.radiusZSquared;
        this.DefiniteRectangleZ = Math.sqrt(0.5 * this.radiusZSquared);
    }
    
    public boolean inside(final double x, final double z) {
        if (!this.round) {
            return x >= this.minX && x <= this.maxX && z >= this.minZ && z <= this.maxZ;
        }
        final double X = Math.abs(this.x - x);
        final double Z = Math.abs(this.z - z);
        return (X < this.DefiniteRectangleX && Z < this.DefiniteRectangleZ) || (X < this.radiusX && Z < this.radiusZ && X * X + Z * Z * this.radiusSquaredQuotient < this.radiusXSquared);
    }
}
