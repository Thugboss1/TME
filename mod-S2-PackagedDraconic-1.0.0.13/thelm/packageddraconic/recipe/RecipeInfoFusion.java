// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.recipe;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.IngredientNBT;
import org.apache.commons.lang3.ArrayUtils;
import net.minecraft.world.World;
import net.minecraft.util.math.MathHelper;
import java.util.Collections;
import thelm.packagedauto.api.IRecipeType;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.crafting.Ingredient;
import java.util.Iterator;
import thelm.packagedauto.api.IRecipeInfo;
import thelm.packagedauto.util.PatternHelper;
import java.util.Collection;
import net.minecraftforge.common.util.RecipeMatcher;
import com.google.common.collect.Lists;
import com.brandon3055.draconicevolution.lib.RecipeManager;
import thelm.packagedauto.api.MiscUtil;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import thelm.packagedauto.api.IPackagePattern;
import java.util.List;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;

public class RecipeInfoFusion implements IRecipeInfoFusion
{
    IFusionRecipe recipe;
    ItemStack inputCore;
    List<ItemStack> inputInjector;
    List<ItemStack> input;
    ItemStack output;
    List<IPackagePattern> patterns;
    
    public RecipeInfoFusion() {
        this.inputCore = ItemStack.field_190927_a;
        this.inputInjector = new ArrayList<ItemStack>();
        this.input = new ArrayList<ItemStack>();
        this.patterns = new ArrayList<IPackagePattern>();
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.inputInjector.clear();
        this.input.clear();
        this.output = ItemStack.field_190927_a;
        this.inputCore = new ItemStack(nbt.func_74775_l("InputCore"));
        MiscUtil.loadAllItems(nbt.func_150295_c("InputInjector", 10), (List)this.inputInjector);
        this.patterns.clear();
        if (this.inputInjector.isEmpty()) {
            return;
        }
        for (final IFusionRecipe recipe : RecipeManager.FUSION_REGISTRY.getRecipes()) {
            if (recipe.isRecipeCatalyst(this.inputCore) && recipe.getRecipeIngredients().size() == this.inputInjector.size()) {
                final List<Ingredient> matchers = Lists.transform(recipe.getRecipeIngredients(), RecipeInfoFusion::getIngredient);
                if (RecipeMatcher.findMatches((List)this.inputInjector, (List)matchers) == null) {
                    continue;
                }
                this.recipe = recipe;
                if (!recipe.getRecipeCatalyst().func_190926_b()) {
                    this.inputCore.func_190920_e(recipe.getRecipeCatalyst().func_190916_E());
                    break;
                }
                break;
            }
        }
        if (this.recipe != null) {
            final List<ItemStack> toCondense = new ArrayList<ItemStack>(this.inputInjector);
            toCondense.add(this.inputCore);
            this.input.addAll(MiscUtil.condenseStacks((List)toCondense));
            this.output = this.recipe.getRecipeOutput(this.inputCore);
            for (int i = 0; i * 9 < this.input.size(); ++i) {
                this.patterns.add((IPackagePattern)new PatternHelper((IRecipeInfo)this, i));
            }
        }
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        final NBTTagCompound inputCoreTag = this.inputCore.func_77955_b(new NBTTagCompound());
        final NBTTagList inputInjectorTag = MiscUtil.saveAllItems(new NBTTagList(), (List)this.inputInjector);
        nbt.func_74782_a("InputCore", (NBTBase)inputCoreTag);
        nbt.func_74782_a("InputInjector", (NBTBase)inputInjectorTag);
        return nbt;
    }
    
    public IRecipeType getRecipeType() {
        return (IRecipeType)RecipeTypeFusion.INSTANCE;
    }
    
    public boolean isValid() {
        return this.recipe != null;
    }
    
    public List<IPackagePattern> getPatterns() {
        return Collections.unmodifiableList((List<? extends IPackagePattern>)this.patterns);
    }
    
    @Override
    public ItemStack getCoreInput() {
        return this.inputCore.func_77946_l();
    }
    
    @Override
    public List<ItemStack> getInjectorInputs() {
        return Collections.unmodifiableList((List<? extends ItemStack>)this.inputInjector);
    }
    
    public List<ItemStack> getInputs() {
        return Collections.unmodifiableList((List<? extends ItemStack>)this.input);
    }
    
    @Override
    public ItemStack getOutput() {
        return this.output.func_77946_l();
    }
    
    @Override
    public int getTierRequired() {
        return MathHelper.func_76125_a(this.recipe.getRecipeTier(), 0, 3);
    }
    
    @Override
    public long getEnergyRequired() {
        return this.recipe.getIngredientEnergyCost();
    }
    
    @Override
    public IFusionRecipe getRecipe() {
        return this.recipe;
    }
    
    public void generateFromStacks(final List<ItemStack> input, final List<ItemStack> output, final World world) {
        this.recipe = null;
        this.inputCore = ItemStack.field_190927_a;
        this.inputInjector.clear();
        this.input.clear();
        this.patterns.clear();
        final int[] slotArray = RecipeTypeFusion.SLOTS.toIntArray();
        ArrayUtils.shift(slotArray, 0, 25, 1);
        for (int i = 0; i < 49; ++i) {
            final ItemStack toSet = input.get(slotArray[i]);
            if (!toSet.func_190926_b()) {
                toSet.func_190920_e(1);
                if (i == 0) {
                    this.inputCore = toSet;
                }
                else {
                    this.inputInjector.add(toSet.func_77946_l());
                }
            }
            else if (i == 0) {
                return;
            }
        }
        for (final IFusionRecipe recipe : RecipeManager.FUSION_REGISTRY.getRecipes()) {
            if (recipe.isRecipeCatalyst(this.inputCore) && recipe.getRecipeIngredients().size() == this.inputInjector.size()) {
                final List<Ingredient> matchers = Lists.transform(recipe.getRecipeIngredients(), RecipeInfoFusion::getIngredient);
                if (RecipeMatcher.findMatches((List)this.inputInjector, (List)matchers) != null) {
                    this.recipe = recipe;
                    if (!recipe.getRecipeCatalyst().func_190926_b()) {
                        this.inputCore.func_190920_e(recipe.getRecipeCatalyst().func_190916_E());
                        this.inputCore = this.inputCore.func_77946_l();
                    }
                    final List<ItemStack> toCondense = new ArrayList<ItemStack>(this.inputInjector);
                    toCondense.add(this.inputCore);
                    this.input.addAll(MiscUtil.condenseStacks((List)toCondense));
                    this.output = recipe.getRecipeOutput(this.inputCore).func_77946_l();
                    for (int j = 0; j * 9 < this.input.size(); ++j) {
                        this.patterns.add((IPackagePattern)new PatternHelper((IRecipeInfo)this, j));
                    }
                    return;
                }
                continue;
            }
        }
    }
    
    protected static Ingredient getIngredient(final Object obj) {
        if (obj instanceof ItemStack) {
            final ItemStack stack = (ItemStack)obj;
            return (Ingredient)(stack.func_77942_o() ? new IngredientNBT(stack) {} : Ingredient.func_193369_a(new ItemStack[] { stack }));
        }
        return CraftingHelper.getIngredient(obj);
    }
    
    public Int2ObjectMap<ItemStack> getEncoderStacks() {
        final Int2ObjectMap<ItemStack> map = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap();
        final int[] slotArray = RecipeTypeFusion.SLOTS.toIntArray();
        ArrayUtils.remove(slotArray, 24);
        map.put(40, (Object)this.inputCore);
        for (int i = 0; i < this.inputInjector.size(); ++i) {
            map.put(slotArray[i], (Object)this.inputInjector.get(i));
        }
        return map;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof RecipeInfoFusion) {
            final RecipeInfoFusion other = (RecipeInfoFusion)obj;
            return MiscUtil.recipeEquals((IRecipeInfo)this, (Object)this.recipe, (IRecipeInfo)other, (Object)other.recipe);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return MiscUtil.recipeHashCode((IRecipeInfo)this, (Object)this.recipe);
    }
}
