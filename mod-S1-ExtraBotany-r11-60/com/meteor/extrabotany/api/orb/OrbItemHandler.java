// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.api.orb;

import java.util.Iterator;
import vazkii.botania.api.BotaniaAPI;
import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import com.meteor.extrabotany.api.item.INatureOrb;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;

public class OrbItemHandler
{
    public static List<ItemStack> getOrbItems(final EntityPlayer player) {
        if (player == null) {
            return new ArrayList<ItemStack>();
        }
        final IItemHandler mainInv = (IItemHandler)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        List<ItemStack> toReturn = new ArrayList<ItemStack>();
        for (int size = mainInv.getSlots(), slot = 0; slot < size; ++slot) {
            final ItemStack stackInSlot = mainInv.getStackInSlot(slot);
            if (!stackInSlot.func_190926_b() && stackInSlot.func_77973_b() instanceof INatureOrb) {
                toReturn.add(stackInSlot);
            }
        }
        final OrbItemsEvent event = new OrbItemsEvent(player, toReturn);
        MinecraftForge.EVENT_BUS.post((Event)event);
        toReturn = event.getItems();
        return toReturn;
    }
    
    public static Map<Integer, ItemStack> getOrbBaubles(final EntityPlayer player) {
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
            if (!stackInSlot.func_190926_b() && stackInSlot.func_77973_b() instanceof INatureOrb) {
                toReturn.put(slot, stackInSlot);
            }
        }
        return toReturn;
    }
    
    public static int requestNature(final ItemStack stack, final EntityPlayer player, final int xpToGet, final boolean remove) {
        if (stack.func_190926_b()) {
            return 0;
        }
        final List<ItemStack> items = getOrbItems(player);
        for (final ItemStack stackInSlot : items) {
            if (stackInSlot == stack) {
                continue;
            }
            final INatureOrb orb = (INatureOrb)stackInSlot.func_77973_b();
            if (stack.func_77973_b() instanceof INatureOrb && !((INatureOrb)stack.func_77973_b()).canReceiveFrom(stack, stackInSlot)) {
                continue;
            }
            if (orb.getXP(stackInSlot) < xpToGet) {
                return 0;
            }
            if (remove) {
                orb.addXP(stackInSlot, -xpToGet);
            }
            return xpToGet;
        }
        final Map<Integer, ItemStack> baubles = getOrbBaubles(player);
        for (final Map.Entry<Integer, ItemStack> entry : baubles.entrySet()) {
            final ItemStack stackInSlot2 = entry.getValue();
            if (stackInSlot2 == stack) {
                continue;
            }
            final INatureOrb manaItem = (INatureOrb)stackInSlot2.func_77973_b();
            if (manaItem.getXP(stackInSlot2) <= 0) {
                continue;
            }
            if (stack.func_77973_b() instanceof INatureOrb && !((INatureOrb)stack.func_77973_b()).canReceiveFrom(stack, stackInSlot2)) {
                continue;
            }
            final int mana = Math.min(xpToGet, manaItem.getXP(stackInSlot2));
            if (remove) {
                manaItem.addXP(stackInSlot2, -mana);
            }
            BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, (int)entry.getKey());
            return mana;
        }
        return 0;
    }
    
    public static boolean requestNatureExact(final ItemStack stack, final EntityPlayer player, final int xpToGet, final boolean remove) {
        if (stack.func_190926_b()) {
            return false;
        }
        final List<ItemStack> items = getOrbItems(player);
        for (final ItemStack stackInSlot : items) {
            if (stackInSlot == stack) {
                continue;
            }
            final INatureOrb orb = (INatureOrb)stackInSlot.func_77973_b();
            if (stack.func_77973_b() instanceof INatureOrb && !((INatureOrb)stack.func_77973_b()).canReceiveFrom(stack, stackInSlot)) {
                continue;
            }
            if (orb.getXP(stackInSlot) < xpToGet) {
                return false;
            }
            if (remove) {
                orb.addXP(stackInSlot, -xpToGet);
            }
            return true;
        }
        final Map<Integer, ItemStack> baubles = getOrbBaubles(player);
        for (final Map.Entry<Integer, ItemStack> entry : baubles.entrySet()) {
            final ItemStack stackInSlot2 = entry.getValue();
            if (stackInSlot2 == stack) {
                continue;
            }
            final INatureOrb manaItemSlot = (INatureOrb)stackInSlot2.func_77973_b();
            if (manaItemSlot.getXP(stackInSlot2) <= xpToGet) {
                continue;
            }
            if (stack.func_77973_b() instanceof INatureOrb && !((INatureOrb)stack.func_77973_b()).canReceiveFrom(stack, stackInSlot2)) {
                continue;
            }
            if (remove) {
                manaItemSlot.addXP(stackInSlot2, -xpToGet);
            }
            BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, (int)entry.getKey());
            return true;
        }
        return false;
    }
    
    public static int dispatchMana(final ItemStack stack, final EntityPlayer player, final int xpToSend, final boolean add) {
        if (stack.func_190926_b()) {
            return 0;
        }
        final List<ItemStack> items = getOrbItems(player);
        for (final ItemStack stackInSlot : items) {
            if (stackInSlot == stack) {
                continue;
            }
            final INatureOrb manaItemSlot = (INatureOrb)stackInSlot.func_77973_b();
            if (!manaItemSlot.canReceiveFrom(stackInSlot, stack)) {
                continue;
            }
            if (stack.func_77973_b() instanceof INatureOrb && !((INatureOrb)stack.func_77973_b()).canExportTo(stack, stackInSlot)) {
                continue;
            }
            int received;
            if (manaItemSlot.getXP(stackInSlot) + xpToSend <= manaItemSlot.getMaxXP(stackInSlot)) {
                received = xpToSend;
            }
            else {
                received = xpToSend - (manaItemSlot.getXP(stackInSlot) + xpToSend - manaItemSlot.getMaxXP(stackInSlot));
            }
            if (add) {
                manaItemSlot.addXP(stackInSlot, xpToSend);
            }
            return received;
        }
        final Map<Integer, ItemStack> baubles = getOrbBaubles(player);
        for (final Map.Entry<Integer, ItemStack> entry : baubles.entrySet()) {
            final ItemStack stackInSlot2 = entry.getValue();
            if (stackInSlot2 == stack) {
                continue;
            }
            final INatureOrb manaItemSlot2 = (INatureOrb)stackInSlot2.func_77973_b();
            if (!manaItemSlot2.canReceiveFrom(stackInSlot2, stack)) {
                continue;
            }
            if (stack.func_77973_b() instanceof INatureOrb && !((INatureOrb)stack.func_77973_b()).canExportTo(stack, stackInSlot2)) {
                continue;
            }
            int received2;
            if (manaItemSlot2.getXP(stackInSlot2) + xpToSend <= manaItemSlot2.getMaxXP(stackInSlot2)) {
                received2 = xpToSend;
            }
            else {
                received2 = xpToSend - (manaItemSlot2.getXP(stackInSlot2) + xpToSend - manaItemSlot2.getMaxXP(stackInSlot2));
            }
            if (add) {
                manaItemSlot2.addXP(stackInSlot2, xpToSend);
            }
            BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, (int)entry.getKey());
            return received2;
        }
        return 0;
    }
    
    public static boolean dispatchManaExact(final ItemStack stack, final EntityPlayer player, final int xpToSend, final boolean add) {
        if (stack.func_190926_b()) {
            return false;
        }
        final List<ItemStack> items = getOrbItems(player);
        for (final ItemStack stackInSlot : items) {
            if (stackInSlot == stack) {
                continue;
            }
            final INatureOrb manaItemSlot = (INatureOrb)stackInSlot.func_77973_b();
            if (manaItemSlot.getXP(stackInSlot) + xpToSend > manaItemSlot.getMaxXP(stackInSlot) || !manaItemSlot.canReceiveFrom(stackInSlot, stack)) {
                continue;
            }
            if (stack.func_77973_b() instanceof INatureOrb && !((INatureOrb)stack.func_77973_b()).canExportTo(stack, stackInSlot)) {
                continue;
            }
            if (add) {
                manaItemSlot.addXP(stackInSlot, xpToSend);
            }
            return true;
        }
        final Map<Integer, ItemStack> baubles = getOrbBaubles(player);
        for (final Map.Entry<Integer, ItemStack> entry : baubles.entrySet()) {
            final ItemStack stackInSlot2 = entry.getValue();
            if (stackInSlot2 == stack) {
                continue;
            }
            final INatureOrb manaItemSlot2 = (INatureOrb)stackInSlot2.func_77973_b();
            if (manaItemSlot2.getXP(stackInSlot2) + xpToSend > manaItemSlot2.getMaxXP(stackInSlot2) || !manaItemSlot2.canReceiveFrom(stackInSlot2, stack)) {
                continue;
            }
            if (stack.func_77973_b() instanceof INatureOrb && !((INatureOrb)stack.func_77973_b()).canExportTo(stack, stackInSlot2)) {
                continue;
            }
            if (add) {
                manaItemSlot2.addXP(stackInSlot2, xpToSend);
            }
            BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, (int)entry.getKey());
            return true;
        }
        return false;
    }
}
