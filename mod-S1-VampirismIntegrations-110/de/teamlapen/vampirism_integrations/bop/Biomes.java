// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.bop;

import net.minecraft.world.biome.Biome;
import de.teamlapen.vampirism.api.VampirismAPI;
import biomesoplenty.api.biome.BOPBiomes;

class Biomes
{
    static void registerNoSundamageBiomes(final BOPCompat compat) {
        if (compat.disabled_sundamage_ominous_woods && BOPBiomes.ominous_woods.isPresent()) {
            VampirismAPI.sundamageRegistry().addNoSundamageBiome(((Biome)BOPBiomes.ominous_woods.get()).func_150562_l());
        }
    }
}
