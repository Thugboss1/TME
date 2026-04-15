// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.config.Balance;
import net.minecraftforge.common.BiomeManager;
import de.teamlapen.vampirism.config.Configs;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.registries.IForgeRegistry;
import de.teamlapen.vampirism.biome.BiomeGenVampireForest;

public class ModBiomes
{
    public static BiomeGenVampireForest vampireForest;
    
    static void registerBiomes(final IForgeRegistry<Biome> registry) {
        (ModBiomes.vampireForest = new BiomeGenVampireForest()).setRegistryName("vampirism", "vampireforest");
        registry.register((IForgeRegistryEntry)ModBiomes.vampireForest);
        BiomeDictionary.addTypes((Biome)ModBiomes.vampireForest, new BiomeDictionary.Type[] { BiomeDictionary.Type.FOREST, BiomeDictionary.Type.DENSE, BiomeDictionary.Type.MAGICAL, BiomeDictionary.Type.SPOOKY });
        if (!Configs.disable_vampireForest) {
            BiomeManager.addBiome(BiomeManager.BiomeType.WARM, new BiomeManager.BiomeEntry((Biome)ModBiomes.vampireForest, Balance.general.VAMPIRE_FOREST_WEIGHT));
            VampirismMod.log.d("ModBiomes", "Registered vampire forest with weight %d", Balance.general.VAMPIRE_FOREST_WEIGHT);
            VampirismAPI.sundamageRegistry().addNoSundamageBiome(ModBiomes.vampireForest.func_150562_l());
        }
    }
}
