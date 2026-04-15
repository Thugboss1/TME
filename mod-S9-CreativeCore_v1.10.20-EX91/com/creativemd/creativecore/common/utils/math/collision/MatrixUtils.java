// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.collision;

import javax.vecmath.Matrix4d;
import javax.vecmath.Matrix3d;

public class MatrixUtils
{
    public static Matrix3d createIdentityMatrix() {
        final Matrix3d matrix = new Matrix3d();
        matrix.setIdentity();
        return matrix;
    }
    
    public static Matrix3d createRotationMatrix(final double rotX, final double rotY, final double rotZ) {
        final Matrix3d matrix = createRotationMatrixX(rotX);
        matrix.mul(createRotationMatrixY(rotY));
        matrix.mul(createRotationMatrixZ(rotZ));
        return matrix;
    }
    
    public static void mul(final Matrix4d matrix, final Matrix3d matrix2) {
        final double m00 = matrix.m00 * matrix2.m00 + matrix.m01 * matrix2.m10 + matrix.m02 * matrix2.m20;
        final double m2 = matrix.m00 * matrix2.m01 + matrix.m01 * matrix2.m11 + matrix.m02 * matrix2.m21;
        final double m3 = matrix.m00 * matrix2.m02 + matrix.m01 * matrix2.m12 + matrix.m02 * matrix2.m22;
        final double m4 = matrix.m10 * matrix2.m00 + matrix.m11 * matrix2.m10 + matrix.m12 * matrix2.m20;
        final double m5 = matrix.m10 * matrix2.m01 + matrix.m11 * matrix2.m11 + matrix.m12 * matrix2.m21;
        final double m6 = matrix.m10 * matrix2.m02 + matrix.m11 * matrix2.m12 + matrix.m12 * matrix2.m22;
        final double m7 = matrix.m20 * matrix2.m00 + matrix.m21 * matrix2.m10 + matrix.m22 * matrix2.m20;
        final double m8 = matrix.m20 * matrix2.m01 + matrix.m21 * matrix2.m11 + matrix.m22 * matrix2.m21;
        final double m9 = matrix.m20 * matrix2.m02 + matrix.m21 * matrix2.m12 + matrix.m22 * matrix2.m22;
        matrix.m00 = m00;
        matrix.m01 = m2;
        matrix.m02 = m3;
        matrix.m10 = m4;
        matrix.m11 = m5;
        matrix.m12 = m6;
        matrix.m20 = m7;
        matrix.m21 = m8;
        matrix.m22 = m9;
    }
    
    public static Matrix4d createRotationMatrixAndTranslationRadians(final double x, final double y, final double z, final double rotX, final double rotY, final double rotZ) {
        final Matrix4d matrix = new Matrix4d();
        if (rotX != 0.0) {
            matrix.rotX(rotX);
        }
        else {
            matrix.setIdentity();
        }
        if (rotY != 0.0) {
            mul(matrix, createRotationMatrixYRadians(rotY));
        }
        if (rotZ != 0.0) {
            mul(matrix, createRotationMatrixZRadians(rotZ));
        }
        matrix.m03 = x;
        matrix.m13 = y;
        matrix.m23 = z;
        return matrix;
    }
    
    public static Matrix4d createRotationMatrixAndTranslation(final double x, final double y, final double z, final double rotX, final double rotY, final double rotZ) {
        final Matrix4d matrix = new Matrix4d();
        if (rotX != 0.0) {
            matrix.rotX(Math.toRadians(rotX));
        }
        else {
            matrix.setIdentity();
        }
        if (rotY != 0.0) {
            mul(matrix, createRotationMatrixY(rotY));
        }
        if (rotZ != 0.0) {
            mul(matrix, createRotationMatrixZ(rotZ));
        }
        matrix.m03 = x;
        matrix.m13 = y;
        matrix.m23 = z;
        return matrix;
    }
    
    public static Matrix3d createRotationMatrixX(final double angle) {
        final Matrix3d matrix = new Matrix3d();
        matrix.rotX(Math.toRadians(angle));
        return matrix;
    }
    
    private static Matrix3d createRotationMatrixXRadians(final double radians) {
        final Matrix3d matrix = new Matrix3d();
        matrix.rotX(radians);
        return matrix;
    }
    
    public static Matrix3d createRotationMatrixY(final double angle) {
        final Matrix3d matrix = new Matrix3d();
        matrix.rotY(Math.toRadians(angle));
        return matrix;
    }
    
    private static Matrix3d createRotationMatrixYRadians(final double radians) {
        final Matrix3d matrix = new Matrix3d();
        matrix.rotY(radians);
        return matrix;
    }
    
    public static Matrix3d createRotationMatrixZ(final double angle) {
        final Matrix3d matrix = new Matrix3d();
        matrix.rotZ(Math.toRadians(angle));
        return matrix;
    }
    
    private static Matrix3d createRotationMatrixZRadians(final double radians) {
        final Matrix3d matrix = new Matrix3d();
        matrix.rotZ(radians);
        return matrix;
    }
}
