// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.biome;

import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.common.BiomeDictionary;
import java.util.Random;
import net.minecraft.world.biome.Biome;

public class BiomeInfo
{
    private final Object data;
    private final boolean whitelist;
    private final int type;
    private final int hash;
    
    public BiomeInfo(final String name) {
        this.data = name;
        this.hash = name.hashCode();
        this.whitelist = true;
        this.type = 0;
    }
    
    public BiomeInfo(final Object d, final int t, final boolean wl) {
        this.data = d;
        this.hash = 0;
        this.whitelist = wl;
        this.type = t;
    }
    
    public boolean isBiomeEqual(final Biome biome, final Random rand) {
        boolean r = false;
        if (biome != null) {
            switch (this.type) {
                case 0: {
                    final String name = biome.getRegistryName().toString();
                    r = (name.hashCode() == this.hash && name.equals(this.data));
                    break;
                }
                case 1: {
                    r = (biome.func_150561_m() == this.data);
                    break;
                }
                case 2: {
                    r = BiomeDictionary.hasType(biome, (BiomeDictionary.Type)this.data);
                    break;
                }
                case 4: {
                    r = ((Collection)this.data).contains(biome.getRegistryName().toString());
                    break;
                }
                case 5: {
                    r = ((Collection)this.data).contains(biome.func_150561_m());
                    break;
                }
                case 6: {
                    final BiomeDictionary.Type[] d = (BiomeDictionary.Type[])this.data;
                    int c = 0;
                    final int e = d.length;
                    for (int i = 0; i < e; ++i) {
                        if (BiomeDictionary.hasType(biome, d[i])) {
                            ++c;
                        }
                    }
                    r = (c == e);
                    break;
                }
                case 7: {
                    final ResourceLocation registry = (ResourceLocation)Biome.field_185377_q.func_177774_c((Object)biome);
                    r = (registry.hashCode() == this.hash && registry.equals(this.data));
                    break;
                }
                case 8: {
                    r = ((Collection)this.data).contains(Biome.field_185377_q.func_177774_c((Object)biome));
                    break;
                }
            }
        }
        return r == this.whitelist;
    }
}
