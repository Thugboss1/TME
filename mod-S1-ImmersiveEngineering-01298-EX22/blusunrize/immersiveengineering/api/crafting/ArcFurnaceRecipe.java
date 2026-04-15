// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraftforge.oredict.OreDictionary;
import java.util.List;
import net.minecraft.util.NonNullList;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.ListUtils;
import java.util.Collection;
import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ArcFurnaceRecipe extends MultiblockRecipe
{
    public static float energyModifier;
    public static float timeModifier;
    public final IngredientStack input;
    public final String oreInputString;
    public final IngredientStack[] additives;
    public final ItemStack output;
    @Nonnull
    public final ItemStack slag;
    public String specialRecipeType;
    public static ArrayList<String> specialRecipeTypes;
    public static ArrayList<ArcFurnaceRecipe> recipeList;
    public static ArrayList recyclingAllowed;
    public static ArrayList invalidRecyclingOutput;
    
    public ArcFurnaceRecipe(final ItemStack output, final Object input, @Nonnull final ItemStack slag, final int time, final int energyPerTick, final Object... additives) {
        this.output = output;
        this.input = ApiUtils.createIngredientStack(input);
        this.oreInputString = ((input instanceof String) ? ((String)input) : null);
        this.slag = slag;
        this.totalProcessTime = (int)Math.floor(time * ArcFurnaceRecipe.timeModifier);
        this.totalProcessEnergy = (int)Math.floor(energyPerTick * ArcFurnaceRecipe.energyModifier) * this.totalProcessTime;
        if (additives == null) {
            this.additives = new IngredientStack[0];
        }
        else {
            this.additives = new IngredientStack[additives.length];
            for (int i = 0; i < additives.length; ++i) {
                this.additives[i] = ApiUtils.createIngredientStack(additives[i]);
            }
        }
        this.inputList = Lists.newArrayList((Object[])new IngredientStack[] { this.input });
        if (this.additives.length > 0) {
            this.inputList.addAll(Lists.newArrayList((Object[])this.additives));
        }
        this.outputList = ListUtils.fromItem(this.output);
    }
    
    @Override
    public void setupJEI() {
        super.setupJEI();
        this.jeiTotalItemOutputList.add(this.slag);
    }
    
    @Override
    public int getMultipleProcessTicks() {
        return 0;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("input", (NBTBase)this.input.writeToNBT(new NBTTagCompound()));
        if (this.additives.length > 0) {
            final NBTTagList list = new NBTTagList();
            for (final IngredientStack add : this.additives) {
                list.func_74742_a((NBTBase)add.writeToNBT(new NBTTagCompound()));
            }
            nbt.func_74782_a("additives", (NBTBase)list);
        }
        return nbt;
    }
    
    public static ArcFurnaceRecipe loadFromNBT(final NBTTagCompound nbt) {
        final IngredientStack input = IngredientStack.readFromNBT(nbt.func_74775_l("input"));
        IngredientStack[] additives = null;
        if (nbt.func_74764_b("additives")) {
            final NBTTagList list = nbt.func_150295_c("additives", 10);
            additives = new IngredientStack[list.func_74745_c()];
            for (int i = 0; i < additives.length; ++i) {
                additives[i] = IngredientStack.readFromNBT(list.func_150305_b(i));
            }
        }
        for (final ArcFurnaceRecipe recipe : ArcFurnaceRecipe.recipeList) {
            if (recipe.input.equals(input)) {
                if (additives == null && recipe.additives.length < 1) {
                    return recipe;
                }
                if (additives == null || recipe.additives.length != additives.length) {
                    continue;
                }
                boolean b = true;
                for (int j = 0; j < additives.length; ++j) {
                    if (!additives[j].equals(recipe.additives[j])) {
                        b = false;
                        break;
                    }
                }
                if (b) {
                    return recipe;
                }
                continue;
            }
        }
        return null;
    }
    
    public NonNullList<ItemStack> getOutputs(final ItemStack input, final NonNullList<ItemStack> additives) {
        final NonNullList<ItemStack> outputs = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        outputs.add((Object)this.output);
        return outputs;
    }
    
    public boolean matches(final ItemStack input, final NonNullList<ItemStack> additives) {
        if (this.input != null && this.input.matches(input)) {
            final int[] consumed = this.getConsumedAdditives(additives, false);
            return consumed != null;
        }
        return false;
    }
    
    public int[] getConsumedAdditives(final NonNullList<ItemStack> additives, final boolean consume) {
        final int[] consumed = new int[additives.size()];
        for (final IngredientStack add : this.additives) {
            if (add != null) {
                int addAmount = add.inputSize;
                final Iterator<ItemStack> it = additives.iterator();
                int i = 0;
                while (it.hasNext()) {
                    final ItemStack query = it.next();
                    if (!query.func_190926_b()) {
                        if (add.matches(query)) {
                            if (query.func_190916_E() > addAmount) {
                                query.func_190918_g(addAmount);
                                consumed[i] = addAmount;
                                addAmount = 0;
                            }
                            else {
                                addAmount -= query.func_190916_E();
                                consumed[i] = query.func_190916_E();
                                query.func_190920_e(0);
                            }
                        }
                        if (addAmount <= 0) {
                            break;
                        }
                    }
                    ++i;
                }
                if (addAmount > 0) {
                    for (int j = 0; j < consumed.length; ++j) {
                        ((ItemStack)additives.get(j)).func_190917_f(consumed[j]);
                    }
                    return null;
                }
            }
        }
        if (!consume) {
            for (int k = 0; k < consumed.length; ++k) {
                ((ItemStack)additives.get(k)).func_190917_f(consumed[k]);
            }
        }
        return consumed;
    }
    
    public boolean isValidInput(final ItemStack stack) {
        return this.input != null && this.input.matches(stack);
    }
    
    public boolean isValidAdditive(final ItemStack stack) {
        for (final IngredientStack add : this.additives) {
            if (add != null && add.matches(stack)) {
                return true;
            }
        }
        return false;
    }
    
    public ArcFurnaceRecipe setSpecialRecipeType(final String type) {
        this.specialRecipeType = type;
        if (!ArcFurnaceRecipe.specialRecipeTypes.contains(type)) {
            ArcFurnaceRecipe.specialRecipeTypes.add(type);
        }
        return this;
    }
    
    public static ArcFurnaceRecipe addRecipe(final ItemStack output, final Object input, @Nonnull final ItemStack slag, final int time, final int energyPerTick, final Object... additives) {
        final ArcFurnaceRecipe recipe = new ArcFurnaceRecipe(output, input, slag, time, energyPerTick, additives);
        if (recipe.input != null) {
            ArcFurnaceRecipe.recipeList.add(recipe);
        }
        return recipe;
    }
    
    public static ArcFurnaceRecipe findRecipe(final ItemStack input, final NonNullList<ItemStack> additives) {
        for (final ArcFurnaceRecipe recipe : ArcFurnaceRecipe.recipeList) {
            if (recipe != null && recipe.matches(input, additives)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static List<ArcFurnaceRecipe> removeRecipes(final ItemStack stack) {
        final List<ArcFurnaceRecipe> list = new ArrayList<ArcFurnaceRecipe>();
        final Iterator<ArcFurnaceRecipe> it = ArcFurnaceRecipe.recipeList.iterator();
        while (it.hasNext()) {
            final ArcFurnaceRecipe ir = it.next();
            if (OreDictionary.itemMatches(ir.output, stack, true)) {
                list.add(ir);
                it.remove();
            }
        }
        return list;
    }
    
    public static boolean isValidRecipeInput(final ItemStack stack) {
        for (final ArcFurnaceRecipe recipe : ArcFurnaceRecipe.recipeList) {
            if (recipe != null && recipe.isValidInput(stack)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isValidRecipeAdditive(final ItemStack stack) {
        for (final ArcFurnaceRecipe recipe : ArcFurnaceRecipe.recipeList) {
            if (recipe != null && recipe.isValidAdditive(stack)) {
                return true;
            }
        }
        return false;
    }
    
    public static void allowItemForRecycling(final Object stack) {
        ArcFurnaceRecipe.recyclingAllowed.add(ApiUtils.convertToValidRecipeInput(stack));
    }
    
    public static void makeItemInvalidRecyclingOutput(final Object stack) {
        ArcFurnaceRecipe.invalidRecyclingOutput.add(ApiUtils.convertToValidRecipeInput(stack));
    }
    
    static {
        ArcFurnaceRecipe.energyModifier = 1.0f;
        ArcFurnaceRecipe.timeModifier = 1.0f;
        ArcFurnaceRecipe.specialRecipeTypes = new ArrayList<String>();
        ArcFurnaceRecipe.recipeList = new ArrayList<ArcFurnaceRecipe>();
        ArcFurnaceRecipe.recyclingAllowed = new ArrayList();
        ArcFurnaceRecipe.invalidRecyclingOutput = new ArrayList();
    }
}
