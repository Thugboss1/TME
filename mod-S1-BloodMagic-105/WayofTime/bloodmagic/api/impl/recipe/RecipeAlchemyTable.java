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

public class RecipeAlchemyTable
{
    @Nonnull
    private final NonNullList<Ingredient> input;
    @Nonnull
    private final ItemStack output;
    @Nonnegative
    private final int syphon;
    @Nonnegative
    private final int ticks;
    @Nonnegative
    private final int minimumTier;
    
    public RecipeAlchemyTable(@Nonnull final NonNullList<Ingredient> input, @Nonnull final ItemStack output, final int syphon, final int ticks, final int minimumTier) {
        Preconditions.checkNotNull((Object)input, (Object)"input cannot be null.");
        Preconditions.checkNotNull((Object)output, (Object)"output cannot be null.");
        Preconditions.checkArgument(syphon >= 0, (Object)"syphon cannot be negative.");
        Preconditions.checkArgument(ticks >= 0, (Object)"ticks cannot be negative.");
        Preconditions.checkArgument(minimumTier >= 0, (Object)"minimumTier cannot be negative.");
        this.input = input;
        this.output = output;
        this.syphon = syphon;
        this.ticks = ticks;
        this.minimumTier = minimumTier;
    }
    
    @Nonnull
    public final NonNullList<Ingredient> getInput() {
        return this.input;
    }
    
    @Nonnull
    public final ItemStack getOutput() {
        return this.output;
    }
    
    public final int getSyphon() {
        return this.syphon;
    }
    
    public final int getTicks() {
        return this.ticks;
    }
    
    public final int getMinimumTier() {
        return this.minimumTier;
    }
}
