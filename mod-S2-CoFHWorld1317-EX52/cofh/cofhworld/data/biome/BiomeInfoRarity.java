// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.biome;

import java.util.Random;
import net.minecraft.world.biome.Biome;

public class BiomeInfoRarity extends BiomeInfo
{
    private final int rarity;
    
    public BiomeInfoRarity(final String name, final int r) {
        super(name);
        this.rarity = r;
    }
    
    public BiomeInfoRarity(final Object d, final int t, final boolean wl, final int r) {
        super(d, t, wl);
        this.rarity = r;
    }
    
    @Override
    public boolean isBiomeEqual(final Biome biome, final Random rand) {
        final boolean r = super.isBiomeEqual(biome, rand);
        if (rand != null) {
            return r && (this.rarity <= 1 || rand.nextInt(this.rarity) == 0);
        }
        return r;
    }
}
