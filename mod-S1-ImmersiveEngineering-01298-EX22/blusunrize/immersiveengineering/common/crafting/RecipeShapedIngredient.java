// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.fluids.FluidUtil;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.InventoryCrafting;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import java.util.regex.Pattern;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.ShapedOreRecipe;

public class RecipeShapedIngredient extends ShapedOreRecipe
{
    NonNullList<Ingredient> ingredientsQuarterTurn;
    NonNullList<Ingredient> ingredientsEighthTurn;
    int[] nbtCopyTargetSlot;
    Pattern nbtCopyPredicate;
    boolean nbtCopyMultiplyDecimals;
    int lastMatch;
    int lastStartX;
    int lastStartY;
    static int[] eighthTurnMap;
    
    public RecipeShapedIngredient(final ResourceLocation group, final ItemStack result, final Object... recipe) {
        super(group, result, wrapIngredients(recipe));
        this.nbtCopyTargetSlot = null;
        this.nbtCopyPredicate = null;
        this.nbtCopyMultiplyDecimals = false;
        this.lastMatch = 0;
        this.lastStartX = 0;
        this.lastStartY = 0;
    }
    
    public RecipeShapedIngredient(final ResourceLocation group, final ItemStack result, final CraftingHelper.ShapedPrimer primer) {
        super(group, result, primer);
        this.nbtCopyTargetSlot = null;
        this.nbtCopyPredicate = null;
        this.nbtCopyMultiplyDecimals = false;
        this.lastMatch = 0;
        this.lastStartX = 0;
        this.lastStartY = 0;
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
    
    public RecipeShapedIngredient allowQuarterTurn() {
        this.ingredientsQuarterTurn = (NonNullList<Ingredient>)NonNullList.func_191197_a(this.func_192400_c().size(), (Object)Ingredient.field_193370_a);
        final int maxH = this.height - 1;
        for (int h = 0; h < this.height; ++h) {
            for (int w = 0; w < this.width; ++w) {
                this.ingredientsQuarterTurn.set(w * this.height + (maxH - h), this.func_192400_c().get(h * this.width + w));
            }
        }
        return this;
    }
    
    public RecipeShapedIngredient allowEighthTurn() {
        if (this.width != 3 || this.height != 3) {
            return this;
        }
        this.ingredientsEighthTurn = (NonNullList<Ingredient>)NonNullList.func_191197_a(this.func_192400_c().size(), (Object)Ingredient.field_193370_a);
        final int maxH = this.height - 1;
        for (int h = 0; h < this.height; ++h) {
            for (int w = 0; w < this.width; ++w) {
                final int i = h * this.width + w;
                this.ingredientsEighthTurn.set(i + RecipeShapedIngredient.eighthTurnMap[i], this.func_192400_c().get(i));
            }
        }
        return this;
    }
    
    public RecipeShapedIngredient setNBTCopyTargetRecipe(final int... slot) {
        this.nbtCopyTargetSlot = slot;
        return this;
    }
    
    public RecipeShapedIngredient setNBTCopyPredicate(final String pattern) {
        this.nbtCopyPredicate = Pattern.compile(pattern);
        return this;
    }
    
    public RecipeShapedIngredient setNBTCopyMultiplyDecimals(final boolean multiply) {
        this.nbtCopyMultiplyDecimals = multiply;
        return this;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting matrix) {
        if (this.nbtCopyTargetSlot != null) {
            final ItemStack out = this.output.func_77946_l();
            NBTTagCompound tag = out.func_77942_o() ? out.func_77978_p() : new NBTTagCompound();
            for (final int targetSlot : this.nbtCopyTargetSlot) {
                final ItemStack s = matrix.func_70301_a(targetSlot);
                if (!s.func_190926_b() && s.func_77942_o()) {
                    tag = ItemNBTHelper.combineTags(tag, s.func_77978_p(), this.nbtCopyPredicate, this.nbtCopyMultiplyDecimals);
                }
            }
            if (!tag.func_82582_d()) {
                out.func_77982_d(tag);
            }
            return out;
        }
        return super.func_77572_b(matrix);
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> remains = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int yy = 0; yy < this.height; ++yy) {
            for (int xx = 0; xx < this.width; ++xx) {
                final int i = this.width * yy + xx;
                final int transposedI = inv.func_174922_i() * (yy + this.lastStartY) + (xx + this.lastStartX);
                final ItemStack s = inv.func_70301_a(transposedI);
                final NonNullList<Ingredient> matchedIngr = (NonNullList<Ingredient>)((this.lastMatch == 1) ? this.ingredientsQuarterTurn : ((this.lastMatch == 2) ? this.ingredientsEighthTurn : this.input));
                if (matchedIngr.get(i) instanceof IngredientFluidStack) {
                    final IFluidHandlerItem handler = FluidUtil.getFluidHandler((s.func_190916_E() > 1) ? Utils.copyStackWithAmount(s, 1) : s);
                    if (handler != null) {
                        final FluidStack fluid = ((IngredientFluidStack)matchedIngr.get(i)).getFluid();
                        handler.drain(fluid.amount, true);
                        remains.set(transposedI, (Object)handler.getContainer().func_77946_l());
                    }
                    else {
                        remains.set(transposedI, (Object)ForgeHooks.getContainerItem(s));
                    }
                }
            }
        }
        return remains;
    }
    
    protected boolean checkMatch(final InventoryCrafting inv, final int startX, final int startY, final boolean mirror) {
        if (this.checkMatchDo(inv, (NonNullList<Ingredient>)this.func_192400_c(), startX, startY, mirror, false)) {
            this.lastMatch = 0;
            this.lastStartX = startX;
            this.lastStartY = startY;
            return true;
        }
        if (this.ingredientsQuarterTurn != null && this.checkMatchDo(inv, this.ingredientsQuarterTurn, startX, startY, mirror, true)) {
            this.lastMatch = 1;
            this.lastStartX = startX;
            this.lastStartY = startY;
            return true;
        }
        if (this.ingredientsEighthTurn != null && this.checkMatchDo(inv, this.ingredientsEighthTurn, startX, startY, mirror, false)) {
            this.lastMatch = 2;
            this.lastStartX = startX;
            this.lastStartY = startY;
            return true;
        }
        return false;
    }
    
    protected boolean checkMatchDo(final InventoryCrafting inv, final NonNullList<Ingredient> ingredients, final int startX, final int startY, final boolean mirror, final boolean rotate) {
        for (int x = 0; x < inv.func_174922_i(); ++x) {
            for (int y = 0; y < inv.func_174923_h(); ++y) {
                final int subX = x - startX;
                final int subY = y - startY;
                Ingredient target = Ingredient.field_193370_a;
                if (!rotate) {
                    if (subX >= 0 && subY >= 0 && subX < this.width && subY < this.height) {
                        if (mirror) {
                            target = (Ingredient)ingredients.get(this.width - subX - 1 + subY * this.width);
                        }
                        else {
                            target = (Ingredient)ingredients.get(subX + subY * this.width);
                        }
                    }
                }
                else if (subX >= 0 && subY >= 0 && subX < this.height && subY < this.width) {
                    if (mirror) {
                        target = (Ingredient)ingredients.get(this.height - subX - 1 + subY * this.width);
                    }
                    else {
                        target = (Ingredient)ingredients.get(subY + subX * this.height);
                    }
                }
                final ItemStack slot = inv.func_70463_b(x, y);
                if (!target.apply(slot)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    static {
        RecipeShapedIngredient.eighthTurnMap = new int[] { 3, -1, -1, 3, 0, -3, 1, 1, -3 };
    }
}
