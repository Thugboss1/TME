// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import java.util.Arrays;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.layer.IntCache;
import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.generation.BOPGenLayer;

public class GenLayerClimate extends BOPGenLayer
{
    private final GenLayer temperature;
    private final GenLayer rainfall;
    private final int[] climateMapping;
    
    public GenLayerClimate(final long seed, final GenLayer temperature, final GenLayer rainfall) {
        super(seed);
        this.temperature = temperature;
        this.rainfall = rainfall;
        this.climateMapping = BOPClimates.getClimateMappingInts();
    }
    
    public int[] func_75904_a(final int areaX, final int areaY, final int areaWidth, final int areaHeight) {
        final int[] temperatureValues = this.temperature.func_75904_a(areaX, areaY, areaWidth, areaHeight);
        final int[] rainfallValues = this.rainfall.func_75904_a(areaX, areaY, areaWidth, areaHeight);
        final int[] out = IntCache.func_76445_a(areaWidth * areaHeight);
        for (int i = 0; i < areaWidth * areaHeight; ++i) {
            final int index = MathHelper.func_76125_a(temperatureValues[i], 0, 8) * 12 + MathHelper.func_76125_a(rainfallValues[i], 0, 11);
            out[i] = this.climateMapping[index];
        }
        return out;
    }
    
    public String debugClimateMappingInts() {
        return Arrays.toString(this.climateMapping);
    }
}
