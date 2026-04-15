// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util.helper.potion;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;

public class PotionUpgradeRecipe implements IPotionRecipe
{
    private ItemStack input;
    private Ingredient ingredient;
    private ItemStack output;
    
    public PotionUpgradeRecipe(final ItemStack input, final Ingredient ingredient, final Item output) {
        this.input = input;
        this.ingredient = ingredient;
        final int stackSize = input.func_190916_E();
        final int meta = input.func_77952_i();
        final NBTTagCompound tagCompound = input.func_77978_p();
        (this.output = new ItemStack(output, stackSize, meta)).func_77982_d(tagCompound);
    }
    
    @Override
    public ItemStack getRecipeOutput() {
        return this.output;
    }
    
    @Override
    public ItemStack getRecipeInput() {
        return this.input;
    }
    
    @Override
    public Ingredient getRecipeIngredient() {
        return this.ingredient;
    }
}
