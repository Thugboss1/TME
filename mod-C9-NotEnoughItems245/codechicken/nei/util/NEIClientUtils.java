// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import codechicken.nei.LayoutManager;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.util.text.TextComponentString;
import java.text.Format;
import java.text.MessageFormat;
import java.text.NumberFormat;
import codechicken.nei.widget.action.NEIActions;
import java.util.Arrays;
import org.lwjgl.input.Keyboard;
import net.minecraft.inventory.IInventory;
import codechicken.lib.inventory.InventoryRange;
import java.util.Iterator;
import java.util.List;
import net.minecraft.item.Item;
import codechicken.lib.inventory.InventoryUtils;
import com.google.common.collect.Iterables;
import codechicken.nei.api.INEIGuiHandler;
import codechicken.nei.api.GuiInfo;
import java.util.LinkedList;
import codechicken.nei.NEIClientConfig;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import codechicken.nei.network.NEIClientPacketHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.Minecraft;
import codechicken.lib.util.LangProxy;

public class NEIClientUtils extends NEIServerUtils
{
    public static LangProxy lang;
    
    private static Minecraft mc() {
        return Minecraft.func_71410_x();
    }
    
    public static String translate(final String key, final Object... params) {
        return NEIClientUtils.lang.format(key, params);
    }
    
    public static void printChatMessage(final ITextComponent msg) {
        if (mc().field_71456_v != null) {
            mc().field_71456_v.func_146158_b().func_146227_a(msg);
        }
    }
    
    public static void deleteHeldItem() {
        deleteSlotStack(-999);
    }
    
    public static void dropHeldItem() {
        mc().field_71442_b.func_187098_a(((GuiContainer)mc().field_71462_r).field_147002_h.field_75152_c, -999, 0, ClickType.PICKUP, (EntityPlayer)mc().field_71439_g);
    }
    
    public static void deleteSlotStack(final int slotNumber) {
        setSlotContents(slotNumber, ItemStack.field_190927_a, true);
    }
    
    public static void decreaseSlotStack(final int slotNumber) {
        ItemStack stack = (slotNumber == -999) ? getHeldItem() : mc().field_71439_g.field_71070_bA.func_75139_a(slotNumber).func_75211_c();
        if (stack.func_190926_b()) {
            return;
        }
        if (stack.func_190916_E() == 1) {
            deleteSlotStack(slotNumber);
        }
        else {
            stack = stack.func_77946_l();
            stack.func_190918_g(1);
            setSlotContents(slotNumber, stack, true);
        }
    }
    
    public static void deleteEverything() {
        NEIClientPacketHandler.sendDeleteAllItems();
    }
    
    public static void deleteItemsOfType(final ItemStack type) {
        final Container c = getGuiContainer().field_147002_h;
        for (int i = 0; i < c.field_75151_b.size(); ++i) {
            final Slot slot = c.func_75139_a(i);
            if (slot != null) {
                final ItemStack stack = slot.func_75211_c();
                if (!stack.func_190926_b() && stack.func_77973_b() == type.func_77973_b() && stack.func_77952_i() == type.func_77952_i()) {
                    setSlotContents(i, ItemStack.field_190927_a, true);
                    slot.func_75215_d(ItemStack.field_190927_a);
                }
            }
        }
    }
    
    public static ItemStack getHeldItem() {
        return mc().field_71439_g.field_71071_by.func_70445_o();
    }
    
    public static void setSlotContents(final int slot, final ItemStack item, final boolean containerInv) {
        NEIClientPacketHandler.sendSetSlot(slot, item, containerInv);
        if (slot == -999) {
            mc().field_71439_g.field_71071_by.func_70437_b(item);
        }
    }
    
    public static void cheatItem(final ItemStack stack, final int button, final int mode) {
        if (!NEIClientConfig.canCheatItem(stack)) {
            return;
        }
        if (mode == -1 && button == 0 && shiftKey() && NEIClientConfig.hasSMPCounterPart()) {
            cheatItem(stack, button, 0);
        }
        else if (button == 1) {
            giveStack(stack, 1);
        }
        else if (mode == 1 && stack.func_190916_E() < stack.func_77976_d()) {
            giveStack(stack, stack.func_77976_d() - stack.func_190916_E());
        }
        else {
            int amount = NEIClientConfig.getItemQuantity();
            if (amount == 0) {
                amount = stack.func_77976_d();
            }
            giveStack(stack, amount);
        }
    }
    
    public static void giveStack(final ItemStack itemstack) {
        giveStack(itemstack, itemstack.func_190916_E());
    }
    
    public static void giveStack(final ItemStack itemstack, final int i) {
        giveStack(itemstack, i, false);
    }
    
    public static void giveStack(final ItemStack base, final int i, final boolean infinite) {
        final ItemStack stack = NEIServerUtils.copyStack(base, i);
        if (NEIClientConfig.hasSMPCounterPart()) {
            final ItemStack typestack = NEIServerUtils.copyStack(stack, 1);
            if (!infinite && !canItemFitInInventory((EntityPlayer)mc().field_71439_g, stack) && mc().field_71462_r instanceof GuiContainer) {
                final GuiContainer gui = getGuiContainer();
                final List<Iterable<Integer>> handlerSlots = new LinkedList<Iterable<Integer>>();
                for (final INEIGuiHandler handler : GuiInfo.guiHandlers) {
                    handlerSlots.add(handler.getItemSpawnSlots(gui, typestack));
                }
                final int increment = typestack.func_77976_d();
                int given = 0;
                for (final int slotNo : Iterables.concat((Iterable)handlerSlots)) {
                    final Slot slot = gui.field_147002_h.func_75139_a(slotNo);
                    if (slot.func_75214_a(typestack)) {
                        if (!InventoryUtils.canStack(slot.func_75211_c(), typestack)) {
                            continue;
                        }
                        int qty = Math.min(stack.func_190916_E() - given, increment);
                        final int current = slot.func_75216_d() ? slot.func_75211_c().func_190916_E() : 0;
                        qty = Math.min(qty, slot.func_75219_a() - current);
                        final ItemStack newStack = NEIServerUtils.copyStack(typestack, qty + current);
                        slot.func_75215_d(newStack);
                        setSlotContents(slotNo, newStack, true);
                        given += qty;
                        if (given >= stack.func_190916_E()) {
                            break;
                        }
                        continue;
                    }
                }
                if (given > 0) {
                    NEIClientPacketHandler.sendGiveItem(NEIServerUtils.copyStack(typestack, given), false, false);
                }
            }
            else {
                NEIClientPacketHandler.sendGiveItem(stack, infinite, true);
            }
        }
        else {
            int qty2;
            for (int given2 = 0; given2 < stack.func_190916_E(); given2 += qty2) {
                qty2 = Math.min(stack.func_190916_E() - given2, stack.func_77976_d());
                sendCommand(NEIClientConfig.getStringSetting("command.item"), mc().field_71439_g.func_70005_c_(), Item.field_150901_e.func_177774_c((Object)stack.func_77973_b()), qty2, stack.func_77952_i(), stack.func_77942_o() ? stack.func_77978_p().toString() : "", Item.func_150891_b(stack.func_77973_b()));
            }
        }
    }
    
    public static boolean canItemFitInInventory(final EntityPlayer player, final ItemStack itemstack) {
        return InventoryUtils.getInsertibleQuantity(new InventoryRange((IInventory)player.field_71071_by, 0, 36), itemstack) > 0;
    }
    
    public static boolean shiftKey() {
        return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
    }
    
    public static boolean controlKey() {
        return Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
    }
    
    public static int getGamemode() {
        if (NEIClientConfig.invCreativeMode()) {
            return 2;
        }
        if (mc().field_71442_b.func_78758_h()) {
            return 1;
        }
        if (mc().field_71442_b.func_178889_l().func_82752_c()) {
            return 3;
        }
        return 0;
    }
    
    public static boolean isValidGamemode(final String s) {
        return s.equals("survival") || (NEIClientConfig.canPerformAction(s) && Arrays.asList(NEIClientConfig.getStringArrSetting("inventory.gamemodes")).contains(s));
    }
    
    public static int getNextGamemode() {
        int nmode;
        final int mode = nmode = getGamemode();
        do {
            nmode = (nmode + 1) % NEIActions.gameModes.length;
        } while (nmode != mode && !isValidGamemode(NEIActions.gameModes[nmode]));
        return nmode;
    }
    
    public static void cycleGamemode() {
        final int mode = getGamemode();
        final int nmode = getNextGamemode();
        if (mode == nmode) {
            return;
        }
        if (NEIClientConfig.hasSMPCounterPart()) {
            NEIClientPacketHandler.sendGameMode(nmode);
        }
        else {
            sendCommand(NEIClientConfig.getStringSetting("command.creative"), NEIServerUtils.getGameType(nmode).func_77148_a(), mc().field_71439_g.func_70005_c_());
        }
    }
    
    public static long getTime() {
        return mc().field_71441_e.func_72912_H().func_76073_f();
    }
    
    public static void setTime(final long l) {
        mc().field_71441_e.func_72912_H().func_76068_b(l);
    }
    
    public static void setHourForward(final int hour) {
        final long day = getTime() / 24000L * 24000L;
        final long newTime = day + 24000L + hour * 1000;
        if (NEIClientConfig.hasSMPCounterPart()) {
            NEIClientPacketHandler.sendSetTime(hour);
        }
        else {
            sendCommand(NEIClientConfig.getStringSetting("command.time"), newTime);
        }
    }
    
    public static void sendCommand(final String command, final Object... args) {
        try {
            if (command.length() == 0) {
                return;
            }
            final NumberFormat numberformat = NumberFormat.getIntegerInstance();
            numberformat.setGroupingUsed(false);
            final MessageFormat messageformat = new MessageFormat(command);
            for (int i = 0; i < args.length; ++i) {
                if (args[i] instanceof Integer || args[i] instanceof Long) {
                    messageformat.setFormatByArgumentIndex(i, numberformat);
                }
            }
            mc().field_71439_g.func_71165_d(messageformat.format(args));
        }
        catch (final Exception e) {
            e.printStackTrace();
            mc().field_71439_g.func_145747_a((ITextComponent)new TextComponentString("[NEI] Error parsing arguments for server command. See logs."));
        }
    }
    
    public static boolean isRaining() {
        return mc().field_71441_e.func_72912_H().func_76059_o();
    }
    
    public static void toggleRaining() {
        if (NEIClientConfig.hasSMPCounterPart()) {
            NEIClientPacketHandler.sendToggleRain();
        }
        else {
            sendCommand(NEIClientConfig.getStringSetting("command.rain"), isRaining() ? 0 : 1);
        }
    }
    
    public static void healPlayer() {
        if (NEIClientConfig.hasSMPCounterPart()) {
            NEIClientPacketHandler.sendHeal();
        }
        else {
            sendCommand(NEIClientConfig.getStringSetting("command.heal"), mc().field_71439_g.func_70005_c_());
        }
    }
    
    public static void toggleMagnetMode() {
        if (NEIClientConfig.hasSMPCounterPart()) {
            NEIClientPacketHandler.sendToggleMagnetMode();
        }
    }
    
    public static ArrayList<int[]> concatIntegersToRanges(final List<Integer> damages) {
        final ArrayList<int[]> ranges = new ArrayList<int[]>();
        if (damages.size() == 0) {
            return ranges;
        }
        Collections.sort(damages);
        int start = -1;
        int next = 0;
        for (final Integer i : damages) {
            if (start == -1) {
                next = (start = i);
            }
            else if (next + 1 != i) {
                ranges.add(new int[] { start, next });
                next = (start = i);
            }
            else {
                next = i;
            }
        }
        ranges.add(new int[] { start, next });
        return ranges;
    }
    
    public static ArrayList<int[]> addIntegersToRanges(final List<int[]> ranges, final List<Integer> damages) {
        for (final int[] range : ranges) {
            for (int integer = range[0]; integer <= range[1]; ++integer) {
                damages.add(integer);
            }
        }
        return concatIntegersToRanges(damages);
    }
    
    public static boolean safeKeyDown(final int keyCode) {
        try {
            return Keyboard.isKeyDown(keyCode);
        }
        catch (final IndexOutOfBoundsException e) {
            return false;
        }
    }
    
    public static void setItemQuantity(final int i) {
        NEIClientConfig.world.nbt.func_74768_a("quantity", i);
        NEIClientConfig.world.saveNBT();
        LayoutManager.quantity.setText(Integer.toString(i));
    }
    
    public static GuiContainer getGuiContainer() {
        if (mc().field_71462_r instanceof GuiContainer) {
            return (GuiContainer)mc().field_71462_r;
        }
        return null;
    }
    
    public static boolean altKey() {
        return Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184);
    }
    
    public static void playClickSound() {
        mc().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
    }
    
    static {
        NEIClientUtils.lang = new LangProxy("nei");
    }
}
