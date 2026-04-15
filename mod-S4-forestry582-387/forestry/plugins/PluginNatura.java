// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import forestry.api.farming.IFarmProperties;
import forestry.api.farming.IFarmRegistry;
import forestry.core.items.ItemRegistryCore;
import forestry.api.fuels.MoistenerFuel;
import forestry.api.fuels.FuelManager;
import forestry.core.ModuleCore;
import net.minecraft.block.properties.IProperty;
import forestry.farming.logic.farmables.FarmableAgingCrop;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import forestry.core.utils.ItemStackUtil;
import forestry.modules.ModuleHelper;
import net.minecraft.init.Blocks;
import forestry.api.recipes.RecipeManagers;
import forestry.api.storage.ICrateRegistry;
import com.google.common.collect.Iterables;
import forestry.api.storage.StorageManager;
import java.util.Iterator;
import forestry.core.utils.Log;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import java.util.function.Consumer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.ResourceLocation;
import forestry.farming.logic.farmables.FarmableVanillaMushroom;
import forestry.farming.logic.farmables.FarmableSapling;
import forestry.api.farming.IFarmable;
import forestry.farming.FarmRegistry;
import forestry.core.recipes.RecipeUtil;
import forestry.core.fluids.Fluids;
import forestry.api.core.ForestryAPI;
import java.util.Collection;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import forestry.core.utils.ModUtil;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "natura", name = "Natura", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.natura.description")
public class PluginNatura extends BlankForestryModule
{
    public static final String MOD_ID = "natura";
    @GameRegistry.ObjectHolder("natura:nether_green_large_glowshroom")
    private static final Block greenLargeGlowshroomBlock;
    @GameRegistry.ObjectHolder("natura:nether_blue_large_glowshroom")
    private static final Block blueLargeGlowshroomBlock;
    @GameRegistry.ObjectHolder("natura:nether_purple_large_glowshroom")
    private static final Block purpleLargeGlowshroomBlock;
    private static final ArrayList<ItemStack> fruits;
    private static final ArrayList<ItemStack> soups;
    private static final ArrayList<ItemStack> berries;
    private static final ArrayList<ItemStack> edibles;
    private static final ArrayList<ItemStack> seeds;
    private static final ArrayList<ItemStack> logs;
    private static final ArrayList<ItemStack> saplings;
    private static final ArrayList<ItemStack> shrooms;
    private static final ArrayList<ItemStack> materials;
    private static final ArrayList<ItemStack> crops;
    private static final ArrayList<ItemStack> cropBlocks;
    
    public PluginNatura() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public boolean isAvailable() {
        return ModUtil.isModLoaded("natura");
    }
    
    @Override
    public String getFailMessage() {
        return "Natura not found";
    }
    
    @SubscribeEvent
    public void registerItems(final RegistryEvent<Item> itemRegistryEvent) {
        final ItemStack potashApple = this.findPotashAppleInRegistry();
        final boolean hasMushroom = PluginNatura.blueLargeGlowshroomBlock != null && PluginNatura.greenLargeGlowshroomBlock != null && PluginNatura.purpleLargeGlowshroomBlock != null;
        ForgeRegistries.ITEMS.forEach(item -> {
            final ResourceLocation registryName = item.getRegistryName();
            if (registryName != null && registryName.func_110624_b().equals("natura")) {
                final String itemName = registryName.func_110623_a();
                if (itemName.matches("^.*_sapling\\d?$")) {
                    this.consumeSubItems(item, "saplings", PluginNatura.saplings);
                    RecipeUtil.addFermenterRecipes(new ItemStack(item, 1, 32767), ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.sapling"), Fluids.BIOMASS);
                    ItemStack[] windfall = new ItemStack[0];
                    if (itemName.endsWith("nether_sapling")) {
                        windfall = new ItemStack[] { potashApple };
                    }
                    FarmRegistry.getInstance();
                    final IFarmable[] farmablesArray = { null };
                    new FarmableSapling(new ItemStack(item), windfall);
                    final FarmableSapling farmableSapling;
                    final Object o;
                    farmablesArray[o] = farmableSapling;
                    final Object o2;
                    final String identifier;
                    ((FarmRegistry)o2).registerFarmables(identifier, farmablesArray);
                }
                else if (hasMushroom && itemName.matches("^.*nether_glowshroom\\d?$")) {
                    this.complexConsumeSubItems(item, "shrooms", subItem -> {
                        PluginNatura.shrooms.add(subItem);
                        Block largeShroomBlock;
                        if (subItem.func_77960_j() == PluginNatura.blueLargeGlowshroomBlock.func_180651_a(PluginNatura.blueLargeGlowshroomBlock.func_176223_P())) {
                            largeShroomBlock = PluginNatura.blueLargeGlowshroomBlock;
                        }
                        else if (subItem.func_77960_j() == PluginNatura.greenLargeGlowshroomBlock.func_180651_a(PluginNatura.greenLargeGlowshroomBlock.func_176223_P())) {
                            largeShroomBlock = PluginNatura.greenLargeGlowshroomBlock;
                        }
                        else {
                            largeShroomBlock = PluginNatura.purpleLargeGlowshroomBlock;
                        }
                        final Block smallShroomBlock = Block.func_149634_a(subItem.func_77973_b());
                        FarmRegistry.getInstance().registerFarmables("farmShroom", new FarmableVanillaMushroom(subItem, smallShroomBlock.func_176203_a(subItem.func_77960_j()), largeShroomBlock));
                    });
                }
                else {
                    if (itemName.matches("^edibles|.*fruit_item|soups$")) {
                        this.complexConsumeSubItems(item, "edibles", subitem -> {
                            final String subItemName = subitem.func_77977_a();
                            if (subItemName.matches("^.*berry$")) {
                                PluginNatura.berries.add(subitem);
                                return;
                            }
                            else if (subItemName.matches("^.*(fruit_item|apple)$")) {
                                PluginNatura.fruits.add(subitem);
                                return;
                            }
                            else if (subItemName.matches("^.*stew$")) {
                                PluginNatura.soups.add(subitem);
                                return;
                            }
                            else {
                                PluginNatura.edibles.add(subitem);
                                return;
                            }
                        });
                    }
                    if (itemName.matches("^.*_seeds$")) {
                        this.consumeSubItems(item, "seeds", PluginNatura.seeds);
                    }
                    else if (itemName.matches("^.*_logs\\d?$")) {
                        this.consumeSubItems(item, "logs", PluginNatura.logs);
                    }
                    else if (itemName.matches("^.*_crop\\d?$")) {
                        this.consumeSubItems(item, "cropBlocks", PluginNatura.cropBlocks);
                    }
                    else if (itemName.matches("^materials$")) {
                        this.complexConsumeSubItems(item, "materials", subitem -> {
                            final String subItemName2 = subitem.func_77977_a();
                            if (subItemName2.matches("^.*(barley|cotton)$")) {
                                PluginNatura.crops.add(subitem);
                            }
                            else {
                                PluginNatura.materials.add(subitem);
                            }
                        });
                    }
                }
            }
        });
    }
    
    private void consumeSubItems(final Item item, final String groupName, final Collection<ItemStack> consumer) {
        this.complexConsumeSubItems(item, groupName, consumer::add);
    }
    
    private void complexConsumeSubItems(final Item item, final String groupName, final Consumer<ItemStack> consumer) {
        final NonNullList<ItemStack> subItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        item.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)subItems);
        ItemStack itemStack = null;
        if (subItems.isEmpty()) {
            itemStack = new ItemStack(item, 1);
            final String subItemName = itemStack.func_77977_a();
            Log.info("[PluginNatura] Adding '{}' to list of {}", subItemName, groupName);
            consumer.accept(itemStack);
            return;
        }
        subItems.forEach(itemStack -> {
            final String subItemName2 = itemStack.func_77977_a();
            Log.info("[PluginNatura] Adding '{}' to list of {}", subItemName2, groupName);
            consumer.accept(itemStack);
        });
    }
    
    private ItemStack findPotashAppleInRegistry() {
        final Item edibleItem = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("natura", "edibles"));
        if (edibleItem != null) {
            final NonNullList<ItemStack> edibleSubItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            edibleItem.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)edibleSubItems);
            for (final ItemStack edibleSubItem : edibleSubItems) {
                if (edibleSubItem.func_77977_a().endsWith("potashapple")) {
                    return edibleSubItem;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public void registerCrates() {
        final ICrateRegistry crateRegistry = StorageManager.crateRegistry;
        Iterables.concat(new Iterable[] { PluginNatura.edibles, PluginNatura.logs, PluginNatura.saplings, PluginNatura.shrooms, PluginNatura.materials, PluginNatura.seeds, PluginNatura.berries, PluginNatura.fruits, PluginNatura.crops }).forEach(crateRegistry::registerCrate);
    }
    
    @Override
    public void registerRecipes() {
        int amount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
        for (final ItemStack seed : PluginNatura.seeds) {
            RecipeManagers.squeezerManager.addRecipe(10, (NonNullList<ItemStack>)NonNullList.func_193580_a((Object)seed, (Object[])new ItemStack[] { seed }), Fluids.SEED_OIL.getFluid(amount));
            RecipeManagers.moistenerManager.addRecipe(seed, new ItemStack((Block)Blocks.field_150391_bh), 5000);
        }
        if (ModuleHelper.isEnabled("farming")) {
            PluginNatura.cropBlocks.forEach(itemStack -> {
                final Block block = ItemStackUtil.getBlock(itemStack);
                int maxAge;
                ItemStack seedItem;
                try {
                    maxAge = (int)block.getClass().getDeclaredMethod("getMaxAge", (Class<?>[])new Class[0]).invoke(block, new Object[0]);
                    seedItem = block.getPickBlock(block.func_176194_O().func_177621_b(), (RayTraceResult)null, (World)null, (BlockPos)null, (EntityPlayer)null);
                }
                catch (final Exception ignored) {
                    return;
                }
                Log.info("[PluginNatura] Addding crop '{}'", itemStack);
                if (seedItem.func_190926_b()) {
                    return;
                }
                else {
                    FarmRegistry.getInstance().registerFarmables("farmCrops", new FarmableAgingCrop(seedItem, block, (IProperty<Integer>)block.func_176194_O().func_185920_a("age"), maxAge));
                    return;
                }
            });
        }
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        amount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.apple") / 2;
        final int juiceAmount = Math.max(amount, 1);
        final ItemStack mulch = coreItems.mulch.getItemStack();
        PluginNatura.fruits.forEach(fruit -> RecipeManagers.squeezerManager.addRecipe(10, (NonNullList<ItemStack>)NonNullList.func_193580_a((Object)fruit, (Object[])new ItemStack[] { fruit }), Fluids.JUICE.getFluid(juiceAmount), mulch, ForestryAPI.activeMode.getIntegerSetting("squeezer.mulch.apple")));
        amount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.apple") / 25;
        amount = Math.max(amount, 1);
        for (final ItemStack berry : PluginNatura.berries) {
            RecipeManagers.squeezerManager.addRecipe(3, (NonNullList<ItemStack>)NonNullList.func_193580_a((Object)berry, (Object[])new ItemStack[] { berry }), Fluids.JUICE.getFluid(amount));
        }
        PluginNatura.crops.forEach(crop -> {
            RecipeUtil.addFermenterRecipes(crop, ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.wheat"), Fluids.BIOMASS);
            if (!crop.func_77977_a().matches("^.*cotton$")) {
                final int compostWheatAmount = ForestryAPI.activeMode.getIntegerSetting("recipe.output.compost.wheat");
                if (compostWheatAmount > 0) {
                    final ItemStack compostWheat = coreItems.fertilizerCompound.getItemStack(compostWheatAmount);
                    RecipeUtil.addRecipe(compostWheat.func_77977_a(), compostWheat, " X ", "X#X", " X ", '#', Blocks.field_150346_d, 'X', crop);
                }
                FuelManager.moistenerResource.put(crop, new MoistenerFuel(crop, coreItems.mouldyWheat.getItemStack(), 0, 300));
            }
        });
    }
    
    @Override
    public void postInit() {
        final IFarmRegistry registry = FarmRegistry.getInstance();
        final IFarmProperties mushroomFarm = registry.getProperties("farmShroom");
        final IFarmProperties farmArboreal = registry.getProperties("farmArboreal");
        if (farmArboreal != null) {
            farmArboreal.registerSoil(new ItemStack(Blocks.field_150424_aL), Blocks.field_150424_aL.func_176223_P());
        }
        if (mushroomFarm != null) {
            mushroomFarm.registerSoil(new ItemStack(Blocks.field_150424_aL), Blocks.field_150424_aL.func_176223_P());
            mushroomFarm.registerSoil(new ItemStack(Blocks.field_150425_aM), Blocks.field_150425_aM.func_176223_P());
        }
    }
    
    static {
        greenLargeGlowshroomBlock = null;
        blueLargeGlowshroomBlock = null;
        purpleLargeGlowshroomBlock = null;
        fruits = new ArrayList<ItemStack>();
        soups = new ArrayList<ItemStack>();
        berries = new ArrayList<ItemStack>();
        edibles = new ArrayList<ItemStack>();
        seeds = new ArrayList<ItemStack>();
        logs = new ArrayList<ItemStack>();
        saplings = new ArrayList<ItemStack>();
        shrooms = new ArrayList<ItemStack>();
        materials = new ArrayList<ItemStack>();
        crops = new ArrayList<ItemStack>();
        cropBlocks = new ArrayList<ItemStack>();
    }
}
