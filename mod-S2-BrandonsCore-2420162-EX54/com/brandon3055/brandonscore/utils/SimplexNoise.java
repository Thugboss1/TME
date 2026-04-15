// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

public class SimplexNoise
{
    private static final double SQRT3;
    private static final double SQRT5;
    private static final double F2;
    private static final double G2;
    private static final double G22;
    private static final double F3 = 0.3333333333333333;
    private static final double G3 = 0.16666666666666666;
    private static final double F4;
    private static final double G4;
    private static final double G42;
    private static final double G43;
    private static final double G44;
    private static final int[][] grad3;
    private static final int[][] grad4;
    private static final int[] p;
    private static int[] perm;
    private static final int[][] simplex;
    
    private static double dot(final int[] g, final double x, final double y) {
        return g[0] * x + g[1] * y;
    }
    
    private static double dot(final int[] g, final double x, final double y, final double z) {
        return g[0] * x + g[1] * y + g[2] * z;
    }
    
    private static double dot(final int[] g, final double x, final double y, final double z, final double w) {
        return g[0] * x + g[1] * y + g[2] * z + g[3] * w;
    }
    
    private static final int fastfloor(final double x) {
        return (x >= 0.0) ? ((int)x) : ((int)x - 1);
    }
    
    public static double noise(final double x, final double y) {
        double n0 = 0.0;
        double n2 = 0.0;
        double n3 = 0.0;
        final double s = (x + y) * SimplexNoise.F2;
        final int i = fastfloor(x + s);
        final int j = fastfloor(y + s);
        final double t = (i + j) * SimplexNoise.G2;
        final double x2 = x - (i - t);
        final double y2 = y - (j - t);
        int i2;
        int j2;
        if (x2 > y2) {
            i2 = 1;
            j2 = 0;
        }
        else {
            i2 = 0;
            j2 = 1;
        }
        final double x3 = x2 - i2 + SimplexNoise.G2;
        final double y3 = y2 - j2 + SimplexNoise.G2;
        final double x4 = x2 + SimplexNoise.G22;
        final double y4 = y2 + SimplexNoise.G22;
        final int ii = i & 0xFF;
        final int jj = j & 0xFF;
        double t2 = 0.5 - x2 * x2 - y2 * y2;
        if (t2 > 0.0) {
            t2 *= t2;
            final int gi0 = SimplexNoise.perm[ii + SimplexNoise.perm[jj]] % 12;
            n0 = t2 * t2 * dot(SimplexNoise.grad3[gi0], x2, y2);
        }
        double t3 = 0.5 - x3 * x3 - y3 * y3;
        if (t3 > 0.0) {
            t3 *= t3;
            final int gi2 = SimplexNoise.perm[ii + i2 + SimplexNoise.perm[jj + j2]] % 12;
            n2 = t3 * t3 * dot(SimplexNoise.grad3[gi2], x3, y3);
        }
        double t4 = 0.5 - x4 * x4 - y4 * y4;
        if (t4 > 0.0) {
            t4 *= t4;
            final int gi3 = SimplexNoise.perm[ii + 1 + SimplexNoise.perm[jj + 1]] % 12;
            n3 = t4 * t4 * dot(SimplexNoise.grad3[gi3], x4, y4);
        }
        return 70.0 * (n0 + n2 + n3);
    }
    
    public static double noise(final double x, final double y, final double z) {
        double n0 = 0.0;
        double n2 = 0.0;
        double n3 = 0.0;
        double n4 = 0.0;
        final double s = (x + y + z) * 0.3333333333333333;
        final int i = fastfloor(x + s);
        final int j = fastfloor(y + s);
        final int k = fastfloor(z + s);
        final double t = (i + j + k) * 0.16666666666666666;
        final double x2 = x - (i - t);
        final double y2 = y - (j - t);
        final double z2 = z - (k - t);
        int i2;
        int j2;
        int k2;
        int i3;
        int j3;
        int k3;
        if (x2 >= y2) {
            if (y2 >= z2) {
                i2 = 1;
                j2 = 0;
                k2 = 0;
                i3 = 1;
                j3 = 1;
                k3 = 0;
            }
            else if (x2 >= z2) {
                i2 = 1;
                j2 = 0;
                k2 = 0;
                i3 = 1;
                j3 = 0;
                k3 = 1;
            }
            else {
                i2 = 0;
                j2 = 0;
                k2 = 1;
                i3 = 1;
                j3 = 0;
                k3 = 1;
            }
        }
        else if (y2 < z2) {
            i2 = 0;
            j2 = 0;
            k2 = 1;
            i3 = 0;
            j3 = 1;
            k3 = 1;
        }
        else if (x2 < z2) {
            i2 = 0;
            j2 = 1;
            k2 = 0;
            i3 = 0;
            j3 = 1;
            k3 = 1;
        }
        else {
            i2 = 0;
            j2 = 1;
            k2 = 0;
            i3 = 1;
            j3 = 1;
            k3 = 0;
        }
        final double x3 = x2 - i2 + 0.16666666666666666;
        final double y3 = y2 - j2 + 0.16666666666666666;
        final double z3 = z2 - k2 + 0.16666666666666666;
        final double x4 = x2 - i3 + 0.3333333333333333;
        final double y4 = y2 - j3 + 0.3333333333333333;
        final double z4 = z2 - k3 + 0.3333333333333333;
        final double x5 = x2 - 0.5;
        final double y5 = y2 - 0.5;
        final double z5 = z2 - 0.5;
        final int ii = i & 0xFF;
        final int jj = j & 0xFF;
        final int kk = k & 0xFF;
        double t2 = 0.6 - x2 * x2 - y2 * y2 - z2 * z2;
        if (t2 > 0.0) {
            t2 *= t2;
            final int gi0 = SimplexNoise.perm[ii + SimplexNoise.perm[jj + SimplexNoise.perm[kk]]] % 12;
            n0 = t2 * t2 * dot(SimplexNoise.grad3[gi0], x2, y2, z2);
        }
        double t3 = 0.6 - x3 * x3 - y3 * y3 - z3 * z3;
        if (t3 > 0.0) {
            t3 *= t3;
            final int gi2 = SimplexNoise.perm[ii + i2 + SimplexNoise.perm[jj + j2 + SimplexNoise.perm[kk + k2]]] % 12;
            n2 = t3 * t3 * dot(SimplexNoise.grad3[gi2], x3, y3, z3);
        }
        double t4 = 0.6 - x4 * x4 - y4 * y4 - z4 * z4;
        if (t4 > 0.0) {
            t4 *= t4;
            final int gi3 = SimplexNoise.perm[ii + i3 + SimplexNoise.perm[jj + j3 + SimplexNoise.perm[kk + k3]]] % 12;
            n3 = t4 * t4 * dot(SimplexNoise.grad3[gi3], x4, y4, z4);
        }
        double t5 = 0.6 - x5 * x5 - y5 * y5 - z5 * z5;
        if (t5 > 0.0) {
            t5 *= t5;
            final int gi4 = SimplexNoise.perm[ii + 1 + SimplexNoise.perm[jj + 1 + SimplexNoise.perm[kk + 1]]] % 12;
            n4 = t5 * t5 * dot(SimplexNoise.grad3[gi4], x5, y5, z5);
        }
        return 32.0 * (n0 + n2 + n3 + n4);
    }
    
    public static double noise(final double x, final double y, final double z, final double w) {
        double n0 = 0.0;
        double n2 = 0.0;
        double n3 = 0.0;
        double n4 = 0.0;
        double n5 = 0.0;
        final double s = (x + y + z + w) * SimplexNoise.F4;
        final int i = fastfloor(x + s);
        final int j = fastfloor(y + s);
        final int k = fastfloor(z + s);
        final int l = fastfloor(w + s);
        final double t = (i + j + k + l) * SimplexNoise.G4;
        final double x2 = x - (i - t);
        final double y2 = y - (j - t);
        final double z2 = z - (k - t);
        final double w2 = w - (l - t);
        int c = 0;
        if (x2 > y2) {
            c = 32;
        }
        if (x2 > z2) {
            c |= 0x10;
        }
        if (y2 > z2) {
            c |= 0x8;
        }
        if (x2 > w2) {
            c |= 0x4;
        }
        if (y2 > w2) {
            c |= 0x2;
        }
        if (z2 > w2) {
            c |= 0x1;
        }
        final int[] sc = SimplexNoise.simplex[c];
        final int i2 = (sc[0] >= 3) ? 1 : 0;
        final int j2 = (sc[1] >= 3) ? 1 : 0;
        final int k2 = (sc[2] >= 3) ? 1 : 0;
        final int l2 = (sc[3] >= 3) ? 1 : 0;
        final int i3 = (sc[0] >= 2) ? 1 : 0;
        final int j3 = (sc[1] >= 2) ? 1 : 0;
        final int k3 = (sc[2] >= 2) ? 1 : 0;
        final int l3 = (sc[3] >= 2) ? 1 : 0;
        final int i4 = (sc[0] >= 1) ? 1 : 0;
        final int j4 = (sc[1] >= 1) ? 1 : 0;
        final int k4 = (sc[2] >= 1) ? 1 : 0;
        final int l4 = (sc[3] >= 1) ? 1 : 0;
        final double x3 = x2 - i2 + SimplexNoise.G4;
        final double y3 = y2 - j2 + SimplexNoise.G4;
        final double z3 = z2 - k2 + SimplexNoise.G4;
        final double w3 = w2 - l2 + SimplexNoise.G4;
        final double x4 = x2 - i3 + SimplexNoise.G42;
        final double y4 = y2 - j3 + SimplexNoise.G42;
        final double z4 = z2 - k3 + SimplexNoise.G42;
        final double w4 = w2 - l3 + SimplexNoise.G42;
        final double x5 = x2 - i4 + SimplexNoise.G43;
        final double y5 = y2 - j4 + SimplexNoise.G43;
        final double z5 = z2 - k4 + SimplexNoise.G43;
        final double w5 = w2 - l4 + SimplexNoise.G43;
        final double x6 = x2 + SimplexNoise.G44;
        final double y6 = y2 + SimplexNoise.G44;
        final double z6 = z2 + SimplexNoise.G44;
        final double w6 = w2 + SimplexNoise.G44;
        final int ii = i & 0xFF;
        final int jj = j & 0xFF;
        final int kk = k & 0xFF;
        final int ll = l & 0xFF;
        double t2 = 0.6 - x2 * x2 - y2 * y2 - z2 * z2 - w2 * w2;
        if (t2 > 0.0) {
            t2 *= t2;
            final int gi0 = SimplexNoise.perm[ii + SimplexNoise.perm[jj + SimplexNoise.perm[kk + SimplexNoise.perm[ll]]]] % 32;
            n0 = t2 * t2 * dot(SimplexNoise.grad4[gi0], x2, y2, z2, w2);
        }
        double t3 = 0.6 - x3 * x3 - y3 * y3 - z3 * z3 - w3 * w3;
        if (t3 > 0.0) {
            t3 *= t3;
            final int gi2 = SimplexNoise.perm[ii + i2 + SimplexNoise.perm[jj + j2 + SimplexNoise.perm[kk + k2 + SimplexNoise.perm[ll + l2]]]] % 32;
            n2 = t3 * t3 * dot(SimplexNoise.grad4[gi2], x3, y3, z3, w3);
        }
        double t4 = 0.6 - x4 * x4 - y4 * y4 - z4 * z4 - w4 * w4;
        if (t4 > 0.0) {
            t4 *= t4;
            final int gi3 = SimplexNoise.perm[ii + i3 + SimplexNoise.perm[jj + j3 + SimplexNoise.perm[kk + k3 + SimplexNoise.perm[ll + l3]]]] % 32;
            n3 = t4 * t4 * dot(SimplexNoise.grad4[gi3], x4, y4, z4, w4);
        }
        double t5 = 0.6 - x5 * x5 - y5 * y5 - z5 * z5 - w5 * w5;
        if (t5 > 0.0) {
            t5 *= t5;
            final int gi4 = SimplexNoise.perm[ii + i4 + SimplexNoise.perm[jj + j4 + SimplexNoise.perm[kk + k4 + SimplexNoise.perm[ll + l4]]]] % 32;
            n4 = t5 * t5 * dot(SimplexNoise.grad4[gi4], x5, y5, z5, w5);
        }
        double t6 = 0.6 - x6 * x6 - y6 * y6 - z6 * z6 - w6 * w6;
        if (t6 > 0.0) {
            t6 *= t6;
            final int gi5 = SimplexNoise.perm[ii + 1 + SimplexNoise.perm[jj + 1 + SimplexNoise.perm[kk + 1 + SimplexNoise.perm[ll + 1]]]] % 32;
            n5 = t6 * t6 * dot(SimplexNoise.grad4[gi5], x6, y6, z6, w6);
        }
        return 27.0 * (n0 + n2 + n3 + n4 + n5);
    }
    
    static {
        SQRT3 = Math.sqrt(3.0);
        SQRT5 = Math.sqrt(5.0);
        F2 = 0.5 * (SimplexNoise.SQRT3 - 1.0);
        G2 = (3.0 - SimplexNoise.SQRT3) / 6.0;
        G22 = SimplexNoise.G2 * 2.0 - 1.0;
        F4 = (SimplexNoise.SQRT5 - 1.0) / 4.0;
        G4 = (5.0 - SimplexNoise.SQRT5) / 20.0;
        G42 = SimplexNoise.G4 * 2.0;
        G43 = SimplexNoise.G4 * 3.0;
        G44 = SimplexNoise.G4 * 4.0 - 1.0;
        grad3 = new int[][] { { 1, 1, 0 }, { -1, 1, 0 }, { 1, -1, 0 }, { -1, -1, 0 }, { 1, 0, 1 }, { -1, 0, 1 }, { 1, 0, -1 }, { -1, 0, -1 }, { 0, 1, 1 }, { 0, -1, 1 }, { 0, 1, -1 }, { 0, -1, -1 } };
        grad4 = new int[][] { { 0, 1, 1, 1 }, { 0, 1, 1, -1 }, { 0, 1, -1, 1 }, { 0, 1, -1, -1 }, { 0, -1, 1, 1 }, { 0, -1, 1, -1 }, { 0, -1, -1, 1 }, { 0, -1, -1, -1 }, { 1, 0, 1, 1 }, { 1, 0, 1, -1 }, { 1, 0, -1, 1 }, { 1, 0, -1, -1 }, { -1, 0, 1, 1 }, { -1, 0, 1, -1 }, { -1, 0, -1, 1 }, { -1, 0, -1, -1 }, { 1, 1, 0, 1 }, { 1, 1, 0, -1 }, { 1, -1, 0, 1 }, { 1, -1, 0, -1 }, { -1, 1, 0, 1 }, { -1, 1, 0, -1 }, { -1, -1, 0, 1 }, { -1, -1, 0, -1 }, { 1, 1, 1, 0 }, { 1, 1, -1, 0 }, { 1, -1, 1, 0 }, { 1, -1, -1, 0 }, { -1, 1, 1, 0 }, { -1, 1, -1, 0 }, { -1, -1, 1, 0 }, { -1, -1, -1, 0 } };
        p = new int[] { 151, 160, 137, 91, 90, 15, 131, 13, 201, 95, 96, 53, 194, 233, 7, 225, 140, 36, 103, 30, 69, 142, 8, 99, 37, 240, 21, 10, 23, 190, 6, 148, 247, 120, 234, 75, 0, 26, 197, 62, 94, 252, 219, 203, 117, 35, 11, 32, 57, 177, 33, 88, 237, 149, 56, 87, 174, 20, 125, 136, 171, 168, 68, 175, 74, 165, 71, 134, 139, 48, 27, 166, 77, 146, 158, 231, 83, 111, 229, 122, 60, 211, 133, 230, 220, 105, 92, 41, 55, 46, 245, 40, 244, 102, 143, 54, 65, 25, 63, 161, 1, 216, 80, 73, 209, 76, 132, 187, 208, 89, 18, 169, 200, 196, 135, 130, 116, 188, 159, 86, 164, 100, 109, 198, 173, 186, 3, 64, 52, 217, 226, 250, 124, 123, 5, 202, 38, 147, 118, 126, 255, 82, 85, 212, 207, 206, 59, 227, 47, 16, 58, 17, 182, 189, 28, 42, 223, 183, 170, 213, 119, 248, 152, 2, 44, 154, 163, 70, 221, 153, 101, 155, 167, 43, 172, 9, 129, 22, 39, 253, 19, 98, 108, 110, 79, 113, 224, 232, 178, 185, 112, 104, 218, 246, 97, 228, 251, 34, 242, 193, 238, 210, 144, 12, 191, 179, 162, 241, 81, 51, 145, 235, 249, 14, 239, 107, 49, 192, 214, 31, 181, 199, 106, 157, 184, 84, 204, 176, 115, 121, 50, 45, 127, 4, 150, 254, 138, 236, 205, 93, 222, 114, 67, 29, 24, 72, 243, 141, 128, 195, 78, 66, 215, 61, 156, 180 };
        SimplexNoise.perm = new int[512];
        simplex = new int[][] { { 0, 1, 2, 3 }, { 0, 1, 3, 2 }, { 0, 0, 0, 0 }, { 0, 2, 3, 1 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 1, 2, 3, 0 }, { 0, 2, 1, 3 }, { 0, 0, 0, 0 }, { 0, 3, 1, 2 }, { 0, 3, 2, 1 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 1, 3, 2, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 1, 2, 0, 3 }, { 0, 0, 0, 0 }, { 1, 3, 0, 2 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 2, 3, 0, 1 }, { 2, 3, 1, 0 }, { 1, 0, 2, 3 }, { 1, 0, 3, 2 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 2, 0, 3, 1 }, { 0, 0, 0, 0 }, { 2, 1, 3, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 2, 0, 1, 3 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 3, 0, 1, 2 }, { 3, 0, 2, 1 }, { 0, 0, 0, 0 }, { 3, 1, 2, 0 }, { 2, 1, 0, 3 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 0, 0, 0, 0 }, { 3, 1, 0, 2 }, { 0, 0, 0, 0 }, { 3, 2, 0, 1 }, { 3, 2, 1, 0 } };
        for (int i = 0; i < 512; ++i) {
            SimplexNoise.perm[i] = SimplexNoise.p[i & 0xFF];
        }
    }
}
