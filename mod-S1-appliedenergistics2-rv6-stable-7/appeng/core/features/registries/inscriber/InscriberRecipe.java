// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries.inscriber;

import java.util.ArrayList;
import javax.annotation.Nullable;
import java.util.Collection;
import appeng.api.features.InscriberProcessType;
import java.util.Optional;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.List;
import appeng.api.features.IInscriberRecipe;

public class InscriberRecipe implements IInscriberRecipe
{
    @Nonnull
    private final List<ItemStack> inputs;
    @Nonnull
    private final ItemStack output;
    @Nonnull
    private final Optional<ItemStack> maybeTop;
    @Nonnull
    private final Optional<ItemStack> maybeBot;
    @Nonnull
    private final InscriberProcessType type;
    
    InscriberRecipe(@Nonnull final Collection<ItemStack> inputs, @Nonnull final ItemStack output, @Nullable final ItemStack top, @Nullable final ItemStack bot, @Nonnull final InscriberProcessType type) {
        (this.inputs = new ArrayList<ItemStack>(inputs.size())).addAll(inputs);
        this.output = output;
        this.maybeTop = Optional.ofNullable(top);
        this.maybeBot = Optional.ofNullable(bot);
        this.type = type;
    }
    
    @Nonnull
    @Override
    public final List<ItemStack> getInputs() {
        return this.inputs;
    }
    
    @Nonnull
    @Override
    public final ItemStack getOutput() {
        return this.output;
    }
    
    @Nonnull
    @Override
    public final Optional<ItemStack> getTopOptional() {
        return this.maybeTop;
    }
    
    @Nonnull
    @Override
    public final Optional<ItemStack> getBottomOptional() {
        return this.maybeBot;
    }
    
    @Nonnull
    @Override
    public final InscriberProcessType getProcessType() {
        return this.type;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof IInscriberRecipe)) {
            return false;
        }
        final IInscriberRecipe that = (IInscriberRecipe)o;
        return this.inputs.equals(that.getInputs()) && this.output.equals(that.getOutput()) && this.maybeTop.equals(that.getTopOptional()) && this.maybeBot.equals(that.getBottomOptional()) && this.type == that.getProcessType();
    }
    
    @Override
    public int hashCode() {
        int result = this.inputs.hashCode();
        result = 31 * result + this.output.hashCode();
        result = 31 * result + this.maybeTop.hashCode();
        result = 31 * result + this.maybeBot.hashCode();
        result = 31 * result + this.type.hashCode();
        return result;
    }
}
