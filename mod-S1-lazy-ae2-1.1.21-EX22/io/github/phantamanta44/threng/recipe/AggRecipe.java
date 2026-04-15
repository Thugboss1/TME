// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.recipe;

import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import java.util.Collection;
import io.github.phantamanta44.threng.recipe.base.component.TriItemRecipe;

public class AggRecipe extends TriItemRecipe
{
    public AggRecipe(final Collection<IDisplayableMatcher<ItemStack>> inputs, final ItemStack output) {
        super(inputs, output);
    }
}
