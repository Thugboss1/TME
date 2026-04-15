// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

public final class SimplexNoise
{
    private static Grad[] grad2;
    private static short[] p;
    private static short[] perm;
    private static short[] permMod12;
    private static final double F2;
    private static final double G2;
    
    private SimplexNoise() {
    }
    
    private static int fastfloor(final double x) {
        final int xi = (int)x;
        return (x < xi) ? (xi - 1) : xi;
    }
    
    private static double dot(final Grad g, final double x, final double y) {
        return g.x * x + g.y * y;
    }
    
    public static double noise(final double xin, final double yin) {
        final double s = (xin + yin) * SimplexNoise.F2;
        final int i = fastfloor(xin + s);
        final int j = fastfloor(yin + s);
        final double t = (i + j) * SimplexNoise.G2;
        final double originX0 = i - t;
        final double originY0 = j - t;
        final double x0 = xin - originX0;
        final double y0 = yin - originY0;
        int i2;
        int j2;
        if (x0 > y0) {
            i2 = 1;
            j2 = 0;
        }
        else {
            i2 = 0;
            j2 = 1;
        }
        final double x2 = x0 - i2 + SimplexNoise.G2;
        final double y2 = y0 - j2 + SimplexNoise.G2;
        final double x3 = x0 - 1.0 + 2.0 * SimplexNoise.G2;
        final double y3 = y0 - 1.0 + 2.0 * SimplexNoise.G2;
        final int ii = i & 0xFF;
        final int jj = j & 0xFF;
        final int gi0 = SimplexNoise.permMod12[ii + SimplexNoise.perm[jj]];
        final int gi2 = SimplexNoise.permMod12[ii + i2 + SimplexNoise.perm[jj + j2]];
        final int gi3 = SimplexNoise.permMod12[ii + 1 + SimplexNoise.perm[jj + 1]];
        double t2 = 0.5 - x0 * x0 - y0 * y0;
        double n0;
        if (t2 < 0.0) {
            n0 = 0.0;
        }
        else {
            t2 *= t2;
            n0 = t2 * t2 * dot(SimplexNoise.grad2[gi0], x0, y0);
        }
        double t3 = 0.5 - x2 * x2 - y2 * y2;
        double n2;
        if (t3 < 0.0) {
            n2 = 0.0;
        }
        else {
            t3 *= t3;
            n2 = t3 * t3 * dot(SimplexNoise.grad2[gi2], x2, y2);
        }
        double t4 = 0.5 - x3 * x3 - y3 * y3;
        double n3;
        if (t4 < 0.0) {
            n3 = 0.0;
        }
        else {
            t4 *= t4;
            n3 = t4 * t4 * dot(SimplexNoise.grad2[gi3], x3, y3);
        }
        return 70.0 * (n0 + n2 + n3);
    }
    
    public static void main(final String[] args) {
        final double startX = 0.3543276545;
        final double startZ = 0.534523434;
        final double d = 0.11111;
        for (int i = 0; i < 1000; ++i) {
            System.out.println(noise(startX + d * i, startZ + d * i));
        }
    }
    
    static {
        SimplexNoise.grad2 = new Grad[] { new Grad(1.0, 1.0), new Grad(-1.0, 1.0), new Grad(1.0, -1.0), new Grad(-1.0, -1.0), new Grad(1.0, 0.0), new Grad(-1.0, 0.0), new Grad(1.0, 0.0), new Grad(-1.0, 0.0), new Grad(0.0, 1.0), new Grad(0.0, -1.0), new Grad(0.0, 1.0), new Grad(0.0, -1.0) };
        SimplexNoise.p = new short[] { 151, 160, 137, 91, 90, 15, 131, 13, 201, 95, 96, 53, 194, 233, 7, 225, 140, 36, 103, 30, 69, 142, 8, 99, 37, 240, 21, 10, 23, 190, 6, 148, 247, 120, 234, 75, 0, 26, 197, 62, 94, 252, 219, 203, 117, 35, 11, 32, 57, 177, 33, 88, 237, 149, 56, 87, 174, 20, 125, 136, 171, 168, 68, 175, 74, 165, 71, 134, 139, 48, 27, 166, 77, 146, 158, 231, 83, 111, 229, 122, 60, 211, 133, 230, 220, 105, 92, 41, 55, 46, 245, 40, 244, 102, 143, 54, 65, 25, 63, 161, 1, 216, 80, 73, 209, 76, 132, 187, 208, 89, 18, 169, 200, 196, 135, 130, 116, 188, 159, 86, 164, 100, 109, 198, 173, 186, 3, 64, 52, 217, 226, 250, 124, 123, 5, 202, 38, 147, 118, 126, 255, 82, 85, 212, 207, 206, 59, 227, 47, 16, 58, 17, 182, 189, 28, 42, 223, 183, 170, 213, 119, 248, 152, 2, 44, 154, 163, 70, 221, 153, 101, 155, 167, 43, 172, 9, 129, 22, 39, 253, 19, 98, 108, 110, 79, 113, 224, 232, 178, 185, 112, 104, 218, 246, 97, 228, 251, 34, 242, 193, 238, 210, 144, 12, 191, 179, 162, 241, 81, 51, 145, 235, 249, 14, 239, 107, 49, 192, 214, 31, 181, 199, 106, 157, 184, 84, 204, 176, 115, 121, 50, 45, 127, 4, 150, 254, 138, 236, 205, 93, 222, 114, 67, 29, 24, 72, 243, 141, 128, 195, 78, 66, 215, 61, 156, 180 };
        SimplexNoise.perm = new short[512];
        SimplexNoise.permMod12 = new short[512];
        for (int i = 0; i < 512; ++i) {
            SimplexNoise.perm[i] = SimplexNoise.p[i & 0xFF];
            SimplexNoise.permMod12[i] = (short)(SimplexNoise.perm[i] % 12);
        }
        F2 = 0.5 * (Math.sqrt(3.0) - 1.0);
        G2 = (3.0 - Math.sqrt(3.0)) / 6.0;
    }
    
    private static class Grad
    {
        double x;
        double y;
        
        Grad(final double x, final double y) {
            this.x = x;
            this.y = y;
        }
    }
}
