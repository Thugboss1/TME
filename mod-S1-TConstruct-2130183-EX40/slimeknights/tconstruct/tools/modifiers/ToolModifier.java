// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.modifiers;

import java.util.Iterator;
import slimeknights.mantle.util.RecipeMatch;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;
import java.util.List;
import slimeknights.tconstruct.library.modifiers.IModifierDisplay;
import slimeknights.tconstruct.library.modifiers.Modifier;

public abstract class ToolModifier extends Modifier implements IModifierDisplay
{
    protected int color;
    
    public ToolModifier(final String identifier, final int color) {
        super(identifier);
        this.color = color;
    }
    
    @Override
    public int getColor() {
        return this.color;
    }
    
    @Override
    public List<List<ItemStack>> getItems() {
        final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        for (final RecipeMatch rm : this.items) {
            final List<ItemStack> in = rm.getInputs();
            if (!in.isEmpty()) {
                builder.add((Object)in);
            }
        }
        return (List<List<ItemStack>>)builder.build();
    }
}
