// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features;

import appeng.util.Platform;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import net.minecraft.item.Item;
import java.util.Optional;
import appeng.api.definitions.IItemDefinition;

public class ItemDefinition implements IItemDefinition
{
    private final String identifier;
    private final Optional<Item> item;
    
    public ItemDefinition(final String registryName, final Item item) {
        Preconditions.checkArgument(!Strings.isNullOrEmpty(registryName), (Object)"registryName");
        this.identifier = registryName;
        this.item = Optional.ofNullable(item);
    }
    
    @Nonnull
    @Override
    public String identifier() {
        return this.identifier;
    }
    
    @Override
    public final Optional<Item> maybeItem() {
        return this.item;
    }
    
    @Override
    public Optional<ItemStack> maybeStack(final int stackSize) {
        return this.item.map(item -> new ItemStack(item, stackSize));
    }
    
    @Override
    public boolean isEnabled() {
        return this.item.isPresent();
    }
    
    @Override
    public final boolean isSameAs(final ItemStack comparableStack) {
        return this.isEnabled() && Platform.itemComparisons().isEqualItemType(comparableStack, this.maybeStack(1).get());
    }
}
