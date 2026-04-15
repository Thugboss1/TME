// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import net.minecraft.item.EnumRarity;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeShaderBags extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        ItemStack stack = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (!stack.func_190926_b()) {
                    return false;
                }
                if (!IEContent.itemShaderBag.equals(stackInSlot.func_77973_b()) || !ItemNBTHelper.hasKey(stackInSlot, "rarity")) {
                    return false;
                }
                stack = stackInSlot;
            }
        }
        return !stack.func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                final ItemStack output = new ItemStack((Item)IEContent.itemShaderBag, IEContent.itemShaderBag.equals(stackInSlot.func_77973_b()) ? 2 : 1);
                final EnumRarity next = ShaderRegistry.getLowerRarity(stackInSlot.func_77953_t());
                if (next != null) {
                    ItemNBTHelper.setString(output, "rarity", next.toString());
                    return output;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2 && height >= 2;
    }
    
    public ItemStack func_77571_b() {
        return new ItemStack((Item)IEContent.itemShaderBag, 2);
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
    }
}
