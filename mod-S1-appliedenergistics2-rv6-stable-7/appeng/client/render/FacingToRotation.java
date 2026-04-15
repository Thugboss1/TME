// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.common.model.TRSRTransformation;
import javax.vecmath.Matrix4f;
import javax.vecmath.Vector3f;

public enum FacingToRotation
{
    DOWN_DOWN(new Vector3f(0.0f, 0.0f, 0.0f)), 
    DOWN_UP(new Vector3f(0.0f, 0.0f, 0.0f)), 
    DOWN_NORTH(new Vector3f(-90.0f, 0.0f, 0.0f)), 
    DOWN_SOUTH(new Vector3f(-90.0f, 0.0f, 180.0f)), 
    DOWN_WEST(new Vector3f(-90.0f, 0.0f, 90.0f)), 
    DOWN_EAST(new Vector3f(-90.0f, 0.0f, -90.0f)), 
    UP_DOWN(new Vector3f(0.0f, 0.0f, 0.0f)), 
    UP_UP(new Vector3f(0.0f, 0.0f, 0.0f)), 
    UP_NORTH(new Vector3f(90.0f, 0.0f, 180.0f)), 
    UP_SOUTH(new Vector3f(90.0f, 0.0f, 0.0f)), 
    UP_WEST(new Vector3f(90.0f, 0.0f, 90.0f)), 
    UP_EAST(new Vector3f(90.0f, 0.0f, -90.0f)), 
    NORTH_DOWN(new Vector3f(0.0f, 0.0f, 180.0f)), 
    NORTH_UP(new Vector3f(0.0f, 0.0f, 0.0f)), 
    NORTH_NORTH(new Vector3f(0.0f, 0.0f, 0.0f)), 
    NORTH_SOUTH(new Vector3f(0.0f, 0.0f, 0.0f)), 
    NORTH_WEST(new Vector3f(0.0f, 0.0f, 90.0f)), 
    NORTH_EAST(new Vector3f(0.0f, 0.0f, -90.0f)), 
    SOUTH_DOWN(new Vector3f(0.0f, 180.0f, 180.0f)), 
    SOUTH_UP(new Vector3f(0.0f, 180.0f, 0.0f)), 
    SOUTH_NORTH(new Vector3f(0.0f, 0.0f, 0.0f)), 
    SOUTH_SOUTH(new Vector3f(0.0f, 0.0f, 0.0f)), 
    SOUTH_WEST(new Vector3f(0.0f, 180.0f, -90.0f)), 
    SOUTH_EAST(new Vector3f(0.0f, 180.0f, 90.0f)), 
    WEST_DOWN(new Vector3f(0.0f, 90.0f, 180.0f)), 
    WEST_UP(new Vector3f(0.0f, 90.0f, 0.0f)), 
    WEST_NORTH(new Vector3f(0.0f, 90.0f, -90.0f)), 
    WEST_SOUTH(new Vector3f(0.0f, 90.0f, 90.0f)), 
    WEST_WEST(new Vector3f(0.0f, 0.0f, 0.0f)), 
    WEST_EAST(new Vector3f(0.0f, 0.0f, 0.0f)), 
    EAST_DOWN(new Vector3f(0.0f, -90.0f, 180.0f)), 
    EAST_UP(new Vector3f(0.0f, -90.0f, 0.0f)), 
    EAST_NORTH(new Vector3f(0.0f, -90.0f, 90.0f)), 
    EAST_SOUTH(new Vector3f(0.0f, -90.0f, -90.0f)), 
    EAST_WEST(new Vector3f(0.0f, 0.0f, 0.0f)), 
    EAST_EAST(new Vector3f(0.0f, 0.0f, 0.0f));
    
    private final Vector3f rot;
    private final Matrix4f mat;
    
    private FacingToRotation(final Vector3f rot) {
        this.rot = rot;
        this.mat = TRSRTransformation.toVecmath(new org.lwjgl.util.vector.Matrix4f().rotate((float)Math.toRadians(rot.x), new org.lwjgl.util.vector.Vector3f(1.0f, 0.0f, 0.0f)).rotate((float)Math.toRadians(rot.y), new org.lwjgl.util.vector.Vector3f(0.0f, 1.0f, 0.0f)).rotate((float)Math.toRadians(rot.z), new org.lwjgl.util.vector.Vector3f(0.0f, 0.0f, 1.0f)));
    }
    
    public Vector3f getRot() {
        return this.rot;
    }
    
    public Matrix4f getMat() {
        return new Matrix4f(this.mat);
    }
    
    public void glRotateCurrentMat() {
        GlStateManager.func_179114_b(this.rot.x, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(this.rot.y, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(this.rot.z, 0.0f, 0.0f, 1.0f);
    }
    
    public EnumFacing rotate(final EnumFacing facing) {
        return TRSRTransformation.rotate(this.mat, facing);
    }
    
    public EnumFacing resultingRotate(final EnumFacing facing) {
        for (final EnumFacing face : EnumFacing.values()) {
            if (this.rotate(face) == facing) {
                return face;
            }
        }
        return null;
    }
    
    public static FacingToRotation get(final EnumFacing forward, final EnumFacing up) {
        return values()[forward.ordinal() * 6 + up.ordinal()];
    }
}
