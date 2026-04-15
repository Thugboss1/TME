// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries.inscriber;

import java.util.ArrayList;
import appeng.api.features.InscriberProcessType;
import java.util.List;
import java.util.Iterator;
import java.util.function.Consumer;
import com.google.common.base.Preconditions;
import appeng.api.features.IInscriberRecipeBuilder;
import javax.annotation.Nonnull;
import java.util.Collections;
import java.util.Collection;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import appeng.api.features.IInscriberRecipe;
import java.util.Set;
import appeng.api.features.IInscriberRegistry;

public final class InscriberRegistry implements IInscriberRegistry
{
    private final Set<IInscriberRecipe> recipes;
    private final Set<ItemStack> optionals;
    private final Set<ItemStack> inputs;
    
    public InscriberRegistry() {
        this.inputs = new HashSet<ItemStack>();
        this.optionals = new HashSet<ItemStack>();
        this.recipes = new HashSet<IInscriberRecipe>();
    }
    
    @Nonnull
    @Override
    public Collection<IInscriberRecipe> getRecipes() {
        return Collections.unmodifiableCollection((Collection<? extends IInscriberRecipe>)this.recipes);
    }
    
    @Nonnull
    @Override
    public Set<ItemStack> getOptionals() {
        return this.optionals;
    }
    
    @Nonnull
    @Override
    public Set<ItemStack> getInputs() {
        return this.inputs;
    }
    
    @Nonnull
    @Override
    public IInscriberRecipeBuilder builder() {
        return new Builder();
    }
    
    @Override
    public boolean addRecipe(final IInscriberRecipe recipe) {
        Preconditions.checkNotNull((Object)recipe, (Object)"Tried to add (null) as inscriber recipe to the registry.");
        if (this.recipes.add(recipe)) {
            recipe.getTopOptional().ifPresent(this.optionals::add);
            recipe.getBottomOptional().ifPresent(this.optionals::add);
            this.inputs.addAll(recipe.getInputs());
            return true;
        }
        return false;
    }
    
    @Override
    public boolean removeRecipe(final IInscriberRecipe toBeRemovedRecipe) {
        Preconditions.checkNotNull((Object)toBeRemovedRecipe, (Object)"Tried to remove (null) from the registry.");
        boolean changed = false;
        final Iterator<IInscriberRecipe> iterator = this.recipes.iterator();
        while (iterator.hasNext()) {
            final IInscriberRecipe recipe = iterator.next();
            if (recipe.equals(toBeRemovedRecipe)) {
                changed = true;
                iterator.remove();
            }
        }
        return changed;
    }
    
    private static final class Builder implements IInscriberRecipeBuilder
    {
        private List<ItemStack> inputs;
        private ItemStack output;
        private ItemStack topOptional;
        private ItemStack bottomOptional;
        private InscriberProcessType type;
        
        @Nonnull
        @Override
        public Builder withInputs(@Nonnull final Collection<ItemStack> inputs) {
            Preconditions.checkNotNull((Object)inputs);
            Preconditions.checkArgument(!inputs.isEmpty());
            (this.inputs = new ArrayList<ItemStack>(inputs.size())).addAll(inputs);
            return this;
        }
        
        @Nonnull
        @Override
        public Builder withOutput(@Nonnull final ItemStack output) {
            Preconditions.checkNotNull((Object)output);
            Preconditions.checkArgument(!output.func_190926_b());
            this.output = output;
            return this;
        }
        
        @Nonnull
        @Override
        public Builder withTopOptional(@Nonnull final ItemStack topOptional) {
            Preconditions.checkNotNull((Object)topOptional);
            Preconditions.checkArgument(!topOptional.func_190926_b());
            this.topOptional = topOptional;
            return this;
        }
        
        @Nonnull
        @Override
        public Builder withBottomOptional(@Nonnull final ItemStack bottomOptional) {
            Preconditions.checkNotNull((Object)bottomOptional);
            Preconditions.checkArgument(!bottomOptional.func_190926_b());
            this.bottomOptional = bottomOptional;
            return this;
        }
        
        @Nonnull
        @Override
        public Builder withProcessType(@Nonnull final InscriberProcessType type) {
            Preconditions.checkNotNull((Object)type);
            this.type = type;
            return this;
        }
        
        @Nonnull
        @Override
        public IInscriberRecipe build() {
            Preconditions.checkState(this.inputs != null, (Object)"Input must be defined.");
            Preconditions.checkState(!this.inputs.isEmpty(), (Object)"Input must have a size.");
            Preconditions.checkState(!this.output.func_190926_b(), (Object)"Output cannot be empty.");
            Preconditions.checkState(!this.topOptional.func_190926_b() || !this.bottomOptional.func_190926_b(), (Object)"One optional must be defined.");
            Preconditions.checkState(this.type != null, (Object)"Process type must be defined.");
            return new InscriberRecipe(this.inputs, this.output, this.topOptional, this.bottomOptional, this.type);
        }
    }
}
