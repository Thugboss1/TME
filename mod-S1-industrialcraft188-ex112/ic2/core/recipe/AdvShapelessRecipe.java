// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.recipe;

import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import java.util.List;
import ic2.api.item.ElectricItem;
import java.util.Vector;
import ic2.core.util.StackUtil;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import ic2.core.util.Util;
import ic2.api.recipe.ICraftingRecipeManager;
import ic2.core.init.MainConfig;
import ic2.core.init.Rezepte;
import net.minecraft.util.ResourceLocation;
import ic2.api.recipe.IRecipeInput;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;

public class AdvShapelessRecipe implements IRecipe
{
    public ItemStack output;
    public IRecipeInput[] input;
    public boolean hidden;
    public boolean consuming;
    private ResourceLocation name;
    
    public static void addAndRegister(final ItemStack result, final Object... args) {
        try {
            Rezepte.registerRecipe((IRecipe)new AdvShapelessRecipe(result, args));
        }
        catch (final RuntimeException e) {
            if (!MainConfig.ignoreInvalidRecipes) {
                throw e;
            }
        }
    }
    
    public AdvShapelessRecipe(ItemStack result, final Object... args) {
        if (result == null) {
            AdvRecipe.displayError("null result", null, null, true);
        }
        else {
            result = result.func_77946_l();
        }
        this.input = new IRecipeInput[args.length - Util.countInArray(args, Boolean.class, ICraftingRecipeManager.AttributeContainer.class)];
        int inputIndex = 0;
        for (final Object o : args) {
            if (o instanceof Boolean) {
                this.hidden = (boolean)o;
            }
            else if (o instanceof ICraftingRecipeManager.AttributeContainer) {
                this.hidden = ((ICraftingRecipeManager.AttributeContainer)o).hidden;
                this.consuming = ((ICraftingRecipeManager.AttributeContainer)o).consuming;
            }
            else {
                try {
                    this.input[inputIndex++] = AdvRecipe.getRecipeObject(o);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                    AdvRecipe.displayError("unknown type", "O: " + o + "\nT: " + o.getClass().getName(), result, true);
                }
            }
        }
        if (inputIndex != this.input.length) {
            AdvRecipe.displayError("length calculation error", "I: " + inputIndex + "\nL: " + this.input.length, result, true);
        }
        this.output = result;
    }
    
    public boolean func_77569_a(final InventoryCrafting inventorycrafting, final World world) {
        return this.func_77572_b(inventorycrafting) != StackUtil.emptyStack;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inventorycrafting) {
        final int offerSize = inventorycrafting.func_70302_i_();
        if (offerSize < this.input.length) {
            return StackUtil.emptyStack;
        }
        final List<IRecipeInput> unmatched = new Vector<IRecipeInput>();
        for (final IRecipeInput o : this.input) {
            unmatched.add(o);
        }
        double outputCharge = 0.0;
    Label_0176:
        for (int i = 0; i < offerSize; ++i) {
            final ItemStack offer = inventorycrafting.func_70301_a(i);
            if (!StackUtil.isEmpty(offer)) {
                for (int j = 0; j < unmatched.size(); ++j) {
                    if (unmatched.get(j).matches(offer)) {
                        outputCharge += ElectricItem.manager.getCharge(StackUtil.copyWithSize(offer, 1));
                        unmatched.remove(j);
                        continue Label_0176;
                    }
                }
                return StackUtil.emptyStack;
            }
        }
        if (!unmatched.isEmpty()) {
            return StackUtil.emptyStack;
        }
        final ItemStack ret = this.output.func_77946_l();
        ElectricItem.manager.charge(ret, outputCharge, Integer.MAX_VALUE, true, false);
        return ret;
    }
    
    public ItemStack func_77571_b() {
        return this.output;
    }
    
    public boolean canShow() {
        return AdvRecipe.canShow(this.input, this.output, this.hidden);
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)(this.consuming ? NonNullList.func_191197_a(inv.func_70302_i_(), (Object)StackUtil.emptyStack) : ForgeHooks.defaultRecipeGetRemainingItems(inv));
    }
    
    public IRecipe setRegistryName(final ResourceLocation name) {
        this.name = name;
        return (IRecipe)this;
    }
    
    public ResourceLocation getRegistryName() {
        return this.name;
    }
    
    public Class<IRecipe> getRegistryType() {
        return IRecipe.class;
    }
    
    public boolean func_194133_a(final int x, final int y) {
        return x * y >= this.input.length;
    }
    
    public NonNullList<Ingredient> func_192400_c() {
        final NonNullList<Ingredient> list = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        if (!this.hidden) {
            for (final IRecipeInput input : this.input) {
                list.add((Object)input.getIngredient());
            }
        }
        return list;
    }
    
    public boolean func_192399_d() {
        return this.hidden;
    }
}
