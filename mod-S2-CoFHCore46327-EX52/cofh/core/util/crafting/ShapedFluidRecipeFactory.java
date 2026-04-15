// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.crafting;

import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.fluids.FluidUtil;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.NonNullList;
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

public class ShapedFluidRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final ShapedOreRecipe recipe = ShapedOreRecipe.factory(context, json);
        final CraftingHelper.ShapedPrimer primer = new CraftingHelper.ShapedPrimer();
        primer.width = recipe.getRecipeWidth();
        primer.height = recipe.getRecipeHeight();
        primer.mirrored = JsonUtils.func_151209_a(json, "mirrored", true);
        primer.input = recipe.func_192400_c();
        return (IRecipe)new ShapedFluidRecipe(new ResourceLocation("cofh", "fluid_shaped"), recipe.func_77571_b(), primer);
    }
    
    public static class ShapedFluidRecipe extends ShapedOreRecipe
    {
        public ShapedFluidRecipe(final ResourceLocation group, final ItemStack result, final CraftingHelper.ShapedPrimer primer) {
            super(group, result, primer);
        }
        
        public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
            final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
            for (int i = 0; i < ret.size(); ++i) {
                final ItemStack stack = inv.func_70301_a(i);
                final IFluidHandlerItem handler = (stack.func_190916_E() > 1) ? FluidUtil.getFluidHandler(ItemHelper.cloneStack(stack, 1)) : FluidUtil.getFluidHandler(stack);
                if (handler == null) {
                    ret.set(i, (Object)ForgeHooks.getContainerItem(stack));
                }
                else {
                    handler.drain(1000, true);
                    ret.set(i, (Object)handler.getContainer().func_77946_l());
                }
            }
            return ret;
        }
        
        public boolean func_192399_d() {
            return true;
        }
    }
}
