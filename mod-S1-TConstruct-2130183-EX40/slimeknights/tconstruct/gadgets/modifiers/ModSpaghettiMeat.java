// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.gadgets.modifiers;

import com.google.common.collect.Lists;
import java.util.Optional;
import net.minecraft.util.NonNullList;
import com.google.common.collect.ImmutableList;
import net.minecraft.init.Items;
import java.util.List;
import slimeknights.tconstruct.library.modifiers.TinkerGuiException;
import slimeknights.tconstruct.gadgets.item.ItemMomsSpaghetti;
import net.minecraft.item.ItemStack;
import slimeknights.mantle.util.RecipeMatch;

public class ModSpaghettiMeat extends ModSpaghettiMod
{
    public ModSpaghettiMeat() {
        super("meat", 7945773);
        this.addRecipeMatch((RecipeMatch)new MeatMixRecipeMatch());
    }
    
    @Override
    protected boolean canApplyCustom(final ItemStack stack) throws TinkerGuiException {
        return super.canApplyCustom(stack) && ItemMomsSpaghetti.hasSauce(stack);
    }
    
    static class MeatMixRecipeMatch extends RecipeMatch.Oredict
    {
        public MeatMixRecipeMatch() {
            super("listAllmeatcooked", 1, 1);
        }
        
        public List<ItemStack> getInputs() {
            return (List<ItemStack>)ImmutableList.of((Object)new ItemStack(Items.field_151083_be), (Object)new ItemStack(Items.field_151077_bg), (Object)new ItemStack(Items.field_151157_am));
        }
        
        public Optional<RecipeMatch.Match> matches(final NonNullList<ItemStack> stacks) {
            final List<ItemStack> matches = Lists.newArrayList();
            for (Optional<RecipeMatch.Match> match = super.matches((NonNullList)stacks); match.isPresent() && matches.size() < 3; match = super.matches((NonNullList)stacks)) {
                final ItemStack stack = match.get().stacks.get(0);
                matches.add(stack);
                for (int i = 0; i < stacks.size(); ++i) {
                    if (((ItemStack)stacks.get(i)).func_77973_b() == stack.func_77973_b()) {
                        stacks.set(i, (Object)ItemStack.field_190927_a);
                    }
                }
            }
            if (matches.size() >= 3) {
                return Optional.of(new RecipeMatch.Match((List)matches, 1));
            }
            return Optional.empty();
        }
    }
}
