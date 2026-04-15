// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.crafting.recipe;

import net.minecraft.block.BlockShulkerBox;
import net.minecraft.block.Block;
import cpw.mods.ironchest.common.blocks.shulker.BlockIronShulkerBox;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class ShulkerBoxRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final ShapedOreRecipe recipe = ShapedOreRecipe.factory(context, json);
        final CraftingHelper.ShapedPrimer primer = new CraftingHelper.ShapedPrimer();
        primer.width = recipe.getRecipeWidth();
        primer.height = recipe.getRecipeHeight();
        primer.mirrored = JsonUtils.func_151209_a(json, "mirrored", true);
        primer.input = recipe.func_192400_c();
        return (IRecipe)new ShulkerBoxRecipe(new ResourceLocation("ironchest", "shulker_box_crafting"), recipe.func_77571_b(), primer);
    }
    
    public static class ShulkerBoxRecipe extends ShapedOreRecipe
    {
        public ShulkerBoxRecipe(final ResourceLocation group, final ItemStack result, final CraftingHelper.ShapedPrimer primer) {
            super(group, result, primer);
        }
        
        @Nonnull
        public ItemStack func_77572_b(@Nonnull final InventoryCrafting var1) {
            final ItemStack newOutput = this.output.func_77946_l();
            ItemStack itemstack = ItemStack.field_190927_a;
            for (int i = 0; i < var1.func_70302_i_(); ++i) {
                final ItemStack stack = var1.func_70301_a(i);
                if (!stack.func_190926_b() && (Block.func_149634_a(stack.func_77973_b()) instanceof BlockIronShulkerBox || Block.func_149634_a(stack.func_77973_b()) instanceof BlockShulkerBox)) {
                    itemstack = stack;
                }
            }
            if (itemstack.func_77942_o()) {
                newOutput.func_77982_d(itemstack.func_77978_p().func_74737_b());
            }
            return newOutput;
        }
    }
}
