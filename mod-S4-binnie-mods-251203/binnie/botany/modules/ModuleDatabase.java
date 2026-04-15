// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.modules;

import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import binnie.core.Binnie;
import forestry.api.recipes.RecipeManagers;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import binnie.botany.Botany;
import binnie.botany.items.ItemDatabaseBotany;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "botany.database", containerID = "botany", name = "Database", unlocalizedDescription = "botany.module.database")
public class ModuleDatabase extends BlankModule
{
    public static ItemDatabaseBotany database;
    
    public ModuleDatabase() {
        super("botany", "botany.flowers");
    }
    
    public void registerItemsAndBlocks() {
        ModuleDatabase.database = new ItemDatabaseBotany();
        Botany.proxy.registerItem(ModuleDatabase.database);
        OreDictionary.registerOre("binnie_database", (Item)ModuleDatabase.database);
    }
    
    public void registerRecipes() {
        RecipeManagers.carpenterManager.addRecipe(100, Binnie.LIQUID.getFluidStack("water", 2000), ItemStack.field_190927_a, new ItemStack((Item)ModuleDatabase.database), new Object[] { "X#X", "YEY", "RDR", '#', Blocks.field_150410_aZ, 'X', Items.field_151043_k, 'Y', Items.field_151074_bl, 'R', Items.field_151137_ax, 'D', Items.field_151045_i, 'E', Items.field_151166_bC });
    }
}
