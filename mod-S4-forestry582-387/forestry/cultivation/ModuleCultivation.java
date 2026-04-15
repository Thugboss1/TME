// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation;

import java.util.Iterator;
import forestry.core.items.ItemRegistryCore;
import forestry.cultivation.blocks.BlockTypePlanter;
import forestry.cultivation.blocks.BlockPlanter;
import net.minecraft.block.Block;
import forestry.core.recipes.RecipeUtil;
import forestry.core.circuits.EnumCircuitBoardType;
import forestry.core.items.EnumElectronTube;
import forestry.core.ModuleCore;
import com.google.common.collect.ImmutableSet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.cultivation.blocks.BlockRegistryCultivation;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "cultivation", name = "Cultivation", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.cultivation.description")
public class ModuleCultivation extends BlankForestryModule
{
    @Nullable
    private static BlockRegistryCultivation blocks;
    
    public static BlockRegistryCultivation getBlocks() {
        Preconditions.checkNotNull((Object)ModuleCultivation.blocks);
        return ModuleCultivation.blocks;
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleCultivation.blocks = new BlockRegistryCultivation();
    }
    
    @Override
    public Set<ResourceLocation> getDependencyUids() {
        return (Set<ResourceLocation>)ImmutableSet.of((Object)new ResourceLocation("forestry", "core"), (Object)new ResourceLocation("forestry", "farming"));
    }
    
    @Override
    public void doInit() {
        final BlockRegistryCultivation blocks = getBlocks();
        blocks.arboretum.init();
        blocks.farmCrops.init();
        blocks.farmMushroom.init();
        blocks.farmNether.init();
        blocks.farmGourd.init();
        blocks.farmEnder.init();
        blocks.peatBog.init();
    }
    
    @Override
    public void registerRecipes() {
        final BlockRegistryCultivation blocks = getBlocks();
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        RecipeUtil.addRecipe("arboretum", blocks.arboretum, "GTG", "TCT", "GBG", 'G', "blockGlass", 'T', coreItems.tubes.get(EnumElectronTube.GOLD, 1), 'C', coreItems.flexibleCasing, 'B', coreItems.circuitboards.get(EnumCircuitBoardType.BASIC));
        RecipeUtil.addRecipe("farm_crops", blocks.farmCrops, "GTG", "TCT", "GBG", 'G', "blockGlass", 'T', coreItems.tubes.get(EnumElectronTube.BRONZE, 1), 'C', coreItems.flexibleCasing, 'B', coreItems.circuitboards.get(EnumCircuitBoardType.BASIC));
        RecipeUtil.addRecipe("peat_bog", blocks.peatBog, "GTG", "TCT", "GBG", 'G', "blockGlass", 'T', coreItems.tubes.get(EnumElectronTube.OBSIDIAN, 1), 'C', coreItems.flexibleCasing, 'B', coreItems.circuitboards.get(EnumCircuitBoardType.BASIC));
        RecipeUtil.addRecipe("farm_mushroom", blocks.farmMushroom, "GTG", "TCT", "GBG", 'G', "blockGlass", 'T', coreItems.tubes.get(EnumElectronTube.APATITE, 1), 'C', coreItems.flexibleCasing, 'B', coreItems.circuitboards.get(EnumCircuitBoardType.BASIC));
        RecipeUtil.addRecipe("farm_gourd", blocks.farmGourd, "GTG", "TCT", "GBG", 'G', "blockGlass", 'T', coreItems.tubes.get(EnumElectronTube.LAPIS, 1), 'C', coreItems.flexibleCasing, 'B', coreItems.circuitboards.get(EnumCircuitBoardType.BASIC));
        RecipeUtil.addRecipe("farm_nether", blocks.farmNether, "GTG", "TCT", "GBG", 'G', "blockGlass", 'T', coreItems.tubes.get(EnumElectronTube.BLAZE, 1), 'C', coreItems.flexibleCasing, 'B', coreItems.circuitboards.get(EnumCircuitBoardType.BASIC));
        RecipeUtil.addRecipe("farm_ender", blocks.farmEnder, "GTG", "TCT", "GBG", 'G', "blockGlass", 'T', coreItems.tubes.get(EnumElectronTube.ENDER, 1), 'C', coreItems.flexibleCasing, 'B', coreItems.circuitboards.get(EnumCircuitBoardType.BASIC));
        for (final BlockPlanter planter : getBlocks().getPlanters()) {
            RecipeUtil.addShapelessRecipe(((BlockTypePlanter)planter.blockType).func_176610_l() + "_manual_managed", planter.get(true), planter.get(false));
            RecipeUtil.addShapelessRecipe(((BlockTypePlanter)planter.blockType).func_176610_l() + "_managed_manual", planter.get(false), planter.get(true));
        }
    }
}
