// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.recipes;

import de.teamlapen.vampirism.api.items.IItemWithTier;
import de.teamlapen.vampirism.core.ModItems;
import de.teamlapen.vampirism.items.IItemWithTierNBTImpl;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public abstract class RecipeVampireSword extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    protected ItemStack resultItem;
    protected Item sword;
    
    public RecipeVampireSword(final String regName, final Item sword) {
        this.resultItem = ItemStack.field_190927_a;
        this.setRegistryName(regName);
        this.sword = sword;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 3 && height >= 3;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        final ItemStack itemstack = inv.func_70463_b(1, 1).func_190926_b() ? inv.func_70463_b(2, 1) : inv.func_70463_b(1, 1);
        final ItemStack itemstack2 = itemstack.func_77946_l();
        itemstack2.func_77964_b(0);
        return itemstack2;
    }
    
    public ItemStack func_77571_b() {
        return this.resultItem;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        this.resultItem = ItemStack.field_190927_a;
        if (inv.func_174922_i() == 3 && inv.func_174923_h() == 3) {
            for (int i = 0; i < inv.func_174922_i(); ++i) {
                for (int j = 0; j < inv.func_174923_h(); ++j) {
                    final ItemStack itemstack = inv.func_70463_b(i, j);
                    if (!itemstack.func_190926_b()) {
                        final Item item = itemstack.func_77973_b();
                        if (i == 1 && (j == 1 || j == 2) && item == this.sword) {
                            final IItemWithTier.TIER tier = IItemWithTierNBTImpl.getTierStatic(itemstack);
                            Item item2 = null;
                            switch (tier) {
                                case NORMAL: {
                                    item2 = ModItems.blood_infused_iron_ingot;
                                    break;
                                }
                                case ENHANCED: {
                                    item2 = ModItems.blood_infused_enhanced_iron_ingot;
                                    break;
                                }
                                default: {
                                    return false;
                                }
                            }
                            if (this.check(inv, item2, i, j)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    
    protected boolean check(final InventoryCrafting inv, final Item item, final int i, final int j) {
        if (inv.func_70463_b(i, j - 1).func_77973_b() == item && inv.func_70463_b(i - 1, j).func_77973_b() == item && inv.func_70463_b(i + 1, j).func_77973_b() == item) {
            this.resultItem = this.func_77572_b(inv);
            return true;
        }
        return false;
    }
}
