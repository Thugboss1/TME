// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.ShapelessOreRecipe;

public class ShapelessManaUpgradeRecipe extends ShapelessOreRecipe
{
    public ShapelessManaUpgradeRecipe(final ItemStack output, final Object... inputs) {
        super((ResourceLocation)null, output, inputs);
    }
    
    public ItemStack func_77572_b(final InventoryCrafting var1) {
        return ManaUpgradeRecipe.output(this.output, var1);
    }
}
