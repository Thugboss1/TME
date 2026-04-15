// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.recipes;

import net.minecraft.item.ItemStack;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import binnie.genetics.item.GeneticsItems;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class RegistryRecipe extends ShapedOreRecipe
{
    public static RegistryRecipe create(final Item registry, final Item itemGenetics) {
        return new RegistryRecipe(registry, new Object[] { " d ", "dcd", " d ", 'c', GeneticsItems.IntegratedCircuit.get(itemGenetics, 1), 'd', "binnie_database" });
    }
    
    private RegistryRecipe(final Item result, final Object... recipe) {
        super((ResourceLocation)null, result, recipe);
        this.rotateIngredients();
    }
    
    private void rotateIngredients() {
        int offset = 0;
        for (int i = 0; i < this.input.size(); ++i) {
            final Ingredient ingredient = (Ingredient)this.input.get(i);
            if (ingredient instanceof OreIngredient) {
                final RotatedOreIngredient rotatedOreIngredient = new RotatedOreIngredient("binnie_database", offset);
                this.input.set(i, (Object)rotatedOreIngredient);
                ++offset;
            }
        }
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        if (super.func_77569_a(inv, world)) {
            int distinctDatabaseCount = OreDictionary.getOres("binnie_database").size();
            distinctDatabaseCount = Math.min(distinctDatabaseCount, 4);
            NonNullList<ItemStack> databases = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            databases.add((Object)inv.func_70463_b(0, 1));
            databases.add((Object)inv.func_70463_b(1, 0));
            databases.add((Object)inv.func_70463_b(1, 2));
            databases.add((Object)inv.func_70463_b(2, 1));
            databases = (NonNullList<ItemStack>)ItemStackUtil.condenseStacks((NonNullList)databases);
            return databases.size() >= distinctDatabaseCount;
        }
        return false;
    }
}
