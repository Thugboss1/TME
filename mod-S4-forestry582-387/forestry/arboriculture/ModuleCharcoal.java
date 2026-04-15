// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import forestry.core.CreativeTabForestry;
import forestry.api.core.Tabs;
import forestry.modules.ModuleHelper;
import net.minecraft.creativetab.CreativeTabs;
import forestry.core.items.ItemRegistryCore;
import net.minecraft.init.Items;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.item.ItemStack;
import forestry.api.arboriculture.ICharcoalManager;
import net.minecraft.block.Block;
import forestry.core.ModuleCore;
import net.minecraft.init.Blocks;
import forestry.api.arboriculture.TreeManager;
import forestry.arboriculture.charcoal.CharcoalManager;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.arboriculture.blocks.BlockRegistryCharcoal;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "charcoal", name = "Charcoal", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.charcoal.description")
public class ModuleCharcoal extends BlankForestryModule
{
    @Nullable
    private static BlockRegistryCharcoal blocks;
    
    public static BlockRegistryCharcoal getBlocks() {
        Preconditions.checkNotNull((Object)ModuleCharcoal.blocks);
        return ModuleCharcoal.blocks;
    }
    
    @Override
    public void setupAPI() {
        TreeManager.charcoalManager = new CharcoalManager();
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleCharcoal.blocks = new BlockRegistryCharcoal();
    }
    
    @Override
    public void postInit() {
        final ICharcoalManager manager = TreeManager.charcoalManager;
        if (manager != null) {
            manager.registerWall(Blocks.field_150435_aG, 3);
            manager.registerWall(getBlocks().loam, 4);
            manager.registerWall(Blocks.field_150377_bs, 6);
            manager.registerWall(Blocks.field_185772_cY, 6);
            manager.registerWall(Blocks.field_150346_d, 2);
            manager.registerWall(Blocks.field_150351_n, 1);
            manager.registerWall(Blocks.field_150424_aL, 3);
            manager.registerWall(ModuleCore.getBlocks().ashBrick, 5);
        }
    }
    
    @Override
    public void registerRecipes() {
        final BlockRegistryCharcoal blocks = getBlocks();
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        RecipeUtil.addShapelessRecipe("wood_pile", new ItemStack((Block)blocks.woodPile), "logWood", "logWood", "logWood", "logWood");
        RecipeUtil.addShapelessRecipe("wood_pile_decorative", new ItemStack((Block)blocks.woodPile), blocks.woodPileDecorative);
        RecipeUtil.addShapelessRecipe("decorative_wood_pile", new ItemStack((Block)blocks.woodPileDecorative), blocks.woodPile);
        RecipeUtil.addRecipe("charcoal_block", blocks.charcoal, "###", "###", "###", '#', new ItemStack(Items.field_151044_h, 1, 1));
        RecipeUtil.addShapelessRecipe("charcoal", new ItemStack(Items.field_151044_h, 9, 1), blocks.charcoal);
        RecipeUtil.addShapelessRecipe("loam", new ItemStack(blocks.loam, 4), Items.field_151119_aD, coreItems.compost, Items.field_151119_aD, "sand", Items.field_151119_aD, "sand", Items.field_151119_aD, coreItems.compost, Items.field_151119_aD);
    }
    
    public static CreativeTabs getTag() {
        return ModuleHelper.isEnabled("arboriculture") ? Tabs.tabArboriculture : CreativeTabForestry.tabForestry;
    }
}
