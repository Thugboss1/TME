// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.MapGenBase;
import de.teamlapen.vampirism.config.Configs;
import de.teamlapen.vampirism.world.gen.village.VillagePieceTotem;
import de.teamlapen.vampirism.world.gen.village.VillagePieceModChurch;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import de.teamlapen.vampirism.world.gen.village.VillagePieceTrainer;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.VillagerRegistry;

public class ModVillages
{
    @GameRegistry.ObjectHolder("vampirism:hunter_expert")
    public static final VillagerRegistry.VillagerProfession profession_hunter_expert;
    @GameRegistry.ObjectHolder("vampirism:vampire_expert")
    public static final VillagerRegistry.VillagerProfession profession_vampire_expert;
    private static final String TAG = "ModVillages";
    
    static void init() {
        registerCreationHandlers();
        registerPieces();
        registerTrades();
    }
    
    private static void registerPieces() {
        MapGenStructureIO.func_143031_a((Class)VillagePieceTrainer.class, "Vampirism-TR");
        MapGenStructureIO.func_143031_a((Class)VillagePieceModChurch.class, "Vampirism-MC");
        MapGenStructureIO.func_143031_a((Class)VillagePieceTotem.class, "Vampirism-To");
    }
    
    private static void registerCreationHandlers() {
        if (!Configs.disable_all_worldgen) {
            VillagerRegistry.instance().registerVillageCreationHandler((VillagerRegistry.IVillageCreationHandler)new VillagePieceTrainer.CreationHandler());
            VillagerRegistry.instance().registerVillageCreationHandler((VillagerRegistry.IVillageCreationHandler)new VillagePieceModChurch.CreationHandler());
            VillagerRegistry.instance().registerVillageCreationHandler((VillagerRegistry.IVillageCreationHandler)new VillagePieceTotem.CreationHandler());
        }
    }
    
    static void modifyVillageSize(final MapGenBase mapGenVillage) {
        if (mapGenVillage instanceof MapGenVillage) {
            try {
                ReflectionHelper.setPrivateValue((Class)MapGenVillage.class, (Object)mapGenVillage, (Object)Configs.village_size, new String[] { "size", "field_75054_f" });
            }
            catch (final ReflectionHelper.UnableToAccessFieldException e) {
                VampirismMod.log.e("ModVillages", (Throwable)e, "Could not modify field 'terrainType' in MapGenVillage", new Object[0]);
            }
            try {
                ReflectionHelper.setPrivateValue((Class)MapGenVillage.class, (Object)mapGenVillage, (Object)Configs.village_density, new String[] { "distance", "field_82665_g" });
            }
            catch (final ReflectionHelper.UnableToAccessFieldException e) {
                VampirismMod.log.e("ModVillages", (Throwable)e, "Could not modify field for village density in MapGenVillage", new Object[0]);
            }
            try {
                ReflectionHelper.setPrivateValue((Class)MapGenVillage.class, (Object)mapGenVillage, (Object)Configs.village_min_dist, new String[] { "minTownSeparation", "field_82666_h" });
            }
            catch (final ReflectionHelper.UnableToAccessFieldException e) {
                VampirismMod.log.e("ModVillages", (Throwable)e, "Could not modify field for village min dist in MapGenVillage", new Object[0]);
            }
            VampirismMod.log.d("ModVillages", "Modified MapGenVillage fields.", new Object[0]);
        }
        else {
            VampirismMod.log.e("ModVillages", "VillageGen (%s) is not an instance of MapGenVillage, can't modify gen", mapGenVillage);
        }
    }
    
    private static void registerTrades() {
        final VillagerRegistry.VillagerProfession priest = (VillagerRegistry.VillagerProfession)ForgeRegistries.VILLAGER_PROFESSIONS.getValue(new ResourceLocation("minecraft", "priest"));
        if (priest != null) {
            final VillagerRegistry.VillagerCareer hunterPriest = new VillagerRegistry.VillagerCareer(priest, "vampirism.hunter_priest");
            hunterPriest.addTrade(1, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EntityVillager.EmeraldForItems(Items.field_151043_k, new EntityVillager.PriceInfo(8, 10)) });
            hunterPriest.addTrade(2, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EntityVillager.ListItemForEmeralds((Item)ModItems.holy_water_bottle, new EntityVillager.PriceInfo(-8, -2)) });
            hunterPriest.addTrade(3, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EntityVillager.ListItemForEmeralds(ModItems.holy_water_bottle.setTier(new ItemStack((Item)ModItems.holy_water_bottle), IItemWithTier.TIER.ENHANCED), new EntityVillager.PriceInfo(-5, -1)) });
            hunterPriest.addTrade(3, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EntityVillager.ListItemForEmeralds((Item)ModItems.holy_salt, new EntityVillager.PriceInfo(-10, -3)) });
            hunterPriest.addTrade(4, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EntityVillager.ListItemForEmeralds(Items.field_151062_by, new EntityVillager.PriceInfo(3, 11)) });
        }
        else {
            VampirismMod.log.w("ModVillages", "Did not find vanilla priest profession", new Object[0]);
        }
        final VillagerRegistry.VillagerCareer normal_hunter_expert = new VillagerRegistry.VillagerCareer(ModVillages.profession_hunter_expert, "vampirism.hunter_expert");
        normal_hunter_expert.addTrade(1, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EntityVillager.EmeraldForItems((Item)ModItems.vampire_fang, new EntityVillager.PriceInfo(20, 30)) });
        normal_hunter_expert.addTrade(2, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EntityVillager.EmeraldForItems((Item)ModItems.vampire_book, new EntityVillager.PriceInfo(1, 1)) });
        final VillagerRegistry.VillagerCareer normal_vampire_expert = new VillagerRegistry.VillagerCareer(ModVillages.profession_vampire_expert, "vampirism.vampire_expert");
        normal_vampire_expert.addTrade(1, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EntityVillager.EmeraldForItems((Item)ModItems.vampire_fang, new EntityVillager.PriceInfo(20, 30)) });
        normal_vampire_expert.addTrade(2, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new EntityVillager.EmeraldForItems((Item)ModItems.vampire_book, new EntityVillager.PriceInfo(1, 1)) });
    }
    
    static void registerProfessions(final IForgeRegistry<VillagerRegistry.VillagerProfession> registry) {
        registry.register((IForgeRegistryEntry)new VillagerRegistry.VillagerProfession("vampirism:hunter_expert", "vampirism:textures/entity/villager_hunter_expert.png", "vampirism:textures/entity/villager_hunter_expert_zombie.png"));
        registry.register((IForgeRegistryEntry)new VillagerRegistry.VillagerProfession("vampirism:vampire_expert", "vampirism:textures/entity/villager_vampire_expert.png", "vampirism:textures/entity/villager_vampire_expert_zombie.png"));
    }
    
    static {
        profession_hunter_expert = UtilLib.getNull();
        profession_vampire_expert = UtilLib.getNull();
    }
}
