// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraft.nbt.NBTBase;
import java.util.Set;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import blusunrize.immersiveengineering.common.util.ListUtils;
import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Function;
import java.util.HashMap;
import com.google.common.collect.ArrayListMultimap;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.ComparableItemStack;

public class MetalPressRecipe extends MultiblockRecipe
{
    public static float energyModifier;
    public static float timeModifier;
    public final IngredientStack input;
    public final ComparableItemStack mold;
    public final ItemStack output;
    public static ArrayListMultimap<ComparableItemStack, MetalPressRecipe> recipeList;
    public static HashMap<String, Function<NBTTagCompound, MetalPressRecipe>> deserializers;
    
    public MetalPressRecipe(final ItemStack output, final Object input, final ComparableItemStack mold, final int energy) {
        this.output = output;
        this.input = ApiUtils.createIngredientStack(input);
        this.mold = mold;
        this.totalProcessEnergy = (int)Math.floor(energy * MetalPressRecipe.energyModifier);
        this.totalProcessTime = (int)Math.floor(120.0f * MetalPressRecipe.timeModifier);
        this.inputList = Lists.newArrayList((Object[])new IngredientStack[] { this.input });
        this.outputList = ListUtils.fromItem(this.output);
    }
    
    public MetalPressRecipe setInputSize(final int size) {
        this.input.inputSize = size;
        return this;
    }
    
    @Override
    public void setupJEI() {
        super.setupJEI();
        (this.jeiItemInputList = new ArrayList[2])[0] = Lists.newArrayList((Iterable)this.jeiTotalItemInputList);
        this.jeiItemInputList[1] = Lists.newArrayList((Object[])new ItemStack[] { this.mold.stack });
        this.jeiTotalItemInputList.add(this.mold.stack);
    }
    
    public boolean matches(final ItemStack mold, final ItemStack input) {
        return this.input.matches(input);
    }
    
    public MetalPressRecipe getActualRecipe(final ItemStack mold, final ItemStack input) {
        return this;
    }
    
    public static MetalPressRecipe addRecipe(final ItemStack output, final Object input, final ItemStack mold, final int energy) {
        return addRecipe(output, input, ApiUtils.createComparableItemStack(mold, true), energy);
    }
    
    public static MetalPressRecipe addRecipe(final ItemStack output, final Object input, final ComparableItemStack mold, final int energy) {
        final MetalPressRecipe r = new MetalPressRecipe(output, input, mold, energy);
        MetalPressRecipe.recipeList.put((Object)mold, (Object)r);
        return r;
    }
    
    public static MetalPressRecipe findRecipe(final ItemStack mold, final ItemStack input) {
        if (mold.func_190926_b() || input.func_190926_b()) {
            return null;
        }
        final ComparableItemStack comp = ApiUtils.createComparableItemStack(mold, false);
        final List<MetalPressRecipe> list = MetalPressRecipe.recipeList.get((Object)comp);
        for (final MetalPressRecipe recipe : list) {
            if (recipe.matches(mold, input)) {
                return recipe.getActualRecipe(mold, input);
            }
        }
        return null;
    }
    
    public static List<MetalPressRecipe> removeRecipes(final ItemStack output) {
        final List<MetalPressRecipe> list = new ArrayList<MetalPressRecipe>();
        final Set<ComparableItemStack> keySet = new HashSet<ComparableItemStack>(MetalPressRecipe.recipeList.keySet());
        for (final ComparableItemStack mold : keySet) {
            final Iterator<MetalPressRecipe> it = MetalPressRecipe.recipeList.get((Object)mold).iterator();
            while (it.hasNext()) {
                final MetalPressRecipe ir = it.next();
                if (OreDictionary.itemMatches(ir.output, output, true)) {
                    list.add(ir);
                    it.remove();
                }
            }
        }
        return list;
    }
    
    public static boolean isValidMold(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && MetalPressRecipe.recipeList.containsKey((Object)ApiUtils.createComparableItemStack(itemStack, false));
    }
    
    @Override
    public int getMultipleProcessTicks() {
        return 0;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("input", (NBTBase)this.input.writeToNBT(new NBTTagCompound()));
        nbt.func_74782_a("mold", (NBTBase)this.mold.writeToNBT(new NBTTagCompound()));
        return nbt;
    }
    
    public static MetalPressRecipe loadFromNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("type") && MetalPressRecipe.deserializers.containsKey(nbt.func_74779_i("type"))) {
            return MetalPressRecipe.deserializers.get(nbt.func_74779_i("type")).apply(nbt);
        }
        final IngredientStack input = IngredientStack.readFromNBT(nbt.func_74775_l("input"));
        final ComparableItemStack mold = ComparableItemStack.readFromNBT(nbt.func_74775_l("mold"));
        final List<MetalPressRecipe> list = MetalPressRecipe.recipeList.get((Object)mold);
        for (final MetalPressRecipe recipe : list) {
            if (recipe.input.equals(input)) {
                return recipe;
            }
        }
        return null;
    }
    
    static {
        MetalPressRecipe.energyModifier = 1.0f;
        MetalPressRecipe.timeModifier = 1.0f;
        MetalPressRecipe.recipeList = (ArrayListMultimap<ComparableItemStack, MetalPressRecipe>)ArrayListMultimap.create();
        MetalPressRecipe.deserializers = new HashMap<String, Function<NBTTagCompound, MetalPressRecipe>>();
    }
}
