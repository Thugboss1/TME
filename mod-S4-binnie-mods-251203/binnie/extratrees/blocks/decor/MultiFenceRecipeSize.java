// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.decor;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import net.minecraft.init.Blocks;
import java.util.List;
import binnie.extratrees.wood.WoodManager;
import binnie.extratrees.wood.planks.IPlankType;
import java.util.ArrayList;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class MultiFenceRecipeSize extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    private ItemStack cached;
    
    public MultiFenceRecipeSize() {
        this.cached = ItemStack.field_190927_a;
        this.setRegistryName(new ResourceLocation("extratrees", "multi_fence_size"));
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        if (inv.func_70302_i_() != 9) {
            return false;
        }
        final StringBuilder recipePattern = new StringBuilder();
        final List<IPlankType> types = new ArrayList<IPlankType>();
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            final boolean isEmpty = stack.func_190926_b();
            IPlankType type;
            if (isEmpty) {
                type = null;
            }
            else {
                type = WoodManager.getPlankType(stack);
            }
            if (!isEmpty && type == null) {
                return false;
            }
            if (isEmpty) {
                recipePattern.append(' ');
            }
            else {
                if (!types.contains(type)) {
                    types.add(type);
                    if (types.size() > 2) {
                        return false;
                    }
                }
                recipePattern.append(types.indexOf(type));
            }
        }
        if (types.isEmpty()) {
            return false;
        }
        for (final MultiFenceRecipePattern pattern : MultiFenceRecipePattern.VALUES) {
            if (pattern.matches(recipePattern.toString()) && !types.isEmpty() && pattern.getTypeCount() <= types.size()) {
                this.cached = pattern.createFence(types.get(0), types.get(pattern.getTypeCount() - 1));
                return true;
            }
        }
        this.cached = ItemStack.field_190927_a;
        return false;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        return this.func_77571_b();
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 3 && height >= 3;
    }
    
    public ItemStack func_77571_b() {
        return this.cached.func_190926_b() ? new ItemStack(Blocks.field_180407_aO) : this.cached;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
    }
}
