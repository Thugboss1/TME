// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.world.expand;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.mc1120.world.MCBiome;
import crafttweaker.api.world.IBiome;
import java.util.List;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraftforge.common.BiomeDictionary;
import crafttweaker.api.world.IBiomeType;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.world.IBiomeType")
@ZenRegister
public class ExpandBiomeType
{
    private static BiomeDictionary.Type getInternal(final IBiomeType expanded) {
        return CraftTweakerMC.getBiomeType(expanded);
    }
    
    @ZenGetter("biomes")
    @ZenMethod
    public static List<IBiome> getBiomes(final IBiomeType biomeType) {
        return (List)BiomeDictionary.getBiomes(getInternal(biomeType)).stream().map(MCBiome::new).collect(Collectors.toList());
    }
}
