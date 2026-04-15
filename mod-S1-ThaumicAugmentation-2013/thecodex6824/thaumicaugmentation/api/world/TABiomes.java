// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.world;

import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("thaumicaugmentation")
public final class TABiomes
{
    public static final Biome EMPTINESS;
    public static final Biome TAINTED_LANDS;
    public static final Biome EMPTINESS_HIGHLANDS;
    
    private TABiomes() {
    }
    
    public static Biome[] getAllBiomes() {
        return new Biome[] { TABiomes.EMPTINESS, TABiomes.TAINTED_LANDS, TABiomes.EMPTINESS_HIGHLANDS };
    }
    
    static {
        EMPTINESS = null;
        TAINTED_LANDS = null;
        EMPTINESS_HIGHLANDS = null;
    }
}
