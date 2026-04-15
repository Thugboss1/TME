// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.crafting.recipe;

import net.minecraft.util.NonNullList;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import cpw.mods.ironchest.common.blocks.shulker.BlockIronShulkerBox;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.crafting.IRecipe;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IRecipeFactory;

public class ShulkerBoxColorRecipeFactory implements IRecipeFactory
{
    public IRecipe parse(final JsonContext context, final JsonObject json) {
        return (IRecipe)new ShulkerBoxColorRecipe();
    }
    
    public static class ShulkerBoxColorRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
    {
        public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
            int i = 0;
            int j = 0;
            for (int k = 0; k < inv.func_70302_i_(); ++k) {
                final ItemStack itemstack = inv.func_70301_a(k);
                if (!itemstack.func_190926_b()) {
                    if (Block.func_149634_a(itemstack.func_77973_b()) instanceof BlockIronShulkerBox) {
                        ++i;
                    }
                    else {
                        if (itemstack.func_77973_b() != Items.field_151100_aR) {
                            return false;
                        }
                        ++j;
                    }
                    if (j > 1 || i > 1) {
                        return false;
                    }
                }
            }
            return i == 1 && j == 1;
        }
        
        public ItemStack func_77572_b(final InventoryCrafting inv) {
            ItemStack itemstack = ItemStack.field_190927_a;
            ItemStack itemstack2 = ItemStack.field_190927_a;
            for (int i = 0; i < inv.func_70302_i_(); ++i) {
                final ItemStack itemstack3 = inv.func_70301_a(i);
                if (!itemstack3.func_190926_b()) {
                    if (Block.func_149634_a(itemstack3.func_77973_b()) instanceof BlockIronShulkerBox) {
                        itemstack = itemstack3;
                    }
                    else if (itemstack3.func_77973_b() == Items.field_151100_aR) {
                        itemstack2 = itemstack3;
                    }
                }
            }
            final ItemStack itemstack4 = BlockIronShulkerBox.getColoredItemStack(EnumDyeColor.func_176766_a(itemstack2.func_77960_j()), itemstack.func_77960_j());
            if (itemstack.func_77942_o()) {
                itemstack4.func_77982_d(itemstack.func_77978_p().func_74737_b());
            }
            return itemstack4;
        }
        
        public ItemStack func_77571_b() {
            return ItemStack.field_190927_a;
        }
        
        public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
            final NonNullList<ItemStack> nonnulllist = (NonNullList<ItemStack>)NonNullList.func_191197_a(inv.func_70302_i_(), (Object)ItemStack.field_190927_a);
            for (int i = 0; i < nonnulllist.size(); ++i) {
                final ItemStack itemstack = inv.func_70301_a(i);
                if (itemstack.func_77973_b().hasContainerItem(itemstack)) {
                    nonnulllist.set(i, (Object)new ItemStack(itemstack.func_77973_b().func_77668_q()));
                }
            }
            return nonnulllist;
        }
        
        public boolean func_192399_d() {
            return true;
        }
        
        public boolean func_194133_a(final int width, final int height) {
            return width * height >= 2;
        }
    }
}
