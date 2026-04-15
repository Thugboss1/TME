// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import java.util.Arrays;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Collections;
import net.minecraft.init.Items;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import net.minecraft.item.ItemStack;
import cofh.core.util.helpers.ItemHelper;

public class PluginTwilightForest extends PluginTEBase
{
    public static final String MOD_ID = "twilightforest";
    public static final String MOD_NAME = "Twilight Forest";
    
    public PluginTwilightForest() {
        super("twilightforest", "Twilight Forest");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack plantMossPatch = this.getItemStack("twilight_plant", 1, 0);
        final ItemStack plantMayapple = this.getItemStack("twilight_plant", 1, 1);
        final ItemStack plantCloverPatch = this.getItemStack("twilight_plant", 1, 2);
        final ItemStack plantFiddlehead = this.getItemStack("twilight_plant", 1, 3);
        final ItemStack plantMushgloom = this.getItemStack("twilight_plant", 1, 4);
        final ItemStack saplingTwilightOak = this.getItemStack("twilight_sapling", 1, 0);
        final ItemStack saplingCanopy = this.getItemStack("twilight_sapling", 1, 1);
        final ItemStack saplingMangrove = this.getItemStack("twilight_sapling", 1, 2);
        final ItemStack saplingDarkwood = this.getItemStack("twilight_sapling", 1, 3);
        final ItemStack saplingTimewood = this.getItemStack("twilight_sapling", 1, 5);
        final ItemStack saplingTranswood = this.getItemStack("twilight_sapling", 1, 6);
        final ItemStack saplingMinewood = this.getItemStack("twilight_sapling", 1, 7);
        final ItemStack saplingSortingwood = this.getItemStack("twilight_sapling", 1, 8);
        final ItemStack saplingRainbow = this.getItemStack("twilight_sapling", 1, 9);
        final ItemStack logTwilightOak = this.getItemStack("twilight_log", 1, 0);
        final ItemStack logCanopy = this.getItemStack("twilight_log", 1, 1);
        final ItemStack logMangrove = this.getItemStack("twilight_log", 1, 2);
        final ItemStack logDarkwood = this.getItemStack("twilight_log", 1, 3);
        final ItemStack logTimewood = this.getItemStack("magic_log", 1, 0);
        final ItemStack logTranswood = this.getItemStack("magic_log", 1, 1);
        final ItemStack logMinewood = this.getItemStack("magic_log", 1, 2);
        final ItemStack logSortingwood = this.getItemStack("magic_log", 1, 3);
        final int energy = 4800;
        InsolatorManager.addDefaultRecipe(plantMossPatch, ItemHelper.cloneStack(plantMossPatch, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(plantMayapple, ItemHelper.cloneStack(plantMayapple, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(plantCloverPatch, ItemHelper.cloneStack(plantCloverPatch, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(plantFiddlehead, ItemHelper.cloneStack(plantFiddlehead, 3), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultRecipe(plantMushgloom, ItemHelper.cloneStack(plantMushgloom, 2), ItemStack.field_190927_a, 0);
        InsolatorManager.addDefaultTreeRecipe(saplingTwilightOak, ItemHelper.cloneStack(logTwilightOak, 6), saplingTwilightOak);
        InsolatorManager.addDefaultTreeRecipe(saplingCanopy, ItemHelper.cloneStack(logCanopy, 6), saplingCanopy);
        InsolatorManager.addDefaultTreeRecipe(saplingMangrove, ItemHelper.cloneStack(logMangrove, 6), saplingMangrove);
        InsolatorManager.addDefaultTreeRecipe(saplingDarkwood, ItemHelper.cloneStack(logDarkwood, 6), saplingDarkwood);
        InsolatorManager.addDefaultTreeRecipe(energy * 2, saplingTimewood, ItemHelper.cloneStack(logTimewood, 6), saplingTimewood, 30);
        InsolatorManager.addDefaultTreeRecipe(energy * 2, saplingTranswood, ItemHelper.cloneStack(logTranswood, 6), saplingTranswood, 30);
        InsolatorManager.addDefaultTreeRecipe(energy * 2, saplingMinewood, ItemHelper.cloneStack(logMinewood, 6), saplingMinewood, 30);
        InsolatorManager.addDefaultTreeRecipe(energy * 2, saplingSortingwood, ItemHelper.cloneStack(logSortingwood, 6), saplingSortingwood, 30);
        InsolatorManager.addDefaultTreeRecipe(saplingRainbow, ItemHelper.cloneStack(logTwilightOak, 6), saplingRainbow);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:wild_boar", Collections.singletonList(new ItemStack(Items.field_151147_al, 3)), Collections.singletonList(70), 2);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:bighorn_sheep", Collections.singletonList(new ItemStack(Items.field_179561_bm, 2)), Collections.singletonList(80), 2);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:bunny", Arrays.asList(new ItemStack(Items.field_179555_bs), new ItemStack(Items.field_179558_bo), new ItemStack(Items.field_179556_br)), Arrays.asList(50, 50, 10), 2);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:deer", Arrays.asList(new ItemStack(Items.field_151116_aA, 2), this.getItemStack("raw_venison", 3, 0)), Arrays.asList(50, 70), 2);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:firefly", Collections.singletonList(new ItemStack(Items.field_151114_aO)), Collections.singletonList(5), 0);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:penguin", Collections.singletonList(new ItemStack(Items.field_151008_G, 2)), Collections.singletonList(50), 2);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:raven", Collections.singletonList(this.getItemStack("raven_feather", 2, 0)), Collections.singletonList(50), 2);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:squirrel", Collections.emptyList(), Collections.emptyList(), 2);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:tiny_bird", Collections.singletonList(new ItemStack(Items.field_151008_G, 2)), Collections.singletonList(50), 2);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:armored_giant", Collections.singletonList(this.getItemStack("giant_sword")), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:blockchain_goblin", Collections.singletonList(this.getItemStack("armor_shard", 2, 0)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:death_tome", Arrays.asList(new ItemStack(Items.field_151121_aF, 3), new ItemStack(Items.field_151122_aG)), Arrays.asList(90, 80), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:fire_beetle", Collections.singletonList(new ItemStack(Items.field_151016_H, 2)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:giant_miner", Collections.singletonList(this.getItemStack("giant_pickaxe")), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:goblin_knight_lower", Collections.singletonList(this.getItemStack("armor_shard", 2, 0)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:hedge_spider", Arrays.asList(new ItemStack(Items.field_151007_F, 2), new ItemStack(Items.field_151070_bp)), Arrays.asList(50, 25), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:helmet_crab", Arrays.asList(this.getItemStack("armor_shard", 2, 0), new ItemStack(Items.field_151115_aP)), Arrays.asList(50, 25), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:hostile_wolf", Collections.emptyList(), Collections.emptyList(), 2);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:ice_crystal", Collections.singletonList(new ItemStack(Items.field_151126_ay, 2)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:king_spider", Arrays.asList(new ItemStack(Items.field_151007_F, 2), new ItemStack(Items.field_151070_bp)), Arrays.asList(50, 25), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:kobold", Arrays.asList(new ItemStack(Items.field_151015_O, 2), new ItemStack(Items.field_151074_bl)), Arrays.asList(50, 25), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:mini_ghast", Arrays.asList(new ItemStack(Items.field_151073_bk), new ItemStack(Items.field_151016_H)), Arrays.asList(50, 50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:minotaur", Collections.singletonList(this.getItemStack("raw_meef", 1, 0)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:mist_wolf", Collections.emptyList(), Collections.emptyList(), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:mosquito_swarm", Collections.emptyList(), Collections.emptyList(), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:pinch_beetle", Collections.emptyList(), Collections.emptyList(), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:redcap", Collections.singletonList(new ItemStack(Items.field_151044_h, 2)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:redcap_sapper", Collections.singletonList(new ItemStack(Items.field_151044_h, 2)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:skeleton_druid", Arrays.asList(new ItemStack(Items.field_151103_aS, 2), this.getItemStack("torchberries", 2, 0)), Arrays.asList(50, 50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:slime_beetle", Collections.singletonList(new ItemStack(Items.field_151123_aH, 2)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:snow_guardian", Collections.singletonList(new ItemStack(Items.field_151126_ay, 2)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:stable_ice_core", Collections.singletonList(new ItemStack(Items.field_151126_ay, 2)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:swarm_spider", Arrays.asList(new ItemStack(Items.field_151007_F, 2), new ItemStack(Items.field_151070_bp)), Arrays.asList(50, 25), 2);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:tower_broodling", Arrays.asList(new ItemStack(Items.field_151007_F, 2), new ItemStack(Items.field_151070_bp)), Arrays.asList(50, 25), 3);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:tower_ghast", Arrays.asList(new ItemStack(Items.field_151073_bk), new ItemStack(Items.field_151016_H)), Arrays.asList(50, 50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:tower_golem", Arrays.asList(new ItemStack(Items.field_151042_j, 2), this.getItemStack("tower_wood", 2, 0)), Arrays.asList(50, 50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:tower_termite", Collections.singletonList(this.getItemStack("borer_essence", 2, 0)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:troll", Collections.singletonList(this.getItemStack("magic_beans", 2, 0)), Collections.singletonList(2), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:unstable_ice_core", Collections.singletonList(new ItemStack(Items.field_151126_ay, 2)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:winter_wolf", Collections.singletonList(this.getItemStack("arctic_fur", 2, 0)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:wraith", Collections.singletonList(new ItemStack(Items.field_151114_aO, 2)), Collections.singletonList(50), 5);
        CentrifugeManager.addDefaultMobRecipe("twilightforest:yeti", Collections.singletonList(this.getItemStack("arctic_fur", 2, 0)), Collections.singletonList(50), 5);
    }
}
