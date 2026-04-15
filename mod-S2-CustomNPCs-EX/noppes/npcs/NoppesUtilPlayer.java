// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.common.util.FakePlayer;
import java.util.List;
import noppes.npcs.controllers.data.Quest;
import noppes.npcs.controllers.data.PlayerQuestData;
import noppes.npcs.controllers.PlayerQuestController;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.SoundEvents;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.item.IItemStack;
import java.util.ArrayList;
import noppes.npcs.api.handler.data.IQuest;
import noppes.npcs.api.event.QuestEvent;
import noppes.npcs.controllers.data.QuestData;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.command.ICommandSender;
import noppes.npcs.roles.RoleCompanion;
import noppes.npcs.controllers.data.DialogOption;
import noppes.npcs.controllers.DialogController;
import noppes.npcs.controllers.data.DialogCategory;
import noppes.npcs.controllers.data.Dialog;
import noppes.npcs.roles.RoleDialog;
import noppes.npcs.controllers.data.PlayerData;
import java.io.IOException;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import noppes.npcs.constants.EnumPlayerPacket;
import noppes.npcs.controllers.data.BankData;
import noppes.npcs.controllers.data.PlayerBankData;
import noppes.npcs.controllers.data.Bank;
import noppes.npcs.controllers.PlayerDataController;
import noppes.npcs.controllers.BankController;
import noppes.npcs.containers.ContainerNPCBankInterface;
import java.util.Iterator;
import noppes.npcs.controllers.data.Line;
import noppes.npcs.api.event.RoleEvent;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import net.minecraft.world.WorldServer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.Entity;
import net.minecraft.world.Teleporter;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import noppes.npcs.containers.ContainerNPCFollower;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import noppes.npcs.containers.ContainerNPCFollowerHire;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.roles.RoleFollower;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.player.EntityPlayerMP;

public class NoppesUtilPlayer
{
    public static void changeFollowerState(final EntityPlayerMP player, final EntityNPCInterface npc) {
        if (npc.advanced.role != 2) {
            return;
        }
        final RoleFollower role = (RoleFollower)npc.roleInterface;
        final EntityPlayer owner = role.owner;
        if (owner == null || !owner.func_70005_c_().equals(player.func_70005_c_())) {
            return;
        }
        role.isFollowing = !role.isFollowing;
    }
    
    public static void hireFollower(final EntityPlayerMP player, final EntityNPCInterface npc) {
        if (npc.advanced.role != 2) {
            return;
        }
        final Container con = player.field_71070_bA;
        if (con == null || !(con instanceof ContainerNPCFollowerHire)) {
            return;
        }
        final ContainerNPCFollowerHire container = (ContainerNPCFollowerHire)con;
        final RoleFollower role = (RoleFollower)npc.roleInterface;
        followerBuy(role, (IInventory)container.currencyMatrix, player, npc);
    }
    
    public static void extendFollower(final EntityPlayerMP player, final EntityNPCInterface npc) {
        if (npc.advanced.role != 2) {
            return;
        }
        final Container con = player.field_71070_bA;
        if (con == null || !(con instanceof ContainerNPCFollower)) {
            return;
        }
        final ContainerNPCFollower container = (ContainerNPCFollower)con;
        final RoleFollower role = (RoleFollower)npc.roleInterface;
        followerBuy(role, (IInventory)container.currencyMatrix, player, npc);
    }
    
    public static void teleportPlayer(final EntityPlayerMP player, final double x, final double y, final double z, final int dimension) {
        if (player.field_71093_bK != dimension) {
            final int dim = player.field_71093_bK;
            final MinecraftServer server = player.func_184102_h();
            final WorldServer wor = server.func_71218_a(dimension);
            if (wor == null) {
                player.func_145747_a((ITextComponent)new TextComponentString("Broken transporter. Dimenion does not exist"));
                return;
            }
            player.func_70012_b(x, y, z, player.field_70177_z, player.field_70125_A);
            server.func_184103_al().transferPlayerToDimension(player, dimension, (Teleporter)new CustomTeleporter(wor));
            player.field_71135_a.func_147364_a(x, y, z, player.field_70177_z, player.field_70125_A);
            if (!wor.field_73010_i.contains(player)) {
                wor.func_72838_d((Entity)player);
            }
        }
        else {
            player.field_71135_a.func_147364_a(x, y, z, player.field_70177_z, player.field_70125_A);
        }
        player.field_70170_p.func_72866_a((Entity)player, false);
    }
    
    private static void followerBuy(final RoleFollower role, final IInventory currencyInv, final EntityPlayerMP player, final EntityNPCInterface npc) {
        final ItemStack currency = currencyInv.func_70301_a(0);
        if (currency == null || currency.func_190926_b()) {
            return;
        }
        final HashMap<ItemStack, Integer> cd = new HashMap<ItemStack, Integer>();
        for (int slot = 0; slot < role.inventory.items.size(); ++slot) {
            final ItemStack is = (ItemStack)role.inventory.items.get(slot);
            if (!is.func_190926_b() && is.func_77973_b() == currency.func_77973_b()) {
                if (!is.func_77981_g() || is.func_77952_i() == currency.func_77952_i()) {
                    int days = 1;
                    if (role.rates.containsKey(slot)) {
                        days = role.rates.get(slot);
                    }
                    cd.put(is, days);
                }
            }
        }
        if (cd.size() == 0) {
            return;
        }
        int stackSize = currency.func_190916_E();
        int days2 = 0;
        int possibleDays = 0;
        int possibleSize = stackSize;
        while (true) {
            for (final ItemStack item : cd.keySet()) {
                final int rDays = cd.get(item);
                final int rValue = item.func_190916_E();
                if (rValue > stackSize) {
                    continue;
                }
                final int newStackSize = stackSize % rValue;
                final int size = stackSize - newStackSize;
                final int posDays = size / rValue * rDays;
                if (possibleDays > posDays) {
                    continue;
                }
                possibleDays = posDays;
                possibleSize = newStackSize;
            }
            if (stackSize == possibleSize) {
                break;
            }
            stackSize = possibleSize;
            days2 += possibleDays;
            possibleDays = 0;
        }
        System.out.println(possibleSize);
        final RoleEvent.FollowerHireEvent event = new RoleEvent.FollowerHireEvent((EntityPlayer)player, npc.wrappedNPC, days2);
        if (EventHooks.onNPCRole(npc, event)) {
            return;
        }
        if (event.days == 0) {
            return;
        }
        if (stackSize <= 0) {
            currencyInv.func_70299_a(0, ItemStack.field_190927_a);
        }
        else {
            currencyInv.func_70299_a(0, currency.func_77979_a(stackSize));
        }
        npc.say((EntityPlayer)player, new Line(NoppesStringUtils.formatText(role.dialogHire.replace("{days}", days2 + ""), player, npc)));
        role.setOwner((EntityPlayer)player);
        role.addDays(days2);
    }
    
    public static void bankUpgrade(final EntityPlayerMP player, final EntityNPCInterface npc) {
        if (npc.advanced.role != 3) {
            return;
        }
        final Container con = player.field_71070_bA;
        if (con == null || !(con instanceof ContainerNPCBankInterface)) {
            return;
        }
        final ContainerNPCBankInterface container = (ContainerNPCBankInterface)con;
        final Bank bank = BankController.getInstance().getBank(container.bankid);
        final ItemStack item = bank.upgradeInventory.func_70301_a(container.slot);
        if (item == null || item.func_190926_b()) {
            return;
        }
        final int price = item.func_190916_E();
        ItemStack currency = container.currencyMatrix.func_70301_a(0);
        if (currency == null || currency.func_190926_b() || price > currency.func_190916_E()) {
            return;
        }
        if (currency.func_190916_E() - price == 0) {
            container.currencyMatrix.func_70299_a(0, ItemStack.field_190927_a);
        }
        else {
            currency = currency.func_77979_a(price);
        }
        player.func_71128_l();
        final PlayerBankData data = PlayerDataController.instance.getBankData((EntityPlayer)player, bank.id);
        final BankData bankData = data.getBank(bank.id);
        bankData.upgradedSlots.put(container.slot, true);
        final RoleEvent.BankUpgradedEvent event = new RoleEvent.BankUpgradedEvent((EntityPlayer)player, npc.wrappedNPC, container.slot);
        EventHooks.onNPCRole(npc, event);
        bankData.openBankGui((EntityPlayer)player, npc, bank.id, container.slot);
    }
    
    public static void bankUnlock(final EntityPlayerMP player, final EntityNPCInterface npc) {
        if (npc.advanced.role != 3) {
            return;
        }
        final Container con = player.field_71070_bA;
        if (con == null || !(con instanceof ContainerNPCBankInterface)) {
            return;
        }
        final ContainerNPCBankInterface container = (ContainerNPCBankInterface)con;
        final Bank bank = BankController.getInstance().getBank(container.bankid);
        final ItemStack item = bank.currencyInventory.func_70301_a(container.slot);
        if (item == null || item.func_190926_b()) {
            return;
        }
        final int price = item.func_190916_E();
        ItemStack currency = container.currencyMatrix.func_70301_a(0);
        if (currency == null || currency.func_190926_b() || price > currency.func_190916_E()) {
            return;
        }
        if (currency.func_190916_E() - price == 0) {
            container.currencyMatrix.func_70299_a(0, ItemStack.field_190927_a);
        }
        else {
            currency = currency.func_77979_a(price);
        }
        player.func_71128_l();
        final PlayerBankData data = PlayerDataController.instance.getBankData((EntityPlayer)player, bank.id);
        final BankData bankData = data.getBank(bank.id);
        if (bankData.unlockedSlots + 1 <= bank.maxSlots) {
            final BankData bankData2 = bankData;
            ++bankData2.unlockedSlots;
        }
        final RoleEvent.BankUnlockedEvent event = new RoleEvent.BankUnlockedEvent((EntityPlayer)player, npc.wrappedNPC, container.slot);
        EventHooks.onNPCRole(npc, event);
        bankData.openBankGui((EntityPlayer)player, npc, bank.id, container.slot);
    }
    
    public static void sendData(final EnumPlayerPacket enu, final Object... obs) {
        final PacketBuffer buffer = new PacketBuffer(Unpooled.buffer());
        try {
            if (!Server.fillBuffer((ByteBuf)buffer, enu, obs)) {
                return;
            }
            CustomNpcs.ChannelPlayer.sendToServer(new FMLProxyPacket(buffer, "CustomNPCsPlayer"));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void dialogSelected(final int diaId, final int optionId, final EntityPlayerMP player, final EntityNPCInterface npc) {
        final PlayerData data = PlayerData.get((EntityPlayer)player);
        if (data.dialogId != diaId) {
            return;
        }
        if (data.dialogId < 0 && npc.advanced.role == 7) {
            final String text = ((RoleDialog)npc.roleInterface).optionsTexts.get(optionId);
            if (text != null && !text.isEmpty()) {
                final Dialog d = new Dialog(null);
                d.text = text;
                NoppesUtilServer.openDialog((EntityPlayer)player, npc, d);
            }
            return;
        }
        final Dialog dialog = DialogController.instance.dialogs.get(data.dialogId);
        if (dialog == null) {
            return;
        }
        if (!dialog.hasDialogs((EntityPlayer)player) && !dialog.hasOtherOptions()) {
            closeDialog(player, npc, true);
            return;
        }
        final DialogOption option = dialog.options.get(optionId);
        if (option == null || EventHooks.onNPCDialogOption(npc, player, dialog, option) || (option.optionType == 1 && (!option.isAvailable((EntityPlayer)player) || !option.hasDialog())) || option.optionType == 2 || option.optionType == 0) {
            closeDialog(player, npc, true);
            return;
        }
        if (option.optionType == 3) {
            closeDialog(player, npc, true);
            if (npc.roleInterface != null) {
                if (npc.advanced.role == 6) {
                    ((RoleCompanion)npc.roleInterface).interact((EntityPlayer)player, true);
                }
                else {
                    npc.roleInterface.interact((EntityPlayer)player);
                }
            }
        }
        else if (option.optionType == 1) {
            closeDialog(player, npc, false);
            NoppesUtilServer.openDialog((EntityPlayer)player, npc, option.getDialog());
        }
        else if (option.optionType == 4) {
            closeDialog(player, npc, true);
            NoppesUtilServer.runCommand((ICommandSender)npc, npc.func_70005_c_(), option.command, (EntityPlayer)player);
        }
        else {
            closeDialog(player, npc, true);
        }
    }
    
    public static void closeDialog(final EntityPlayerMP player, final EntityNPCInterface npc, final boolean notifyClient) {
        final PlayerData data = PlayerData.get((EntityPlayer)player);
        final Dialog dialog = DialogController.instance.dialogs.get(data.dialogId);
        EventHooks.onNPCDialogClose(npc, player, dialog);
        if (notifyClient) {
            Server.sendData(player, EnumPacketClient.GUI_CLOSE, -1, new NBTTagCompound());
        }
        data.dialogId = -1;
    }
    
    public static void questCompletion(final EntityPlayerMP player, final int questId) {
        final PlayerData data = PlayerData.get((EntityPlayer)player);
        final PlayerQuestData playerdata = data.questData;
        final QuestData questdata = playerdata.activeQuests.get(questId);
        if (questdata == null) {
            return;
        }
        final Quest quest = questdata.quest;
        if (!quest.questInterface.isCompleted((EntityPlayer)player)) {
            return;
        }
        final QuestEvent.QuestTurnedInEvent event = new QuestEvent.QuestTurnedInEvent(data.scriptData.getPlayer(), quest);
        event.expReward = quest.rewardExp;
        final List<IItemStack> list = new ArrayList<IItemStack>();
        for (final ItemStack item : quest.rewardItems.items) {
            if (!item.func_190926_b()) {
                list.add(NpcAPI.Instance().getIItemStack(item));
            }
        }
        if (!quest.randomReward) {
            event.itemRewards = list.toArray(new IItemStack[list.size()]);
        }
        else if (!list.isEmpty()) {
            event.itemRewards = new IItemStack[] { list.get(player.func_70681_au().nextInt(list.size())) };
        }
        EventHooks.onQuestTurnedIn(data.scriptData, event);
        for (final IItemStack item2 : event.itemRewards) {
            if (item2 != null) {
                NoppesUtilServer.GivePlayerItem((Entity)player, (EntityPlayer)player, item2.getMCItemStack());
            }
        }
        quest.questInterface.handleComplete((EntityPlayer)player);
        if (event.expReward > 0) {
            NoppesUtilServer.playSound((EntityLivingBase)player, SoundEvents.field_187604_bf, 0.1f, 0.5f * ((player.field_70170_p.field_73012_v.nextFloat() - player.field_70170_p.field_73012_v.nextFloat()) * 0.7f + 1.8f));
            player.func_71023_q(event.expReward);
        }
        quest.factionOptions.addPoints((EntityPlayer)player);
        if (quest.mail.isValid()) {
            PlayerDataController.instance.addPlayerMessage(player.func_184102_h(), player.func_70005_c_(), quest.mail);
        }
        if (!quest.command.isEmpty()) {
            final FakePlayer cplayer = EntityNPCInterface.CommandPlayer;
            cplayer.func_70029_a(player.field_70170_p);
            cplayer.func_70107_b(player.field_70165_t, player.field_70163_u, player.field_70161_v);
            NoppesUtilServer.runCommand((ICommandSender)cplayer, "QuestCompletion", quest.command, (EntityPlayer)player);
        }
        PlayerQuestController.setQuestFinished(quest, (EntityPlayer)player);
        if (quest.hasNewQuest()) {
            PlayerQuestController.addActiveQuest(quest.getNextQuest(), (EntityPlayer)player);
        }
    }
    
    public static boolean compareItems(final ItemStack item, final ItemStack item2, final boolean ignoreDamage, final boolean ignoreNBT) {
        if (NoppesUtilServer.IsItemStackNull(item) || NoppesUtilServer.IsItemStackNull(item2)) {
            return false;
        }
        final boolean oreMatched = false;
        OreDictionary.itemMatches(item, item2, false);
        final int[] ids = OreDictionary.getOreIDs(item);
        if (ids.length > 0) {
            for (final int id : ids) {
                boolean match1 = false;
                boolean match2 = false;
                for (final ItemStack is : OreDictionary.getOres(OreDictionary.getOreName(id))) {
                    if (compareItemDetails(item, is, ignoreDamage, ignoreNBT)) {
                        match1 = true;
                    }
                    if (compareItemDetails(item2, is, ignoreDamage, ignoreNBT)) {
                        match2 = true;
                    }
                }
                if (match1 && match2) {
                    return true;
                }
            }
        }
        return compareItemDetails(item, item2, ignoreDamage, ignoreNBT);
    }
    
    private static boolean compareItemDetails(final ItemStack item, final ItemStack item2, final boolean ignoreDamage, final boolean ignoreNBT) {
        return item.func_77973_b() == item2.func_77973_b() && (ignoreDamage || item.func_77952_i() == -1 || item.func_77952_i() == item2.func_77952_i()) && (ignoreNBT || item.func_77978_p() == null || (item2.func_77978_p() != null && item.func_77978_p().equals((Object)item2.func_77978_p()))) && (ignoreNBT || item2.func_77978_p() == null || item.func_77978_p() != null);
    }
    
    public static boolean compareItems(final EntityPlayer player, final ItemStack item, final boolean ignoreDamage, final boolean ignoreNBT) {
        int size = 0;
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack is = player.field_71071_by.func_70301_a(i);
            if (!NoppesUtilServer.IsItemStackNull(is) && compareItems(item, is, ignoreDamage, ignoreNBT)) {
                size += is.func_190916_E();
            }
        }
        return size >= item.func_190916_E();
    }
    
    public static void consumeItem(final EntityPlayer player, final ItemStack item, final boolean ignoreDamage, final boolean ignoreNBT) {
        if (NoppesUtilServer.IsItemStackNull(item)) {
            return;
        }
        int size = item.func_190916_E();
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack is = player.field_71071_by.func_70301_a(i);
            if (!NoppesUtilServer.IsItemStackNull(is)) {
                if (compareItems(item, is, ignoreDamage, ignoreNBT)) {
                    if (size < is.func_190916_E()) {
                        is.func_77979_a(size);
                        break;
                    }
                    size -= is.func_190916_E();
                    player.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
                }
            }
        }
    }
    
    public static List<ItemStack> countStacks(final IInventory inv, final boolean ignoreDamage, final boolean ignoreNBT) {
        final List<ItemStack> list = new ArrayList<ItemStack>();
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack item = inv.func_70301_a(i);
            if (!NoppesUtilServer.IsItemStackNull(item)) {
                boolean found = false;
                for (final ItemStack is : list) {
                    if (compareItems(item, is, ignoreDamage, ignoreNBT)) {
                        is.func_190920_e(is.func_190916_E() + item.func_190916_E());
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    list.add(item.func_77946_l());
                }
            }
        }
        return list;
    }
}
