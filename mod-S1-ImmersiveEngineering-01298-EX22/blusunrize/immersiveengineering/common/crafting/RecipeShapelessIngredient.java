// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.world.World;
import net.minecraftforge.fluids.UniversalBucket;
import net.minecraft.inventory.InventoryCrafting;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapelessOreRecipe;

public class RecipeShapelessIngredient extends ShapelessOreRecipe
{
    int nbtCopyTargetSlot;
    int toolDamageSlot;
    
    public RecipeShapelessIngredient(final ResourceLocation group, final ItemStack result, final Object... recipe) {
        super(group, result, wrapIngredients(recipe));
        this.nbtCopyTargetSlot = -1;
        this.toolDamageSlot = -1;
    }
    
    public RecipeShapelessIngredient(final ResourceLocation group, final ItemStack result, final NonNullList<Ingredient> input) {
        super(group, (NonNullList)input, result);
        this.nbtCopyTargetSlot = -1;
        this.toolDamageSlot = -1;
    }
    
    private static Object[] wrapIngredients(final Object... recipe) {
        final Object[] out = new Object[recipe.length];
        for (int i = 0; i < recipe.length; ++i) {
            if (recipe[i] instanceof IngredientStack) {
                out[i] = new IngredientIngrStack((IngredientStack)recipe[i]);
            }
            else {
                out[i] = recipe[i];
            }
        }
        return out;
    }
    
    public RecipeShapelessIngredient setNBTCopyTargetRecipe(final int slot) {
        this.nbtCopyTargetSlot = slot;
        return this;
    }
    
    public RecipeShapelessIngredient setToolDamageRecipe(final int slot) {
        this.toolDamageSlot = slot;
        return this;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting matrix) {
        if (this.nbtCopyTargetSlot >= 0 && this.nbtCopyTargetSlot < this.func_192400_c().size()) {
            for (int i = 0; i < matrix.func_70302_i_(); ++i) {
                final ItemStack slot = matrix.func_70301_a(i);
                if (((Ingredient)this.func_192400_c().get(this.nbtCopyTargetSlot)).apply(slot)) {
                    final ItemStack out = this.output.func_77946_l();
                    if (!matrix.func_70301_a(this.nbtCopyTargetSlot).func_190926_b() && matrix.func_70301_a(this.nbtCopyTargetSlot).func_77942_o()) {
                        out.func_77982_d(matrix.func_70301_a(this.nbtCopyTargetSlot).func_77978_p().func_74737_b());
                    }
                    return out;
                }
            }
        }
        return super.func_77572_b(matrix);
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> remains = (NonNullList<ItemStack>)super.func_179532_b(inv);
        for (int i = 0; i < remains.size(); ++i) {
            final ItemStack s = inv.func_70301_a(i);
            final ItemStack remain = (ItemStack)remains.get(i);
            if (this.toolDamageSlot >= 0 && this.toolDamageSlot < this.func_192400_c().size()) {
                ItemStack tool = ItemStack.field_190927_a;
                if (remain.func_190926_b() && !s.func_190926_b() && ((Ingredient)this.func_192400_c().get(this.toolDamageSlot)).apply(s)) {
                    tool = s.func_77946_l();
                }
                else if (!remain.func_190926_b() && ((Ingredient)this.func_192400_c().get(this.toolDamageSlot)).apply(remain)) {
                    tool = remain;
                }
                if (!tool.func_190926_b() && tool.func_77984_f()) {
                    tool.func_77964_b(tool.func_77952_i() + 1);
                    if (tool.func_77952_i() > tool.func_77958_k()) {
                        tool = ItemStack.field_190927_a;
                    }
                    remains.set(i, (Object)tool);
                }
            }
            if (!s.func_190926_b() && remain.func_190926_b() && s.func_77973_b() instanceof UniversalBucket) {
                final ItemStack empty = ((UniversalBucket)s.func_77973_b()).getEmpty();
                if (!empty.func_190926_b()) {
                    remains.set(i, (Object)empty.func_77946_l());
                }
            }
        }
        return remains;
    }
    
    public boolean func_77569_a(final InventoryCrafting matrix, final World world) {
        final ArrayList<Ingredient> required = new ArrayList<Ingredient>((Collection<? extends Ingredient>)this.func_192400_c());
        for (int i = 0; i < matrix.func_70302_i_(); ++i) {
            final ItemStack slot = matrix.func_70301_a(i);
            if (!slot.func_190926_b()) {
                boolean inRecipe = false;
                final Iterator<Ingredient> iterator = required.iterator();
                while (iterator.hasNext()) {
                    final Ingredient next = iterator.next();
                    if (next.apply(slot)) {
                        inRecipe = true;
                        iterator.remove();
                        break;
                    }
                }
                if (!inRecipe) {
                    return false;
                }
            }
        }
        return required.isEmpty();
    }
}
