// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api.impl.recipe;

import com.google.common.base.Preconditions;
import javax.annotation.Nonnegative;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;

public class RecipeSacrificeCraft
{
    @Nonnull
    private final NonNullList<Ingredient> input;
    @Nonnull
    private final ItemStack output;
    @Nonnegative
    private final double healthRequired;
    
    public RecipeSacrificeCraft(@Nonnull final NonNullList<Ingredient> input, @Nonnull final ItemStack output, @Nonnegative final double healthRequired) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        Preconditions.checkArgument(healthRequired >= 0.0, (Object)"healthRequired cannot be negative.");
        this.input = input;
        this.output = output;
        this.healthRequired = healthRequired;
    }
    
    @Nonnull
    public final NonNullList<Ingredient> getInput() {
        return this.input;
    }
    
    @Nonnull
    public final ItemStack getOutput() {
        return this.output;
    }
    
    @Nonnegative
    public final double getHealthRequired() {
        return this.healthRequired;
    }
}
