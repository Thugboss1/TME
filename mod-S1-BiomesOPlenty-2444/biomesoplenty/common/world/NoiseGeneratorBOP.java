// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.world.gen.NoiseGenerator;

public class NoiseGeneratorBOP extends NoiseGenerator
{
    private int[] permutations;
    public double offsetU;
    public double offsetV;
    public double offsetW;
    private static final double[] rc2_a;
    private static final double[] rc2_b;
    private static final double[] rc3_a;
    private static final double[] rc3_b;
    private static final double[] rc3_c;
    
    public NoiseGeneratorBOP() {
        this(new Random());
    }
    
    public NoiseGeneratorBOP(final Random rand) {
        this.permutations = new int[512];
        this.offsetU = rand.nextDouble() * 256.0;
        this.offsetV = rand.nextDouble() * 256.0;
        this.offsetW = rand.nextDouble() * 256.0;
        for (int i = 0; i < 256; ++i) {
            this.permutations[i] = i;
        }
        for (int i = 0; i < 256; ++i) {
            final int j = rand.nextInt(256 - i) + i;
            final int k = this.permutations[i];
            this.permutations[i] = this.permutations[j];
            this.permutations[j] = k;
            this.permutations[i + 256] = this.permutations[i];
        }
    }
    
    public final double lerp(final double t, final double a, final double b) {
        return a + t * (b - a);
    }
    
    public final double randomCombineTwo(final int seed, final double a, final double b) {
        final int j = seed & 0xF;
        return NoiseGeneratorBOP.rc2_a[j] * a + NoiseGeneratorBOP.rc2_b[j] * b;
    }
    
    public final double randomCombineThree(final int seed, final double a, final double b, final double c) {
        final int j = seed & 0xF;
        return NoiseGeneratorBOP.rc3_a[j] * a + NoiseGeneratorBOP.rc3_b[j] * b + NoiseGeneratorBOP.rc3_c[j] * c;
    }
    
    public double wraparound(final double d) {
        final long intD = MathHelper.func_76128_c(d);
        return d - intD + intD % 16777216L;
    }
    
    public double[] populateNoiseArrayXZ(final int chunkX, final int chunkZ, final int numX, final int numZ, final double wavelength, final double amplitude) {
        int index = 0;
        final double[] out = new double[numX * numZ];
        final double sampleSpacing = 4.0 / wavelength;
        double startU = chunkX * 16 / wavelength + this.offsetU;
        double startV = chunkZ * 16 / wavelength + this.offsetV;
        startU = this.wraparound(startU);
        startV = this.wraparound(startV);
        for (int i = 0; i < numX; ++i) {
            final double u = startU + i * sampleSpacing;
            int intU = (int)u;
            if (u < intU) {
                --intU;
            }
            final double fracU = u - intU;
            intU &= 0xFF;
            final double tu = fracU * fracU * fracU * (fracU * (fracU * 6.0 - 15.0) + 10.0);
            final int permX0 = this.permutations[intU];
            final int permX2 = this.permutations[intU + 1];
            for (int j = 0; j < numZ; ++j) {
                final double v = startV + j * sampleSpacing;
                int intV = (int)v;
                if (v < intV) {
                    --intV;
                }
                final double fracV = v - intV;
                intV &= 0xFF;
                final double tv = fracV * fracV * fracV * (fracV * (fracV * 6.0 - 15.0) + 10.0);
                final int permZ0 = this.permutations[permX0] + intV;
                final int permZ2 = this.permutations[permX2] + intV;
                final double val00 = this.randomCombineTwo(this.permutations[permZ0], fracU, fracV);
                final double val2 = this.randomCombineTwo(this.permutations[permZ2], fracU - 1.0, fracV);
                final double val3 = this.randomCombineTwo(this.permutations[permZ0 + 1], fracU, fracV - 1.0);
                final double val4 = this.randomCombineTwo(this.permutations[permZ2 + 1], fracU - 1.0, fracV - 1.0);
                final double val5 = this.lerp(tu, val00, val2);
                final double val6 = this.lerp(tu, val3, val4);
                final double val7 = this.lerp(tv, val5, val6);
                out[index] = val7 * amplitude;
                ++index;
            }
        }
        return out;
    }
    
    public void populateNoiseArray(final int chunkX, final int chunkZ, final int numX, final int numY, final int numZ, final double wavelength, final double amplitude) {
        int index = 0;
        final double[] out = new double[numX * numY * numZ];
        final double sampleSpacing = 4.0 / wavelength;
        double startU = chunkX * 16 / wavelength + this.offsetU;
        double startV = this.offsetV;
        final double startW = chunkZ * 16 / wavelength + this.offsetW;
        startU = this.wraparound(startU);
        startV = this.wraparound(startV);
        startV = this.wraparound(startW);
        for (int i = 0; i < numX; ++i) {
            final double u = startU + i * sampleSpacing;
            int intU = (int)u;
            if (u < intU) {
                --intU;
            }
            final double fracU = u - intU;
            intU &= 0xFF;
            final double tu = fracU * fracU * fracU * (fracU * (fracU * 6.0 - 15.0) + 10.0);
            for (int j = 0; j < numZ; ++j) {
                final double v = startV + j * sampleSpacing;
                int intV = (int)v;
                if (v < intV) {
                    --intV;
                }
                final double fracV = v - intV;
                intV &= 0xFF;
                final double tv = fracV * fracV * fracV * (fracV * (fracV * 6.0 - 15.0) + 10.0);
                for (int k = 0; k < numY; ++k) {
                    final double w = startW + k * sampleSpacing;
                    int intW = (int)w;
                    if (w < intW) {
                        --intW;
                    }
                    final double fracW = w - intW;
                    intW &= 0xFF;
                    final double tw = fracW * fracW * fracW * (fracW * (fracW * 6.0 - 15.0) + 10.0);
                    final int perm0 = this.permutations[intU] + intW;
                    final int perm2 = this.permutations[perm0] + intV;
                    final int perm3 = this.permutations[perm0 + 1] + intV;
                    final int perm4 = this.permutations[intU + 1] + intW;
                    final int perm5 = this.permutations[perm4] + intV;
                    final int perm6 = this.permutations[perm4 + 1] + intV;
                    final double val000 = this.randomCombineThree(this.permutations[perm2], u, fracW, fracV);
                    final double val2 = this.randomCombineThree(this.permutations[perm5], u - 1.0, fracW, fracV);
                    final double val3 = this.randomCombineThree(this.permutations[perm3], u, fracW - 1.0, fracV);
                    final double val4 = this.randomCombineThree(this.permutations[perm6], u - 1.0, fracW - 1.0, fracV);
                    final double val5 = this.randomCombineThree(this.permutations[perm2 + 1], u, fracW, fracV - 1.0);
                    final double val6 = this.randomCombineThree(this.permutations[perm5 + 1], u - 1.0, fracW, fracV - 1.0);
                    final double val7 = this.randomCombineThree(this.permutations[perm3 + 1], u, fracW - 1.0, fracV - 1.0);
                    final double val8 = this.randomCombineThree(this.permutations[perm6 + 1], u - 1.0, fracW - 1.0, fracV - 1.0);
                    final double val9 = this.lerp(tu, val000, val2);
                    final double val10 = this.lerp(tu, val3, val4);
                    final double val11 = this.lerp(tu, val5, val6);
                    final double val12 = this.lerp(tu, val7, val8);
                    final double val13 = this.lerp(tw, val9, val10);
                    final double val14 = this.lerp(tw, val11, val12);
                    final double val15 = this.lerp(tv, val13, val14);
                    out[index] = val15 * amplitude;
                    ++index;
                }
            }
        }
    }
    
    static {
        rc2_a = new double[] { 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0 };
        rc2_b = new double[] { 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0 };
        rc3_a = new double[] { 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0 };
        rc3_b = new double[] { 1.0, 1.0, -1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0 };
        rc3_c = new double[] { 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0 };
    }
}
