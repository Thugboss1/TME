// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.recipe;

import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.Iterator;
import arcaratus.bloodarsenal.modifier.ModifierHandler;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.ArrayList;
import arcaratus.bloodarsenal.modifier.Modifier;
import javax.annotation.Nonnegative;
import net.minecraft.item.crafting.Ingredient;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class RecipeSanguineInfusion
{
    @Nonnull
    private final ItemStack output;
    @Nonnull
    private final ItemStack infuse;
    @Nonnull
    private final List<Pair<Ingredient, Integer>> inputs;
    @Nonnegative
    private final int lpCost;
    private boolean isModifier;
    private String modifierKey;
    private Modifier modifier;
    private int levelMultiplier;
    private RecipeFilter filter;
    
    @SafeVarargs
    public RecipeSanguineInfusion(@Nonnull final ItemStack output, @Nonnegative final int lpCost, @Nonnull final ItemStack infuse, @Nonnull final Pair<Object, Integer>... inputs) {
        this.inputs = new ArrayList<Pair<Ingredient, Integer>>();
        this.isModifier = false;
        this.modifierKey = "";
        this.modifier = Modifier.EMPTY_MODIFIER;
        this.levelMultiplier = 1;
        this.filter = null;
        this.output = output.func_77946_l();
        this.infuse = infuse.func_77946_l();
        this.lpCost = lpCost;
        for (final Pair<Object, Integer> pair : inputs) {
            final Object o = pair.getLeft();
            final Integer i = (Integer)pair.getRight();
            if (o instanceof Item) {
                this.inputs.add(this.p(Ingredient.func_193369_a(new ItemStack[] { new ItemStack((Item)o) }), i));
            }
            else if (o instanceof Block) {
                this.inputs.add(this.p(Ingredient.func_193369_a(new ItemStack[] { new ItemStack((Block)o) }), i));
            }
            else if (o instanceof ItemStack) {
                this.inputs.add(this.p(Ingredient.func_193369_a(new ItemStack[] { ((ItemStack)o).func_77946_l() }), i));
            }
            else if (o instanceof String) {
                this.inputs.add(this.p((Ingredient)new OreIngredient((String)o), i));
            }
            else {
                if (!(o instanceof RecipeFilter)) {
                    throw new IllegalArgumentException("Invalid input: " + o);
                }
                this.filter = (RecipeFilter)o;
            }
        }
    }
    
    @SafeVarargs
    public RecipeSanguineInfusion(@Nonnegative final int lpCost, @Nonnull final String modifierKey, @Nonnull final Pair<Object, Integer>... inputs) {
        this.inputs = new ArrayList<Pair<Ingredient, Integer>>();
        this.isModifier = false;
        this.modifierKey = "";
        this.modifier = Modifier.EMPTY_MODIFIER;
        this.levelMultiplier = 1;
        this.filter = null;
        final ItemStack field_190927_a = ItemStack.field_190927_a;
        this.infuse = field_190927_a;
        this.output = field_190927_a;
        this.lpCost = lpCost;
        this.isModifier = true;
        this.modifierKey = modifierKey;
        this.modifier = ModifierHandler.getModifierFromKey("bloodarsenal.modifier." + modifierKey);
        for (final Pair<Object, Integer> pair : inputs) {
            final Object o = pair.getLeft();
            final Integer i = (Integer)pair.getRight();
            if (o instanceof Item) {
                this.inputs.add(this.p(Ingredient.func_193369_a(new ItemStack[] { new ItemStack((Item)o) }), i));
            }
            else if (o instanceof Block) {
                this.inputs.add(this.p(Ingredient.func_193369_a(new ItemStack[] { new ItemStack((Block)o) }), i));
            }
            else if (o instanceof ItemStack) {
                this.inputs.add(this.p(Ingredient.func_193369_a(new ItemStack[] { ((ItemStack)o).func_77946_l() }), i));
            }
            else if (o instanceof String) {
                this.inputs.add(this.p((Ingredient)new OreIngredient((String)o), i));
            }
            else {
                if (!(o instanceof RecipeFilter)) {
                    throw new IllegalArgumentException("Invalid input");
                }
                this.filter = (RecipeFilter)o;
            }
        }
    }
    
    public RecipeSanguineInfusion setLevelMultiplier(final int levelMultiplier) {
        this.levelMultiplier = levelMultiplier;
        return this;
    }
    
    public ItemStack getInfuse() {
        return this.infuse;
    }
    
    public ItemStack getOutput() {
        return this.output;
    }
    
    public int getLpCost() {
        return this.lpCost;
    }
    
    public boolean isModifier() {
        return this.isModifier;
    }
    
    public String getModifierKey() {
        return this.modifierKey;
    }
    
    public Modifier getModifier() {
        return this.modifier;
    }
    
    public int getLevelMultiplier() {
        return this.levelMultiplier;
    }
    
    public RecipeFilter getFilter() {
        return this.filter;
    }
    
    public List<Pair<Ingredient, Integer>> getInputs() {
        return this.getInputsForLevel(-1);
    }
    
    public List<Pair<Ingredient, Integer>> getInputsForLevel(final int modifierLevel) {
        if (modifierLevel <= 0) {
            return this.inputs;
        }
        final List<Pair<Ingredient, Integer>> inputsForLevel = new ArrayList<Pair<Ingredient, Integer>>();
        for (final Pair<Ingredient, Integer> entry : this.inputs) {
            inputsForLevel.add(this.p((Ingredient)entry.getKey(), (int)entry.getValue() * (modifierLevel + 1) * this.getLevelMultiplier()));
        }
        return inputsForLevel;
    }
    
    public List<List<ItemStack>> getItemStackInputs(final int modifierLevel) {
        final List<List<ItemStack>> stackSet = new ArrayList<List<ItemStack>>();
        for (final Pair<Ingredient, Integer> entry : this.getInputsForLevel(modifierLevel)) {
            final List<ItemStack> actualStacks = new ArrayList<ItemStack>();
            for (final ItemStack itemStack : ((Ingredient)entry.getKey()).func_193365_a()) {
                actualStacks.add(ItemHandlerHelper.copyStackWithSize(itemStack, (int)entry.getValue()));
            }
            stackSet.add(actualStacks);
        }
        return stackSet;
    }
    
    public boolean matches(final ItemStack infuseStack, final List<ItemStack> itemStackInputs) {
        return this.matches(infuseStack, itemStackInputs, -1);
    }
    
    public boolean matches(final ItemStack infuseStack, final List<ItemStack> itemStackInputs, final int modifierLevel) {
        if (!this.infuse.func_190926_b() && !ItemStack.func_179545_c(this.infuse, infuseStack)) {
            return false;
        }
        final List<ItemStack> dummyList = itemStackInputs.stream().map((Function<? super Object, ?>)ItemStack::func_77946_l).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
        final List<Pair<Ingredient, Integer>> ingredientsMap = this.getInputsForLevel(modifierLevel);
        final boolean filterExists = this.filter != null;
        for (final Pair<Ingredient, Integer> entry : ingredientsMap) {
            boolean foundIngredient = false;
            for (final ItemStack input : dummyList) {
                final Ingredient ingredient = (Ingredient)entry.getKey();
                if (ingredient.apply(input) && input.func_190916_E() >= (int)entry.getValue()) {
                    foundIngredient = true;
                    dummyList.remove(input);
                    break;
                }
                if (filterExists && this.filter.matches(input)) {
                    dummyList.remove(input);
                    break;
                }
            }
            if (!foundIngredient) {
                return false;
            }
        }
        for (final ItemStack input2 : dummyList) {
            if (!input2.func_190926_b()) {
                return false;
            }
        }
        return dummyList.isEmpty();
    }
    
    public boolean matchesWithSpecificity(final ItemStack itemStack, final ItemStack compareStack) {
        if (!PotionUtils.func_185189_a(itemStack).isEmpty() && !PotionUtils.func_185189_a(compareStack).isEmpty()) {
            final Potion potion = PotionUtils.func_185189_a(itemStack).get(0).func_188419_a();
            final Potion comparePotion = PotionUtils.func_185189_a(compareStack).get(0).func_188419_a();
            return potion == comparePotion && (this.filter == null || this.filter.matches(itemStack)) && ItemStack.func_179545_c(itemStack, compareStack);
        }
        return (this.filter == null || this.filter.matches(itemStack)) && ItemStack.func_179545_c(itemStack, compareStack);
    }
    
    public Pair<Ingredient, Integer> p(final Ingredient ingredient, final int i) {
        return (Pair<Ingredient, Integer>)Pair.of((Object)ingredient, (Object)i);
    }
}
