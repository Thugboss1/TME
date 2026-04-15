// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import java.util.Iterator;
import vazkii.botania.api.BotaniaAPI;
import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;

public final class ManaItemHandler
{
    public static List<ItemStack> getManaItems(final EntityPlayer player) {
        if (player == null) {
            return new ArrayList<ItemStack>();
        }
        final IItemHandler mainInv = (IItemHandler)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        List<ItemStack> toReturn = new ArrayList<ItemStack>();
        for (int size = mainInv.getSlots(), slot = 0; slot < size; ++slot) {
            final ItemStack stackInSlot = mainInv.getStackInSlot(slot);
            if (!stackInSlot.func_190926_b() && stackInSlot.func_77973_b() instanceof IManaItem) {
                toReturn.add(stackInSlot);
            }
        }
        final ManaItemsEvent event = new ManaItemsEvent(player, toReturn);
        MinecraftForge.EVENT_BUS.post((Event)event);
        toReturn = event.getItems();
        return toReturn;
    }
    
    public static Map<Integer, ItemStack> getManaBaubles(final EntityPlayer player) {
        if (player == null) {
            return new HashMap<Integer, ItemStack>();
        }
        final IItemHandler baublesInv = (IItemHandler)BotaniaAPI.internalHandler.getBaublesInventoryWrapped(player);
        if (baublesInv == null) {
            return new HashMap<Integer, ItemStack>();
        }
        final Map<Integer, ItemStack> toReturn = new HashMap<Integer, ItemStack>();
        for (int size = baublesInv.getSlots(), slot = 0; slot < size; ++slot) {
            final ItemStack stackInSlot = baublesInv.getStackInSlot(slot);
            if (!stackInSlot.func_190926_b() && stackInSlot.func_77973_b() instanceof IManaItem) {
                toReturn.put(slot, stackInSlot);
            }
        }
        return toReturn;
    }
    
    public static int requestMana(final ItemStack stack, final EntityPlayer player, final int manaToGet, final boolean remove) {
        if (stack.func_190926_b()) {
            return 0;
        }
        final List<ItemStack> items = getManaItems(player);
        for (final ItemStack stackInSlot : items) {
            if (stackInSlot == stack) {
                continue;
            }
            final IManaItem manaItem = (IManaItem)stackInSlot.func_77973_b();
            if (!manaItem.canExportManaToItem(stackInSlot, stack) || manaItem.getMana(stackInSlot) <= 0) {
                continue;
            }
            if (stack.func_77973_b() instanceof IManaItem && !((IManaItem)stack.func_77973_b()).canReceiveManaFromItem(stack, stackInSlot)) {
                continue;
            }
            final int mana = Math.min(manaToGet, manaItem.getMana(stackInSlot));
            if (remove) {
                manaItem.addMana(stackInSlot, -mana);
            }
            return mana;
        }
        final Map<Integer, ItemStack> baubles = getManaBaubles(player);
        for (final Map.Entry<Integer, ItemStack> entry : baubles.entrySet()) {
            final ItemStack stackInSlot2 = entry.getValue();
            if (stackInSlot2 == stack) {
                continue;
            }
            final IManaItem manaItem2 = (IManaItem)stackInSlot2.func_77973_b();
            if (!manaItem2.canExportManaToItem(stackInSlot2, stack) || manaItem2.getMana(stackInSlot2) <= 0) {
                continue;
            }
            if (stack.func_77973_b() instanceof IManaItem && !((IManaItem)stack.func_77973_b()).canReceiveManaFromItem(stack, stackInSlot2)) {
                continue;
            }
            final int mana2 = Math.min(manaToGet, manaItem2.getMana(stackInSlot2));
            if (remove) {
                manaItem2.addMana(stackInSlot2, -mana2);
            }
            BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, entry.getKey());
            return mana2;
        }
        return 0;
    }
    
    public static boolean requestManaExact(final ItemStack stack, final EntityPlayer player, final int manaToGet, final boolean remove) {
        if (stack.func_190926_b()) {
            return false;
        }
        final List<ItemStack> items = getManaItems(player);
        for (final ItemStack stackInSlot : items) {
            if (stackInSlot == stack) {
                continue;
            }
            final IManaItem manaItemSlot = (IManaItem)stackInSlot.func_77973_b();
            if (!manaItemSlot.canExportManaToItem(stackInSlot, stack) || manaItemSlot.getMana(stackInSlot) <= manaToGet) {
                continue;
            }
            if (stack.func_77973_b() instanceof IManaItem && !((IManaItem)stack.func_77973_b()).canReceiveManaFromItem(stack, stackInSlot)) {
                continue;
            }
            if (remove) {
                manaItemSlot.addMana(stackInSlot, -manaToGet);
            }
            return true;
        }
        final Map<Integer, ItemStack> baubles = getManaBaubles(player);
        for (final Map.Entry<Integer, ItemStack> entry : baubles.entrySet()) {
            final ItemStack stackInSlot2 = entry.getValue();
            if (stackInSlot2 == stack) {
                continue;
            }
            final IManaItem manaItemSlot2 = (IManaItem)stackInSlot2.func_77973_b();
            if (!manaItemSlot2.canExportManaToItem(stackInSlot2, stack) || manaItemSlot2.getMana(stackInSlot2) <= manaToGet) {
                continue;
            }
            if (stack.func_77973_b() instanceof IManaItem && !((IManaItem)stack.func_77973_b()).canReceiveManaFromItem(stack, stackInSlot2)) {
                continue;
            }
            if (remove) {
                manaItemSlot2.addMana(stackInSlot2, -manaToGet);
            }
            BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, entry.getKey());
            return true;
        }
        return false;
    }
    
    public static int dispatchMana(final ItemStack stack, final EntityPlayer player, final int manaToSend, final boolean add) {
        if (stack.func_190926_b()) {
            return 0;
        }
        final List<ItemStack> items = getManaItems(player);
        for (final ItemStack stackInSlot : items) {
            if (stackInSlot == stack) {
                continue;
            }
            final IManaItem manaItemSlot = (IManaItem)stackInSlot.func_77973_b();
            if (!manaItemSlot.canReceiveManaFromItem(stackInSlot, stack)) {
                continue;
            }
            if (stack.func_77973_b() instanceof IManaItem && !((IManaItem)stack.func_77973_b()).canExportManaToItem(stack, stackInSlot)) {
                continue;
            }
            int received;
            if (manaItemSlot.getMana(stackInSlot) + manaToSend <= manaItemSlot.getMaxMana(stackInSlot)) {
                received = manaToSend;
            }
            else {
                received = manaToSend - (manaItemSlot.getMana(stackInSlot) + manaToSend - manaItemSlot.getMaxMana(stackInSlot));
            }
            if (add) {
                manaItemSlot.addMana(stackInSlot, manaToSend);
            }
            return received;
        }
        final Map<Integer, ItemStack> baubles = getManaBaubles(player);
        for (final Map.Entry<Integer, ItemStack> entry : baubles.entrySet()) {
            final ItemStack stackInSlot2 = entry.getValue();
            if (stackInSlot2 == stack) {
                continue;
            }
            final IManaItem manaItemSlot2 = (IManaItem)stackInSlot2.func_77973_b();
            if (!manaItemSlot2.canReceiveManaFromItem(stackInSlot2, stack)) {
                continue;
            }
            if (stack.func_77973_b() instanceof IManaItem && !((IManaItem)stack.func_77973_b()).canExportManaToItem(stack, stackInSlot2)) {
                continue;
            }
            int received2;
            if (manaItemSlot2.getMana(stackInSlot2) + manaToSend <= manaItemSlot2.getMaxMana(stackInSlot2)) {
                received2 = manaToSend;
            }
            else {
                received2 = manaToSend - (manaItemSlot2.getMana(stackInSlot2) + manaToSend - manaItemSlot2.getMaxMana(stackInSlot2));
            }
            if (add) {
                manaItemSlot2.addMana(stackInSlot2, manaToSend);
            }
            BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, entry.getKey());
            return received2;
        }
        return 0;
    }
    
    public static boolean dispatchManaExact(final ItemStack stack, final EntityPlayer player, final int manaToSend, final boolean add) {
        if (stack.func_190926_b()) {
            return false;
        }
        final List<ItemStack> items = getManaItems(player);
        for (final ItemStack stackInSlot : items) {
            if (stackInSlot == stack) {
                continue;
            }
            final IManaItem manaItemSlot = (IManaItem)stackInSlot.func_77973_b();
            if (manaItemSlot.getMana(stackInSlot) + manaToSend > manaItemSlot.getMaxMana(stackInSlot) || !manaItemSlot.canReceiveManaFromItem(stackInSlot, stack)) {
                continue;
            }
            if (stack.func_77973_b() instanceof IManaItem && !((IManaItem)stack.func_77973_b()).canExportManaToItem(stack, stackInSlot)) {
                continue;
            }
            if (add) {
                manaItemSlot.addMana(stackInSlot, manaToSend);
            }
            return true;
        }
        final Map<Integer, ItemStack> baubles = getManaBaubles(player);
        for (final Map.Entry<Integer, ItemStack> entry : baubles.entrySet()) {
            final ItemStack stackInSlot2 = entry.getValue();
            if (stackInSlot2 == stack) {
                continue;
            }
            final IManaItem manaItemSlot2 = (IManaItem)stackInSlot2.func_77973_b();
            if (manaItemSlot2.getMana(stackInSlot2) + manaToSend > manaItemSlot2.getMaxMana(stackInSlot2) || !manaItemSlot2.canReceiveManaFromItem(stackInSlot2, stack)) {
                continue;
            }
            if (stack.func_77973_b() instanceof IManaItem && !((IManaItem)stack.func_77973_b()).canExportManaToItem(stack, stackInSlot2)) {
                continue;
            }
            if (add) {
                manaItemSlot2.addMana(stackInSlot2, manaToSend);
            }
            BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, entry.getKey());
            return true;
        }
        return false;
    }
    
    public static int requestManaForTool(final ItemStack stack, final EntityPlayer player, final int manaToGet, final boolean remove) {
        final float multiplier = Math.max(0.0f, 1.0f - getFullDiscountForTools(player, stack));
        final int cost = (int)(manaToGet * multiplier);
        return (int)(requestMana(stack, player, cost, remove) / multiplier);
    }
    
    public static boolean requestManaExactForTool(final ItemStack stack, final EntityPlayer player, final int manaToGet, final boolean remove) {
        final float multiplier = Math.max(0.0f, 1.0f - getFullDiscountForTools(player, stack));
        final int cost = (int)(manaToGet * multiplier);
        return requestManaExact(stack, player, cost, remove);
    }
    
    @Deprecated
    public static float getFullDiscountForTools(final EntityPlayer player) {
        return getFullDiscountForTools(player, null);
    }
    
    public static float getFullDiscountForTools(final EntityPlayer player, final ItemStack tool) {
        float discount = 0.0f;
        for (int i = 0; i < player.field_71071_by.field_70460_b.size(); ++i) {
            final ItemStack armor = (ItemStack)player.field_71071_by.field_70460_b.get(i);
            if (!armor.func_190926_b() && armor.func_77973_b() instanceof IManaDiscountArmor) {
                discount += ((IManaDiscountArmor)armor.func_77973_b()).getDiscount(armor, i, player, tool);
            }
        }
        final ManaDiscountEvent event = new ManaDiscountEvent(player, discount, tool);
        MinecraftForge.EVENT_BUS.post((Event)event);
        discount = event.getDiscount();
        return discount;
    }
}
