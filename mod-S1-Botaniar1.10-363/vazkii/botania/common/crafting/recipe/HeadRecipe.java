// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.crafting.recipe;

import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.init.Items;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.recipe.RecipeRuneAltar;

public class HeadRecipe extends RecipeRuneAltar
{
    String name;
    
    public HeadRecipe(final ItemStack output, final int mana, final Object... inputs) {
        super(output, mana, inputs);
        this.name = "";
    }
    
    @Override
    public boolean matches(final IItemHandler inv) {
        final boolean matches = super.matches(inv);
        if (matches) {
            for (int i = 0; i < inv.getSlots(); ++i) {
                final ItemStack stack = inv.getStackInSlot(i);
                if (stack.func_190926_b()) {
                    break;
                }
                if (stack.func_77973_b() == Items.field_151057_cb) {
                    this.name = stack.func_82833_r();
                    if (this.name.equals(I18n.func_74838_a("item.nameTag.name"))) {
                        return false;
                    }
                }
            }
        }
        return matches;
    }
    
    @Override
    public ItemStack getOutput() {
        final ItemStack stack = new ItemStack(Items.field_151144_bL, 1, 3);
        if (!this.name.isEmpty()) {
            ItemNBTHelper.setString(stack, "SkullOwner", this.name);
        }
        return stack;
    }
}
