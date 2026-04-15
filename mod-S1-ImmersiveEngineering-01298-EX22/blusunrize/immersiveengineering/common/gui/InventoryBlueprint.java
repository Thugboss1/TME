// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;

public class InventoryBlueprint extends InventoryBasic
{
    private final Container container;
    private final BlueprintCraftingRecipe[] recipes;
    
    public InventoryBlueprint(final Container container, final BlueprintCraftingRecipe[] recipes) {
        super("BlueprintOutput", true, recipes.length);
        this.container = container;
        this.recipes = recipes;
    }
    
    public void updateOutputs(final IInventory inputInventory) {
        final NonNullList<ItemStack> inputs = (NonNullList<ItemStack>)NonNullList.func_191197_a(inputInventory.func_70302_i_() - 1, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < inputs.size(); ++i) {
            inputs.set(i, (Object)inputInventory.func_70301_a(i + 1));
        }
        for (int i = 0; i < this.recipes.length; ++i) {
            int craftable = this.recipes[i].getMaxCrafted(inputs);
            if (craftable > 0) {
                final ItemStack out = this.recipes[i].output;
                craftable = Math.min(out.func_190916_E() * craftable, 64 - 64 % out.func_190916_E());
                this.func_70299_a(i, Utils.copyStackWithAmount(out, craftable));
            }
            else {
                this.func_70299_a(i, ItemStack.field_190927_a);
            }
        }
    }
    
    public void reduceIputs(final IInventory inputInventory, final BlueprintCraftingRecipe recipe, final ItemStack taken) {
        final NonNullList<ItemStack> inputs = (NonNullList<ItemStack>)NonNullList.func_191197_a(inputInventory.func_70302_i_() - 1, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < inputs.size(); ++i) {
            inputs.set(i, (Object)inputInventory.func_70301_a(i + 1));
        }
        recipe.consumeInputs(inputs, taken.func_190916_E() / recipe.output.func_190916_E());
        for (int i = 0; i < inputs.size(); ++i) {
            inputInventory.func_70299_a(i + 1, (ItemStack)inputs.get(i));
        }
        this.updateOutputs(inputInventory);
    }
}
