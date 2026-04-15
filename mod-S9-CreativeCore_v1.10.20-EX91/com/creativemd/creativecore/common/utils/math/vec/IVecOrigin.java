// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.vec;

import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import com.creativemd.creativecore.common.utils.math.box.OrientatedBoundingBox;
import com.creativemd.creativecore.common.utils.math.box.BoxCorner;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import javax.vecmath.Tuple3d;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import net.minecraft.util.EnumFacing;
import javax.vecmath.Matrix3d;
import javax.vecmath.Vector3d;

public interface IVecOrigin
{
    double offX();
    
    double offY();
    
    double offZ();
    
    double rotX();
    
    double rotY();
    
    double rotZ();
    
    double offXLast();
    
    double offYLast();
    
    double offZLast();
    
    double rotXLast();
    
    double rotYLast();
    
    double rotZLast();
    
    boolean isRotated();
    
    void offX(final double p0);
    
    void offY(final double p0);
    
    void offZ(final double p0);
    
    void off(final double p0, final double p1, final double p2);
    
    void rotX(final double p0);
    
    void rotY(final double p0);
    
    void rotZ(final double p0);
    
    void rot(final double p0, final double p1, final double p2);
    
    Vector3d center();
    
    void setCenter(final Vector3d p0);
    
    Matrix3d rotation();
    
    Matrix3d rotationInv();
    
    Vector3d translation();
    
    void tick();
    
    IVecOrigin getParent();
    
    default double translationCombined(final EnumFacing.Axis axis) {
        return RotationUtils.get(axis, (Tuple3d)this.translation());
    }
    
    default void transformPointToWorld(final Vector3d vec) {
        vec.sub((Tuple3d)this.center());
        this.rotation().transform((Tuple3d)vec);
        vec.add((Tuple3d)this.center());
        vec.add((Tuple3d)this.translation());
    }
    
    default void transformPointToFakeWorld(final Vector3d vec) {
        vec.sub((Tuple3d)this.translation());
        vec.sub((Tuple3d)this.center());
        this.rotationInv().transform((Tuple3d)vec);
        vec.add((Tuple3d)this.center());
    }
    
    default Vec3d transformPointToWorld(final Vec3d vec) {
        final Vector3d real = new Vector3d(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
        this.transformPointToWorld(real);
        return new Vec3d(real.x, real.y, real.z);
    }
    
    default Vec3d transformPointToFakeWorld(final Vec3d vec) {
        final Vector3d real = new Vector3d(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
        this.transformPointToFakeWorld(real);
        return new Vec3d(real.x, real.y, real.z);
    }
    
    default AxisAlignedBB getAxisAlignedBox(final AxisAlignedBB box) {
        double minX = Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double minZ = Double.MAX_VALUE;
        double maxX = -1.7976931348623157E308;
        double maxY = -1.7976931348623157E308;
        double maxZ = -1.7976931348623157E308;
        for (int i = 0; i < BoxCorner.values().length; ++i) {
            final Vector3d vec = BoxCorner.values()[i].getVector(box);
            this.transformPointToWorld(vec);
            minX = Math.min(minX, vec.x);
            minY = Math.min(minY, vec.y);
            minZ = Math.min(minZ, vec.z);
            maxX = Math.max(maxX, vec.x);
            maxY = Math.max(maxY, vec.y);
            maxZ = Math.max(maxZ, vec.z);
        }
        return new AxisAlignedBB(minX, minY, minZ, maxX, maxY, maxZ);
    }
    
    default OrientatedBoundingBox getOrientatedBox(final AxisAlignedBB box) {
        double minX = Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double minZ = Double.MAX_VALUE;
        double maxX = -1.7976931348623157E308;
        double maxY = -1.7976931348623157E308;
        double maxZ = -1.7976931348623157E308;
        for (int i = 0; i < BoxCorner.values().length; ++i) {
            final Vector3d vec = BoxCorner.values()[i].getVector(box);
            this.transformPointToFakeWorld(vec);
            minX = Math.min(minX, vec.x);
            minY = Math.min(minY, vec.y);
            minZ = Math.min(minZ, vec.z);
            maxX = Math.max(maxX, vec.x);
            maxY = Math.max(maxY, vec.y);
            maxZ = Math.max(maxZ, vec.z);
        }
        return new OrientatedBoundingBox(this, minX, minY, minZ, maxX, maxY, maxZ);
    }
    
    @SideOnly(Side.CLIENT)
    default void setupRenderingInternal(final Entity entity, final float partialTicks) {
        final double rotX = this.rotXLast() + (this.rotX() - this.rotXLast()) * partialTicks;
        final double rotY = this.rotYLast() + (this.rotY() - this.rotYLast()) * partialTicks;
        final double rotZ = this.rotZLast() + (this.rotZ() - this.rotZLast()) * partialTicks;
        final double offX = this.offXLast() + (this.offX() - this.offXLast()) * partialTicks;
        final double offY = this.offYLast() + (this.offY() - this.offYLast()) * partialTicks;
        final double offZ = this.offZLast() + (this.offZ() - this.offZLast()) * partialTicks;
        final Vector3d rotationCenter = this.center();
        GlStateManager.func_179137_b(offX, offY, offZ);
        GlStateManager.func_179137_b(rotationCenter.x, rotationCenter.y, rotationCenter.z);
        GL11.glRotated(rotX, 1.0, 0.0, 0.0);
        GL11.glRotated(rotY, 0.0, 1.0, 0.0);
        GL11.glRotated(rotZ, 0.0, 0.0, 1.0);
        GlStateManager.func_179137_b(-rotationCenter.x, -rotationCenter.y, -rotationCenter.z);
    }
    
    @SideOnly(Side.CLIENT)
    default void setupRendering(final Entity entity, final float partialTicks) {
        GlStateManager.func_179137_b(-TileEntityRendererDispatcher.field_147554_b, -TileEntityRendererDispatcher.field_147555_c, -TileEntityRendererDispatcher.field_147552_d);
        this.setupRenderingInternal(entity, partialTicks);
    }
    
    default boolean hasChanged() {
        return this.offXLast() != this.offX() || this.offYLast() != this.offY() || this.offZLast() != this.offZ() || this.rotXLast() != this.rotX() || this.rotYLast() != this.rotY() || this.rotZLast() != this.rotZ();
    }
}
