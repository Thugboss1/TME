// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world;

import java.util.Objects;
import java.util.Iterator;
import crafttweaker.mc1120.brackets.BracketHandlerBiomeType;
import net.minecraftforge.common.BiomeDictionary;
import java.util.ArrayList;
import crafttweaker.api.world.IBiomeType;
import java.util.List;
import net.minecraft.world.biome.Biome;
import crafttweaker.api.world.IBiome;

public class MCBiome implements IBiome
{
    private final Biome biome;
    
    public MCBiome(final Biome biome) {
        this.biome = biome;
    }
    
    @Override
    public String getId() {
        return this.biome.getRegistryName().toString();
    }
    
    @Override
    public String getName() {
        return this.biome.field_76791_y;
    }
    
    @Override
    public boolean getCanRain() {
        return this.biome.func_76738_d();
    }
    
    @Override
    public boolean isSnowyBiome() {
        return this.biome.func_150559_j();
    }
    
    @Override
    public boolean getIsHighHumidity() {
        return this.biome.func_76736_e();
    }
    
    @Override
    public float getSpawningChance() {
        return this.biome.func_76741_f();
    }
    
    @Override
    public float getBaseHeight() {
        return this.biome.func_185355_j();
    }
    
    @Override
    public float getRainfall() {
        return this.biome.func_76727_i();
    }
    
    @Override
    public int getWaterColorMultiplier() {
        return this.biome.getWaterColorMultiplier();
    }
    
    @Override
    public boolean getIgnorePlayerSpawnSuitability() {
        return this.biome.func_185352_i();
    }
    
    @Override
    public float getHeightVariation() {
        return this.biome.func_185360_m();
    }
    
    @Override
    public float getTemperature() {
        return this.biome.func_185353_n();
    }
    
    @Override
    public List<IBiomeType> getTypes() {
        final List<IBiomeType> types = new ArrayList<IBiomeType>();
        for (final BiomeDictionary.Type type : BiomeDictionary.getTypes(this.biome)) {
            types.add(BracketHandlerBiomeType.getBiomeType(type.getName()));
        }
        return types;
    }
    
    public Biome getInternal() {
        return this.biome;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCBiome mcBiome = (MCBiome)o;
        return Objects.equals(this.biome, mcBiome.biome);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.biome);
    }
}
