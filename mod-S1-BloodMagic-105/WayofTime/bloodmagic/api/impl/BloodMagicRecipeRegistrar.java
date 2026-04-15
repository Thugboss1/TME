// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api.impl;

import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraftforge.common.crafting.CraftingHelper;
import WayofTime.bloodmagic.core.recipe.IngredientBloodOrb;
import WayofTime.bloodmagic.orb.IBloodOrb;
import com.google.common.collect.Lists;
import net.minecraft.util.NonNullList;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnegative;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.item.crafting.Ingredient;
import com.google.common.collect.Sets;
import WayofTime.bloodmagic.api.impl.recipe.RecipeSacrificeCraft;
import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyArray;
import WayofTime.bloodmagic.api.impl.recipe.RecipeTartaricForge;
import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyTable;
import WayofTime.bloodmagic.api.impl.recipe.RecipeBloodAltar;
import java.util.Set;
import WayofTime.bloodmagic.api.IBloodMagicRecipeRegistrar;

public class BloodMagicRecipeRegistrar implements IBloodMagicRecipeRegistrar
{
    private final Set<RecipeBloodAltar> altarRecipes;
    private final Set<RecipeAlchemyTable> alchemyRecipes;
    private final Set<RecipeTartaricForge> tartaricForgeRecipes;
    private final Set<RecipeAlchemyArray> alchemyArrayRecipes;
    private final Set<RecipeSacrificeCraft> sacrificeCraftRecipes;
    
    public BloodMagicRecipeRegistrar() {
        this.altarRecipes = Sets.newHashSet();
        this.alchemyRecipes = Sets.newHashSet();
        this.tartaricForgeRecipes = Sets.newHashSet();
        this.alchemyArrayRecipes = Sets.newHashSet();
        this.sacrificeCraftRecipes = Sets.newHashSet();
    }
    
    @Override
    public void addBloodAltar(@Nonnull final Ingredient input, @Nonnull final ItemStack output, @Nonnegative final int minimumTier, @Nonnegative final int syphon, @Nonnegative final int consumeRate, @Nonnegative final int drainRate) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        Preconditions.checkArgument(minimumTier >= 0, (Object)"minimumTier cannot be negative.");
        Preconditions.checkArgument(syphon >= 0, (Object)"syphon cannot be negative.");
        Preconditions.checkArgument(consumeRate >= 0, (Object)"consumeRate cannot be negative.");
        Preconditions.checkArgument(drainRate >= 0, (Object)"drainRate cannot be negative.");
        this.altarRecipes.add(new RecipeBloodAltar(input, output, minimumTier, syphon, consumeRate, drainRate));
    }
    
    @Override
    public boolean removeBloodAltar(@Nonnull final ItemStack input) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        return this.altarRecipes.remove(this.getBloodAltar(input));
    }
    
    @Override
    public void addAlchemyTable(@Nonnull final ItemStack output, @Nonnegative final int syphon, @Nonnegative final int ticks, @Nonnegative final int minimumTier, @Nonnull final Ingredient... input) {
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        Preconditions.checkArgument(syphon >= 0, (Object)"syphon cannot be negative.");
        Preconditions.checkArgument(ticks >= 0, (Object)"ticks cannot be negative.");
        Preconditions.checkArgument(minimumTier >= 0, (Object)"minimumTier cannot be negative.");
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        final NonNullList<Ingredient> inputs = (NonNullList<Ingredient>)NonNullList.func_193580_a((Object)Ingredient.field_193370_a, (Object[])input);
        this.alchemyRecipes.add(new RecipeAlchemyTable(inputs, output, syphon, ticks, minimumTier));
    }
    
    public void addAlchemyTable(@Nonnull final ItemStack output, @Nonnegative final int syphon, @Nonnegative final int ticks, @Nonnegative final int minimumTier, @Nonnull final Object... input) {
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        Preconditions.checkArgument(syphon >= 0, (Object)"syphon cannot be negative.");
        Preconditions.checkArgument(ticks >= 0, (Object)"ticks cannot be negative.");
        Preconditions.checkArgument(minimumTier >= 0, (Object)"minimumTier cannot be negative.");
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        final List<Ingredient> ingredients = Lists.newArrayList();
        for (final Object object : input) {
            if (object instanceof ItemStack && ((ItemStack)object).func_77973_b() instanceof IBloodOrb) {
                ingredients.add(new IngredientBloodOrb(((IBloodOrb)((ItemStack)object).func_77973_b()).getOrb((ItemStack)object)));
            }
            else {
                ingredients.add(CraftingHelper.getIngredient(object));
            }
        }
        this.addAlchemyTable(output, syphon, ticks, minimumTier, (Ingredient[])ingredients.toArray(new Ingredient[0]));
    }
    
    public void addAlchemyTable(final RecipeAlchemyTable recipe) {
        this.alchemyRecipes.add(recipe);
    }
    
    @Override
    public boolean removeAlchemyTable(@Nonnull final ItemStack... input) {
        Preconditions.checkNotNull((Object)input, (Object)"inputs cannot be null.");
        for (final ItemStack stack : input) {
            Preconditions.checkNotNull((Object)stack, (Object)"input cannot be null.");
        }
        return this.alchemyRecipes.remove(this.getAlchemyTable(Lists.newArrayList((Object[])input)));
    }
    
    @Override
    public void addTartaricForge(@Nonnull final ItemStack output, @Nonnegative final double minimumSouls, @Nonnegative final double soulDrain, @Nonnull final Ingredient... input) {
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        Preconditions.checkArgument(minimumSouls >= 0.0, (Object)"minimumSouls cannot be negative.");
        Preconditions.checkArgument(soulDrain >= 0.0, (Object)"soulDrain cannot be negative.");
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        final NonNullList<Ingredient> inputs = (NonNullList<Ingredient>)NonNullList.func_193580_a((Object)Ingredient.field_193370_a, (Object[])input);
        this.tartaricForgeRecipes.add(new RecipeTartaricForge(inputs, output, minimumSouls, soulDrain));
    }
    
    @Override
    public boolean removeTartaricForge(@Nonnull final ItemStack... input) {
        Preconditions.checkNotNull((Object)input, (Object)"inputs cannot be null.");
        for (final ItemStack stack : input) {
            Preconditions.checkNotNull((Object)stack, (Object)"input cannot be null.");
        }
        return this.tartaricForgeRecipes.remove(this.getTartaricForge(Lists.newArrayList((Object[])input)));
    }
    
    public void addTartaricForge(@Nonnull final ItemStack output, @Nonnegative final double minimumSouls, @Nonnegative final double soulDrain, @Nonnull final Object... input) {
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        Preconditions.checkArgument(minimumSouls >= 0.0, (Object)"minimumSouls cannot be negative.");
        Preconditions.checkArgument(soulDrain >= 0.0, (Object)"soulDrain cannot be negative.");
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        final List<Ingredient> ingredients = Lists.newArrayList();
        for (final Object object : input) {
            if (object instanceof ItemStack && ((ItemStack)object).func_77973_b() instanceof IBloodOrb) {
                ingredients.add(new IngredientBloodOrb(((IBloodOrb)((ItemStack)object).func_77973_b()).getOrb((ItemStack)object)));
            }
            else {
                ingredients.add(CraftingHelper.getIngredient(object));
            }
        }
        this.addTartaricForge(output, minimumSouls, soulDrain, (Ingredient[])ingredients.toArray(new Ingredient[0]));
    }
    
    @Override
    public void addAlchemyArray(@Nonnull final Ingredient input, @Nonnull final Ingredient catalyst, @Nonnull final ItemStack output, @Nullable final ResourceLocation circleTexture) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        Preconditions.checkNotNull((Object)catalyst, (Object)"catalyst cannot be null.");
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        this.alchemyArrayRecipes.add(new RecipeAlchemyArray(input, catalyst, output, circleTexture));
    }
    
    @Override
    public boolean removeAlchemyArray(@Nonnull final ItemStack input, @Nonnull final ItemStack catalyst) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        Preconditions.checkNotNull((Object)catalyst, (Object)"catalyst cannot be null.");
        return this.alchemyArrayRecipes.remove(this.getAlchemyArray(input, catalyst));
    }
    
    public void addAlchemyArray(@Nonnull final ItemStack input, @Nonnull final ItemStack catalyst, @Nonnull final ItemStack output, @Nullable final ResourceLocation circleTexture) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        Preconditions.checkNotNull((Object)catalyst, (Object)"catalyst cannot be null.");
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        this.addAlchemyArray(Ingredient.func_193369_a(new ItemStack[] { input }), Ingredient.func_193369_a(new ItemStack[] { catalyst }), output, circleTexture);
    }
    
    public void addSacrificeCraft(@Nonnull final ItemStack output, @Nonnegative final double healthRequired, @Nonnull final Object... input) {
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        Preconditions.checkArgument(healthRequired >= 0.0, (Object)"healthRequired cannot be negative.");
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        final List<Ingredient> ingredients = Lists.newArrayList();
        for (final Object object : input) {
            if (object instanceof ItemStack && ((ItemStack)object).func_77973_b() instanceof IBloodOrb) {
                ingredients.add(new IngredientBloodOrb(((IBloodOrb)((ItemStack)object).func_77973_b()).getOrb((ItemStack)object)));
            }
            else {
                ingredients.add(CraftingHelper.getIngredient(object));
            }
        }
        this.addSacrificeCraft(output, healthRequired, (Ingredient[])ingredients.toArray(new Ingredient[0]));
    }
    
    @Override
    public boolean removeSacrificeCraft(@Nonnull final ItemStack... input) {
        Preconditions.checkNotNull((Object)input, (Object)"inputs cannot be null.");
        for (final ItemStack stack : input) {
            Preconditions.checkNotNull((Object)stack, (Object)"input cannot be null.");
        }
        return this.sacrificeCraftRecipes.remove(this.getSacrificeCraft(Lists.newArrayList((Object[])input)));
    }
    
    @Override
    public void addSacrificeCraft(@Nonnull final ItemStack output, @Nonnegative final double healthRequired, @Nonnull final Ingredient... input) {
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        Preconditions.checkArgument(healthRequired >= 0.0, (Object)"healthRequired cannot be negative.");
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        final NonNullList<Ingredient> inputs = (NonNullList<Ingredient>)NonNullList.func_193580_a((Object)Ingredient.field_193370_a, (Object[])input);
        this.sacrificeCraftRecipes.add(new RecipeSacrificeCraft(inputs, output, healthRequired));
    }
    
    @Nullable
    public RecipeBloodAltar getBloodAltar(@Nonnull final ItemStack input) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        if (input.func_190926_b()) {
            return null;
        }
        for (final RecipeBloodAltar recipe : this.altarRecipes) {
            if (recipe.getInput().test((Object)input)) {
                return recipe;
            }
        }
        return null;
    }
    
    @Nullable
    public RecipeAlchemyTable getAlchemyTable(@Nonnull final List<ItemStack> input) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        if (input.isEmpty()) {
            return null;
        }
    Label_0028:
        for (final RecipeAlchemyTable recipe : this.alchemyRecipes) {
            if (recipe.getInput().size() != input.size()) {
                continue;
            }
            final List<Ingredient> recipeInput = new ArrayList<Ingredient>((Collection<? extends Ingredient>)recipe.getInput());
            for (int i = 0; i < input.size(); ++i) {
                boolean matched = false;
                for (int j = 0; j < recipeInput.size(); ++j) {
                    final Ingredient ingredient = recipeInput.get(j);
                    if (ingredient.apply((ItemStack)input.get(i))) {
                        matched = true;
                        recipeInput.remove(j);
                        break;
                    }
                }
                if (!matched) {
                    continue Label_0028;
                }
            }
            return recipe;
        }
        return null;
    }
    
    @Nullable
    public RecipeTartaricForge getTartaricForge(@Nonnull final List<ItemStack> input) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        if (input.isEmpty()) {
            return null;
        }
    Label_0028:
        for (final RecipeTartaricForge recipe : this.tartaricForgeRecipes) {
            if (recipe.getInput().size() != input.size()) {
                continue;
            }
            final List<Ingredient> recipeInput = new ArrayList<Ingredient>((Collection<? extends Ingredient>)recipe.getInput());
            for (int i = 0; i < input.size(); ++i) {
                boolean matched = false;
                for (int j = 0; j < recipeInput.size(); ++j) {
                    final Ingredient ingredient = recipeInput.get(j);
                    if (ingredient.apply((ItemStack)input.get(i))) {
                        matched = true;
                        recipeInput.remove(j);
                        break;
                    }
                }
                if (!matched) {
                    continue Label_0028;
                }
            }
            return recipe;
        }
        return null;
    }
    
    @Nullable
    public RecipeSacrificeCraft getSacrificeCraft(@Nonnull final List<ItemStack> input) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        if (input.isEmpty()) {
            return null;
        }
    Label_0028:
        for (final RecipeSacrificeCraft recipe : this.sacrificeCraftRecipes) {
            if (recipe.getInput().size() != input.size()) {
                continue;
            }
            final List<Ingredient> recipeInput = new ArrayList<Ingredient>((Collection<? extends Ingredient>)recipe.getInput());
            for (int i = 0; i < input.size(); ++i) {
                boolean matched = false;
                for (int j = 0; j < recipeInput.size(); ++j) {
                    final Ingredient ingredient = recipeInput.get(j);
                    if (ingredient.apply((ItemStack)input.get(i))) {
                        matched = true;
                        recipeInput.remove(j);
                        break;
                    }
                }
                if (!matched) {
                    continue Label_0028;
                }
            }
            return recipe;
        }
        return null;
    }
    
    @Nullable
    public RecipeAlchemyArray getAlchemyArray(@Nonnull final ItemStack input, @Nonnull final ItemStack catalyst) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        if (input.func_190926_b()) {
            return null;
        }
        for (final RecipeAlchemyArray recipe : this.alchemyArrayRecipes) {
            if (recipe.getInput().test((Object)input) && recipe.getCatalyst().test((Object)catalyst)) {
                return recipe;
            }
        }
        return null;
    }
    
    public Set<RecipeBloodAltar> getAltarRecipes() {
        return (Set<RecipeBloodAltar>)ImmutableSet.copyOf((Collection)this.altarRecipes);
    }
    
    public Set<RecipeAlchemyTable> getAlchemyRecipes() {
        return (Set<RecipeAlchemyTable>)ImmutableSet.copyOf((Collection)this.alchemyRecipes);
    }
    
    public Set<RecipeTartaricForge> getTartaricForgeRecipes() {
        return (Set<RecipeTartaricForge>)ImmutableSet.copyOf((Collection)this.tartaricForgeRecipes);
    }
    
    public Set<RecipeAlchemyArray> getAlchemyArrayRecipes() {
        return (Set<RecipeAlchemyArray>)ImmutableSet.copyOf((Collection)this.alchemyArrayRecipes);
    }
}
