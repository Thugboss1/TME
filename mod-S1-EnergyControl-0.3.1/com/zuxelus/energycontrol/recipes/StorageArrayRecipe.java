// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.recipes;

import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import com.zuxelus.energycontrol.init.ModItems;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import java.util.Vector;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class StorageArrayRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inventory, final World world) {
        return !this.func_77572_b(inventory).func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inventory) {
        final int inventoryLength = inventory.func_70302_i_();
        int cardCount = 0;
        int arrayCount = 0;
        int cardCountLiquid = 0;
        int arrayCountLiquid = 0;
        ItemStack array = null;
        final Vector<ItemStack> cards = new Vector<ItemStack>();
        for (int i = 0; i < inventoryLength; ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (!stack.func_190926_b()) {
                if (!ItemCardMain.isCard(stack)) {
                    return ItemStack.field_190927_a;
                }
                switch (stack.func_77952_i()) {
                    case 0: {
                        cards.add(stack);
                        ++cardCount;
                        break;
                    }
                    case 2: {
                        cards.add(stack);
                        ++cardCountLiquid;
                        break;
                    }
                    case 10: {
                        array = stack;
                        ++arrayCount;
                        break;
                    }
                    case 11: {
                        array = stack;
                        ++arrayCountLiquid;
                        break;
                    }
                }
            }
        }
        if (cardCount + arrayCount != 0 && cardCountLiquid + arrayCountLiquid != 0) {
            return ItemStack.field_190927_a;
        }
        final ItemStack stack2 = this.getCraftingResult(cardCount, arrayCount, 10, cards, array);
        if (!stack2.func_190926_b()) {
            return stack2;
        }
        return this.getCraftingResult(cardCountLiquid, arrayCountLiquid, 11, cards, array);
    }
    
    private ItemStack getCraftingResult(final int cardCount, final int arrayCount, final int type, final Vector<ItemStack> cards, final ItemStack array) {
        if (cardCount >= 2 && cardCount <= 16 && arrayCount == 0) {
            final ItemStack itemStack = new ItemStack(ModItems.itemCard, 1, type);
            initArray(itemStack, cards);
            return itemStack;
        }
        if (cardCount == 0 && arrayCount == 1) {
            final int cnt = new ItemCardReader(array).getInt("cardCount");
            if (cnt > 0) {
                return new ItemStack(ModItems.itemComponent, cnt, 1);
            }
        }
        else if (arrayCount == 1 && cardCount > 0) {
            final int cnt = new ItemCardReader(array).getInt("cardCount");
            if (cnt + cardCount <= 16) {
                final ItemStack itemStack2 = new ItemStack(ModItems.itemCard, 1, type);
                itemStack2.func_77982_d(array.func_77978_p().func_74737_b());
                initArray(itemStack2, cards);
                return itemStack2;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    private static void initArray(final ItemStack stack, final Vector<ItemStack> cards) {
        if (stack.func_77952_i() != 10 && stack.func_77952_i() != 11 && stack.func_77952_i() != 12) {
            return;
        }
        final ItemCardReader reader = new ItemCardReader(stack);
        int cardCount = reader.getCardCount();
        for (final ItemStack subCard : cards) {
            final ItemCardReader wrapper = new ItemCardReader(subCard);
            final BlockPos target = wrapper.getTarget();
            if (target == null) {
                continue;
            }
            reader.setInt(String.format("_%dx", cardCount), target.func_177958_n());
            reader.setInt(String.format("_%dy", cardCount), target.func_177956_o());
            reader.setInt(String.format("_%dz", cardCount), target.func_177952_p());
            ++cardCount;
        }
        reader.setInt("cardCount", cardCount);
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
}
