// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.modules;

import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.IStillManager;
import forestry.api.recipes.ICarpenterManager;
import forestry.api.fuels.EngineBronzeFuel;
import forestry.api.fuels.FuelManager;
import forestry.api.recipes.RecipeManagers;
import net.minecraftforge.fml.common.registry.GameRegistry;
import binnie.core.Mods;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.ItemStack;
import binnie.core.util.RecipeUtil;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import binnie.extratrees.village.VillageCreationExtraTrees;
import binnie.extratrees.config.ConfigurationMain;
import net.minecraft.init.Items;
import binnie.extratrees.items.Food;
import net.minecraftforge.oredict.OreDictionary;
import binnie.extratrees.items.ItemHops;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import binnie.extratrees.items.ItemHammer;
import binnie.extratrees.items.ItemETFood;
import binnie.core.liquid.IFluidDefinition;
import binnie.extratrees.items.ExtraTreeLiquid;
import binnie.core.Binnie;
import binnie.extratrees.ExtraTrees;
import binnie.core.item.IItemMiscProvider;
import binnie.extratrees.items.ExtraTreeItems;
import forestry.api.core.Tabs;
import com.google.common.collect.ImmutableSet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import binnie.extratrees.blocks.BlockHops;
import net.minecraft.item.Item;
import binnie.core.item.ItemMisc;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "extratrees.core", containerID = "extratrees", coreModule = true, name = "Core", unlocalizedDescription = "extratrees.module.core")
public class ModuleCore extends BlankModule
{
    public static ItemMisc itemMisc;
    public static Item itemFood;
    public static Item itemHammer;
    public static Item itemDurableHammer;
    public static Item itemHops;
    public static BlockHops hops;
    
    public ModuleCore() {
        super("forestry", "core");
    }
    
    @Override
    public Set<ResourceLocation> getDependencyUids() {
        return (Set<ResourceLocation>)ImmutableSet.of((Object)new ResourceLocation("forestry", "arboriculture"));
    }
    
    public void registerItemsAndBlocks() {
        ModuleCore.itemMisc = new ItemMisc(Tabs.tabArboriculture, ExtraTreeItems.values());
        ExtraTrees.proxy.registerItem(ModuleCore.itemMisc);
        Binnie.LIQUID.createLiquids(ExtraTreeLiquid.values());
        ModuleCore.itemFood = (Item)new ItemETFood();
        ExtraTrees.proxy.registerItem(ModuleCore.itemFood);
        ModuleCore.itemHammer = new ItemHammer(false);
        ExtraTrees.proxy.registerItem(ModuleCore.itemHammer);
        ModuleCore.itemDurableHammer = new ItemHammer(true);
        ExtraTrees.proxy.registerItem(ModuleCore.itemDurableHammer);
        ModuleCore.hops = new BlockHops();
        ExtraTrees.proxy.registerBlock((Block)ModuleCore.hops);
        ModuleCore.itemHops = new ItemHops((Block)ModuleCore.hops, Blocks.field_150458_ak);
        ExtraTrees.proxy.registerItem(ModuleCore.itemHops);
        OreDictionary.registerOre("pulpWood", ExtraTreeItems.SAWDUST.get(1));
        Food.registerOreDictionary();
        OreDictionary.registerOre("cropApple", Items.field_151034_e);
        OreDictionary.registerOre("cropHops", ModuleCore.itemHops);
        OreDictionary.registerOre("seedWheat", Items.field_151014_N);
        OreDictionary.registerOre("seedWheat", ExtraTreeItems.GRAIN_WHEAT.get(1));
        OreDictionary.registerOre("seedBarley", ExtraTreeItems.GRAIN_BARLEY.get(1));
        OreDictionary.registerOre("seedCorn", ExtraTreeItems.GRAIN_CORN.get(1));
        OreDictionary.registerOre("seedRye", ExtraTreeItems.GRAIN_RYE.get(1));
        OreDictionary.registerOre("seedRoasted", ExtraTreeItems.GRAIN_ROASTED.get(1));
    }
    
    public void preInit() {
        if (ConfigurationMain.hopeField) {
            VillageCreationExtraTrees.registerVillageComponents();
        }
    }
    
    public void doInit() {
        if (ConfigurationMain.hopeField) {
            final VillageCreationExtraTrees villageHandler = new VillageCreationExtraTrees();
            final VillagerRegistry villagerRegistry = VillagerRegistry.instance();
            villagerRegistry.registerVillageCreationHandler((VillagerRegistry.IVillageCreationHandler)villageHandler);
        }
        Food.CRABAPPLE.addJuice(10, 150, 10);
        Food.ORANGE.addJuice(10, 400, 15);
        Food.KUMQUAT.addJuice(10, 300, 10);
        Food.LIME.addJuice(10, 300, 10);
        Food.WILD_CHERRY.addOil(20, 50, 5);
        Food.SOUR_CHERRY.addOil(20, 50, 3);
        Food.BLACK_CHERRY.addOil(20, 50, 5);
        Food.Blackthorn.addJuice(10, 50, 5);
        Food.CHERRY_PLUM.addJuice(10, 100, 60);
        Food.ALMOND.addOil(20, 80, 5);
        Food.APRICOT.addJuice(10, 150, 40);
        Food.GRAPEFRUIT.addJuice(10, 500, 15);
        Food.PEACH.addJuice(10, 150, 40);
        Food.SATSUMA.addJuice(10, 300, 10);
        Food.BUDDHA_HAND.addJuice(10, 400, 15);
        Food.CITRON.addJuice(10, 400, 15);
        Food.FINGER_LIME.addJuice(10, 300, 10);
        Food.KEY_LIME.addJuice(10, 300, 10);
        Food.MANDERIN.addJuice(10, 400, 10);
        Food.NECTARINE.addJuice(10, 150, 40);
        Food.POMELO.addJuice(10, 300, 10);
        Food.TANGERINE.addJuice(10, 300, 10);
        Food.PEAR.addJuice(10, 300, 20);
        Food.SAND_PEAR.addJuice(10, 200, 10);
        Food.HAZELNUT.addOil(20, 150, 5);
        Food.BUTTERNUT.addOil(20, 180, 5);
        Food.BEECHNUT.addOil(20, 100, 4);
        Food.PECAN.addOil(29, 50, 2);
        Food.BANANA.addJuice(10, 100, 30);
        Food.RED_BANANA.addJuice(10, 100, 30);
        Food.PLANTAIN.addJuice(10, 100, 40);
        Food.BRAZIL_NUT.addOil(20, 20, 2);
        Food.FIG.addOil(20, 50, 3);
        Food.ACORN.addOil(20, 50, 3);
        Food.ELDERBERRY.addJuice(10, 100, 5);
        Food.OLIVE.addOil(20, 50, 3);
        Food.GINGKO_NUT.addOil(20, 50, 5);
        Food.COFFEE.addOil(15, 20, 2);
        Food.OSANGE_ORANGE.addJuice(10, 300, 15);
        Food.CLOVE.addOil(10, 25, 2);
        Food.COCONUT.addOil(20, 300, 25);
        Food.CASHEW.addJuice(10, 150, 15);
        Food.AVOCADO.addJuice(10, 300, 15);
        Food.NUTMEG.addOil(20, 50, 10);
        Food.ALLSPICE.addOil(20, 50, 10);
        Food.CHILLI.addJuice(10, 100, 10);
        Food.STAR_ANISE.addOil(20, 100, 10);
        Food.MANGO.addJuice(10, 400, 20);
        Food.STARFRUIT.addJuice(10, 300, 10);
        Food.CANDLENUT.addJuice(20, 50, 10);
        Food.CRANBERRY.addJuice(10, 50, 5);
        final RecipeUtil recipeUtil = new RecipeUtil("extratrees");
        MinecraftForge.addGrassSeed(new ItemStack(ModuleCore.itemHops), 5);
        recipeUtil.addRecipe("durable_hammer", new ItemStack(ModuleCore.itemDurableHammer, 1, 0), "wiw", " s ", " s ", 'w', Blocks.field_150343_Z, 'i', Items.field_151043_k, 's', Items.field_151055_y);
        recipeUtil.addRecipe("hammer", new ItemStack(ModuleCore.itemHammer, 1, 0), "wiw", " s ", " s ", 'w', "plankWood", 'i', Items.field_151042_j, 's', Items.field_151055_y);
        recipeUtil.addRecipe("yeast", ExtraTreeItems.YEAST.get(8), " m ", "mbm", 'b', Items.field_151025_P, 'm', Blocks.field_150338_P);
        recipeUtil.addRecipe("lager_yeast", ExtraTreeItems.LAGER_YEAST.get(8), "mbm", " m ", 'b', Items.field_151025_P, 'm', Blocks.field_150338_P);
        recipeUtil.addRecipe("grain_wheat", ExtraTreeItems.GRAIN_WHEAT.get(5), " s ", "sss", " s ", 's', Items.field_151014_N);
        recipeUtil.addRecipe("grain_barley", ExtraTreeItems.GRAIN_BARLEY.get(3), false, " s ", "s  ", " s ", 's', ExtraTreeItems.GRAIN_WHEAT.get(1));
        recipeUtil.addRecipe("grain_corn", ExtraTreeItems.GRAIN_CORN.get(3), false, " s ", "  s", " s ", 's', ExtraTreeItems.GRAIN_WHEAT.get(1));
        recipeUtil.addRecipe("grain_rye", ExtraTreeItems.GRAIN_RYE.get(3), "   ", "s s", " s ", 's', ExtraTreeItems.GRAIN_WHEAT.get(1));
        recipeUtil.addRecipe("proven_gear", ExtraTreeItems.PROVEN_GEAR.get(1), " s ", "s s", " s ", 's', Mods.Forestry.stack("oak_stick"));
        recipeUtil.addRecipe("glass_fitting", ExtraTreeItems.GLASS_FITTING.get(6), "s s", " i ", "s s", 'i', Items.field_151042_j, 's', Items.field_151055_y);
        GameRegistry.addSmelting(ExtraTreeItems.GRAIN_WHEAT.get(1), ExtraTreeItems.GRAIN_ROASTED.get(1), 0.0f);
        GameRegistry.addSmelting(ExtraTreeItems.GRAIN_RYE.get(1), ExtraTreeItems.GRAIN_ROASTED.get(1), 0.0f);
        GameRegistry.addSmelting(ExtraTreeItems.GRAIN_CORN.get(1), ExtraTreeItems.GRAIN_ROASTED.get(1), 0.0f);
        GameRegistry.addSmelting(ExtraTreeItems.GRAIN_BARLEY.get(1), ExtraTreeItems.GRAIN_ROASTED.get(1), 0.0f);
        try {
            final Item minium = (Item)Class.forName("com.pahimar.ee3.lib.ItemIds").getField("minium_shard").get(null);
            recipeUtil.addShapelessRecipe("papayimar", Food.PAPAYIMAR.get(1), minium, "cropPapaya");
        }
        catch (final Exception ex) {}
        final ICarpenterManager carpenterManager = RecipeManagers.carpenterManager;
        final IStillManager stillManager = RecipeManagers.stillManager;
        stillManager.addRecipe(25, ExtraTreeLiquid.Resin.get(5), ExtraTreeLiquid.Turpentine.get(3));
        carpenterManager.addRecipe(25, ExtraTreeLiquid.Turpentine.get(50), ItemStack.field_190927_a, ModuleCore.itemMisc.getStack(ExtraTreeItems.WOOD_WAX, 4), new Object[] { "x", 'x', Mods.Forestry.stack("beeswax") });
        final FluidStack creosoteOil = Binnie.LIQUID.getFluidStack("fluid.creosote", 50);
        if (creosoteOil != null) {
            carpenterManager.addRecipe(25, creosoteOil, ItemStack.field_190927_a, ModuleCore.itemMisc.getStack(ExtraTreeItems.WOOD_WAX, 1), new Object[] { "x", 'x', Mods.Forestry.stack("beeswax") });
        }
        FuelManager.bronzeEngineFuel.put(ExtraTreeLiquid.Sap.get(1).getFluid(), new EngineBronzeFuel(ExtraTreeLiquid.Sap.get(1).getFluid(), 20, 10000, 1));
        FuelManager.bronzeEngineFuel.put(ExtraTreeLiquid.Resin.get(1).getFluid(), new EngineBronzeFuel(ExtraTreeLiquid.Resin.get(1).getFluid(), 30, 10000, 1));
    }
}
