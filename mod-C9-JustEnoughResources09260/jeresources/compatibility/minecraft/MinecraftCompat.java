// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.compatibility.minecraft;

import java.util.Map;
import net.minecraft.item.ItemSeeds;
import jeresources.entry.PlantEntry;
import jeresources.api.drop.PlantDrop;
import net.minecraft.item.ItemSeedFood;
import jeresources.api.distributions.DistributionUnderWater;
import jeresources.api.restrictions.DimensionRestriction;
import jeresources.api.restrictions.Restriction;
import jeresources.api.restrictions.BiomeRestriction;
import jeresources.api.distributions.DistributionSquare;
import jeresources.api.distributions.DistributionBase;
import jeresources.entry.WorldGenEntry;
import net.minecraft.init.Items;
import jeresources.api.drop.LootDrop;
import jeresources.api.distributions.DistributionTriangular;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import jeresources.entry.DungeonEntry;
import net.minecraft.world.storage.loot.LootTableManager;
import net.minecraft.world.World;
import net.minecraft.entity.monster.EntityShulker;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.monster.EntityElderGuardian;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.passive.EntityBat;
import java.util.function.Consumer;
import jeresources.entry.MobEntry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityLivingBase;
import jeresources.util.LootTableHelper;
import jeresources.compatibility.CompatBase;

public class MinecraftCompat extends CompatBase
{
    @Override
    public void init(final boolean worldGen) {
        this.registerVanillaMobs();
        this.registerDungeonLoot();
        if (worldGen) {
            this.registerOres();
        }
        this.registerVanillaPlants();
    }
    
    private void registerVanillaMobs() {
        final World world = CompatBase.getWorld();
        final LootTableManager manager = LootTableHelper.getManager(world);
        LootTableHelper.getAllMobLootTables(world).entrySet().stream().map(entry -> new MobEntry(entry.getValue(), manager.func_186521_a((ResourceLocation)entry.getKey()))).forEach((Consumer<? super Object>)this::registerMob);
        this.registerMobRenderHook((Class<? extends EntityLivingBase>)EntityBat.class, RenderHooks.BAT);
        this.registerMobRenderHook((Class<? extends EntityLivingBase>)EntityDragon.class, RenderHooks.ENDER_DRAGON);
        this.registerMobRenderHook((Class<? extends EntityLivingBase>)EntityElderGuardian.class, RenderHooks.ELDER_GUARDIAN);
        this.registerMobRenderHook((Class<? extends EntityLivingBase>)EntitySquid.class, RenderHooks.SQUID);
        this.registerMobRenderHook((Class<? extends EntityLivingBase>)EntityGiantZombie.class, RenderHooks.GIANT);
        this.registerMobRenderHook((Class<? extends EntityLivingBase>)EntityShulker.class, RenderHooks.SHULKER);
    }
    
    private void registerDungeonLoot() {
        final World world = CompatBase.getWorld();
        final LootTableManager manager = LootTableHelper.getManager(world);
        LootTableHelper.getAllChestLootTablesResourceLocations().stream().map(resourceLocation -> new DungeonEntry(resourceLocation.func_110623_a(), manager.func_186521_a(resourceLocation))).forEach((Consumer<? super Object>)this::registerDungeonEntry);
    }
    
    private void registerOres() {
        this.registerWorldGen(new WorldGenEntry(new ItemStack(Blocks.field_150369_x), new DistributionTriangular(15, 15, 0.001f), true, new LootDrop[] { new LootDrop(new ItemStack(Items.field_151100_aR, 4, 4)) }));
        this.registerWorldGen(new WorldGenEntry(new ItemStack(Blocks.field_150366_p), new DistributionSquare(20, 8, 1, 64), new LootDrop[0]));
        this.registerWorldGen(new WorldGenEntry(new ItemStack(Blocks.field_150450_ax), new DistributionSquare(8, 7, 1, 16), true, new LootDrop[] { new LootDrop(new ItemStack(Items.field_151137_ax, 4)) }));
        this.registerWorldGen(new WorldGenEntry(new ItemStack(Blocks.field_150482_ag), new DistributionSquare(1, 7, 1, 16), true, new LootDrop[] { new LootDrop(new ItemStack(Items.field_151045_i)) }));
        this.registerWorldGen(new WorldGenEntry(new ItemStack(Blocks.field_150412_bA), new DistributionSquare(6, 1, 4, 32), new Restriction(BiomeRestriction.EXTREME_HILLS), true, new LootDrop[] { new LootDrop(new ItemStack(Items.field_151166_bC)) }));
        this.registerWorldGen(new WorldGenEntry(new ItemStack(Blocks.field_150352_o), new DistributionSquare(2, 8, 1, 32), new LootDrop[0]));
        this.registerWorldGen(new WorldGenEntry(new ItemStack(Blocks.field_150365_q), new DistributionSquare(20, 16, 1, 128), true, new LootDrop[] { new LootDrop(new ItemStack(Items.field_151044_h)) }));
        this.registerWorldGen(new WorldGenEntry(new ItemStack(Blocks.field_150449_bY), new DistributionSquare(20, 14, 1, 126), new Restriction(DimensionRestriction.NETHER), true, new LootDrop[] { new LootDrop(new ItemStack(Items.field_151128_bU, 4)) }));
        this.registerWorldGen(new WorldGenEntry(new ItemStack(Blocks.field_150435_aG), new DistributionUnderWater(0.0035f), new LootDrop[] { new LootDrop(new ItemStack(Items.field_151119_aD, 4)) }));
    }
    
    private void registerVanillaPlants() {
        final ItemSeedFood potatoPlant = (ItemSeedFood)Items.field_151174_bG;
        final PlantDrop potato = new PlantDrop(new ItemStack(Items.field_151174_bG), 1, 4);
        final PlantDrop poisonous = new PlantDrop(new ItemStack(Items.field_151170_bI), 0.02f);
        this.registerPlant(new PlantEntry((T)potatoPlant, new PlantDrop[] { potato, poisonous }));
        final ItemSeedFood carrotPlant = (ItemSeedFood)Items.field_151172_bF;
        final PlantDrop carrot = new PlantDrop(new ItemStack(Items.field_151172_bF), 1, 4);
        this.registerPlant(new PlantEntry((T)carrotPlant, new PlantDrop[] { carrot }));
        final ItemSeeds wheatPlant = (ItemSeeds)Items.field_151014_N;
        final PlantDrop wheat = new PlantDrop(new ItemStack(Items.field_151015_O), 1, 1);
        final PlantDrop seeds = new PlantDrop(new ItemStack(Items.field_151014_N), 0, 3);
        this.registerPlant(new PlantEntry((T)wheatPlant, new PlantDrop[] { wheat, seeds }));
        final ItemSeeds melonStem = (ItemSeeds)Items.field_151081_bc;
        final PlantDrop melonSlice = new PlantDrop(new ItemStack(Items.field_151127_ba), 3, 7);
        this.registerPlant(new PlantEntry((T)melonStem, new PlantDrop[] { melonSlice }));
        final ItemSeeds pumpkinStem = (ItemSeeds)Items.field_151080_bb;
        final PlantDrop pumpkin = new PlantDrop(new ItemStack(Blocks.field_150423_aK), 1, 1);
        this.registerPlant(new PlantEntry((T)pumpkinStem, new PlantDrop[] { pumpkin }));
    }
}
