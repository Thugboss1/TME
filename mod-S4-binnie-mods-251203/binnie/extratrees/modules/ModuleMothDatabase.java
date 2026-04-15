// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.modules;

import com.google.common.collect.ImmutableSet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import forestry.api.recipes.ICarpenterManager;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import binnie.core.Binnie;
import forestry.api.recipes.RecipeManagers;
import net.minecraftforge.oredict.OreDictionary;
import binnie.extratrees.ExtraTrees;
import binnie.extratrees.items.ItemMothDatabase;
import net.minecraft.item.Item;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "extratrees.database.moth", containerID = "extratrees", name = "Database", unlocalizedDescription = "extratrees.module.database.moth")
public class ModuleMothDatabase extends BlankModule
{
    public static Item itemDictionaryLepi;
    
    public ModuleMothDatabase() {
        super("extratrees", "extratrees.core");
    }
    
    public void registerItemsAndBlocks() {
        ModuleMothDatabase.itemDictionaryLepi = new ItemMothDatabase();
        ExtraTrees.proxy.registerItem(ModuleMothDatabase.itemDictionaryLepi);
        OreDictionary.registerOre("binnie_database", ModuleMothDatabase.itemDictionaryLepi);
    }
    
    public void doInit() {
        final ICarpenterManager carpenterManager = RecipeManagers.carpenterManager;
        carpenterManager.addRecipe(100, Binnie.LIQUID.getFluidStack("water", 2000), ItemStack.field_190927_a, new ItemStack(ModuleMothDatabase.itemDictionaryLepi), new Object[] { "X#X", "YEY", "RDR", '#', Blocks.field_150410_aZ, 'X', Items.field_151043_k, 'Y', "ingotBronze", 'R', Items.field_151137_ax, 'D', Items.field_151045_i, 'E', Items.field_151166_bC });
    }
    
    @Override
    public Set<ResourceLocation> getDependencyUids() {
        return (Set<ResourceLocation>)ImmutableSet.of((Object)new ResourceLocation("extratrees", "extratrees.core"), (Object)new ResourceLocation("forestry", "lepidopterology"));
    }
}
