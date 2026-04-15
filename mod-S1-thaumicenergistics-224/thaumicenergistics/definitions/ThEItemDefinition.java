// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.definitions;

import net.minecraft.item.ItemStack;
import java.util.Optional;
import javax.annotation.Nonnull;
import java.util.Objects;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import appeng.api.definitions.IItemDefinition;

public class ThEItemDefinition implements IItemDefinition
{
    private Item item;
    
    public ThEItemDefinition(final Item item) {
        this.item = item;
    }
    
    @Nonnull
    public String identifier() {
        return Objects.requireNonNull(this.item.getRegistryName()).func_110623_a();
    }
    
    public Optional<Item> maybeItem() {
        return Optional.of(this.item);
    }
    
    public Optional<ItemStack> maybeStack(final int i) {
        return Optional.of(new ItemStack(this.item, i));
    }
    
    public boolean isEnabled() {
        return this.maybeItem().isPresent();
    }
    
    public boolean isSameAs(final ItemStack itemStack) {
        return itemStack != null && this.maybeStack(1).isPresent() && itemStack.func_77969_a((ItemStack)this.maybeStack(1).get());
    }
}
