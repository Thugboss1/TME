// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.abyssalcraft;

import com.shinoow.abyssalcraft.api.biome.IDarklandsBiome;
import de.teamlapen.vampirism.api.VampirismAPI;

class Biomes
{
    static void registerNoSundamageBiomes(final AbyssalcraftCompat compat) {
        if (compat.disableSundamage_darklands) {
            VampirismAPI.sundamageRegistry().addNoSundamageBiome((Class)IDarklandsBiome.class);
        }
    }
}
