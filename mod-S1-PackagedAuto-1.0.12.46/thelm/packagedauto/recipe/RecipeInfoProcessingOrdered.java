// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.recipe;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.Collection;
import net.minecraft.world.World;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collections;
import thelm.packagedauto.api.IRecipeType;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import thelm.packagedauto.util.PatternHelper;
import thelm.packagedauto.api.MiscUtil;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import thelm.packagedauto.api.IPackagePattern;
import net.minecraft.item.ItemStack;
import java.util.List;
import thelm.packagedauto.api.IRecipeInfo;

public class RecipeInfoProcessingOrdered implements IRecipeInfo
{
    List<ItemStack> input;
    List<ItemStack> output;
    List<IPackagePattern> patterns;
    
    public RecipeInfoProcessingOrdered() {
        this.input = new ArrayList<ItemStack>();
        this.output = new ArrayList<ItemStack>();
        this.patterns = new ArrayList<IPackagePattern>();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        MiscUtil.loadAllItems(nbt.func_150295_c("Input", 10), this.input);
        MiscUtil.loadAllItems(nbt.func_150295_c("Output", 10), this.output);
        this.patterns.clear();
        for (int i = 0; i * 9 < this.input.size(); ++i) {
            this.patterns.add(new PatternHelper(this, i, true));
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        final NBTTagList inputTag = MiscUtil.saveAllItems(new NBTTagList(), this.input);
        nbt.func_74782_a("Input", (NBTBase)inputTag);
        final NBTTagList outputTag = MiscUtil.saveAllItems(new NBTTagList(), this.output);
        nbt.func_74782_a("Output", (NBTBase)outputTag);
        return nbt;
    }
    
    @Override
    public IRecipeType getRecipeType() {
        return RecipeTypeProcessingOrdered.INSTANCE;
    }
    
    @Override
    public boolean isValid() {
        return !this.input.isEmpty();
    }
    
    @Override
    public List<IPackagePattern> getPatterns() {
        return Collections.unmodifiableList((List<? extends IPackagePattern>)this.patterns);
    }
    
    @Override
    public List<ItemStack> getInputs() {
        return Collections.unmodifiableList((List<? extends ItemStack>)this.input);
    }
    
    @Override
    public List<ItemStack> getOutputs() {
        return Collections.unmodifiableList((List<? extends ItemStack>)this.output);
    }
    
    private static List<ItemStack> removeEmptyStacks(final List<ItemStack> stacks) {
        return stacks.stream().filter(stack -> !stack.func_190926_b()).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
    }
    
    @Override
    public void generateFromStacks(final List<ItemStack> input, final List<ItemStack> output, final World world) {
        this.input.clear();
        this.input.addAll(removeEmptyStacks(input));
        this.output.clear();
        this.output.addAll(removeEmptyStacks(output));
        this.patterns.clear();
        for (int i = 0; i * 9 < this.input.size(); ++i) {
            this.patterns.add(new PatternHelper(this, i, true));
        }
    }
    
    @Override
    public Int2ObjectMap<ItemStack> getEncoderStacks() {
        final Int2ObjectMap<ItemStack> map = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap();
        for (int i = 0; i < this.input.size(); ++i) {
            map.put(i, (Object)this.input.get(i));
        }
        for (int i = 0; i < this.output.size(); ++i) {
            map.put(i + 81, (Object)this.output.get(i));
        }
        return map;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof RecipeInfoProcessingOrdered) {
            final RecipeInfoProcessingOrdered other = (RecipeInfoProcessingOrdered)obj;
            return MiscUtil.recipeEquals(this, null, other, null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return MiscUtil.recipeHashCode(this, null);
    }
}
