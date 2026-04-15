// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import java.util.Iterator;
import java.util.Map;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.util.ListUtils;
import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import com.google.common.collect.ArrayListMultimap;
import java.util.ArrayList;
import net.minecraft.item.Item;

public class BlueprintCraftingRecipe extends MultiblockRecipe
{
    public static float energyModifier;
    public static float timeModifier;
    public static Item itemBlueprint;
    public static ArrayList<String> blueprintCategories;
    public static ArrayListMultimap<String, BlueprintCraftingRecipe> recipeList;
    public static HashMap<String, ItemStack> villagerPrices;
    public String blueprintCategory;
    public ItemStack output;
    public IngredientStack[] inputs;
    
    public BlueprintCraftingRecipe(final String blueprintCategory, final ItemStack output, final Object[] inputs) {
        this.blueprintCategory = blueprintCategory;
        this.output = output;
        this.inputs = new IngredientStack[inputs.length];
        for (int io = 0; io < inputs.length; ++io) {
            this.inputs[io] = ApiUtils.createIngredientStack(inputs[io]);
        }
        this.inputList = Lists.newArrayList((Object[])this.inputs);
        this.outputList = ListUtils.fromItem(this.output);
        this.totalProcessEnergy = (int)Math.floor(23040.0f * BlueprintCraftingRecipe.energyModifier);
        this.totalProcessTime = (int)Math.floor(180.0f * BlueprintCraftingRecipe.timeModifier);
    }
    
    public static ItemStack getTypedBlueprint(final String type) {
        final ItemStack stack = new ItemStack(BlueprintCraftingRecipe.itemBlueprint, 1, 0);
        ItemNBTHelper.setString(stack, "blueprint", type);
        return stack;
    }
    
    public boolean matchesRecipe(final NonNullList<ItemStack> query) {
        return this.getMaxCrafted(query) > 0;
    }
    
    public int getMaxCrafted(final NonNullList<ItemStack> query) {
        final HashMap<ItemStack, Integer> queryAmount = new HashMap<ItemStack, Integer>();
        for (final ItemStack q : query) {
            if (!q.func_190926_b()) {
                boolean inc = false;
                for (final ItemStack key : queryAmount.keySet()) {
                    if (OreDictionary.itemMatches(q, key, true)) {
                        queryAmount.put(key, queryAmount.get(key) + q.func_190916_E());
                        inc = true;
                    }
                }
                if (inc) {
                    continue;
                }
                queryAmount.put(q, q.func_190916_E());
            }
        }
        int maxCrafted = 0;
        final ArrayList<IngredientStack> formattedInputList = this.getFormattedInputs();
        for (final IngredientStack ingr : formattedInputList) {
            int supplied = 0;
            final int req = ingr.inputSize;
            final Iterator<Map.Entry<ItemStack, Integer>> queryIt = queryAmount.entrySet().iterator();
            while (queryIt.hasNext()) {
                final Map.Entry<ItemStack, Integer> e = queryIt.next();
                final ItemStack compStack = e.getKey();
                if (ingr.matchesItemStackIgnoringSize(compStack)) {
                    final int taken = e.getValue() / req;
                    if (taken <= 0) {
                        continue;
                    }
                    e.setValue(e.getValue() - taken * req);
                    if (e.getValue() <= 0) {
                        queryIt.remove();
                    }
                    supplied += taken;
                }
            }
            if (supplied <= 0) {
                return 0;
            }
            maxCrafted = ((maxCrafted == 0) ? supplied : Math.min(maxCrafted, supplied));
        }
        return maxCrafted;
    }
    
    public NonNullList<ItemStack> consumeInputs(final NonNullList<ItemStack> query, final int crafted) {
        final ArrayList<IngredientStack> inputList = new ArrayList<IngredientStack>(this.inputs.length);
        for (final IngredientStack i : this.inputs) {
            if (i != null) {
                inputList.add(i);
            }
        }
        final NonNullList<ItemStack> consumed = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        final Iterator<IngredientStack> inputIt = inputList.iterator();
        while (inputIt.hasNext()) {
            final IngredientStack ingr = inputIt.next();
            int inputSize = ingr.inputSize * crafted;
            for (int j = 0; j < query.size(); ++j) {
                final ItemStack queryStack = (ItemStack)query.get(j);
                if (!queryStack.func_190926_b() && ingr.matchesItemStackIgnoringSize(queryStack)) {
                    final int taken = Math.min(queryStack.func_190916_E(), inputSize);
                    consumed.add((Object)ApiUtils.copyStackWithAmount(queryStack, taken));
                    if (taken >= queryStack.func_190916_E() && queryStack.func_77973_b().hasContainerItem(queryStack)) {
                        query.set(j, (Object)queryStack.func_77973_b().getContainerItem(queryStack));
                    }
                    else {
                        queryStack.func_190918_g(taken);
                    }
                    inputSize -= taken;
                    if (inputSize <= 0) {
                        inputIt.remove();
                        break;
                    }
                }
            }
        }
        return consumed;
    }
    
    public ArrayList<IngredientStack> getFormattedInputs() {
        final ArrayList<IngredientStack> formattedInputs = new ArrayList<IngredientStack>();
        for (final IngredientStack ingr : this.inputs) {
            if (ingr != null) {
                boolean isNew = true;
                for (final IngredientStack formatted : formattedInputs) {
                    if (ingr.oreName != null && ingr.oreName.equals(formatted.oreName)) {
                        isNew = false;
                    }
                    else if (ingr.stackList != null && formatted.stackList != null) {
                        for (final ItemStack iStack : ingr.stackList) {
                            for (final ItemStack iStack2 : formatted.stackList) {
                                if (OreDictionary.itemMatches(iStack, iStack2, false)) {
                                    isNew = false;
                                    break;
                                }
                            }
                        }
                    }
                    else if (!ingr.stack.func_190926_b() && OreDictionary.itemMatches(ingr.stack, formatted.stack, false)) {
                        isNew = false;
                    }
                    if (!isNew) {
                        final IngredientStack ingredientStack = formatted;
                        ingredientStack.inputSize += ingr.inputSize;
                    }
                }
                if (isNew) {
                    if (ingr.oreName != null) {
                        formattedInputs.add(new IngredientStack(ingr.oreName, ingr.inputSize));
                    }
                    else if (ingr.stackList != null) {
                        formattedInputs.add(new IngredientStack(Lists.newArrayList((Iterable)ingr.stackList), ingr.inputSize));
                    }
                    else if (!ingr.stack.func_190926_b()) {
                        formattedInputs.add(new IngredientStack(ApiUtils.copyStackWithAmount(ingr.stack, ingr.inputSize)));
                    }
                }
            }
        }
        return formattedInputs;
    }
    
    public static void addRecipe(final String blueprintCategory, final ItemStack output, final Object... inputs) {
        BlueprintCraftingRecipe.recipeList.put((Object)blueprintCategory, (Object)new BlueprintCraftingRecipe(blueprintCategory, output, inputs));
        if (!BlueprintCraftingRecipe.blueprintCategories.contains(blueprintCategory)) {
            BlueprintCraftingRecipe.blueprintCategories.add(blueprintCategory);
        }
    }
    
    public static BlueprintCraftingRecipe[] findRecipes(final String blueprintCategory) {
        if (BlueprintCraftingRecipe.recipeList.containsKey((Object)blueprintCategory)) {
            final List<BlueprintCraftingRecipe> list = BlueprintCraftingRecipe.recipeList.get((Object)blueprintCategory);
            return list.toArray(new BlueprintCraftingRecipe[list.size()]);
        }
        return new BlueprintCraftingRecipe[0];
    }
    
    public static void addVillagerTrade(final String blueprintCategory, final ItemStack villagerPrice) {
        BlueprintCraftingRecipe.villagerPrices.put(blueprintCategory, villagerPrice);
    }
    
    @Override
    public int getMultipleProcessTicks() {
        return 0;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        final NBTTagList list = new NBTTagList();
        for (final IngredientStack ingr : this.inputs) {
            list.func_74742_a((NBTBase)ingr.writeToNBT(new NBTTagCompound()));
        }
        nbt.func_74782_a("inputs", (NBTBase)list);
        nbt.func_74778_a("blueprintCategory", this.blueprintCategory);
        return nbt;
    }
    
    public static BlueprintCraftingRecipe loadFromNBT(final NBTTagCompound nbt) {
        final NBTTagList list = nbt.func_150295_c("inputs", 10);
        final IngredientStack[] inputs = new IngredientStack[list.func_74745_c()];
        for (int i = 0; i < inputs.length; ++i) {
            inputs[i] = IngredientStack.readFromNBT(list.func_150305_b(i));
        }
        final List<BlueprintCraftingRecipe> recipeList = BlueprintCraftingRecipe.recipeList.get((Object)nbt.func_74779_i("blueprintCategory"));
        for (final BlueprintCraftingRecipe recipe : recipeList) {
            boolean b = false;
            for (int j = 0; j < inputs.length; ++j) {
                for (int k = 0; k < recipe.inputs.length; ++k) {
                    if (recipe.inputs[k].matches(inputs[j])) {
                        b = true;
                        break;
                    }
                }
                if (!b) {
                    break;
                }
            }
            if (b) {
                return recipe;
            }
        }
        return null;
    }
    
    static {
        BlueprintCraftingRecipe.energyModifier = 1.0f;
        BlueprintCraftingRecipe.timeModifier = 1.0f;
        BlueprintCraftingRecipe.blueprintCategories = new ArrayList<String>();
        BlueprintCraftingRecipe.recipeList = (ArrayListMultimap<String, BlueprintCraftingRecipe>)ArrayListMultimap.create();
        BlueprintCraftingRecipe.villagerPrices = new HashMap<String, ItemStack>();
    }
}
