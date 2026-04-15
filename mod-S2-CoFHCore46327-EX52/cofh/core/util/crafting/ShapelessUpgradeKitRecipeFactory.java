// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.crafting;

import cofh.core.util.helpers.ItemHelper;
import cofh.api.item.IUpgradeItem;
import cofh.core.util.helpers.AugmentHelper;
import net.minecraft.block.Block;
import cofh.api.item.INBTCopyIngredient;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class ShapelessUpgradeKitRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final ShapelessOreRecipe recipe = ShapelessOreRecipe.factory(context, json);
        return (IRecipe)new ShapelessUpgradeKitRecipe(new ResourceLocation("cofh", "upgrade_kit_shapeless"), recipe.func_77571_b(), recipe.func_192400_c().toArray());
    }
    
    public static class ShapelessUpgradeKitRecipe extends ShapelessOreRecipe
    {
        public ShapelessUpgradeKitRecipe(final ResourceLocation group, final ItemStack result, final Object... recipe) {
            super(group, result, recipe);
        }
        
        @Nonnull
        public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
            ItemStack inputStack = ItemStack.field_190927_a;
            ItemStack outputStack = this.output.func_77946_l();
            ItemStack upgradeStack = ItemStack.field_190927_a;
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                final ItemStack stack = inv.func_70301_a(i);
                if (!stack.func_190926_b()) {
                    if (stack.func_77973_b() instanceof INBTCopyIngredient) {
                        inputStack = stack;
                    }
                    else if (Block.func_149634_a(stack.func_77973_b()) instanceof INBTCopyIngredient) {
                        inputStack = stack;
                    }
                    else if (AugmentHelper.isUpgradeItem(stack)) {
                        upgradeStack = stack;
                    }
                }
            }
            if (inputStack.func_190926_b() || upgradeStack.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            final int curLevel = AugmentHelper.getLevel(inputStack);
            final int upgradeLevel = AugmentHelper.getUpgradeLevel(upgradeStack);
            final IUpgradeItem.UpgradeType upgradeType = AugmentHelper.getUpgradeType(upgradeStack);
            if (upgradeLevel <= curLevel || (upgradeType == IUpgradeItem.UpgradeType.INCREMENTAL && curLevel + 1 != upgradeLevel)) {
                return ItemStack.field_190927_a;
            }
            outputStack = ItemHelper.copyTag(outputStack, inputStack);
            if (upgradeType == IUpgradeItem.UpgradeType.CREATIVE) {
                return AugmentHelper.setCreative(outputStack);
            }
            return AugmentHelper.setLevel(outputStack, upgradeLevel);
        }
        
        public boolean func_192399_d() {
            return true;
        }
    }
}
