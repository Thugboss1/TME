// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util;

import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipException;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.io.File;
import java.util.AbstractList;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.InventoryPlayer;
import codechicken.lib.packet.PacketCustom;
import codechicken.nei.network.NEIServerPacketHandler;
import codechicken.nei.container.ContainerCreativeInv;
import net.minecraft.world.GameType;
import codechicken.nei.PlayerSave;
import net.minecraft.item.Item;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.command.ICommandSender;
import codechicken.lib.inventory.InventoryUtils;
import net.minecraft.inventory.IInventory;
import codechicken.lib.inventory.InventoryRange;
import codechicken.nei.NEIServerConfig;
import codechicken.nei.widget.action.NEIActions;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import codechicken.lib.util.ServerUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.WorldServer;
import net.minecraft.world.World;

public class NEIServerUtils
{
    public static boolean isRaining(final World world) {
        return world.func_72912_H().func_76059_o();
    }
    
    public static void toggleRaining(final World world, final boolean notify) {
        final boolean raining = !world.func_72896_J();
        if (!raining) {
            ((WorldServer)world).field_73011_w.resetRainAndThunder();
        }
        else {
            world.func_72912_H().func_76084_b(!isRaining(world));
        }
        if (notify) {
            ServerUtils.sendChatToAll((ITextComponent)new TextComponentTranslation("nei.chat.rain." + (raining ? "on" : "off"), new Object[0]));
        }
    }
    
    public static void healPlayer(final EntityPlayer player) {
        player.func_70691_i(20.0f);
        player.func_71024_bL().func_75122_a(20, 1.0f);
        player.func_70066_B();
        player.func_70674_bp();
    }
    
    public static long getTime(final World world) {
        return world.func_72912_H().func_76073_f();
    }
    
    public static void setTime(final long l, final World world) {
        world.func_72912_H().func_76068_b(l);
    }
    
    public static void setSlotContents(final EntityPlayer player, final int slot, final ItemStack item, final boolean containerInv) {
        if (slot == -999) {
            player.field_71071_by.func_70437_b(item);
        }
        else if (containerInv) {
            player.field_71070_bA.func_75141_a(slot, item);
        }
        else {
            player.field_71071_by.func_70299_a(slot, item);
        }
    }
    
    public static ItemStack getSlotContents(final EntityPlayer player, final int slot, final boolean containerInv) {
        if (slot == -999) {
            return player.field_71071_by.func_70445_o();
        }
        if (containerInv) {
            return player.field_71070_bA.func_75139_a(slot).func_75211_c();
        }
        return player.field_71071_by.func_70301_a(slot);
    }
    
    public static void deleteAllItems(final EntityPlayerMP player) {
        for (final Slot slot : player.field_71070_bA.field_75151_b) {
            slot.func_75215_d(ItemStack.field_190927_a);
        }
        player.func_71110_a(player.field_71070_bA, player.field_71070_bA.func_75138_a());
    }
    
    public static void setHourForward(final World world, final int hour, final boolean notify) {
        final long day = getTime(world) / 24000L * 24000L;
        final long newTime = day + 24000L + hour * 1000;
        setTime(newTime, world);
        if (notify) {
            ServerUtils.sendChatToAll((ITextComponent)new TextComponentTranslation("nei.chat.time", new Object[] { getTime(world) / 24000L, hour }));
        }
    }
    
    public static void advanceDisabledTimes(final World world) {
        int dim;
        int newhour;
        int hour;
        for (dim = world.field_73011_w.getDimension(), hour = (newhour = (int)(getTime(world) % 24000L) / 1000); NEIServerConfig.isActionDisabled(dim, NEIActions.timeZones[newhour / 6]); newhour = (newhour / 6 + 1) % 4 * 6) {}
        if (newhour != hour) {
            setHourForward(world, newhour, false);
        }
    }
    
    public static boolean canItemFitInInventory(final EntityPlayer player, final ItemStack itemstack) {
        return InventoryUtils.insertItem(new InventoryRange((IInventory)player.field_71071_by, 0, 36), itemstack, true) == 0;
    }
    
    public static void sendNotice(final ICommandSender sender, final ITextComponent msg, final String permission) {
        final TextComponentTranslation notice = new TextComponentTranslation("chat.type.admin", new Object[] { sender.func_70005_c_(), msg.func_150259_f() });
        notice.func_150256_b().func_150238_a(TextFormatting.GRAY).func_150217_b(Boolean.valueOf(true));
        if (NEIServerConfig.canPlayerPerformAction("CONSOLE", permission)) {
            ServerUtils.mc().func_145747_a((ITextComponent)notice);
        }
        for (final EntityPlayer p : ServerUtils.getPlayers()) {
            if (p == sender) {
                p.func_145747_a(msg);
            }
            else {
                if (!NEIServerConfig.canPlayerPerformAction(p.func_70005_c_(), permission)) {
                    continue;
                }
                p.func_145747_a((ITextComponent)notice);
            }
        }
    }
    
    public static boolean areStacksSameType(final ItemStack stack1, final ItemStack stack2) {
        return stack1 != null && stack2 != null && stack1.func_77973_b() == stack2.func_77973_b() && (!stack2.func_77981_g() || stack2.func_77952_i() == stack1.func_77952_i()) && ItemStack.func_77970_a(stack2, stack1);
    }
    
    public static boolean areStacksSameTypeCrafting(final ItemStack stack1, final ItemStack stack2) {
        return stack1 != null && stack2 != null && stack1.func_77973_b() == stack2.func_77973_b() && (stack1.func_77952_i() == stack2.func_77952_i() || stack1.func_77952_i() == 32767 || stack2.func_77952_i() == 32767 || stack1.func_77973_b().func_77645_m());
    }
    
    public static int compareStacks(final ItemStack stack1, final ItemStack stack2) {
        if (stack1 == stack2) {
            return 0;
        }
        if (stack1.func_190926_b() || stack2.func_190926_b()) {
            return stack1.func_190926_b() ? -1 : 1;
        }
        if (stack1.func_77973_b() != stack2.func_77973_b()) {
            return Item.func_150891_b(stack1.func_77973_b()) - Item.func_150891_b(stack2.func_77973_b());
        }
        if (stack1.func_190916_E() != stack2.func_190916_E()) {
            return stack1.func_190916_E() - stack2.func_190916_E();
        }
        return stack1.func_77952_i() - stack2.func_77952_i();
    }
    
    public static boolean areStacksIdentical(final ItemStack stack1, final ItemStack stack2) {
        return compareStacks(stack1, stack2) == 0;
    }
    
    public static ITextComponent setColour(final ITextComponent msg, final TextFormatting colour) {
        msg.func_150256_b().func_150238_a(colour);
        return msg;
    }
    
    public static void givePlayerItem(final EntityPlayerMP player, final ItemStack stack, final boolean infinite, final boolean doGive) {
        if (stack.func_77973_b() == null) {
            player.func_145747_a(setColour((ITextComponent)new TextComponentTranslation("nei.chat.give.noitem", new Object[0]), TextFormatting.WHITE));
            return;
        }
        int given = stack.func_190916_E();
        if (doGive) {
            if (infinite) {
                player.field_71071_by.func_70441_a(stack);
            }
            else {
                given -= InventoryUtils.insertItem((IInventory)player.field_71071_by, stack, false);
            }
        }
        sendNotice((ICommandSender)player, (ITextComponent)new TextComponentTranslation("commands.give.success", new Object[] { stack.func_151000_E(), infinite ? "\u221e" : Integer.toString(given), player.func_70005_c_() }), "notify-item");
        player.field_71070_bA.func_75142_b();
    }
    
    public static ItemStack copyStack(final ItemStack itemstack, final int i) {
        if (itemstack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        itemstack.func_190917_f(i);
        return itemstack.func_77979_a(i);
    }
    
    public static ItemStack copyStack(final ItemStack itemstack) {
        if (itemstack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return copyStack(itemstack, itemstack.func_190916_E());
    }
    
    public static void toggleMagnetMode(final EntityPlayerMP player) {
        final PlayerSave playerSave = NEIServerConfig.getSaveForPlayer(player.func_70005_c_());
        playerSave.changeActionState("magnet", !playerSave.isActionEnabled("magnet"));
    }
    
    public static int getCreativeMode(final EntityPlayerMP player) {
        if (NEIServerConfig.getSaveForPlayer(player.func_70005_c_()).isActionEnabled("creative+")) {
            return 2;
        }
        if (player.field_71134_c.func_73083_d()) {
            return 1;
        }
        if (player.field_71134_c.func_73081_b().func_82752_c()) {
            return 3;
        }
        return 0;
    }
    
    public static GameType getGameType(final int mode) {
        switch (mode) {
            case 0: {
                return GameType.SURVIVAL;
            }
            case 1:
            case 2: {
                return GameType.CREATIVE;
            }
            case 3: {
                return GameType.ADVENTURE;
            }
            default: {
                return null;
            }
        }
    }
    
    public static void setGamemode(final EntityPlayerMP player, final int mode) {
        if (mode < 0 || mode >= NEIActions.gameModes.length || (NEIActions.nameActionMap.containsKey(NEIActions.gameModes[mode]) && !NEIServerConfig.canPlayerPerformAction(player.func_70005_c_(), NEIActions.gameModes[mode]))) {
            return;
        }
        NEIServerConfig.getSaveForPlayer(player.func_70005_c_()).changeActionState("creative+", mode == 2);
        if (mode == 2 && !(player.field_71070_bA instanceof ContainerCreativeInv)) {
            NEIServerPacketHandler.processCreativeInv(player, true);
        }
        player.field_71134_c.func_73076_a(getGameType(mode));
        new PacketCustom((Object)"NEI", 14).writeByte(mode).sendToPlayer((EntityPlayer)player);
        player.func_145747_a((ITextComponent)new TextComponentTranslation("nei.chat.gamemode." + mode, new Object[0]));
    }
    
    public static void cycleCreativeInv(final EntityPlayerMP player, final int steps) {
        final InventoryPlayer inventory = player.field_71071_by;
        final ItemStack[][] slots = new ItemStack[10][9];
        final PlayerSave playerSave = NEIServerConfig.getSaveForPlayer(player.func_70005_c_());
        final ItemStack[] mainInventory = (ItemStack[])inventory.field_70462_a.toArray((Object[])new ItemStack[inventory.field_70462_a.size()]);
        System.arraycopy(mainInventory, 0, slots[9], 0, 9);
        for (int row = 0; row < 3; ++row) {
            System.arraycopy(mainInventory, (row + 1) * 9, slots[row + 6], 0, 9);
        }
        for (int row = 0; row < 6; ++row) {
            System.arraycopy(playerSave.creativeInv, row * 9, slots[row], 0, 9);
        }
        final ItemStack[][] newslots = new ItemStack[10][];
        for (int row2 = 0; row2 < 10; ++row2) {
            newslots[(row2 + steps + 10) % 10] = slots[row2];
        }
        System.arraycopy(newslots[9], 0, inventory.field_70462_a.toArray(), 0, 9);
        for (int row2 = 0; row2 < 3; ++row2) {
            System.arraycopy(newslots[row2 + 6], 0, inventory.field_70462_a.toArray(), (row2 + 1) * 9, 9);
        }
        for (int row2 = 0; row2 < 6; ++row2) {
            System.arraycopy(newslots[row2], 0, playerSave.creativeInv, row2 * 9, 9);
        }
        playerSave.setDirty();
    }
    
    public static List<int[]> getEnchantments(final ItemStack itemstack) {
        final ArrayList<int[]> arraylist = new ArrayList<int[]>();
        if (!itemstack.func_190926_b()) {
            final NBTTagList nbttaglist = itemstack.func_77986_q();
            if (nbttaglist != null) {
                for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
                    final NBTTagCompound tag = nbttaglist.func_150305_b(i);
                    arraylist.add(new int[] { tag.func_74765_d("id"), tag.func_74765_d("lvl") });
                }
            }
        }
        return arraylist;
    }
    
    public static boolean stackHasEnchantment(final ItemStack itemstack, final int e) {
        final List<int[]> allenchantments = getEnchantments(itemstack);
        for (final int[] ai : allenchantments) {
            if (ai[0] == e) {
                return true;
            }
        }
        return false;
    }
    
    public static int getEnchantmentLevel(final ItemStack itemstack, final int e) {
        final List<int[]> allenchantments = getEnchantments(itemstack);
        for (final int[] ai : allenchantments) {
            if (ai[0] == e) {
                return ai[1];
            }
        }
        return -1;
    }
    
    public static boolean doesEnchantmentConflict(final List<int[]> enchantments, final Enchantment enchantment) {
        for (final int[] ai : enchantments) {
            if (!enchantment.func_191560_c(Enchantment.func_185262_c(ai[0]))) {
                return true;
            }
        }
        return false;
    }
    
    public static List<Integer> getRange(final int start, final int end) {
        return new AbstractList<Integer>() {
            @Override
            public Integer get(final int index) {
                return start + index;
            }
            
            @Override
            public int size() {
                return end - start;
            }
        };
    }
    
    public static NBTTagCompound readNBT(final File file) throws IOException {
        if (!file.exists()) {
            return null;
        }
        final FileInputStream in = new FileInputStream(file);
        NBTTagCompound tag;
        try {
            tag = CompressedStreamTools.func_74796_a((InputStream)in);
        }
        catch (final ZipException e) {
            if (!e.getMessage().equals("Not in GZIP format")) {
                throw e;
            }
            tag = CompressedStreamTools.func_74797_a(file);
        }
        in.close();
        return tag;
    }
    
    public static void writeNBT(final NBTTagCompound tag, final File file) throws IOException {
        final FileOutputStream out = new FileOutputStream(file);
        CompressedStreamTools.func_74799_a(tag, (OutputStream)out);
        out.close();
    }
}
