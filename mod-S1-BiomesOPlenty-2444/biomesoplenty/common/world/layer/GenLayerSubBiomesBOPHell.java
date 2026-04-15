// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.layer;

import net.minecraft.world.gen.layer.GenLayer;

public class GenLayerSubBiomesBOPHell extends GenLayerSubBiomesBOP
{
    public GenLayerSubBiomesBOPHell(final long seed, final GenLayer biomesLayer, final GenLayer subBiomesInit) {
        super(seed, biomesLayer, subBiomesInit);
    }
    
    @Override
    public int getRareSubBiome(final int biomeId) {
        final int subBiomeId = super.getRareSubBiome(biomeId);
        return (subBiomeId != 0) ? subBiomeId : biomeId;
    }
    
    @Override
    public int getCommonSubBiome(final int biomeId) {
        final int subBiomeId = super.getCommonSubBiome(biomeId);
        return (subBiomeId != 0) ? subBiomeId : biomeId;
    }
}
