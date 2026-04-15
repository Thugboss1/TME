// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import java.util.Arrays;
import java.util.Random;

public class NoiseGeneratorBOPByte
{
    private int numOctaves;
    private int octavesToSkip;
    private int[][] permutations;
    private int[] offsetU;
    private int[] offsetV;
    private int numX;
    private int numZ;
    private IIntInterpolater interpolater;
    public byte[][] noise;
    private static double[] doubleScalingsPerNumOctave;
    private static final int[] rc2_a;
    private static final int[] rc2_b;
    
    public NoiseGeneratorBOPByte(final Random rand, final int numOctaves, final int numX, final int numZ) {
        if (numOctaves < 1) {
            throw new IllegalArgumentException("Must have at least one octave");
        }
        if (numOctaves > 8) {
            throw new IllegalArgumentException("Cannot have more than 8 octaves");
        }
        this.init(rand, numOctaves, numX, numZ, 0);
    }
    
    public NoiseGeneratorBOPByte(final Random rand, final int numOctaves, final int numX, final int numZ, final int octavesToSkip) {
        if (numOctaves < 1) {
            throw new IllegalArgumentException("Must have at least one octave");
        }
        if (octavesToSkip < 0) {
            throw new IllegalArgumentException("octavesToSkip cannot be negative");
        }
        if (numOctaves + octavesToSkip > 8) {
            throw new IllegalArgumentException("sum of numOctaves and octavesToSkip cannot be more than 8");
        }
        this.init(rand, numOctaves, numX, numZ, octavesToSkip);
    }
    
    private void init(final Random rand, final int numOctaves, final int numX, final int numZ, final int octavesToSkip) {
        this.numOctaves = numOctaves;
        this.octavesToSkip = octavesToSkip;
        this.numX = numX;
        this.numZ = numZ;
        this.interpolater = new IntInterpolateSmooth();
        this.permutations = new int[numOctaves][512];
        this.offsetU = new int[numOctaves];
        this.offsetV = new int[numOctaves];
        for (int i = 0; i < numOctaves; ++i) {
            this.generatePermutations(this.permutations[i], rand);
            this.offsetU[i] = rand.nextInt();
            this.offsetV[i] = rand.nextInt();
        }
    }
    
    public void setInterpolator(final IIntInterpolater interpolator) {
        this.interpolater = interpolator;
    }
    
    public void generateNoise(final int startX, final int startZ) {
        this.noise = new byte[this.numOctaves][this.numX * this.numZ];
        for (int octave = 0; octave < this.numOctaves; ++octave) {
            this.populateNoise(octave, startX, startZ);
        }
    }
    
    public int getWeightedInt(final int localX, final int localZ, final int[] weights) {
        return this.getWeightedInt(localX * this.numZ + localZ, weights);
    }
    
    public int getWeightedInt(final int index, final int[] weights) {
        int total = 0;
        for (int octave = 0; octave < this.numOctaves; ++octave) {
            total += weights[octave] * this.noise[octave][index];
        }
        return total;
    }
    
    public double getWeightedDouble(final int localX, final int localZ, final double[] weights) {
        return this.getWeightedDouble(localX * this.numZ + localZ, weights);
    }
    
    public double getWeightedDouble(final int index, final double[] weights) {
        double total = 0.0;
        for (int octave = 0; octave < this.numOctaves; ++octave) {
            total += weights[octave] * this.noise[octave][index];
        }
        return total / NoiseGeneratorBOPByte.doubleScalingsPerNumOctave[this.numOctaves];
    }
    
    private void generatePermutations(final int[] permutations, final Random rand) {
        for (int i = 0; i < 256; ++i) {
            permutations[i] = i;
        }
        for (int i = 0; i < 256; ++i) {
            final int j = rand.nextInt(256 - i) + i;
            final int k = permutations[i];
            permutations[i] = permutations[j];
            permutations[j] = k;
            permutations[i + 256] = permutations[i];
        }
    }
    
    public final int randomCombineTwo(final int seed, final int a, final int b) {
        final int j = seed & 0xF;
        return NoiseGeneratorBOPByte.rc2_a[j] * a + NoiseGeneratorBOPByte.rc2_b[j] * b;
    }
    
    private void populateNoise(final int octave, final int startX, final int startZ) {
        final int unitsUVperUnitXZ = 1 << 7 - octave - this.octavesToSkip;
        final long startU = ((long)startX << 7 - octave - this.octavesToSkip) + this.offsetU[octave];
        final long startV = ((long)startZ << 7 - octave - this.octavesToSkip) + this.offsetV[octave];
        final int[] permutations = this.permutations[octave];
        final byte[] noise = this.noise[octave];
        int index = 0;
        long u = startU;
        for (int localX = 0; localX < this.numX; ++localX) {
            final int intU = (int)(u >> 8 & 0xFFL);
            final int fracU = (int)(u & 0xFFL);
            final int permU0 = permutations[intU];
            final int permU2 = permutations[intU + 1];
            long v = startV;
            for (int localZ = 0; localZ < this.numZ; ++localZ) {
                final int intV = (int)(v >> 8 & 0xFFL);
                final int fracV = (int)(v & 0xFFL);
                final int permV0 = permutations[permU0] + intV;
                final int permV2 = permutations[permU2] + intV;
                final int val00 = this.randomCombineTwo(permutations[permV0], fracU, fracV);
                final int val2 = this.randomCombineTwo(permutations[permV2], fracU - 255, fracV);
                final int val3 = this.randomCombineTwo(permutations[permV0 + 1], fracU, fracV - 255);
                final int val4 = this.randomCombineTwo(permutations[permV2 + 1], fracU - 255, fracV - 255);
                final int val5 = this.interpolater.interpolate(fracU, val00, val2);
                final int val6 = this.interpolater.interpolate(fracU, val3, val4);
                int val7 = this.interpolater.interpolate(fracV, val5, val6);
                val7 >>= 1;
                noise[index] = (byte)((val7 < 127) ? ((val7 > -127) ? ((byte)val7) : -127) : 127);
                ++index;
                v += unitsUVperUnitXZ;
            }
            u += unitsUVperUnitXZ;
        }
    }
    
    public void getOctaveDistribution(final int octave) {
        final int[] counters = new int[64];
        int min = 256;
        int max = -256;
        for (final byte b : this.noise[octave]) {
            final int[] array2 = counters;
            final int n = (b >> 2) + 32;
            ++array2[n];
            min = Math.min(min, b);
            max = Math.max(max, b);
        }
        int counterMax = 0;
        for (int i = 0; i < 64; ++i) {
            counterMax = Math.max(counterMax, counters[i]);
        }
        final double scale = 50.0 / counterMax;
        for (int j = 0; j < 64; ++j) {
            final char[] line = new char[(int)(counters[j] * scale)];
            Arrays.fill(line, '+');
            final int low = (j - 32) * 4;
            System.out.println(String.format("%-16s", low + " to " + (low + 3) + ":") + new String(line) + " " + counters[j]);
        }
        System.out.println("Min " + min + " Max " + max);
    }
    
    public void getWeightedDoubleDistribution(final double[] weights) {
        final int n = this.numX * this.numZ;
        final double[] vals = new double[n];
        final int bars = 32;
        final int[] counters = new int[bars];
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < n; ++i) {
            final double val = this.getWeightedDouble(i, weights);
            vals[i] = val;
            max = Math.max(max, val);
            min = Math.min(min, val);
        }
        final double interval = (max - min) / bars;
        for (int j = 0; j < bars; ++j) {
            final double barMin = min + interval * j;
            final double barMax = barMin + interval;
            for (int k = 0; k < n; ++k) {
                if (vals[k] > barMin && vals[k] <= barMax) {
                    final int[] array = counters;
                    final int n2 = j;
                    ++array[n2];
                }
            }
        }
        int countersMax = 0;
        for (int l = 0; l < bars; ++l) {
            countersMax = Math.max(countersMax, counters[l]);
        }
        final double scale = 50.0 / countersMax;
        for (int m = 0; m < bars; ++m) {
            final double barMin2 = min + interval * m;
            final double barMax2 = barMin2 + interval;
            final char[] line = new char[(int)(counters[m] * scale)];
            Arrays.fill(line, '+');
            System.out.println(String.format("%-50s", barMin2 + " to " + barMax2 + ":") + new String(line) + " " + counters[m]);
        }
    }
    
    public static void main(final String[] args) {
        final int numX = 1000;
        final int numZ = 400;
        final int numOctaves = 4;
        final double[] weights = new double[numOctaves];
        for (int i = 0; i < numOctaves; ++i) {
            weights[i] = Math.pow(2.0, i) / (Math.pow(2.0, numOctaves) - 1.0);
        }
        final NoiseGeneratorBOPByte noise = new NoiseGeneratorBOPByte(new Random(), numOctaves, numX, numZ);
        noise.generateNoise(4, 5);
        noise.getWeightedDoubleDistribution(weights);
    }
    
    static {
        NoiseGeneratorBOPByte.doubleScalingsPerNumOctave = new double[] { 96.0, 89.0, 83.0, 76.0, 72.0, 60.0, 48.0, 38.0, 30.0 };
        rc2_a = new int[] { 1, -1, 1, -1, 1, -1, 1, -1, 0, 0, 0, 0, 1, 0, -1, 0 };
        rc2_b = new int[] { 0, 0, 0, 0, 1, 1, -1, -1, 1, 1, -1, -1, 0, 1, 0, -1 };
    }
    
    public static class IntInterpolateLinear implements IIntInterpolater
    {
        @Override
        public int interpolate(final int t, final int a, final int b) {
            return a + t * (b - a) / 255;
        }
    }
    
    public static class IntInterpolateSmooth implements IIntInterpolater
    {
        private int[] table;
        
        public IntInterpolateSmooth() {
            this.table = new int[256];
            for (int i = 0; i < 256; ++i) {
                final double t = i / 256.0;
                this.table[i] = (int)(256.0 * t * t * t * (t * (t * 6.0 - 15.0) + 10.0));
            }
        }
        
        @Override
        public int interpolate(final int t, final int a, final int b) {
            return a + this.table[t] * (b - a) / 255;
        }
    }
    
    public static class IntInterpolatePower implements IIntInterpolater
    {
        private int[] table;
        
        public IntInterpolatePower(final double power) {
            this.table = new int[256];
            for (int i = 0; i < 256; ++i) {
                final double t = i / 256.0;
                this.table[i] = (int)Math.pow(t, power);
            }
        }
        
        @Override
        public int interpolate(final int t, final int a, final int b) {
            return a + this.table[t] * (b - a) / 255;
        }
    }
    
    public interface IIntInterpolater
    {
        int interpolate(final int p0, final int p1, final int p2);
    }
}
