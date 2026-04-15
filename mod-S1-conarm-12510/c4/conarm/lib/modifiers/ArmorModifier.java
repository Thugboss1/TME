// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.modifiers;

import java.util.Iterator;
import java.util.Optional;
import slimeknights.mantle.util.RecipeMatch;
import java.util.PriorityQueue;
import c4.conarm.lib.utils.RecipeMatchHolder;
import com.google.common.collect.ImmutableList;
import java.util.List;
import c4.conarm.lib.tinkering.TinkersArmor;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.modifiers.IModifier;
import c4.conarm.lib.ArmoryRegistry;
import slimeknights.tconstruct.tools.modifiers.ToolModifier;

public abstract class ArmorModifier extends ToolModifier implements IArmorModelModifier
{
    public ArmorModifier(final String identifier, final int color) {
        super(identifier + "_armor", color);
        ArmoryRegistry.registerModifier((IModifier)this);
    }
    
    public boolean canApplyCustom(final ItemStack stack) {
        return stack.func_77973_b() instanceof TinkersArmor;
    }
    
    public List<List<ItemStack>> getItems() {
        final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        final Optional<PriorityQueue<RecipeMatch>> recipes = RecipeMatchHolder.getRecipes((IModifier)this);
        if (recipes.isPresent()) {
            final PriorityQueue<RecipeMatch> recipeMatches = recipes.get();
            for (final RecipeMatch rm : recipeMatches) {
                final List<ItemStack> in = rm.getInputs();
                if (!in.isEmpty()) {
                    builder.add((Object)in);
                }
            }
        }
        return (List<List<ItemStack>>)builder.build();
    }
}
