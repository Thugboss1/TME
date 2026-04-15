// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.init;

import java.util.ArrayList;
import java.util.List;
import artifacts.common.worldgen.WorldGenOceanShrine;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import artifacts.common.worldgen.WorldGenUndergroundChest;
import artifacts.common.ModConfig;

public class ModWorldGen
{
    public static void init() {
        GameRegistry.registerWorldGenerator((IWorldGenerator)new WorldGenUndergroundChest(getDimensionList(ModConfig.general.undergroundChestDimensions)), 0);
        GameRegistry.registerWorldGenerator((IWorldGenerator)new WorldGenOceanShrine(getDimensionList(ModConfig.general.underwaterShrineDimensions)), 0);
    }
    
    private static List<Integer> getDimensionList(String dimensionString) {
        final List<Integer> result = new ArrayList<Integer>();
        dimensionString = dimensionString.replaceAll(" +", "");
        for (final String s : dimensionString.split(",")) {
            try {
                result.add(Integer.parseInt(s));
            }
            catch (final NumberFormatException ex) {}
        }
        return result;
    }
}
