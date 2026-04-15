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
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class ShapelessFluidRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        final ShapelessOreRecipe recipe = ShapelessOreRecipe.factory(context, json);
        return (IRecipe)new ShapelessFluidRecipe(new ResourceLocation("cofh", "fluid_shapeless"), recipe.func_77571_b(), recipe.func_192400_c().toArray());
    }
    
    public static class ShapelessFluidRecipe extends ShapelessOreRecipe
    {
        public ShapelessFluidRecipe(final ResourceLocation group, final ItemStack result, final Object... recipe) {
            super(group, result, recipe);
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
