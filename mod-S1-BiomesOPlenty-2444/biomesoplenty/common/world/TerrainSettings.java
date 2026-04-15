// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.MathHelper;

public class TerrainSettings
{
    public double avgHeight;
    public double variationBelow;
    public double variationAbove;
    public double sidewaysNoiseAmount;
    public double[] octaveWeights;
    public double minHeight;
    public double maxHeight;
    
    public TerrainSettings() {
        this.avgHeight = 0.0;
        this.variationBelow = 0.0;
        this.variationAbove = 0.0;
        this.sidewaysNoiseAmount = 0.0;
        this.octaveWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0 };
        this.minHeight = 0.0;
        this.maxHeight = 255.0;
    }
    
    public TerrainSettings setDefaults() {
        this.avgHeight = 64.0;
        this.variationBelow = 10.0;
        this.variationAbove = 20.0;
        this.minHeight = 0.0;
        this.maxHeight = 255.0;
        this.sidewaysNoiseAmount = 0.4;
        PresetOctaveWeights.DEFAULT.copyWeights(this.octaveWeights);
        return this;
    }
    
    public TerrainSettings avgHeight(final double a) {
        this.avgHeight = a;
        return this;
    }
    
    public TerrainSettings sidewaysNoise(final double a) {
        this.sidewaysNoiseAmount = MathHelper.func_151237_a(a, 0.0, 1.0);
        return this;
    }
    
    public TerrainSettings heightVariation(final double variation) {
        return this.heightVariation(variation, variation);
    }
    
    public TerrainSettings heightVariation(final double varBelow, final double varAbove) {
        this.variationBelow = varBelow;
        this.variationAbove = varAbove;
        return this;
    }
    
    public TerrainSettings minHeight(final double minHeight) {
        this.minHeight = MathHelper.func_151237_a(minHeight, 0.0, 255.0);
        return this;
    }
    
    public TerrainSettings maxHeight(final double maxHeight) {
        this.maxHeight = MathHelper.func_151237_a(maxHeight, 0.0, 255.0);
        return this;
    }
    
    public TerrainSettings octaves(final double w0, final double w1, final double w2, final double w3, final double w4, final double w5) {
        final double norm = 1.0 / (1.0 * w0 + 2.0 * w1 + 4.0 * w2 + 8.0 * w3 + 6.0 * w4 + 3.0 * w5);
        this.octaveWeights[0] = w0 * 1.0 * norm;
        this.octaveWeights[1] = w1 * 2.0 * norm;
        this.octaveWeights[2] = w2 * 4.0 * norm;
        this.octaveWeights[3] = w3 * 8.0 * norm;
        this.octaveWeights[4] = w4 * 6.0 * norm;
        this.octaveWeights[5] = w5 * 3.0 * norm;
        return this;
    }
    
    public static TerrainSettings forVanillaBiome(final Biome biome) {
        final double avgHeight = 65.0f + 17.0f * biome.func_185355_j();
        final double variationAbove = 7.0f + 80.0f * biome.func_185360_m();
        final double variationBelow = 4.0f + 20.0f * biome.func_185360_m();
        return new TerrainSettings().setDefaults().avgHeight(avgHeight).heightVariation(variationAbove, variationBelow).sidewaysNoise(0.9);
    }
    
    public enum PresetOctaveWeights
    {
        DEFAULT(new double[] { 0.041666666666666664, 0.08333333333333333, 0.16666666666666666, 0.3333333333333333, 0.25, 0.125 });
        
        private final double[] weights;
        
        private PresetOctaveWeights(final double[] weights) {
            this.weights = weights;
        }
        
        public void copyWeights(final double[] destination) {
            System.arraycopy(this.weights, 0, destination, 0, this.weights.length);
        }
    }
}
