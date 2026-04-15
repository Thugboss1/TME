// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.util;

import java.util.Map;
import net.minecraft.item.Item;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.api.mana.ICreativeManaProvider;
import vazkii.botania.api.mana.IManaItem;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;

public class ManaUtil
{
    public static double getStoredMana(final EntityPlayer player) {
        int totalMana = 0;
        int totalManaCapacity = 0;
        final List<ItemStack> items = ManaItemHandler.getManaItems(player);
        for (final ItemStack stack : items) {
            final Item item = stack.func_77973_b();
            if (!((IManaItem)item).isNoExport(stack)) {
                totalMana += ((IManaItem)item).getMana(stack);
                totalManaCapacity += ((IManaItem)item).getMaxMana(stack);
            }
            if (item instanceof ICreativeManaProvider && ((ICreativeManaProvider)item).isCreative(stack)) {
                return 1.0;
            }
        }
        final Map<Integer, ItemStack> baubles = ManaItemHandler.getManaBaubles(player);
        for (final ItemStack stack2 : baubles.values()) {
            final Item item2 = stack2.func_77973_b();
            if (!((IManaItem)item2).isNoExport(stack2)) {
                totalMana += ((IManaItem)item2).getMana(stack2);
                totalManaCapacity += ((IManaItem)item2).getMaxMana(stack2);
            }
            if (item2 instanceof ICreativeManaProvider && ((ICreativeManaProvider)item2).isCreative(stack2)) {
                return 1.0;
            }
        }
        if (totalManaCapacity <= 0 || totalMana <= 0) {
            return 0.0;
        }
        return totalMana / (double)totalManaCapacity;
    }
}
