// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.vec;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import javax.vecmath.Matrix4d;
import javax.vecmath.Matrix4f;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import codechicken.lib.util.Copyable;

public class Matrix4 extends Transformation implements Copyable<Matrix4>
{
    private static FloatBuffer glBuf;
    public double m00;
    public double m01;
    public double m02;
    public double m03;
    public double m10;
    public double m11;
    public double m12;
    public double m13;
    public double m20;
    public double m21;
    public double m22;
    public double m23;
    public double m30;
    public double m31;
    public double m32;
    public double m33;
    
    public Matrix4() {
        this.setIdentity();
    }
    
    public Matrix4(final double d00, final double d01, final double d02, final double d03, final double d10, final double d11, final double d12, final double d13, final double d20, final double d21, final double d22, final double d23, final double d30, final double d31, final double d32, final double d33) {
        this.m00 = d00;
        this.m01 = d01;
        this.m02 = d02;
        this.m03 = d03;
        this.m10 = d10;
        this.m11 = d11;
        this.m12 = d12;
        this.m13 = d13;
        this.m20 = d20;
        this.m21 = d21;
        this.m22 = d22;
        this.m23 = d23;
        this.m30 = d30;
        this.m31 = d31;
        this.m32 = d32;
        this.m33 = d33;
    }
    
    public Matrix4(final Matrix4 mat) {
        this.set(mat);
    }
    
    public Matrix4(final float[] matrix) {
        this.set(matrix);
    }
    
    public Matrix4(final double[] matrix) {
        this.set(matrix);
    }
    
    public Matrix4(final FloatBuffer buffer) {
        this.set(buffer);
    }
    
    public Matrix4(final DoubleBuffer buffer) {
        this.set(buffer);
    }
    
    public Matrix4(final Matrix4f mat) {
        this.set(mat);
    }
    
    public Matrix4(final Matrix4d mat) {
        this.set(mat);
    }
    
    public Matrix4 setIdentity() {
        final double n = 1.0;
        this.m33 = n;
        this.m22 = n;
        this.m11 = n;
        this.m00 = n;
        final double n2 = 0.0;
        this.m32 = n2;
        this.m31 = n2;
        this.m30 = n2;
        this.m23 = n2;
        this.m21 = n2;
        this.m20 = n2;
        this.m13 = n2;
        this.m12 = n2;
        this.m10 = n2;
        this.m03 = n2;
        this.m02 = n2;
        this.m01 = n2;
        return this;
    }
    
    public Matrix4 translate(final Vector3 vec) {
        return this.translate(vec.x, vec.y, vec.z);
    }
    
    public Matrix4 translate(final double x, final double y, final double z) {
        this.m03 += this.m00 * x + this.m01 * y + this.m02 * z;
        this.m13 += this.m10 * x + this.m11 * y + this.m12 * z;
        this.m23 += this.m20 * x + this.m21 * y + this.m22 * z;
        this.m33 += this.m30 * x + this.m31 * y + this.m32 * z;
        return this;
    }
    
    public Matrix4 scale(final Vector3 vec) {
        return this.scale(vec.x, vec.y, vec.z);
    }
    
    public Matrix4 scale(final double scale) {
        return this.scale(scale, scale, scale);
    }
    
    public Matrix4 scale(final double x, final double y, final double z) {
        this.m00 *= x;
        this.m10 *= x;
        this.m20 *= x;
        this.m30 *= x;
        this.m01 *= y;
        this.m11 *= y;
        this.m21 *= y;
        this.m31 *= y;
        this.m02 *= z;
        this.m12 *= z;
        this.m22 *= z;
        this.m32 *= z;
        return this;
    }
    
    public Matrix4 transpose() {
        final double n00 = this.m00;
        final double n2 = this.m01;
        final double n3 = this.m02;
        final double n4 = this.m03;
        final double n5 = this.m10;
        final double n6 = this.m11;
        final double n7 = this.m12;
        final double n8 = this.m13;
        final double n9 = this.m20;
        final double n10 = this.m21;
        final double n11 = this.m22;
        final double n12 = this.m23;
        final double n13 = this.m30;
        final double n14 = this.m31;
        final double n15 = this.m32;
        final double n16 = this.m33;
        this.m00 = n00;
        this.m01 = n5;
        this.m02 = n9;
        this.m03 = n13;
        this.m10 = n2;
        this.m11 = n6;
        this.m12 = n10;
        this.m13 = n14;
        this.m20 = n3;
        this.m21 = n7;
        this.m22 = n11;
        this.m23 = n15;
        this.m30 = n4;
        this.m31 = n8;
        this.m32 = n12;
        this.m33 = n16;
        return this;
    }
    
    public Matrix4 rotate(final double angle, final Vector3 axis) {
        final double c = Math.cos(angle);
        final double s = Math.sin(angle);
        final double mc = 1.0 - c;
        final double xy = axis.x * axis.y;
        final double yz = axis.y * axis.z;
        final double xz = axis.x * axis.z;
        final double xs = axis.x * s;
        final double ys = axis.y * s;
        final double zs = axis.z * s;
        final double f00 = axis.x * axis.x * mc + c;
        final double f2 = xy * mc + zs;
        final double f3 = xz * mc - ys;
        final double f4 = xy * mc - zs;
        final double f5 = axis.y * axis.y * mc + c;
        final double f6 = yz * mc + xs;
        final double f7 = xz * mc + ys;
        final double f8 = yz * mc - xs;
        final double f9 = axis.z * axis.z * mc + c;
        final double t00 = this.m00 * f00 + this.m01 * f2 + this.m02 * f3;
        final double t2 = this.m10 * f00 + this.m11 * f2 + this.m12 * f3;
        final double t3 = this.m20 * f00 + this.m21 * f2 + this.m22 * f3;
        final double t4 = this.m30 * f00 + this.m31 * f2 + this.m32 * f3;
        final double t5 = this.m00 * f4 + this.m01 * f5 + this.m02 * f6;
        final double t6 = this.m10 * f4 + this.m11 * f5 + this.m12 * f6;
        final double t7 = this.m20 * f4 + this.m21 * f5 + this.m22 * f6;
        final double t8 = this.m30 * f4 + this.m31 * f5 + this.m32 * f6;
        this.m02 = this.m00 * f7 + this.m01 * f8 + this.m02 * f9;
        this.m12 = this.m10 * f7 + this.m11 * f8 + this.m12 * f9;
        this.m22 = this.m20 * f7 + this.m21 * f8 + this.m22 * f9;
        this.m32 = this.m30 * f7 + this.m31 * f8 + this.m32 * f9;
        this.m00 = t00;
        this.m10 = t2;
        this.m20 = t3;
        this.m30 = t4;
        this.m01 = t5;
        this.m11 = t6;
        this.m21 = t7;
        this.m31 = t8;
        return this;
    }
    
    public Matrix4 rotate(final Rotation rotation) {
        rotation.apply(this);
        return this;
    }
    
    public Matrix4 leftMultiply(final Matrix4 mat) {
        final double n00 = this.m00 * mat.m00 + this.m10 * mat.m01 + this.m20 * mat.m02 + this.m30 * mat.m03;
        final double n2 = this.m01 * mat.m00 + this.m11 * mat.m01 + this.m21 * mat.m02 + this.m31 * mat.m03;
        final double n3 = this.m02 * mat.m00 + this.m12 * mat.m01 + this.m22 * mat.m02 + this.m32 * mat.m03;
        final double n4 = this.m03 * mat.m00 + this.m13 * mat.m01 + this.m23 * mat.m02 + this.m33 * mat.m03;
        final double n5 = this.m00 * mat.m10 + this.m10 * mat.m11 + this.m20 * mat.m12 + this.m30 * mat.m13;
        final double n6 = this.m01 * mat.m10 + this.m11 * mat.m11 + this.m21 * mat.m12 + this.m31 * mat.m13;
        final double n7 = this.m02 * mat.m10 + this.m12 * mat.m11 + this.m22 * mat.m12 + this.m32 * mat.m13;
        final double n8 = this.m03 * mat.m10 + this.m13 * mat.m11 + this.m23 * mat.m12 + this.m33 * mat.m13;
        final double n9 = this.m00 * mat.m20 + this.m10 * mat.m21 + this.m20 * mat.m22 + this.m30 * mat.m23;
        final double n10 = this.m01 * mat.m20 + this.m11 * mat.m21 + this.m21 * mat.m22 + this.m31 * mat.m23;
        final double n11 = this.m02 * mat.m20 + this.m12 * mat.m21 + this.m22 * mat.m22 + this.m32 * mat.m23;
        final double n12 = this.m03 * mat.m20 + this.m13 * mat.m21 + this.m23 * mat.m22 + this.m33 * mat.m23;
        final double n13 = this.m00 * mat.m30 + this.m10 * mat.m31 + this.m20 * mat.m32 + this.m30 * mat.m33;
        final double n14 = this.m01 * mat.m30 + this.m11 * mat.m31 + this.m21 * mat.m32 + this.m31 * mat.m33;
        final double n15 = this.m02 * mat.m30 + this.m12 * mat.m31 + this.m22 * mat.m32 + this.m32 * mat.m33;
        final double n16 = this.m03 * mat.m30 + this.m13 * mat.m31 + this.m23 * mat.m32 + this.m33 * mat.m33;
        this.m00 = n00;
        this.m01 = n2;
        this.m02 = n3;
        this.m03 = n4;
        this.m10 = n5;
        this.m11 = n6;
        this.m12 = n7;
        this.m13 = n8;
        this.m20 = n9;
        this.m21 = n10;
        this.m22 = n11;
        this.m23 = n12;
        this.m30 = n13;
        this.m31 = n14;
        this.m32 = n15;
        this.m33 = n16;
        return this;
    }
    
    public Matrix4 multiply(final Matrix4 mat) {
        final double n00 = this.m00 * mat.m00 + this.m01 * mat.m10 + this.m02 * mat.m20 + this.m03 * mat.m30;
        final double n2 = this.m00 * mat.m01 + this.m01 * mat.m11 + this.m02 * mat.m21 + this.m03 * mat.m31;
        final double n3 = this.m00 * mat.m02 + this.m01 * mat.m12 + this.m02 * mat.m22 + this.m03 * mat.m32;
        final double n4 = this.m00 * mat.m03 + this.m01 * mat.m13 + this.m02 * mat.m23 + this.m03 * mat.m33;
        final double n5 = this.m10 * mat.m00 + this.m11 * mat.m10 + this.m12 * mat.m20 + this.m13 * mat.m30;
        final double n6 = this.m10 * mat.m01 + this.m11 * mat.m11 + this.m12 * mat.m21 + this.m13 * mat.m31;
        final double n7 = this.m10 * mat.m02 + this.m11 * mat.m12 + this.m12 * mat.m22 + this.m13 * mat.m32;
        final double n8 = this.m10 * mat.m03 + this.m11 * mat.m13 + this.m12 * mat.m23 + this.m13 * mat.m33;
        final double n9 = this.m20 * mat.m00 + this.m21 * mat.m10 + this.m22 * mat.m20 + this.m23 * mat.m30;
        final double n10 = this.m20 * mat.m01 + this.m21 * mat.m11 + this.m22 * mat.m21 + this.m23 * mat.m31;
        final double n11 = this.m20 * mat.m02 + this.m21 * mat.m12 + this.m22 * mat.m22 + this.m23 * mat.m32;
        final double n12 = this.m20 * mat.m03 + this.m21 * mat.m13 + this.m22 * mat.m23 + this.m23 * mat.m33;
        final double n13 = this.m30 * mat.m00 + this.m31 * mat.m10 + this.m32 * mat.m20 + this.m33 * mat.m30;
        final double n14 = this.m30 * mat.m01 + this.m31 * mat.m11 + this.m32 * mat.m21 + this.m33 * mat.m31;
        final double n15 = this.m30 * mat.m02 + this.m31 * mat.m12 + this.m32 * mat.m22 + this.m33 * mat.m32;
        final double n16 = this.m30 * mat.m03 + this.m31 * mat.m13 + this.m32 * mat.m23 + this.m33 * mat.m33;
        this.m00 = n00;
        this.m01 = n2;
        this.m02 = n3;
        this.m03 = n4;
        this.m10 = n5;
        this.m11 = n6;
        this.m12 = n7;
        this.m13 = n8;
        this.m20 = n9;
        this.m21 = n10;
        this.m22 = n11;
        this.m23 = n12;
        this.m30 = n13;
        this.m31 = n14;
        this.m32 = n15;
        this.m33 = n16;
        return this;
    }
    
    private void mult3x3(final Vector3 vec) {
        final double x = this.m00 * vec.x + this.m01 * vec.y + this.m02 * vec.z;
        final double y = this.m10 * vec.x + this.m11 * vec.y + this.m12 * vec.z;
        final double z = this.m20 * vec.x + this.m21 * vec.y + this.m22 * vec.z;
        vec.x = x;
        vec.y = y;
        vec.z = z;
    }
    
    public Matrix4 set(final Matrix4 mat) {
        this.m00 = mat.m00;
        this.m01 = mat.m01;
        this.m02 = mat.m02;
        this.m03 = mat.m03;
        this.m10 = mat.m10;
        this.m11 = mat.m11;
        this.m12 = mat.m12;
        this.m13 = mat.m13;
        this.m20 = mat.m20;
        this.m21 = mat.m21;
        this.m22 = mat.m22;
        this.m23 = mat.m23;
        this.m30 = mat.m30;
        this.m31 = mat.m31;
        this.m32 = mat.m32;
        this.m33 = mat.m33;
        return this;
    }
    
    public Matrix4 set(final float[] matrix) {
        this.m00 = matrix[0];
        this.m01 = matrix[1];
        this.m02 = matrix[2];
        this.m03 = matrix[3];
        this.m10 = matrix[4];
        this.m11 = matrix[5];
        this.m12 = matrix[6];
        this.m13 = matrix[7];
        this.m20 = matrix[8];
        this.m21 = matrix[9];
        this.m22 = matrix[10];
        this.m23 = matrix[11];
        this.m30 = matrix[12];
        this.m31 = matrix[13];
        this.m32 = matrix[14];
        this.m33 = matrix[15];
        return this;
    }
    
    public Matrix4 set(final double[] matrix) {
        this.m00 = matrix[0];
        this.m01 = matrix[1];
        this.m02 = matrix[2];
        this.m03 = matrix[3];
        this.m10 = matrix[4];
        this.m11 = matrix[5];
        this.m12 = matrix[6];
        this.m13 = matrix[7];
        this.m20 = matrix[8];
        this.m21 = matrix[9];
        this.m22 = matrix[10];
        this.m23 = matrix[11];
        this.m30 = matrix[12];
        this.m31 = matrix[13];
        this.m32 = matrix[14];
        this.m33 = matrix[15];
        return this;
    }
    
    public Matrix4 set(final FloatBuffer buffer) {
        this.m00 = buffer.get();
        this.m01 = buffer.get();
        this.m02 = buffer.get();
        this.m03 = buffer.get();
        this.m10 = buffer.get();
        this.m11 = buffer.get();
        this.m12 = buffer.get();
        this.m13 = buffer.get();
        this.m20 = buffer.get();
        this.m21 = buffer.get();
        this.m22 = buffer.get();
        this.m23 = buffer.get();
        this.m30 = buffer.get();
        this.m31 = buffer.get();
        this.m32 = buffer.get();
        this.m33 = buffer.get();
        return this;
    }
    
    public Matrix4 set(final DoubleBuffer buffer) {
        this.m00 = buffer.get();
        this.m01 = buffer.get();
        this.m02 = buffer.get();
        this.m03 = buffer.get();
        this.m10 = buffer.get();
        this.m11 = buffer.get();
        this.m12 = buffer.get();
        this.m13 = buffer.get();
        this.m20 = buffer.get();
        this.m21 = buffer.get();
        this.m22 = buffer.get();
        this.m23 = buffer.get();
        this.m30 = buffer.get();
        this.m31 = buffer.get();
        this.m32 = buffer.get();
        this.m33 = buffer.get();
        return this;
    }
    
    public Matrix4 set(final Matrix4f mat) {
        this.m00 = mat.m00;
        this.m01 = mat.m01;
        this.m02 = mat.m02;
        this.m03 = mat.m03;
        this.m10 = mat.m10;
        this.m11 = mat.m11;
        this.m12 = mat.m12;
        this.m13 = mat.m13;
        this.m20 = mat.m20;
        this.m21 = mat.m21;
        this.m22 = mat.m22;
        this.m23 = mat.m23;
        this.m30 = mat.m30;
        this.m31 = mat.m31;
        this.m32 = mat.m32;
        this.m33 = mat.m33;
        return this;
    }
    
    public Matrix4 set(final Matrix4d mat) {
        this.m00 = mat.m00;
        this.m01 = mat.m01;
        this.m02 = mat.m02;
        this.m03 = mat.m03;
        this.m10 = mat.m10;
        this.m11 = mat.m11;
        this.m12 = mat.m12;
        this.m13 = mat.m13;
        this.m20 = mat.m20;
        this.m21 = mat.m21;
        this.m22 = mat.m22;
        this.m23 = mat.m23;
        this.m30 = mat.m30;
        this.m31 = mat.m31;
        this.m32 = mat.m32;
        this.m33 = mat.m33;
        return this;
    }
    
    @Override
    public Matrix4 copy() {
        return new Matrix4(this);
    }
    
    public float[] toArrayF() {
        final float[] matrix = { (float)this.m00, (float)this.m01, (float)this.m02, (float)this.m03, (float)this.m10, (float)this.m11, (float)this.m12, (float)this.m13, (float)this.m20, (float)this.m21, (float)this.m22, (float)this.m23, (float)this.m30, (float)this.m31, (float)this.m32, (float)this.m33 };
        return matrix;
    }
    
    public double[] toArrayD() {
        final double[] matrix = { this.m00, this.m01, this.m02, this.m03, this.m10, this.m11, this.m12, this.m13, this.m20, this.m21, this.m22, this.m23, this.m30, this.m31, this.m32, this.m33 };
        return matrix;
    }
    
    public FloatBuffer toFloatBuffer() {
        final FloatBuffer buff = ByteBuffer.allocateDirect(128).order(ByteOrder.nativeOrder()).asFloatBuffer();
        buff.put((float)this.m00).put((float)this.m10).put((float)this.m20).put((float)this.m30);
        buff.put((float)this.m01).put((float)this.m11).put((float)this.m21).put((float)this.m31);
        buff.put((float)this.m02).put((float)this.m12).put((float)this.m22).put((float)this.m32);
        buff.put((float)this.m03).put((float)this.m13).put((float)this.m23).put((float)this.m33);
        buff.flip();
        return buff;
    }
    
    public DoubleBuffer toDoubleBuffer() {
        final DoubleBuffer buff = ByteBuffer.allocateDirect(128).order(ByteOrder.nativeOrder()).asDoubleBuffer();
        buff.put(this.m00).put(this.m10).put(this.m20).put(this.m30);
        buff.put(this.m01).put(this.m11).put(this.m21).put(this.m31);
        buff.put(this.m02).put(this.m12).put(this.m22).put(this.m32);
        buff.put(this.m03).put(this.m13).put(this.m23).put(this.m33);
        buff.flip();
        return buff;
    }
    
    public Matrix4f toMatrix4f() {
        return new Matrix4f(this.toArrayF());
    }
    
    public Matrix4d toMatrix4d() {
        return new Matrix4d(this.toArrayD());
    }
    
    @Override
    public void apply(final Matrix4 mat) {
        mat.multiply(this);
    }
    
    @Override
    public void apply(final Vector3 vec) {
        this.mult3x3(vec);
        vec.add(this.m03, this.m13, this.m23);
    }
    
    @Override
    public void applyN(final Vector3 vec) {
        this.mult3x3(vec);
        vec.normalize();
    }
    
    public Matrix4 apply(final Transformation t) {
        t.apply(this);
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void glApply() {
        Matrix4.glBuf.put((float)this.m00).put((float)this.m10).put((float)this.m20).put((float)this.m30).put((float)this.m01).put((float)this.m11).put((float)this.m21).put((float)this.m31).put((float)this.m02).put((float)this.m12).put((float)this.m22).put((float)this.m32).put((float)this.m03).put((float)this.m13).put((float)this.m23).put((float)this.m33);
        Matrix4.glBuf.flip();
        GlStateManager.func_179110_a(Matrix4.glBuf);
    }
    
    @Override
    public Transformation inverse() {
        throw new IrreversibleTransformationException(this);
    }
    
    @Override
    public int hashCode() {
        long bits = 1L;
        bits = 31L * bits + Double.doubleToLongBits(this.m00);
        bits = 31L * bits + Double.doubleToLongBits(this.m01);
        bits = 31L * bits + Double.doubleToLongBits(this.m02);
        bits = 31L * bits + Double.doubleToLongBits(this.m03);
        bits = 31L * bits + Double.doubleToLongBits(this.m10);
        bits = 31L * bits + Double.doubleToLongBits(this.m11);
        bits = 31L * bits + Double.doubleToLongBits(this.m12);
        bits = 31L * bits + Double.doubleToLongBits(this.m13);
        bits = 31L * bits + Double.doubleToLongBits(this.m20);
        bits = 31L * bits + Double.doubleToLongBits(this.m21);
        bits = 31L * bits + Double.doubleToLongBits(this.m22);
        bits = 31L * bits + Double.doubleToLongBits(this.m23);
        bits = 31L * bits + Double.doubleToLongBits(this.m30);
        bits = 31L * bits + Double.doubleToLongBits(this.m31);
        bits = 31L * bits + Double.doubleToLongBits(this.m32);
        bits = 31L * bits + Double.doubleToLongBits(this.m33);
        return (int)(bits ^ bits >> 32);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof Matrix4) {
            final Matrix4 other = (Matrix4)obj;
            return this.m00 == other.m00 && this.m01 == other.m01 && this.m02 == other.m02 && this.m03 == other.m03 && this.m10 == other.m10 && this.m11 == other.m11 && this.m12 == other.m12 && this.m13 == other.m13 && this.m20 == other.m20 && this.m21 == other.m21 && this.m22 == other.m22 && this.m23 == other.m23 && this.m30 == other.m30 && this.m31 == other.m31 && this.m32 == other.m32 && this.m33 == other.m33;
        }
        return false;
    }
    
    @Override
    public String toString() {
        final MathContext cont = new MathContext(4, RoundingMode.HALF_UP);
        return "[" + new BigDecimal(this.m00, cont) + "," + new BigDecimal(this.m01, cont) + "," + new BigDecimal(this.m02, cont) + "," + new BigDecimal(this.m03, cont) + "]\n[" + new BigDecimal(this.m10, cont) + "," + new BigDecimal(this.m11, cont) + "," + new BigDecimal(this.m12, cont) + "," + new BigDecimal(this.m13, cont) + "]\n[" + new BigDecimal(this.m20, cont) + "," + new BigDecimal(this.m21, cont) + "," + new BigDecimal(this.m22, cont) + "," + new BigDecimal(this.m23, cont) + "]\n[" + new BigDecimal(this.m30, cont) + "," + new BigDecimal(this.m31, cont) + "," + new BigDecimal(this.m32, cont) + "," + new BigDecimal(this.m33, cont) + "]";
    }
    
    static {
        Matrix4.glBuf = ByteBuffer.allocateDirect(128).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }
}
