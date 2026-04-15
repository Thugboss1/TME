// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.util;

import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import cofh.thermaldynamics.duct.attachments.cover.CoverHelper;
import cofh.thermaldynamics.init.TDItems;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermaldynamics.duct.TDDucts;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeCover extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public static final RecipeCover INSTANCE;
    
    public boolean func_77569_a(final InventoryCrafting craft, final World world) {
        boolean a = false;
        boolean b = false;
        for (int i = 0; i < craft.func_70302_i_(); ++i) {
            final ItemStack stack = craft.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (ItemHelper.itemsEqualForCrafting(stack, TDDucts.structure.itemStack)) {
                    if (a) {
                        return false;
                    }
                    a = true;
                }
                else {
                    if (stack.func_77973_b() == TDItems.itemCover && CoverHelper.getCoverItemStack(stack, false).func_190926_b()) {
                        return true;
                    }
                    if (!CoverHelper.isValid(stack)) {
                        return false;
                    }
                    if (b) {
                        return false;
                    }
                    b = true;
                }
            }
        }
        return a && b;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting craft) {
        for (int i = 0; i < craft.func_70302_i_(); ++i) {
            final ItemStack stack = craft.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (stack.func_77973_b() == TDItems.itemCover && CoverHelper.getCoverItemStack(stack, false).func_190926_b()) {
                    return ItemHelper.cloneStack(CoverHelper.getCoverStack(Blocks.field_150348_b, 0));
                }
                if (!ItemHelper.itemsEqualForCrafting(stack, TDDucts.structure.itemStack)) {
                    return ItemHelper.cloneStack(CoverHelper.getCoverStack(stack), 6);
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    public ItemStack func_77571_b() {
        return new ItemStack((Item)TDItems.itemCover, 6);
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    static {
        INSTANCE = new RecipeCover();
    }
}
