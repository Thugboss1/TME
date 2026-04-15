// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import forestry.core.render.TextureManagerForestry;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import forestry.core.models.ModelManager;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraft.command.ICommand;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import forestry.core.network.PacketRegistryCore;
import forestry.core.network.IPacketRegistry;
import forestry.api.recipes.IHygroregulatorManager;
import java.util.List;
import forestry.core.items.ItemRegistryFluids;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import forestry.core.items.EnumContainerType;
import forestry.core.fluids.Fluids;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.modules.ModuleHelper;
import net.minecraftforge.oredict.OreDictionary;
import forestry.api.core.ForestryAPI;
import forestry.core.config.Config;
import forestry.core.recipes.RecipeUtil;
import forestry.core.blocks.EnumResourceType;
import forestry.api.storage.ICrateRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import forestry.core.blocks.BlockBogEarth;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import forestry.api.storage.StorageManager;
import forestry.core.proxy.Proxies;
import forestry.core.utils.ForestryModEnvWarningCallable;
import forestry.core.commands.CommandListAlleles;
import forestry.core.commands.SubCommand;
import forestry.core.commands.CommandModules;
import net.minecraftforge.common.MinecraftForge;
import forestry.core.owner.GameProfileDataSerializer;
import forestry.api.recipes.RecipeManagers;
import forestry.core.recipes.HygroregulatorManager;
import forestry.api.multiblock.MultiblockManager;
import forestry.core.multiblock.MultiblockLogicFactory;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.functions.LootFunctionManager;
import forestry.core.loot.SetSpeciesNBT;
import forestry.core.genetics.alleles.AlleleFactory;
import forestry.core.utils.ClimateUtil;
import forestry.api.genetics.AlleleManager;
import forestry.core.genetics.alleles.AlleleRegistry;
import forestry.core.circuits.CircuitRegistry;
import forestry.api.circuits.ChipsetManager;
import forestry.core.circuits.SolderManager;
import java.util.Collections;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import com.google.common.base.Preconditions;
import forestry.core.blocks.BlockRegistryCore;
import javax.annotation.Nullable;
import forestry.core.items.ItemRegistryCore;
import forestry.core.commands.RootCommand;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "core", name = "Core", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.core.description", coreModule = true)
public class ModuleCore extends BlankForestryModule
{
    public static final RootCommand rootCommand;
    @Nullable
    public static ItemRegistryCore items;
    @Nullable
    private static BlockRegistryCore blocks;
    
    public static ItemRegistryCore getItems() {
        Preconditions.checkNotNull((Object)ModuleCore.items);
        return ModuleCore.items;
    }
    
    public static BlockRegistryCore getBlocks() {
        Preconditions.checkNotNull((Object)ModuleCore.blocks);
        return ModuleCore.blocks;
    }
    
    @Override
    public boolean canBeDisabled() {
        return false;
    }
    
    @Override
    public Set<ResourceLocation> getDependencyUids() {
        return Collections.emptySet();
    }
    
    @Override
    public void setupAPI() {
        ChipsetManager.solderManager = new SolderManager();
        ChipsetManager.circuitRegistry = new CircuitRegistry();
        final AlleleRegistry alleleRegistry = (AlleleRegistry)(AlleleManager.alleleRegistry = new AlleleRegistry());
        AlleleManager.climateHelper = new ClimateUtil();
        AlleleManager.alleleFactory = new AlleleFactory();
        alleleRegistry.initialize();
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new SetSpeciesNBT.Serializer());
        MultiblockManager.logicFactory = new MultiblockLogicFactory();
        RecipeManagers.hygroregulatorManager = new HygroregulatorManager();
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleCore.items = new ItemRegistryCore();
        ModuleCore.blocks = new BlockRegistryCore();
    }
    
    @Override
    public void preInit() {
        GameProfileDataSerializer.register();
        MinecraftForge.EVENT_BUS.register((Object)this);
        MinecraftForge.EVENT_BUS.register((Object)new ClimateHandlerServer());
        ModuleCore.rootCommand.addChildCommand(new CommandModules());
        ModuleCore.rootCommand.addChildCommand(new CommandListAlleles());
    }
    
    @Override
    public void doInit() {
        final BlockRegistryCore blocks = getBlocks();
        blocks.analyzer.init();
        blocks.escritoire.init();
        ForestryModEnvWarningCallable.register();
        Proxies.render.initRendering();
    }
    
    @Override
    public ISaveEventHandler getSaveEventHandler() {
        return new SaveEventHandlerCore();
    }
    
    @Override
    public void registerCrates() {
        final ICrateRegistry crateRegistry = StorageManager.crateRegistry;
        final ItemRegistryCore items = getItems();
        crateRegistry.registerCrate(items.peat);
        crateRegistry.registerCrate(items.apatite);
        crateRegistry.registerCrate(items.fertilizerCompound);
        crateRegistry.registerCrate(items.mulch);
        crateRegistry.registerCrate(items.phosphor);
        crateRegistry.registerCrate(items.ash);
        crateRegistry.registerCrate("ingotTin");
        crateRegistry.registerCrate("ingotCopper");
        crateRegistry.registerCrate("ingotBronze");
        final BlockRegistryCore blocks = getBlocks();
        crateRegistry.registerCrate(blocks.humus);
        crateRegistry.registerCrate(blocks.bogEarth.get(BlockBogEarth.SoilType.BOG_EARTH, 1));
        crateRegistry.registerCrate("cropWheat");
        crateRegistry.registerCrate(Items.field_151106_aX);
        crateRegistry.registerCrate("dustRedstone");
        crateRegistry.registerCrate(new ItemStack(Items.field_151100_aR, 1, 4));
        crateRegistry.registerCrate("sugarcane");
        crateRegistry.registerCrate(Items.field_151119_aD);
        crateRegistry.registerCrate("dustGlowstone");
        crateRegistry.registerCrate(Items.field_151034_e);
        crateRegistry.registerCrate(new ItemStack(Items.field_151075_bm));
        crateRegistry.registerCrate(new ItemStack(Items.field_151044_h, 1, 1));
        crateRegistry.registerCrate(new ItemStack(Items.field_151044_h, 1, 0));
        crateRegistry.registerCrate(Items.field_151014_N);
        crateRegistry.registerCrate("cropPotato");
        crateRegistry.registerCrate("cropCarrot");
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150364_r, 1, 0));
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150364_r, 1, 1));
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150364_r, 1, 2));
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150364_r, 1, 3));
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150363_s, 1, 0));
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150363_s, 1, 1));
        crateRegistry.registerCrate("cobblestone");
        crateRegistry.registerCrate("dirt");
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150346_d, 1, 2));
        crateRegistry.registerCrate("stone");
        crateRegistry.registerCrate("stoneGranite");
        crateRegistry.registerCrate("stoneDiorite");
        crateRegistry.registerCrate("stoneAndesite");
        crateRegistry.registerCrate("blockPrismarine");
        crateRegistry.registerCrate("blockPrismarineBrick");
        crateRegistry.registerCrate("blockPrismarineDark");
        crateRegistry.registerCrate(Blocks.field_150336_V);
        crateRegistry.registerCrate("blockCactus");
        crateRegistry.registerCrate(new ItemStack((Block)Blocks.field_150354_m, 1, 0));
        crateRegistry.registerCrate(new ItemStack((Block)Blocks.field_150354_m, 1, 1));
        crateRegistry.registerCrate("obsidian");
        crateRegistry.registerCrate("netherrack");
        crateRegistry.registerCrate(Blocks.field_150425_aM);
        crateRegistry.registerCrate(Blocks.field_150322_A);
        crateRegistry.registerCrate(Blocks.field_150385_bj);
        crateRegistry.registerCrate((Block)Blocks.field_150391_bh);
        crateRegistry.registerCrate("gravel");
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150345_g, 1, 0));
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150345_g, 1, 1));
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150345_g, 1, 2));
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150345_g, 1, 3));
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150345_g, 1, 4));
        crateRegistry.registerCrate(new ItemStack(Blocks.field_150345_g, 1, 5));
    }
    
    @Override
    public void registerRecipes() {
        final BlockRegistryCore blocks = getBlocks();
        final ItemRegistryCore items = getItems();
        final ItemRegistryFluids fluidItems = ModuleFluids.getItems();
        RecipeUtil.addSmelting(blocks.resources.get(EnumResourceType.APATITE, 1), items.apatite, 0.5f);
        RecipeUtil.addSmelting(blocks.resources.get(EnumResourceType.COPPER, 1), items.ingotCopper, 0.5f);
        RecipeUtil.addSmelting(blocks.resources.get(EnumResourceType.TIN, 1), items.ingotTin, 0.5f);
        RecipeUtil.addSmelting(new ItemStack((Item)items.peat), items.ash, 0.0f);
        if (Config.isCraftingBronzeEnabled()) {
            final ItemStack ingotBronze = items.ingotBronze.func_77946_l();
            ingotBronze.func_190920_e(4);
            RecipeUtil.addShapelessRecipe("bronze_ingot", ingotBronze, "ingotTin", "ingotCopper", "ingotCopper", "ingotCopper");
        }
        RecipeUtil.addRecipe("sturdy_casing", items.sturdyCasing, "###", "# #", "###", '#', "ingotBronze");
        final int canAmount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.can");
        final ItemStack canOutput = fluidItems.canEmpty.getItemStack(canAmount);
        RecipeUtil.addRecipe("tin_can", canOutput, " # ", "# #", '#', "ingotTin");
        final int outputCapsuleAmount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.capsule");
        if (outputCapsuleAmount > 0) {
            final ItemStack capsule = fluidItems.waxCapsuleEmpty.getItemStack(outputCapsuleAmount);
            RecipeUtil.addRecipe("wax_capsule", capsule, "###", '#', items.beeswax);
        }
        final int outputRefractoryAmount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.refractory");
        if (outputRefractoryAmount > 0) {
            final ItemStack capsule2 = fluidItems.refractoryEmpty.getItemStack(outputRefractoryAmount);
            RecipeUtil.addRecipe("refractory_capsule", capsule2, "###", '#', items.refractoryWax);
        }
        final List<ItemStack> stoneGear = (List<ItemStack>)OreDictionary.getOres("gearStone");
        Object gearCenter;
        if (!stoneGear.isEmpty()) {
            gearCenter = "gearStone";
        }
        else {
            gearCenter = "ingotCopper";
        }
        RecipeUtil.addRecipe("gear_bronze", items.gearBronze, " # ", "#X#", " # ", '#', "ingotBronze", 'X', gearCenter);
        RecipeUtil.addRecipe("gear_copper", items.gearCopper, " # ", "#X#", " # ", '#', "ingotCopper", 'X', gearCenter);
        RecipeUtil.addRecipe("gear_tin", items.gearTin, " # ", "#X#", " # ", '#', "ingotTin", 'X', gearCenter);
        RecipeUtil.addRecipe("bronze_pickaxe", items.bronzePickaxe, " X ", " X ", "###", '#', "ingotBronze", 'X', "stickWood");
        RecipeUtil.addRecipe("bronze_shovel", items.bronzeShovel, " X ", " X ", " # ", '#', "ingotBronze", 'X', "stickWood");
        RecipeUtil.addShapelessRecipe("pickaxe_kit", items.kitPickaxe, items.bronzePickaxe, items.carton);
        RecipeUtil.addShapelessRecipe("shovel_kit", items.kitShovel, items.bronzeShovel, items.carton);
        RecipeUtil.addRecipe("spectacles", (Item)items.spectacles, " X ", "Y Y", 'X', "ingotBronze", 'Y', "paneGlass");
        RecipeUtil.addRecipe("wrench", items.wrench, "# #", " # ", " # ", '#', "ingotBronze");
        RecipeUtil.addRecipe("silk_wisp_to_web", new ItemStack(Blocks.field_150321_G, 4), "# #", " # ", "# #", '#', items.craftingMaterial.getSilkWisp());
        if (ModuleHelper.isEnabled("factory")) {
            RecipeManagers.carpenterManager.addRecipe(100, new FluidStack(FluidRegistry.WATER, 2000), ItemStack.field_190927_a, items.portableAlyzer.getItemStack(), "X#X", "X#X", "RDR", '#', "paneGlass", 'X', "ingotTin", 'R', "dustRedstone", 'D', "gemDiamond");
            final FluidStack biomass = Fluids.BIOMASS.getFluid(150);
            if (biomass != null) {
                RecipeManagers.squeezerManager.addRecipe(8, items.craftingMaterial.getCamouflagedPaneling(1), biomass);
            }
        }
        else {
            RecipeUtil.addRecipe("portable_alyzer", items.portableAlyzer.getItemStack(), "X#X", "X#X", "RDR", '#', "paneGlass", 'X', "ingotTin", 'R', "dustRedstone", 'D', "gemDiamond");
            if (Fluids.BIOMASS.getFluid() != null) {
                RecipeUtil.addShapelessRecipe("camouflaged_paneling", ModuleFluids.getItems().getContainer(EnumContainerType.CAPSULE, Fluids.BIOMASS), items.craftingMaterial.getCamouflagedPaneling(1));
            }
        }
        RecipeUtil.addRecipe("analyzer", blocks.analyzer, "XTX", " Y ", "X X", 'Y', items.sturdyCasing, 'T', items.portableAlyzer, 'X', "ingotBronze");
        final int compostWheatAmount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.compost.wheat");
        if (compostWheatAmount > 0) {
            final ItemStack compost = items.compost.getItemStack(compostWheatAmount);
            RecipeUtil.addRecipe("wheat_to_compost", compost, " X ", "X#X", " X ", '#', Blocks.field_150346_d, 'X', "cropWheat");
        }
        final int compostAshAmount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.compost.ash");
        if (compostAshAmount > 0) {
            final ItemStack compost2 = items.compost.getItemStack(compostAshAmount);
            RecipeUtil.addRecipe("ash_to_compost", compost2, " X ", "X#X", " X ", '#', Blocks.field_150346_d, 'X', "dustAsh");
        }
        final int fertilizerApatiteAmount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.fertilizer.apatite");
        if (fertilizerApatiteAmount > 0) {
            final ItemStack fertilizer = items.fertilizerCompound.getItemStack(fertilizerApatiteAmount);
            RecipeUtil.addRecipe("sand_to_fertilizer", fertilizer, " # ", " X ", " # ", '#', "sand", 'X', "gemApatite");
        }
        final int fertilizerAshAmount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.fertilizer.ash");
        if (fertilizerAshAmount > 0) {
            final ItemStack fertilizer2 = items.fertilizerCompound.getItemStack(fertilizerAshAmount);
            RecipeUtil.addRecipe("ash_to_fertilizer", fertilizer2, "###", "#X#", "###", '#', "dustAsh", 'X', "gemApatite");
        }
        final int humusCompostAmount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.humus.compost");
        if (humusCompostAmount > 0) {
            final ItemStack humus = new ItemStack((Block)blocks.humus, humusCompostAmount);
            RecipeUtil.addRecipe("compost_humus", humus, "###", "#X#", "###", '#', Blocks.field_150346_d, 'X', items.compost);
        }
        final int humusFertilizerAmount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.humus.fertilizer");
        if (humusFertilizerAmount > 0) {
            final ItemStack humus2 = new ItemStack((Block)blocks.humus, humusFertilizerAmount);
            RecipeUtil.addRecipe("fertilizer_humus", humus2, "###", "#X#", "###", '#', Blocks.field_150346_d, 'X', items.fertilizerCompound);
        }
        final int bogEarthOutputBucket = ForestryAPI.activeMode.getIntegerSetting("recipe.output.bogearth.bucket");
        if (bogEarthOutputBucket > 0) {
            final ItemStack bogEarth = blocks.bogEarth.get(BlockBogEarth.SoilType.BOG_EARTH, bogEarthOutputBucket);
            RecipeUtil.addRecipe("bucket_bog_earth", bogEarth, "#Y#", "YXY", "#Y#", '#', Blocks.field_150346_d, 'X', Items.field_151131_as, 'Y', "sand");
        }
        final int bogEarthOutputCan = ForestryAPI.activeMode.getIntegerSetting("recipe.output.bogearth.can");
        if (bogEarthOutputCan > 0) {
            final ItemStack bogEarth2 = blocks.bogEarth.get(BlockBogEarth.SoilType.BOG_EARTH, bogEarthOutputCan);
            final ItemStack canWater = fluidItems.getContainer(EnumContainerType.CAN, FluidRegistry.WATER);
            final ItemStack waxCapsuleWater = fluidItems.getContainer(EnumContainerType.CAPSULE, FluidRegistry.WATER);
            final ItemStack refractoryWater = fluidItems.getContainer(EnumContainerType.REFRACTORY, FluidRegistry.WATER);
            RecipeUtil.addRecipe("can_bog_earth", bogEarth2, "#Y#", "YXY", "#Y#", '#', Blocks.field_150346_d, 'X', canWater, 'Y', "sand");
            RecipeUtil.addRecipe("capsule_bog_earth", bogEarth2, "#Y#", "YXY", "#Y#", '#', Blocks.field_150346_d, 'X', waxCapsuleWater, 'Y', "sand");
            RecipeUtil.addRecipe("refractory_capsule_bog_earth", bogEarth2, "#Y#", "YXY", "#Y#", '#', Blocks.field_150346_d, 'X', refractoryWater, 'Y', "sand");
        }
        RecipeUtil.addRecipe("silk_to_string", new ItemStack(Items.field_151007_F), "#", "#", "#", '#', items.craftingMaterial.getSilkWisp());
        RecipeUtil.addRecipe("pipette", items.pipette, "  #", " X ", "X  ", 'X', "paneGlass", '#', new ItemStack(Blocks.field_150325_L, 1, 32767));
        RecipeUtil.addRecipe("apatite_block", blocks.resourceStorageApatite, "###", "###", "###", '#', "gemApatite");
        RecipeUtil.addShapelessRecipe("block_to_apatite", new ItemStack((Item)items.apatite, 9), "blockApatite");
        RecipeUtil.addRecipe("copper_block", blocks.resourceStorageCopper, "###", "###", "###", '#', "ingotCopper");
        final ItemStack ingotCopper = items.ingotCopper.func_77946_l();
        ingotCopper.func_190920_e(9);
        RecipeUtil.addShapelessRecipe("block_to_copper", ingotCopper, "blockCopper");
        RecipeUtil.addRecipe("tin_block", blocks.resourceStorageTin, "###", "###", "###", '#', "ingotTin");
        final ItemStack ingotTin = items.ingotTin.func_77946_l();
        ingotTin.func_190920_e(9);
        RecipeUtil.addShapelessRecipe("block_to_tin", ingotTin, "blockTin");
        RecipeUtil.addRecipe("bronze_block", blocks.resourceStorageBronze, "###", "###", "###", '#', "ingotBronze");
        final ItemStack ingotBronze2 = items.ingotBronze.func_77946_l();
        ingotBronze2.func_190920_e(9);
        RecipeUtil.addShapelessRecipe("block_to_bronze", ingotBronze2, "blockBronze");
        if (!ModuleHelper.isEnabled("charcoal")) {
            RecipeUtil.addSmelting(new ItemStack((Item)items.ash, 2), new ItemStack(Items.field_151044_h, 1, 1), 0.15f);
        }
        RecipeUtil.addRecipe("ash_brick", blocks.ashBrick, "A#A", "# #", "A#A", '#', Items.field_151118_aC, 'A', "dustAsh");
        RecipeUtil.addRecipe("ash_stairs", (Block)blocks.ashStairs, true, "#  ", "## ", "###", '#', Items.field_151118_aC);
        if (!ModuleHelper.isEnabled("apiculture")) {
            RecipeManagers.centrifugeManager.addRecipe(5, new ItemStack(Items.field_151007_F), (Map<ItemStack, Float>)ImmutableMap.of((Object)items.craftingMaterial.getSilkWisp(), (Object)0.15f));
        }
        final IHygroregulatorManager hygroManager = RecipeManagers.hygroregulatorManager;
        if (hygroManager != null) {
            hygroManager.addRecipe(new FluidStack(FluidRegistry.WATER, 1), 1, -0.005f, 0.01f);
            hygroManager.addRecipe(new FluidStack(FluidRegistry.LAVA, 1), 10, 0.005f, -0.01f);
            if (Fluids.ICE.getFluid() != null) {
                hygroManager.addRecipe(Fluids.ICE.getFluid(1), 10, -0.01f, 0.02f);
            }
        }
    }
    
    @Override
    public IPacketRegistry getPacketRegistry() {
        return new PacketRegistryCore();
    }
    
    @Override
    public boolean processIMCMessage(final FMLInterModComms.IMCMessage message) {
        if (message.key.equals("blacklist-ores-dimension")) {
            final int[] func_74759_k;
            final int[] dims = func_74759_k = message.getNBTValue().func_74759_k("dimensions");
            for (final int dim : func_74759_k) {
                Config.blacklistOreDim(dim);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public IPickupHandler getPickupHandler() {
        return new PickupHandlerCore();
    }
    
    @Override
    public ICommand[] getConsoleCommands() {
        return new ICommand[] { (ICommand)ModuleCore.rootCommand };
    }
    
    @Override
    public void getHiddenItems(final List<ItemStack> hiddenItems) {
        hiddenItems.add(new ItemStack((Item)getItems().researchNote));
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onBakeModels(final ModelBakeEvent event) {
        ModelManager.getInstance().onBakeModels(event);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void registerSprites(final TextureStitchEvent.Pre event) {
        TextureManagerForestry.getInstance().registerSprites();
    }
    
    static {
        rootCommand = new RootCommand();
    }
}
