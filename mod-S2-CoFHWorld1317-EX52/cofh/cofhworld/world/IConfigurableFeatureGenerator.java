// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world;

import cofh.cofhworld.data.biome.BiomeInfoSet;
import cofh.cofhworld.data.biome.BiomeInfo;
import net.minecraft.world.World;
import java.util.Random;

public interface IConfigurableFeatureGenerator extends IFeatureGenerator
{
    boolean generateFeature(final Random p0, final int p1, final int p2, final World p3);
    
    IConfigurableFeatureGenerator setWithVillage(final boolean p0);
    
    IConfigurableFeatureGenerator setRarity(final int p0);
    
    IConfigurableFeatureGenerator addBiome(final BiomeInfo p0);
    
    IConfigurableFeatureGenerator addBiomes(final BiomeInfoSet p0);
    
    IConfigurableFeatureGenerator addDimension(final int p0);
    
    IConfigurableFeatureGenerator setBiomeRestriction(final GenRestriction p0);
    
    IConfigurableFeatureGenerator setDimensionRestriction(final GenRestriction p0);
    
    public enum GenRestriction
    {
        NONE, 
        BLACKLIST, 
        WHITELIST;
        
        public static GenRestriction get(final String restriction) {
            if (restriction.equalsIgnoreCase("blacklist")) {
                return GenRestriction.BLACKLIST;
            }
            if (restriction.equalsIgnoreCase("whitelist")) {
                return GenRestriction.WHITELIST;
            }
            return GenRestriction.NONE;
        }
    }
}
