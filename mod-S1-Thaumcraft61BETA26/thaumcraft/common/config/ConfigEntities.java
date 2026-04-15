// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.config;

import java.util.Iterator;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.util.Calendar;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.entity.EnumCreatureType;
import net.minecraftforge.common.BiomeManager;
import net.minecraft.world.biome.Biome;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.init.Enchantments;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.Block;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.blocks.BlocksTC;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import thaumcraft.api.items.ItemsTC;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import thaumcraft.common.entities.monster.tainted.EntityTaintSeedPrime;
import thaumcraft.common.entities.monster.tainted.EntityTaintSeed;
import thaumcraft.common.entities.monster.tainted.EntityTaintSwarm;
import thaumcraft.common.entities.monster.tainted.EntityTaintacleSmall;
import thaumcraft.common.entities.monster.tainted.EntityTaintacle;
import thaumcraft.common.entities.monster.tainted.EntityTaintCrawler;
import thaumcraft.common.entities.monster.EntityThaumicSlime;
import thaumcraft.common.entities.monster.EntityInhabitedZombie;
import thaumcraft.common.entities.monster.EntityEldritchCrab;
import thaumcraft.common.entities.monster.cult.EntityCultistCleric;
import thaumcraft.common.entities.monster.cult.EntityCultistKnight;
import thaumcraft.common.entities.monster.EntityEldritchGuardian;
import thaumcraft.common.entities.monster.EntityMindSpider;
import thaumcraft.common.entities.monster.EntityPech;
import thaumcraft.common.entities.monster.EntitySpellBat;
import thaumcraft.common.entities.monster.EntityFireBat;
import thaumcraft.common.entities.monster.EntityWisp;
import thaumcraft.common.entities.monster.EntityGiantBrainyZombie;
import thaumcraft.common.entities.monster.EntityBrainyZombie;
import thaumcraft.common.entities.monster.boss.EntityTaintacleGiant;
import thaumcraft.common.entities.monster.boss.EntityCultistLeader;
import thaumcraft.common.entities.monster.boss.EntityEldritchGolem;
import thaumcraft.common.entities.monster.boss.EntityEldritchWarden;
import thaumcraft.common.golems.EntityThaumcraftGolem;
import thaumcraft.common.entities.construct.EntityArcaneBore;
import thaumcraft.common.entities.construct.EntityTurretCrossbowAdvanced;
import thaumcraft.common.entities.construct.EntityTurretCrossbow;
import thaumcraft.common.entities.projectile.EntityFocusMine;
import thaumcraft.common.entities.projectile.EntityFocusCloud;
import thaumcraft.common.entities.projectile.EntityFocusProjectile;
import thaumcraft.common.entities.projectile.EntityCausalityCollapser;
import thaumcraft.common.entities.projectile.EntityGrapple;
import thaumcraft.common.entities.projectile.EntityGolemOrb;
import thaumcraft.common.entities.projectile.EntityBottleTaint;
import thaumcraft.common.entities.projectile.EntityEldritchOrb;
import thaumcraft.common.entities.projectile.EntityGolemDart;
import thaumcraft.common.entities.projectile.EntityAlumentum;
import thaumcraft.common.entities.EntityFallingTaint;
import thaumcraft.common.entities.EntityFollowingItem;
import thaumcraft.common.entities.EntitySpecialItem;
import thaumcraft.common.entities.EntityFluxRift;
import thaumcraft.common.entities.monster.cult.EntityCultistPortalLesser;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import thaumcraft.Thaumcraft;
import thaumcraft.common.entities.monster.boss.EntityCultistPortalGreater;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.registries.IForgeRegistry;
import java.util.HashMap;

public class ConfigEntities
{
    public static HashMap<Class, Integer> championModWhitelist;
    
    public static void initEntities(final IForgeRegistry<EntityEntry> iForgeRegistry) {
        int id = 0;
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "CultistPortalGreater"), (Class)EntityCultistPortalGreater.class, "CultistPortalGreater", id++, (Object)Thaumcraft.instance, 64, 20, false, 6842578, 32896);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "CultistPortalLesser"), (Class)EntityCultistPortalLesser.class, "CultistPortalLesser", id++, (Object)Thaumcraft.instance, 64, 20, false, 9438728, 6316242);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "FluxRift"), (Class)EntityFluxRift.class, "FluxRift", id++, (Object)Thaumcraft.instance, 64, 20, false);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "SpecialItem"), (Class)EntitySpecialItem.class, "SpecialItem", id++, (Object)Thaumcraft.instance, 64, 20, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "FollowItem"), (Class)EntityFollowingItem.class, "FollowItem", id++, (Object)Thaumcraft.instance, 64, 20, false);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "FallingTaint"), (Class)EntityFallingTaint.class, "FallingTaint", id++, (Object)Thaumcraft.instance, 64, 3, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "Alumentum"), (Class)EntityAlumentum.class, "Alumentum", id++, (Object)Thaumcraft.instance, 64, 20, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "GolemDart"), (Class)EntityGolemDart.class, "GolemDart", id++, (Object)Thaumcraft.instance, 64, 20, false);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "EldritchOrb"), (Class)EntityEldritchOrb.class, "EldritchOrb", id++, (Object)Thaumcraft.instance, 64, 20, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "BottleTaint"), (Class)EntityBottleTaint.class, "BottleTaint", id++, (Object)Thaumcraft.instance, 64, 20, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "GolemOrb"), (Class)EntityGolemOrb.class, "GolemOrb", id++, (Object)Thaumcraft.instance, 64, 3, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "Grapple"), (Class)EntityGrapple.class, "Grapple", id++, (Object)Thaumcraft.instance, 64, 20, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "CausalityCollapser"), (Class)EntityCausalityCollapser.class, "CausalityCollapser", id++, (Object)Thaumcraft.instance, 64, 20, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "FocusProjectile"), (Class)EntityFocusProjectile.class, "FocusProjectile", id++, (Object)Thaumcraft.instance, 64, 20, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "FocusCloud"), (Class)EntityFocusCloud.class, "FocusCloud", id++, (Object)Thaumcraft.instance, 64, 20, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "Focusmine"), (Class)EntityFocusMine.class, "Focusmine", id++, (Object)Thaumcraft.instance, 64, 20, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "TurretBasic"), (Class)EntityTurretCrossbow.class, "TurretBasic", id++, (Object)Thaumcraft.instance, 64, 3, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "TurretAdvanced"), (Class)EntityTurretCrossbowAdvanced.class, "TurretAdvanced", id++, (Object)Thaumcraft.instance, 64, 3, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "ArcaneBore"), (Class)EntityArcaneBore.class, "ArcaneBore", id++, (Object)Thaumcraft.instance, 64, 3, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "Golem"), (Class)EntityThaumcraftGolem.class, "Golem", id++, (Object)Thaumcraft.instance, 64, 3, true);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "EldritchWarden"), (Class)EntityEldritchWarden.class, "EldritchWarden", id++, (Object)Thaumcraft.instance, 64, 3, true, 6842578, 8421504);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "EldritchGolem"), (Class)EntityEldritchGolem.class, "EldritchGolem", id++, (Object)Thaumcraft.instance, 64, 3, true, 6842578, 8947848);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "CultistLeader"), (Class)EntityCultistLeader.class, "CultistLeader", id++, (Object)Thaumcraft.instance, 64, 3, true, 6842578, 9438728);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "TaintacleGiant"), (Class)EntityTaintacleGiant.class, "TaintacleGiant", id++, (Object)Thaumcraft.instance, 96, 3, false, 6842578, 10618530);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "BrainyZombie"), (Class)EntityBrainyZombie.class, "BrainyZombie", id++, (Object)Thaumcraft.instance, 64, 3, true, -16129, -16744448);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "GiantBrainyZombie"), (Class)EntityGiantBrainyZombie.class, "GiantBrainyZombie", id++, (Object)Thaumcraft.instance, 64, 3, true, -16129, -16760832);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "Wisp"), (Class)EntityWisp.class, "Wisp", id++, (Object)Thaumcraft.instance, 64, 3, false, -16129, -1);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "Firebat"), (Class)EntityFireBat.class, "Firebat", id++, (Object)Thaumcraft.instance, 64, 3, false, -16129, -806354944);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "Spellbat"), (Class)EntitySpellBat.class, "Spellbat", id++, (Object)Thaumcraft.instance, 64, 3, false, -16129, -806354944);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "Pech"), (Class)EntityPech.class, "Pech", id++, (Object)Thaumcraft.instance, 64, 3, true, -16129, -12582848);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "MindSpider"), (Class)EntityMindSpider.class, "MindSpider", id++, (Object)Thaumcraft.instance, 64, 3, true, 4996656, 4473924);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "EldritchGuardian"), (Class)EntityEldritchGuardian.class, "EldritchGuardian", id++, (Object)Thaumcraft.instance, 64, 3, true, 8421504, 0);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "CultistKnight"), (Class)EntityCultistKnight.class, "CultistKnight", id++, (Object)Thaumcraft.instance, 64, 3, true, 9438728, 128);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "CultistCleric"), (Class)EntityCultistCleric.class, "CultistCleric", id++, (Object)Thaumcraft.instance, 64, 3, true, 9438728, 8388608);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "EldritchCrab"), (Class)EntityEldritchCrab.class, "EldritchCrab", id++, (Object)Thaumcraft.instance, 64, 3, true, 8421504, 5570560);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "InhabitedZombie"), (Class)EntityInhabitedZombie.class, "InhabitedZombie", id++, (Object)Thaumcraft.instance, 64, 3, true, 8421504, 5570560);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "ThaumSlime"), (Class)EntityThaumicSlime.class, "ThaumSlime", id++, (Object)Thaumcraft.instance, 64, 3, true, 10618530, -32513);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "TaintCrawler"), (Class)EntityTaintCrawler.class, "TaintCrawler", id++, (Object)Thaumcraft.instance, 64, 3, true, 10618530, 3158064);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "Taintacle"), (Class)EntityTaintacle.class, "Taintacle", id++, (Object)Thaumcraft.instance, 64, 3, false, 10618530, 4469572);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "TaintacleTiny"), (Class)EntityTaintacleSmall.class, "TaintacleTiny", id++, (Object)Thaumcraft.instance, 64, 3, false);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "TaintSwarm"), (Class)EntityTaintSwarm.class, "TaintSwarm", id++, (Object)Thaumcraft.instance, 64, 3, false, 10618530, 16744576);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "TaintSeed"), (Class)EntityTaintSeed.class, "TaintSeed", id++, (Object)Thaumcraft.instance, 64, 20, false, 10618530, 4465237);
        EntityRegistry.registerModEntity(new ResourceLocation("thaumcraft", "TaintSeedPrime"), (Class)EntityTaintSeedPrime.class, "TaintSeedPrime", id++, (Object)Thaumcraft.instance, 64, 20, false, 10618530, 5583718);
        EntityPech.valuedItems.put(Item.func_150891_b(Items.field_151079_bi), 15);
        final ArrayList<List> forInv = new ArrayList<List>();
        forInv.add(Arrays.asList(1, new ItemStack(ItemsTC.clusters, 1, 0)));
        forInv.add(Arrays.asList(1, new ItemStack(ItemsTC.clusters, 1, 1)));
        forInv.add(Arrays.asList(1, new ItemStack(ItemsTC.clusters, 1, 6)));
        forInv.add(Arrays.asList(1, new ItemStack(ItemsTC.clusters, 1, 7)));
        if (ModConfig.foundCopperIngot) {
            forInv.add(Arrays.asList(1, new ItemStack(ItemsTC.clusters, 1, 2)));
        }
        if (ModConfig.foundTinIngot) {
            forInv.add(Arrays.asList(1, new ItemStack(ItemsTC.clusters, 1, 3)));
        }
        if (ModConfig.foundSilverIngot) {
            forInv.add(Arrays.asList(1, new ItemStack(ItemsTC.clusters, 1, 4)));
        }
        if (ModConfig.foundLeadIngot) {
            forInv.add(Arrays.asList(1, new ItemStack(ItemsTC.clusters, 1, 5)));
        }
        forInv.add(Arrays.asList(2, new ItemStack(Items.field_151072_bj)));
        forInv.add(Arrays.asList(2, new ItemStack(BlocksTC.saplingGreatwood)));
        forInv.add(Arrays.asList(2, new ItemStack(Items.field_185157_bK)));
        forInv.add(Arrays.asList(3, new ItemStack(Items.field_151062_by)));
        forInv.add(Arrays.asList(3, new ItemStack(Items.field_151062_by)));
        forInv.add(Arrays.asList(3, new ItemStack(Items.field_151153_ao, 1, 0)));
        forInv.add(Arrays.asList(4, new ItemStack(ItemsTC.thaumiumPick)));
        forInv.add(Arrays.asList(4, new ItemStack(ItemsTC.thaumiumAxe)));
        forInv.add(Arrays.asList(4, new ItemStack(ItemsTC.thaumiumHoe)));
        forInv.add(Arrays.asList(5, new ItemStack(Items.field_151153_ao, 1, 1)));
        forInv.add(Arrays.asList(5, new ItemStack(BlocksTC.saplingSilverwood)));
        forInv.add(Arrays.asList(5, new ItemStack(ItemsTC.curio, 1, 4)));
        EntityPech.tradeInventory.put(0, forInv);
        final ArrayList<List> forMag = new ArrayList<List>();
        forMag.add(Arrays.asList(1, ThaumcraftApiHelper.makeCrystal(Aspect.AIR)));
        forMag.add(Arrays.asList(1, ThaumcraftApiHelper.makeCrystal(Aspect.EARTH)));
        forMag.add(Arrays.asList(1, ThaumcraftApiHelper.makeCrystal(Aspect.FIRE)));
        forMag.add(Arrays.asList(1, ThaumcraftApiHelper.makeCrystal(Aspect.WATER)));
        forMag.add(Arrays.asList(1, ThaumcraftApiHelper.makeCrystal(Aspect.ORDER)));
        forMag.add(Arrays.asList(1, ThaumcraftApiHelper.makeCrystal(Aspect.ENTROPY)));
        forMag.add(Arrays.asList(2, new ItemStack((Item)Items.field_151068_bn, 1, 8193)));
        forMag.add(Arrays.asList(2, new ItemStack((Item)Items.field_151068_bn, 1, 8261)));
        forMag.add(Arrays.asList(2, ThaumcraftApiHelper.makeCrystal(Aspect.FLUX)));
        forMag.add(Arrays.asList(3, new ItemStack(Items.field_151062_by)));
        forMag.add(Arrays.asList(3, new ItemStack(Items.field_151062_by)));
        forMag.add(Arrays.asList(3, ThaumcraftApiHelper.makeCrystal(Aspect.AURA)));
        forMag.add(Arrays.asList(3, new ItemStack(Items.field_151153_ao, 1, 0)));
        forMag.add(Arrays.asList(4, new ItemStack(ItemsTC.clothBoots)));
        forMag.add(Arrays.asList(4, new ItemStack(ItemsTC.clothChest)));
        forMag.add(Arrays.asList(4, new ItemStack(ItemsTC.clothLegs)));
        forMag.add(Arrays.asList(5, new ItemStack(Items.field_151153_ao, 1, 1)));
        forMag.add(Arrays.asList(5, new ItemStack(ItemsTC.pechWand)));
        forMag.add(Arrays.asList(5, new ItemStack(ItemsTC.curio, 1, 4)));
        forMag.add(Arrays.asList(5, new ItemStack(ItemsTC.amuletVis, 1, 0)));
        forInv.add(Arrays.asList(5, new ItemStack(Items.field_190929_cY)));
        EntityPech.tradeInventory.put(1, forMag);
        final ArrayList<List> forArc = new ArrayList<List>();
        for (int a = 0; a < 15; ++a) {
            forArc.add(Arrays.asList(1, new ItemStack((Block)BlocksTC.candles.get(EnumDyeColor.func_176766_a(a)))));
        }
        forArc.add(Arrays.asList(2, new ItemStack(Items.field_151073_bk)));
        forInv.add(Arrays.asList(2, new ItemStack(Items.field_151111_aL)));
        forArc.add(Arrays.asList(2, ItemEnchantedBook.func_92111_a(new EnchantmentData(Enchantments.field_185309_u, 1))));
        forArc.add(Arrays.asList(3, new ItemStack(Items.field_151062_by)));
        forArc.add(Arrays.asList(3, new ItemStack(Items.field_151062_by)));
        forArc.add(Arrays.asList(3, new ItemStack(Items.field_151153_ao, 1, 0)));
        forArc.add(Arrays.asList(4, new ItemStack(ItemsTC.eldritchEye)));
        forArc.add(Arrays.asList(4, new ItemStack(Items.field_151153_ao, 1, 1)));
        forInv.add(Arrays.asList(4, new ItemStack(Items.field_185166_h)));
        forArc.add(Arrays.asList(5, new ItemStack(ItemsTC.baubles, 1, 3)));
        forArc.add(Arrays.asList(5, ItemEnchantedBook.func_92111_a(new EnchantmentData(Enchantments.field_185311_w, 1))));
        forArc.add(Arrays.asList(5, ItemEnchantedBook.func_92111_a(new EnchantmentData(Enchantments.field_185312_x, 1))));
        forArc.add(Arrays.asList(5, new ItemStack(ItemsTC.curio, 1, 4)));
        EntityPech.tradeInventory.put(2, forArc);
    }
    
    public static void postInitEntitySpawns() {
        final ArrayList<Biome> biomes = new ArrayList<Biome>();
        for (final BiomeManager.BiomeEntry be : BiomeManager.getBiomes(BiomeManager.BiomeType.WARM)) {
            biomes.add(be.biome);
        }
        for (final BiomeManager.BiomeEntry be : BiomeManager.getBiomes(BiomeManager.BiomeType.COOL)) {
            biomes.add(be.biome);
        }
        for (final BiomeManager.BiomeEntry be : BiomeManager.getBiomes(BiomeManager.BiomeType.ICY)) {
            biomes.add(be.biome);
        }
        for (final BiomeManager.BiomeEntry be : BiomeManager.getBiomes(BiomeManager.BiomeType.DESERT)) {
            biomes.add(be.biome);
        }
        final Biome[] allBiomes = biomes.toArray(new Biome[] { null });
        if (ModConfig.CONFIG_WORLD.allowSpawnAngryZombie) {
            for (final Biome bgb : biomes) {
                if (bgb != null && (bgb.func_76747_a(EnumCreatureType.MONSTER) != null & bgb.func_76747_a(EnumCreatureType.MONSTER).size() > 0)) {
                    EntityRegistry.addSpawn((Class)EntityBrainyZombie.class, 10, 1, 1, EnumCreatureType.MONSTER, new Biome[] { bgb });
                }
            }
        }
        if (ModConfig.CONFIG_WORLD.allowSpawnPech) {
            for (final Biome bgb : BiomeDictionary.getBiomes(BiomeDictionary.Type.MAGICAL)) {
                if (bgb != null && (bgb.func_76747_a(EnumCreatureType.MONSTER) != null & bgb.func_76747_a(EnumCreatureType.MONSTER).size() > 0)) {
                    EntityRegistry.addSpawn((Class)EntityPech.class, 10, 1, 1, EnumCreatureType.MONSTER, new Biome[] { bgb });
                }
            }
        }
        if (ModConfig.CONFIG_WORLD.allowSpawnFireBat) {
            EntityRegistry.addSpawn((Class)EntityFireBat.class, 10, 1, 2, EnumCreatureType.MONSTER, (Biome[])BiomeDictionary.getBiomes(BiomeDictionary.Type.NETHER).toArray(new Biome[0]));
            final Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            if (calendar.get(2) + 1 == 10 && calendar.get(5) == 31) {
                EntityRegistry.addSpawn((Class)EntityFireBat.class, 5, 1, 2, EnumCreatureType.MONSTER, (Biome[])biomes.toArray(allBiomes));
            }
        }
        if (ModConfig.CONFIG_WORLD.allowSpawnWisp) {
            EntityRegistry.addSpawn((Class)EntityWisp.class, 5, 1, 1, EnumCreatureType.MONSTER, (Biome[])BiomeDictionary.getBiomes(BiomeDictionary.Type.NETHER).toArray(new Biome[0]));
        }
        FMLInterModComms.sendMessage("Thaumcraft", "championWhiteList", "Zombie:0");
        FMLInterModComms.sendMessage("Thaumcraft", "championWhiteList", "Spider:0");
        FMLInterModComms.sendMessage("Thaumcraft", "championWhiteList", "Blaze:0");
        FMLInterModComms.sendMessage("Thaumcraft", "championWhiteList", "Enderman:0");
        FMLInterModComms.sendMessage("Thaumcraft", "championWhiteList", "Skeleton:0");
        FMLInterModComms.sendMessage("Thaumcraft", "championWhiteList", "Witch:1");
        FMLInterModComms.sendMessage("Thaumcraft", "championWhiteList", "Thaumcraft.EldritchCrab:0");
        FMLInterModComms.sendMessage("Thaumcraft", "championWhiteList", "Thaumcraft.Taintacle:2");
        FMLInterModComms.sendMessage("Thaumcraft", "championWhiteList", "Thaumcraft.InhabitedZombie:3");
    }
    
    static {
        ConfigEntities.championModWhitelist = new HashMap<Class, Integer>();
    }
}
