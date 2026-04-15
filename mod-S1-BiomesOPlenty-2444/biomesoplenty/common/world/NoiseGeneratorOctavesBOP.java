// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import java.util.Random;
import net.minecraft.world.gen.NoiseGenerator;

public class NoiseGeneratorOctavesBOP extends NoiseGenerator
{
    private NoiseGeneratorBOP[] generatorCollection;
    private int numOctaves;
    
    public NoiseGeneratorOctavesBOP(final Random rand, final int numOctaves) {
        this.numOctaves = numOctaves;
        this.generatorCollection = new NoiseGeneratorBOP[numOctaves];
        for (int j = 0; j < numOctaves; ++j) {
            this.generatorCollection[j] = new NoiseGeneratorBOP(rand);
        }
    }
    
    public double[][] generateNoiseOctaves(final int chunkX, final int chunkZ, final double firstWavelength) {
        return this.generateNoiseOctaves(chunkX, chunkZ, 5, 5, firstWavelength);
    }
    
    public double[][] generateNoiseOctaves(final int chunkX, final int chunkZ, final int numX, final int numZ, final double firstWavelength) {
        return this.generateNoiseOctaves(chunkX, chunkZ, numX, numZ, firstWavelength, 1.0);
    }
    
    public double[][] generateNoiseOctaves(final int chunkX, final int chunkZ, final int numX, final int numZ, final double firstWavelength, final double amplitude) {
        final double[][] out = new double[this.numOctaves][numX * numZ];
        double wavelength = firstWavelength;
        for (int i = 0; i < this.numOctaves; ++i) {
            out[i] = this.generatorCollection[i].populateNoiseArrayXZ(chunkX, chunkZ, numX, numZ, wavelength, amplitude);
            wavelength *= 2.0;
        }
        return out;
    }
}
