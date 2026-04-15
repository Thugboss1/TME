// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.modules;

import forestry.api.recipes.ICarpenterManager;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import binnie.core.Binnie;
import forestry.api.recipes.RecipeManagers;
import net.minecraftforge.oredict.OreDictionary;
import binnie.extratrees.ExtraTrees;
import binnie.extratrees.items.ItemArboristDatabase;
import net.minecraft.item.Item;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "extratrees.database.tree", containerID = "extratrees", name = "Database", unlocalizedDescription = "extratrees.module.database.tree")
public class ModuleTreeDatabase extends BlankModule
{
    public static Item itemDictionary;
    
    public ModuleTreeDatabase() {
        super("extratrees", "extratrees.core");
    }
    
    public void registerItemsAndBlocks() {
        ModuleTreeDatabase.itemDictionary = new ItemArboristDatabase();
        ExtraTrees.proxy.registerItem(ModuleTreeDatabase.itemDictionary);
        OreDictionary.registerOre("binnie_database", ModuleTreeDatabase.itemDictionary);
    }
    
    public void doInit() {
        final ICarpenterManager carpenterManager = RecipeManagers.carpenterManager;
        carpenterManager.addRecipe(100, Binnie.LIQUID.getFluidStack("water", 2000), ItemStack.field_190927_a, new ItemStack(ModuleTreeDatabase.itemDictionary), new Object[] { "X#X", "YEY", "RDR", '#', Blocks.field_150410_aZ, 'X', Items.field_151043_k, 'Y', "ingotCopper", 'R', Items.field_151137_ax, 'D', Items.field_151045_i, 'E', Items.field_151166_bC });
    }
}
