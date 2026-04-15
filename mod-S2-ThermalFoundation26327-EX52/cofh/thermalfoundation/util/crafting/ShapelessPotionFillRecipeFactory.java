// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.util.crafting;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraftforge.fluids.FluidUtil;
import javax.annotation.Nonnull;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class ShapelessPotionFillRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final ShapelessOreRecipe recipe = ShapelessOreRecipe.factory(context, json);
        return (IRecipe)new ShapelessPotionFillRecipe(new ResourceLocation("thermalfoundation", "potion_fill_shapeless"), recipe.func_77571_b(), recipe.func_192400_c().toArray());
    }
    
    public static class ShapelessPotionFillRecipe extends ShapelessOreRecipe
    {
        public ShapelessPotionFillRecipe(final ResourceLocation group, final ItemStack result, final Object... recipe) {
            super(group, result, recipe);
        }
        
        public boolean isPotion(final ItemStack stack) {
            final Item item = stack.func_77973_b();
            return item.equals(Items.field_151068_bn) || item.equals(Items.field_185155_bH) || item.equals(Items.field_185156_bI);
        }
        
        public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
            final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
            for (int i = 0; i < ret.size(); ++i) {
                if (this.isPotion(inv.func_70301_a(i))) {
                    ret.set(i, (Object)new ItemStack(Items.field_151069_bo));
                }
            }
            return ret;
        }
        
        @Nonnull
        public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
            ItemStack potionStack = ItemStack.field_190927_a;
            IFluidHandlerItem handler = null;
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                final ItemStack stack = inv.func_70301_a(i);
                if (!stack.func_190926_b()) {
                    if (this.isPotion(stack)) {
                        potionStack = stack.func_77946_l();
                    }
                    else if (handler == null) {
                        handler = FluidUtil.getFluidHandler(stack.func_77946_l());
                    }
                }
            }
            if (potionStack.func_190926_b() || handler == null) {
                return ItemStack.field_190927_a;
            }
            final FluidStack potionFluid = TFFluids.getPotionFluid(250, potionStack);
            if (handler.fill(potionFluid, false) < 250) {
                return ItemStack.field_190927_a;
            }
            handler.fill(potionFluid, true);
            return handler.getContainer().func_77946_l();
        }
        
        public boolean func_192399_d() {
            return true;
        }
    }
}
