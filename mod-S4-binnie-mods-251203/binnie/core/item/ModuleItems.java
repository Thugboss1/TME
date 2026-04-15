// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.item;

import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import binnie.core.util.RecipeUtil;
import net.minecraft.item.Item;
import binnie.core.BinnieCore;
import binnie.core.IInitializable;

public class ModuleItems implements IInitializable
{
    @Override
    public void preInit() {
        BinnieCore.setFieldKit(new ItemFieldKit());
        BinnieCore.getBinnieProxy().registerItem(BinnieCore.getFieldKit());
        BinnieCore.setGenesis(new ItemGenesis());
        BinnieCore.getBinnieProxy().registerItem(BinnieCore.getGenesis());
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
        final RecipeUtil recipeUtil = new RecipeUtil("binniecore");
        recipeUtil.addRecipe("field_kit", new ItemStack((Item)BinnieCore.getFieldKit(), 1, 63), "g  ", " is", " pi", 'g', Blocks.field_150410_aZ, 'i', Items.field_151042_j, 'p', Items.field_151121_aF, 's', new ItemStack(Items.field_151100_aR, 1));
    }
}
