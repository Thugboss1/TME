// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import javax.annotation.Nonnull;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;

public class Pos3D extends Vec3d
{
    public Pos3D() {
        this(0.0, 0.0, 0.0);
    }
    
    public Pos3D(final Vec3d vec) {
        super(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
    }
    
    public Pos3D(final Coord4D coord) {
        super((double)coord.x, (double)coord.y, (double)coord.z);
    }
    
    public Pos3D(final Vec3i vec) {
        super(vec);
    }
    
    public Pos3D(final RayTraceResult mop) {
        this((Vec3i)mop.func_178782_a());
    }
    
    public Pos3D(final double x, final double y, final double z) {
        super(x, y, z);
    }
    
    public Pos3D(final Entity entity) {
        this(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
    }
    
    public Pos3D(final TileEntity tileEntity) {
        this((Vec3i)tileEntity.func_174877_v());
    }
    
    public static Pos3D read(final NBTTagCompound tag) {
        return new Pos3D(tag.func_74769_h("x"), tag.func_74769_h("y"), tag.func_74769_h("z"));
    }
    
    public static Pos3D fromMotion(final Entity entity) {
        return new Pos3D(entity.field_70159_w, entity.field_70181_x, entity.field_70179_y);
    }
    
    public static Pos3D translateMatrix(final double[] matrix, final Pos3D translation) {
        final double x = translation.field_72450_a * matrix[0] + translation.field_72448_b * matrix[1] + translation.field_72449_c * matrix[2] + matrix[3];
        final double y = translation.field_72450_a * matrix[4] + translation.field_72448_b * matrix[5] + translation.field_72449_c * matrix[6] + matrix[7];
        final double z = translation.field_72450_a * matrix[8] + translation.field_72448_b * matrix[9] + translation.field_72449_c * matrix[10] + matrix[11];
        return new Pos3D(x, y, z);
    }
    
    public static double[] getRotationMatrix(final float angle, final Pos3D axis) {
        return axis.getRotationMatrix(angle);
    }
    
    public static double anglePreNorm(final Pos3D pos1, final Pos3D pos2) {
        return Math.acos(pos1.clone().func_72430_b((Vec3d)pos2));
    }
    
    public static AxisAlignedBB getAABB(final Pos3D pos1, final Pos3D pos2) {
        return new AxisAlignedBB(pos1.field_72450_a, pos1.field_72448_b, pos1.field_72449_c, pos2.field_72450_a, pos2.field_72448_b, pos2.field_72449_c);
    }
    
    public NBTTagCompound write(final NBTTagCompound nbtTags) {
        nbtTags.func_74780_a("x", this.field_72450_a);
        nbtTags.func_74780_a("y", this.field_72448_b);
        nbtTags.func_74780_a("z", this.field_72449_c);
        return nbtTags;
    }
    
    public Pos3D diff(final Vec3d vec) {
        return new Pos3D(this.field_72450_a - vec.field_72450_a, this.field_72448_b - vec.field_72448_b, this.field_72449_c - vec.field_72449_c);
    }
    
    public Coord4D getCoord(final int dimensionId) {
        return new Coord4D((int)this.field_72450_a, (int)this.field_72448_b, (int)this.field_72449_c, dimensionId);
    }
    
    public Pos3D centre() {
        return this.translate(0.5, 0.5, 0.5);
    }
    
    public Pos3D translate(final double x, final double y, final double z) {
        return new Pos3D(this.field_72450_a + x, this.field_72448_b + y, this.field_72449_c + z);
    }
    
    public Pos3D translate(final Vec3d pos) {
        return this.translate(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c);
    }
    
    public Pos3D translate(final EnumFacing direction, final double amount) {
        return this.translate(direction.func_176730_m().func_177958_n() * amount, direction.func_176730_m().func_177956_o() * amount, direction.func_176730_m().func_177952_p() * amount);
    }
    
    public Pos3D translateExcludingSide(final EnumFacing direction, final double amount) {
        double xPos = this.field_72450_a;
        double yPos = this.field_72448_b;
        double zPos = this.field_72449_c;
        if (direction.func_176740_k() != EnumFacing.Axis.X) {
            xPos += amount;
        }
        if (direction.func_176740_k() != EnumFacing.Axis.Y) {
            yPos += amount;
        }
        if (direction.func_176740_k() != EnumFacing.Axis.Z) {
            zPos += amount;
        }
        return new Pos3D(xPos, yPos, zPos);
    }
    
    public double distance(final Vec3d pos) {
        final double subX = this.field_72450_a - pos.field_72450_a;
        final double subY = this.field_72448_b - pos.field_72448_b;
        final double subZ = this.field_72449_c - pos.field_72449_c;
        return MathHelper.func_76133_a(subX * subX + subY * subY + subZ * subZ);
    }
    
    @Nonnull
    public Pos3D rotateYaw(final float yaw) {
        final double yawRadians = Math.toRadians(yaw);
        double xPos = this.field_72450_a;
        double zPos = this.field_72449_c;
        if (yaw != 0.0f) {
            xPos = this.field_72450_a * Math.cos(yawRadians) - this.field_72449_c * Math.sin(yawRadians);
            zPos = this.field_72449_c * Math.cos(yawRadians) + this.field_72450_a * Math.sin(yawRadians);
        }
        return new Pos3D(xPos, this.field_72448_b, zPos);
    }
    
    @Nonnull
    public Pos3D rotatePitch(final float pitch) {
        final double pitchRadians = Math.toRadians(pitch);
        double yPos = this.field_72448_b;
        double zPos = this.field_72449_c;
        if (pitch != 0.0f) {
            yPos = this.field_72448_b * Math.cos(pitchRadians) - this.field_72449_c * Math.sin(pitchRadians);
            zPos = this.field_72449_c * Math.cos(pitchRadians) + this.field_72448_b * Math.sin(pitchRadians);
        }
        return new Pos3D(this.field_72450_a, yPos, zPos);
    }
    
    public Pos3D rotate(final float yaw, final float pitch) {
        return this.rotate(yaw, pitch, 0.0f);
    }
    
    public Pos3D rotate(final float yaw, final float pitch, final float roll) {
        final double yawRadians = Math.toRadians(yaw);
        final double pitchRadians = Math.toRadians(pitch);
        final double rollRadians = Math.toRadians(roll);
        final double xPos = this.field_72450_a * Math.cos(yawRadians) * Math.cos(pitchRadians) + this.field_72449_c * (Math.cos(yawRadians) * Math.sin(pitchRadians) * Math.sin(rollRadians) - Math.sin(yawRadians) * Math.cos(rollRadians)) + this.field_72448_b * (Math.cos(yawRadians) * Math.sin(pitchRadians) * Math.cos(rollRadians) + Math.sin(yawRadians) * Math.sin(rollRadians));
        final double zPos = this.field_72450_a * Math.sin(yawRadians) * Math.cos(pitchRadians) + this.field_72449_c * (Math.sin(yawRadians) * Math.sin(pitchRadians) * Math.sin(rollRadians) + Math.cos(yawRadians) * Math.cos(rollRadians)) + this.field_72448_b * (Math.sin(yawRadians) * Math.sin(pitchRadians) * Math.cos(rollRadians) - Math.cos(yawRadians) * Math.sin(rollRadians));
        final double yPos = -this.field_72450_a * Math.sin(pitchRadians) + this.field_72449_c * Math.cos(pitchRadians) * Math.sin(rollRadians) + this.field_72448_b * Math.cos(pitchRadians) * Math.cos(rollRadians);
        return new Pos3D(xPos, yPos, zPos);
    }
    
    public Pos3D multiply(final Vec3d pos) {
        return this.scale(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c);
    }
    
    public Pos3D scale(final double x, final double y, final double z) {
        return new Pos3D(this.field_72450_a * x, this.field_72448_b * y, this.field_72449_c * z);
    }
    
    @Nonnull
    public Pos3D scale(final double scale) {
        return this.scale(scale, scale, scale);
    }
    
    public Pos3D rotate(final float angle, final Pos3D axis) {
        return translateMatrix(getRotationMatrix(angle, axis), this);
    }
    
    public double[] getRotationMatrix(float angle) {
        final double[] matrix = new double[16];
        final Pos3D axis = this.clone().normalize();
        final double x = axis.field_72450_a;
        final double y = axis.field_72448_b;
        final double z = axis.field_72449_c;
        angle *= (float)0.0174532925;
        final float cos = (float)Math.cos(angle);
        final float ocos = 1.0f - cos;
        final float sin = (float)Math.sin(angle);
        matrix[0] = x * x * ocos + cos;
        matrix[1] = y * x * ocos + z * sin;
        matrix[2] = x * z * ocos - y * sin;
        matrix[4] = x * y * ocos - z * sin;
        matrix[5] = y * y * ocos + cos;
        matrix[6] = y * z * ocos + x * sin;
        matrix[8] = x * z * ocos + y * sin;
        matrix[9] = y * z * ocos - x * sin;
        matrix[10] = z * z * ocos + cos;
        matrix[15] = 1.0;
        return matrix;
    }
    
    public double anglePreNorm(final Pos3D pos2) {
        return Math.acos(this.func_72430_b((Vec3d)pos2));
    }
    
    @Nonnull
    public Pos3D normalize() {
        return new Pos3D(super.func_72432_b());
    }
    
    public Pos3D xCrossProduct() {
        return new Pos3D(0.0, this.field_72449_c, -this.field_72448_b);
    }
    
    public Pos3D zCrossProduct() {
        return new Pos3D(-this.field_72448_b, this.field_72450_a, 0.0);
    }
    
    public Pos3D getPerpendicular() {
        return (this.field_72449_c == 0.0) ? this.zCrossProduct() : this.xCrossProduct();
    }
    
    public Pos3D floor() {
        return new Pos3D(Math.floor(this.field_72450_a), Math.floor(this.field_72448_b), Math.floor(this.field_72449_c));
    }
    
    public Pos3D clone() {
        return new Pos3D(this.field_72450_a, this.field_72448_b, this.field_72449_c);
    }
    
    @Nonnull
    public String toString() {
        return "[Pos3D: " + this.field_72450_a + ", " + this.field_72448_b + ", " + this.field_72449_c + "]";
    }
    
    public boolean equals(final Object obj) {
        return obj instanceof Vec3d && ((Vec3d)obj).field_72450_a == this.field_72450_a && ((Vec3d)obj).field_72448_b == this.field_72448_b && ((Vec3d)obj).field_72449_c == this.field_72449_c;
    }
    
    public int hashCode() {
        int code = 1;
        code = 31 * code + new Double(this.field_72450_a).hashCode();
        code = 31 * code + new Double(this.field_72448_b).hashCode();
        code = 31 * code + new Double(this.field_72449_c).hashCode();
        return code;
    }
}
