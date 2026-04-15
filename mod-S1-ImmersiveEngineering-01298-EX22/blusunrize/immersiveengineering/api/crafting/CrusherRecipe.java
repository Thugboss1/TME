// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.oredict.OreDictionary;
import java.util.Iterator;
import java.util.Collection;
import blusunrize.immersiveengineering.api.IEApi;
import java.util.List;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.NonNullList;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.ListUtils;
import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;

public class CrusherRecipe extends MultiblockRecipe
{
    public static float energyModifier;
    public static float timeModifier;
    public final String oreInputString;
    public final IngredientStack input;
    public final ItemStack output;
    public ItemStack[] secondaryOutput;
    public float[] secondaryChance;
    public static ArrayList<CrusherRecipe> recipeList;
    
    public CrusherRecipe(final ItemStack output, final Object input, final int energy) {
        this.output = output;
        this.input = ApiUtils.createIngredientStack(input);
        this.oreInputString = ((input instanceof String) ? ((String)input) : null);
        this.totalProcessEnergy = (int)Math.floor(energy * CrusherRecipe.energyModifier);
        this.totalProcessTime = (int)Math.floor(50.0f * CrusherRecipe.timeModifier);
        this.inputList = Lists.newArrayList((Object[])new IngredientStack[] { this.input });
        this.outputList = ListUtils.fromItem(this.output);
    }
    
    @Override
    public NonNullList<ItemStack> getActualItemOutputs(final TileEntity tile) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        list.add((Object)this.output);
        if (this.secondaryOutput != null && this.secondaryChance != null) {
            for (int i = 0; i < this.secondaryOutput.length; ++i) {
                if (Utils.RAND.nextFloat() < this.secondaryChance[i]) {
                    list.add((Object)this.secondaryOutput[i]);
                }
            }
        }
        return list;
    }
    
    public CrusherRecipe addToSecondaryOutput(final Object... outputs) {
        if (outputs.length % 2 != 0) {
            return this;
        }
        final ArrayList<ItemStack> newSecondaryOutput = new ArrayList<ItemStack>();
        final ArrayList<Float> newSecondaryChance = new ArrayList<Float>();
        if (this.secondaryOutput != null) {
            for (int i = 0; i < this.secondaryOutput.length; ++i) {
                newSecondaryOutput.add(this.secondaryOutput[i]);
                newSecondaryChance.add(this.secondaryChance[i]);
            }
        }
        for (int i = 0; i < outputs.length / 2; ++i) {
            if (outputs[i * 2] != null) {
                final Object o = ApiUtils.convertToValidRecipeInput(outputs[i * 2]);
                final ItemStack ss = (ItemStack)((o instanceof ItemStack) ? o : ((o instanceof List) ? IEApi.getPreferredStackbyMod((Collection<ItemStack>)o) : ItemStack.field_190927_a));
                if (!ss.func_190926_b()) {
                    newSecondaryOutput.add(ss);
                    newSecondaryChance.add((Float)outputs[i * 2 + 1]);
                }
            }
        }
        this.secondaryOutput = newSecondaryOutput.toArray(new ItemStack[newSecondaryOutput.size()]);
        this.secondaryChance = new float[newSecondaryChance.size()];
        int i = 0;
        for (final Float f : newSecondaryChance) {
            this.secondaryChance[i++] = f;
        }
        this.outputList = ListUtils.fromItems(this.secondaryOutput);
        if (this.outputList.isEmpty()) {
            this.outputList.add((Object)this.output);
        }
        else {
            this.outputList.add(0, (Object)this.output);
        }
        return this;
    }
    
    public static CrusherRecipe addRecipe(final ItemStack output, final Object input, final int energy) {
        final CrusherRecipe r = new CrusherRecipe(output, input, energy);
        if (r.input != null && !r.output.func_190926_b()) {
            CrusherRecipe.recipeList.add(r);
        }
        return r;
    }
    
    public static CrusherRecipe findRecipe(final ItemStack input) {
        for (final CrusherRecipe recipe : CrusherRecipe.recipeList) {
            if (recipe.input.matchesItemStack(input)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static List<CrusherRecipe> removeRecipesForOutput(final ItemStack stack) {
        final List<CrusherRecipe> list = new ArrayList<CrusherRecipe>();
        final Iterator<CrusherRecipe> it = CrusherRecipe.recipeList.iterator();
        while (it.hasNext()) {
            final CrusherRecipe ir = it.next();
            if (OreDictionary.itemMatches(ir.output, stack, true)) {
                list.add(ir);
                it.remove();
            }
        }
        return list;
    }
    
    public static List<CrusherRecipe> removeRecipesForInput(final ItemStack stack) {
        final List<CrusherRecipe> list = new ArrayList<CrusherRecipe>();
        final Iterator<CrusherRecipe> it = CrusherRecipe.recipeList.iterator();
        while (it.hasNext()) {
            final CrusherRecipe ir = it.next();
            if (ir.input.matchesItemStackIgnoringSize(stack)) {
                list.add(ir);
                it.remove();
            }
        }
        return list;
    }
    
    @Override
    public int getMultipleProcessTicks() {
        return 4;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("input", (NBTBase)this.input.writeToNBT(new NBTTagCompound()));
        return nbt;
    }
    
    public static CrusherRecipe loadFromNBT(final NBTTagCompound nbt) {
        final IngredientStack input = IngredientStack.readFromNBT(nbt.func_74775_l("input"));
        for (final CrusherRecipe recipe : CrusherRecipe.recipeList) {
            if (recipe.input.equals(input)) {
                return recipe;
            }
        }
        return null;
    }
    
    static {
        CrusherRecipe.energyModifier = 1.0f;
        CrusherRecipe.timeModifier = 1.0f;
        CrusherRecipe.recipeList = new ArrayList<CrusherRecipe>();
    }
}
