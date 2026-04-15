// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology;

import com.google.common.collect.Maps;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.lepidopterology.render.ModelButterflyItem;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraft.block.Block;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import forestry.core.utils.ItemStackUtil;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import forestry.api.lepidopterology.IAlleleButterflyCocoon;
import net.minecraftforge.common.config.Property;
import java.util.Iterator;
import java.util.List;
import forestry.core.utils.Log;
import forestry.core.utils.Translator;
import java.util.Collections;
import forestry.api.genetics.IAllele;
import com.google.common.collect.Lists;
import forestry.core.config.LocalizedConfiguration;
import forestry.lepidopterology.worldgen.CocoonDecorator;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.IChunkGenerator;
import java.io.File;
import forestry.Forestry;
import net.minecraftforge.oredict.RecipeSorter;
import forestry.lepidopterology.recipes.MatingRecipe;
import forestry.api.arboriculture.ILeafTickHandler;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.entity.Entity;
import forestry.core.utils.EntityUtil;
import forestry.lepidopterology.entities.EntityButterfly;
import forestry.core.commands.SubCommand;
import forestry.lepidopterology.commands.CommandButterfly;
import forestry.core.ModuleCore;
import net.minecraft.tileentity.TileEntity;
import forestry.core.tiles.TileUtil;
import forestry.lepidopterology.tiles.TileCocoon;
import java.util.HashSet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import forestry.modules.ModuleHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import forestry.api.genetics.AlleleSpeciesRegisterEvent;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import forestry.lepidopterology.genetics.MothDefinition;
import forestry.lepidopterology.genetics.ButterflyDefinition;
import forestry.lepidopterology.genetics.alleles.ButterflyAlleles;
import forestry.lepidopterology.genetics.ButterflyBranchDefinition;
import net.minecraftforge.common.MinecraftForge;
import forestry.lepidopterology.genetics.ButterflyMutationFactory;
import forestry.lepidopterology.genetics.ButterflyFactory;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.lepidopterology.genetics.ButterflyRoot;
import com.google.common.base.Preconditions;
import forestry.lepidopterology.blocks.BlockRegistryLepidopterology;
import javax.annotation.Nullable;
import forestry.lepidopterology.items.ItemRegistryLepidopterology;
import java.util.Map;
import net.minecraftforge.fml.common.SidedProxy;
import forestry.lepidopterology.proxy.ProxyLepidopterology;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "lepidopterology", name = "Lepidopterology", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.lepidopterology.description")
public class ModuleLepidopterology extends BlankForestryModule
{
    @SidedProxy(clientSide = "forestry.lepidopterology.proxy.ProxyLepidopterologyClient", serverSide = "forestry.lepidopterology.proxy.ProxyLepidopterology")
    public static ProxyLepidopterology proxy;
    private static final String CONFIG_CATEGORY = "lepidopterology";
    public static int spawnConstraint;
    public static int entityConstraint;
    public static int maxDistance;
    private static boolean allowPollination;
    public static final Map<String, Float> spawnRaritys;
    private static boolean spawnButterflysFromLeaves;
    private static boolean generateCocoons;
    private static float generateCocoonsAmount;
    private static float serumChance;
    private static float secondSerumChance;
    @Nullable
    private static ItemRegistryLepidopterology items;
    @Nullable
    private static BlockRegistryLepidopterology blocks;
    
    public static ItemRegistryLepidopterology getItems() {
        Preconditions.checkNotNull((Object)ModuleLepidopterology.items);
        return ModuleLepidopterology.items;
    }
    
    public static BlockRegistryLepidopterology getBlocks() {
        Preconditions.checkNotNull((Object)ModuleLepidopterology.blocks);
        return ModuleLepidopterology.blocks;
    }
    
    @Override
    public void setupAPI() {
        ButterflyManager.butterflyRoot = new ButterflyRoot();
        AlleleManager.alleleRegistry.registerSpeciesRoot(ButterflyManager.butterflyRoot);
        ButterflyManager.butterflyFactory = new ButterflyFactory();
        ButterflyManager.butterflyMutationFactory = new ButterflyMutationFactory();
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleLepidopterology.items = new ItemRegistryLepidopterology();
        ModuleLepidopterology.blocks = new BlockRegistryLepidopterology();
    }
    
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        ButterflyBranchDefinition.createAlleles();
        ButterflyAlleles.registerEffectAlleles();
        ButterflyDefinition.preInit();
        MothDefinition.preInit();
        MinecraftForge.EVENT_BUS.post((Event)new AlleleSpeciesRegisterEvent<Object>(ButterflyManager.butterflyRoot, IAlleleButterflySpecies.class));
        ModuleLepidopterology.proxy.preInitializeRendering();
        if (ModuleHelper.isEnabled("sorting")) {
            LepidopterologyFilterRule.init();
            LepidopterologyFilterRuleType.init();
        }
    }
    
    @Override
    public Set<ResourceLocation> getDependencyUids() {
        final Set<ResourceLocation> dependencyUids = new HashSet<ResourceLocation>();
        dependencyUids.add(new ResourceLocation("forestry", "core"));
        dependencyUids.add(new ResourceLocation("forestry", "arboriculture"));
        return dependencyUids;
    }
    
    @Override
    public void doInit() {
        final BlockRegistryLepidopterology blocks = getBlocks();
        TileUtil.registerTile(TileCocoon.class, "cocoon");
        ModuleCore.rootCommand.addChildCommand(new CommandButterfly());
        final ResourceLocation butterflyResourceLocation = new ResourceLocation("forestry", "butterflyGE");
        EntityUtil.registerEntity(butterflyResourceLocation, (Class<? extends Entity>)EntityButterfly.class, "butterflyGE", 0, 0, 16777215, 50, 1, true);
        MothDefinition.initMoths();
        ButterflyDefinition.initButterflies();
        ButterflyAlleles.createLoot();
        MinecraftForge.EVENT_BUS.post((Event)new AlleleSpeciesRegisterEvent<Object>(ButterflyManager.butterflyRoot, IAlleleButterflySpecies.class));
        blocks.butterflyChest.init();
        if (ModuleLepidopterology.spawnButterflysFromLeaves) {
            TreeManager.treeRoot.registerLeafTickHandler(new ButterflySpawner());
        }
        RecipeSorter.register("forestry:lepidopterologymating", (Class)MatingRecipe.class, RecipeSorter.Category.SHAPELESS, "before:minecraft:shapeless");
    }
    
    @Override
    public void postInit() {
        final File configFile = new File(Forestry.instance.getConfigFolder(), "lepidopterology.cfg");
        loadConfig(configFile);
    }
    
    @Override
    public void populateChunk(final IChunkGenerator chunkGenerator, final World world, final Random rand, final int chunkX, final int chunkZ, final boolean hasVillageGenerated) {
        if (ModuleLepidopterology.generateCocoons && ModuleLepidopterology.generateCocoonsAmount > 0.0) {
            CocoonDecorator.decorateCocoons(chunkGenerator, world, rand, chunkX, chunkZ, hasVillageGenerated);
        }
    }
    
    @Override
    public void populateChunkRetroGen(final World world, final Random rand, final int chunkX, final int chunkZ) {
        if (ModuleLepidopterology.generateCocoons && ModuleLepidopterology.generateCocoonsAmount > 0.0) {
            CocoonDecorator.decorateCocoons(world, rand, chunkX, chunkZ);
        }
    }
    
    private static void loadConfig(final File configFile) {
        final LocalizedConfiguration config = new LocalizedConfiguration(configFile, "1.1.0");
        ModuleLepidopterology.spawnConstraint = config.getIntLocalized("butterfly.entities", "spawn.limit", ModuleLepidopterology.spawnConstraint, 0, 500);
        ModuleLepidopterology.entityConstraint = config.getIntLocalized("butterfly.entities", "maximum", ModuleLepidopterology.entityConstraint, 0, 5000);
        ModuleLepidopterology.maxDistance = config.getIntLocalized("butterfly.entities", "maxDistance", ModuleLepidopterology.maxDistance, 0, 256);
        ModuleLepidopterology.allowPollination = config.getBooleanLocalized("butterfly.entities", "pollination", ModuleLepidopterology.allowPollination);
        ModuleLepidopterology.spawnButterflysFromLeaves = config.getBooleanLocalized("butterfly.entities", "spawn.leaves", ModuleLepidopterology.spawnButterflysFromLeaves);
        ModuleLepidopterology.generateCocoons = config.getBooleanLocalized("butterfly.cocoons", "generate", ModuleLepidopterology.generateCocoons);
        ModuleLepidopterology.generateCocoonsAmount = config.getFloatLocalized("butterfly.cocoons", "generate.amount", ModuleLepidopterology.generateCocoonsAmount, 0.0f, 10.0f);
        ModuleLepidopterology.serumChance = config.getFloatLocalized("butterfly.cocoons", "serum", ModuleLepidopterology.serumChance, 0.0f, 100.0f);
        ModuleLepidopterology.secondSerumChance = config.getFloatLocalized("butterfly.cocoons", "second.serum", ModuleLepidopterology.secondSerumChance, 0.0f, 100.0f);
        parseRarity(config);
        parseCooconLoots(config);
        config.save();
    }
    
    private static void parseRarity(final LocalizedConfiguration config) {
        final List<String> butterflyRarity = Lists.newArrayList();
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleButterflySpecies) {
                final IAlleleButterflySpecies species = (IAlleleButterflySpecies)allele;
                butterflyRarity.add(species.getUID() + ":" + species.getRarity());
            }
        }
        Collections.sort(butterflyRarity);
        final String[] defaultRaritys = butterflyRarity.toArray(new String[butterflyRarity.size()]);
        final Property rarityConf = config.get("butterfly.alleles", "rarity", defaultRaritys);
        rarityConf.setComment(Translator.translateToLocal("for.config.butterfly.alleles.rarity"));
        final String[] stringList;
        final String[] configRaritys = stringList = rarityConf.getStringList();
        for (final String rarity : stringList) {
            if (rarity.contains(":") && rarity.length() > 3) {
                final String[] raritys = rarity.split(":");
                try {
                    ModuleLepidopterology.spawnRaritys.put(raritys[0], Float.parseFloat(raritys[1]));
                }
                catch (final Exception e) {
                    Log.error("Failed to parse spawn rarity for butterfly. {}", rarity, e);
                }
            }
        }
    }
    
    private static void parseCooconLoots(final LocalizedConfiguration config) {
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleButterflyCocoon) {
                parseCooconLoot(config, (IAlleleButterflyCocoon)allele);
            }
        }
    }
    
    private static void parseCooconLoot(final LocalizedConfiguration config, final IAlleleButterflyCocoon cocoon) {
        final Map<ItemStack, Float> cooconLoot = new HashMap<ItemStack, Float>();
        final List<String> lootList = new ArrayList<String>();
        for (final Map.Entry<ItemStack, Float> entry : cocoon.getCocoonLoot().entrySet()) {
            String itemStackString = ItemStackUtil.getItemNameFromRegistryAsString(entry.getKey().func_77973_b());
            final int meta = entry.getKey().func_77952_i();
            if (meta != 32767) {
                itemStackString = itemStackString + ':' + meta;
            }
            lootList.add(itemStackString + ";" + entry.getValue());
        }
        Collections.sort(lootList);
        final String[] defaultLoot = lootList.toArray(new String[0]);
        final Property lootConf = config.get("butterfly.cocoons.alleles.loot", cocoon.getUID(), defaultLoot);
        lootConf.setComment(Translator.translateToLocal("for.config.butterfly.alleles.loot"));
        final String[] stringList;
        final String[] configLoot = stringList = lootConf.getStringList();
        for (final String loot : stringList) {
            if (loot.contains(";") && loot.length() > 3) {
                final String[] loots = loot.split(";");
                try {
                    final ItemStack itemStack = ItemStackUtil.parseItemStackString(loots[0], 32767);
                    if (itemStack != null) {
                        cooconLoot.put(itemStack, Float.parseFloat(loots[1]));
                    }
                }
                catch (final Exception e) {
                    Log.error("Failed to parse cocoon loot. {}", loot, e);
                }
            }
        }
        cocoon.clearLoot();
        for (final Map.Entry<ItemStack, Float> entry2 : cooconLoot.entrySet()) {
            cocoon.addLoot(entry2.getKey(), entry2.getValue());
        }
    }
    
    @Override
    public void registerRecipes() {
        final BlockRegistryLepidopterology blocks = getBlocks();
        final ItemRegistryLepidopterology items = getItems();
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)new MatingRecipe());
        RecipeUtil.addRecipe("butterfly_chest", blocks.butterflyChest, " # ", "XYX", "XXX", '#', "blockGlass", 'X', new ItemStack((Item)items.butterflyGE, 1, 32767), 'Y', "chestWood");
    }
    
    @Override
    public void getHiddenItems(final List<ItemStack> hiddenItems) {
        final BlockRegistryLepidopterology blocks = getBlocks();
        hiddenItems.add(new ItemStack((Block)blocks.cocoon));
        hiddenItems.add(new ItemStack((Block)blocks.solidCocoon));
    }
    
    public static boolean isPollinationAllowed() {
        return ModuleLepidopterology.allowPollination;
    }
    
    public static boolean isSpawnButterflysFromLeaves() {
        return ModuleLepidopterology.spawnButterflysFromLeaves;
    }
    
    public static boolean isGenerateCocoons() {
        return ModuleLepidopterology.generateCocoons;
    }
    
    public static float getGenerateCocoonsAmount() {
        return ModuleLepidopterology.generateCocoonsAmount;
    }
    
    public static float getSerumChance() {
        return ModuleLepidopterology.serumChance;
    }
    
    public static float getSecondSerumChance() {
        return ModuleLepidopterology.secondSerumChance;
    }
    
    @SubscribeEvent
    public void onEntityTravelToDimension(final EntityTravelToDimensionEvent event) {
        if (event.getEntity() instanceof EntityButterfly) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onModelBake(final ModelBakeEvent event) {
        ModelButterflyItem.onModelBake(event);
    }
    
    static {
        ModuleLepidopterology.spawnConstraint = 100;
        ModuleLepidopterology.entityConstraint = 1000;
        ModuleLepidopterology.maxDistance = 64;
        ModuleLepidopterology.allowPollination = true;
        spawnRaritys = Maps.newHashMap();
        ModuleLepidopterology.spawnButterflysFromLeaves = true;
        ModuleLepidopterology.generateCocoons = false;
        ModuleLepidopterology.generateCocoonsAmount = 1.0f;
        ModuleLepidopterology.serumChance = 0.55f;
        ModuleLepidopterology.secondSerumChance = 0.0f;
    }
}
