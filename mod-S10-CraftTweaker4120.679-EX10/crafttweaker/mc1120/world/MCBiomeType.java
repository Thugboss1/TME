// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world;

import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.world.IBiome;
import java.util.List;
import net.minecraftforge.common.BiomeDictionary;
import crafttweaker.api.world.IBiomeType;

public class MCBiomeType implements IBiomeType
{
    private final BiomeDictionary.Type type;
    
    public MCBiomeType(final BiomeDictionary.Type type) {
        this.type = type;
    }
    
    @Override
    public BiomeDictionary.Type getInternal() {
        return this.type;
    }
    
    @Override
    public String getName() {
        return this.type.getName();
    }
    
    @Override
    public List<IBiome> getBiomes() {
        return (List)BiomeDictionary.getBiomes(this.type).stream().map(MCBiome::new).collect(Collectors.toList());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCBiomeType that = (MCBiomeType)o;
        return Objects.equals(this.type, that.type);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type);
    }
}
