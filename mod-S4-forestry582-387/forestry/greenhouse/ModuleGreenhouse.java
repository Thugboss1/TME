// 
// Decompiled by Procyon v0.6.0
// 

package forestry.greenhouse;

import forestry.core.items.ItemRegistryCore;
import net.minecraft.init.Blocks;
import forestry.greenhouse.blocks.BlockClimatiserType;
import forestry.core.items.EnumElectronTube;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.greenhouse.blocks.BlockGreenhouseType;
import forestry.core.ModuleCore;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.greenhouse.blocks.BlockRegistryGreenhouse;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "greenhouse", name = "Greenhouse", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.greenhouse.description")
public class ModuleGreenhouse extends BlankForestryModule
{
    @Nullable
    private static BlockRegistryGreenhouse blocks;
    
    public static BlockRegistryGreenhouse getBlocks() {
        Preconditions.checkNotNull((Object)ModuleGreenhouse.blocks);
        return ModuleGreenhouse.blocks;
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleGreenhouse.blocks = new BlockRegistryGreenhouse();
    }
    
    @Override
    public void registerRecipes() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final BlockRegistryGreenhouse greenBlocks = getBlocks();
        RecipeUtil.addShapelessRecipe("greenhouse_plain", coreItems.craftingMaterial.getCamouflagedPaneling(2), new ItemStack((Block)greenBlocks.greenhouseBlock, 1, BlockGreenhouseType.PLAIN.ordinal()));
        RecipeUtil.addShapelessRecipe("greenhouse_control", coreItems.tubes.get(EnumElectronTube.GOLD, 2), new ItemStack((Block)greenBlocks.greenhouseBlock, 1, BlockGreenhouseType.CONTROL.ordinal()));
        final ItemStack gears = coreItems.ingotTin.func_77946_l();
        gears.func_190920_e(12);
        RecipeUtil.addShapelessRecipe("greenhouse_gearbox", gears, new ItemStack((Block)greenBlocks.greenhouseBlock, 1, BlockGreenhouseType.GEARBOX.ordinal()));
        RecipeUtil.addShapelessRecipe("greenhouse_hygro", coreItems.craftingMaterial.getCamouflagedPaneling(2), new ItemStack((Block)greenBlocks.climatiserBlock, 1, BlockClimatiserType.HYGRO.ordinal()));
        RecipeUtil.addShapelessRecipe("greenhouse_heater", coreItems.tubes.get(EnumElectronTube.GOLD, 2), new ItemStack((Block)greenBlocks.climatiserBlock, 1, BlockClimatiserType.HEATER.ordinal()));
        RecipeUtil.addShapelessRecipe("greenhouse_fan", coreItems.tubes.get(EnumElectronTube.TIN, 2), new ItemStack((Block)greenBlocks.climatiserBlock, 1, BlockClimatiserType.FAN.ordinal()));
        RecipeUtil.addShapelessRecipe("greenhouse_dehumidifier", coreItems.tubes.get(EnumElectronTube.BLAZE, 2), new ItemStack((Block)greenBlocks.climatiserBlock, 1, BlockClimatiserType.DEHUMIDIFIER.ordinal()));
        RecipeUtil.addShapelessRecipe("greenhouse_humidifier", coreItems.tubes.get(EnumElectronTube.LAPIS, 2), new ItemStack((Block)greenBlocks.climatiserBlock, 1, BlockClimatiserType.HUMIDIFIER.ordinal()));
        RecipeUtil.addShapelessRecipe("greenhouse_window", new ItemStack(Blocks.field_150359_w, 7), greenBlocks.window);
        RecipeUtil.addShapelessRecipe("greenhouse_window_roof", new ItemStack(Blocks.field_150359_w, 7), greenBlocks.roofWindow);
    }
}
