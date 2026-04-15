// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features;

import net.minecraft.item.ItemStack;
import java.util.function.Function;
import net.minecraft.item.Item;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import java.util.Optional;
import appeng.api.definitions.IItemDefinition;

public final class DamagedItemDefinition implements IItemDefinition
{
    private final String identifier;
    private final Optional<IStackSrc> source;
    
    public DamagedItemDefinition(@Nonnull final String identifier, @Nonnull final IStackSrc source) {
        this.identifier = (String)Preconditions.checkNotNull((Object)identifier);
        Preconditions.checkNotNull((Object)source);
        if (source.isEnabled()) {
            this.source = Optional.of(source);
        }
        else {
            this.source = Optional.empty();
        }
    }
    
    @Nonnull
    @Override
    public String identifier() {
        return this.identifier;
    }
    
    @Override
    public Optional<Item> maybeItem() {
        return this.source.map((Function<? super IStackSrc, ? extends Item>)IStackSrc::getItem);
    }
    
    @Override
    public Optional<ItemStack> maybeStack(final int stackSize) {
        return this.source.map(input -> input.stack(stackSize));
    }
    
    @Override
    public boolean isEnabled() {
        return this.source.isPresent();
    }
    
    @Override
    public boolean isSameAs(final ItemStack comparableStack) {
        return !comparableStack.func_190926_b() && this.isEnabled() && comparableStack.func_77973_b() == this.source.get().getItem() && comparableStack.func_77952_i() == this.source.get().getDamage();
    }
}
