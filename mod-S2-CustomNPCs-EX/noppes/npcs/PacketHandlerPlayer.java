// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import java.util.Iterator;
import noppes.npcs.controllers.data.PlayerMailData;
import noppes.npcs.controllers.data.PlayerFactionData;
import noppes.npcs.controllers.data.PlayerQuestData;
import noppes.npcs.controllers.data.BankData;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.wrapper.ItemScriptedWrapper;
import noppes.npcs.controllers.data.PlayerScriptData;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import noppes.npcs.controllers.PlayerQuestController;
import noppes.npcs.api.entity.data.IPlayerMail;
import noppes.npcs.api.event.RoleEvent;
import noppes.npcs.containers.ContainerMail;
import noppes.npcs.controllers.data.PlayerMail;
import noppes.npcs.controllers.PlayerDataController;
import noppes.npcs.roles.RoleTransporter;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.constants.EnumPacketClient;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.constants.EnumCompanionTalent;
import noppes.npcs.roles.RoleCompanion;
import noppes.npcs.api.item.IItemScripted;
import noppes.npcs.api.event.ItemEvent;
import noppes.npcs.items.ItemScripted;
import noppes.npcs.api.event.PlayerEvent;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.data.PlayerData;
import noppes.npcs.controllers.ScriptController;
import noppes.npcs.controllers.data.MarkData;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import noppes.npcs.constants.EnumPlayerPacket;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;

public class PacketHandlerPlayer
{
    @SubscribeEvent
    public void onServerPacket(final FMLNetworkEvent.ServerCustomPacketEvent event) {
        final EntityPlayerMP player = ((NetHandlerPlayServer)event.getHandler()).field_147369_b;
        final ByteBuf buffer = event.getPacket().payload();
        player.func_184102_h().func_152344_a(() -> {
            EnumPlayerPacket type = null;
            try {
                type = EnumPlayerPacket.values()[buffer.readInt()];
                LogWriter.debug("Received: " + type);
                this.player(buffer, player, type);
            }
            catch (final Exception e) {
                LogWriter.error("Error with EnumPlayerPacket." + type, e);
            }
            finally {
                buffer.release();
            }
        });
    }
    
    private void player(final ByteBuf buffer, final EntityPlayerMP player, final EnumPlayerPacket type) throws Exception {
        if (type == EnumPlayerPacket.MarkData) {
            final Entity entity = player.func_184102_h().func_175576_a(Server.readUUID(buffer));
            if (entity == null || !(entity instanceof EntityLivingBase)) {
                return;
            }
            MarkData.get((EntityLivingBase)entity);
        }
        else if (type == EnumPlayerPacket.KeyPressed) {
            if (!CustomNpcs.EnableScripting || ScriptController.Instance.languages.isEmpty()) {
                return;
            }
            EventHooks.onPlayerKeyPressed(player, buffer.readInt(), buffer.readBoolean(), buffer.readBoolean(), buffer.readBoolean(), buffer.readBoolean());
        }
        else if (type == EnumPlayerPacket.LeftClick) {
            if (!CustomNpcs.EnableScripting || ScriptController.Instance.languages.isEmpty()) {
                return;
            }
            final ItemStack item = player.func_184614_ca();
            final PlayerScriptData handler = PlayerData.get((EntityPlayer)player).scriptData;
            final PlayerEvent.AttackEvent ev = new PlayerEvent.AttackEvent(handler.getPlayer(), 0, null);
            EventHooks.onPlayerAttack(handler, ev);
            if (item.func_77973_b() == CustomItems.scripted_item) {
                final ItemScriptedWrapper isw = ItemScripted.GetWrapper(item);
                final ItemEvent.AttackEvent eve = new ItemEvent.AttackEvent(isw, handler.getPlayer(), 0, null);
                EventHooks.onScriptItemAttack(isw, eve);
            }
        }
        else if (type == EnumPlayerPacket.CloseGui) {
            player.func_71128_l();
        }
        else if (type == EnumPlayerPacket.CompanionTalentExp) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc == null || npc.advanced.role != 6 || player != npc.getOwner()) {
                return;
            }
            final int id = buffer.readInt();
            final int exp = buffer.readInt();
            final RoleCompanion role = (RoleCompanion)npc.roleInterface;
            if (exp <= 0 || !role.canAddExp(-exp) || id < 0 || id >= EnumCompanionTalent.values().length) {
                return;
            }
            final EnumCompanionTalent talent = EnumCompanionTalent.values()[id];
            role.addExp(-exp);
            role.addTalentExp(talent, exp);
        }
        else if (type == EnumPlayerPacket.CompanionOpenInv) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc == null || npc.advanced.role != 6 || player != npc.getOwner()) {
                return;
            }
            NoppesUtilServer.sendOpenGui((EntityPlayer)player, EnumGuiType.CompanionInv, npc);
        }
        else if (type == EnumPlayerPacket.FollowerHire) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc == null || npc.advanced.role != 2) {
                return;
            }
            NoppesUtilPlayer.hireFollower(player, npc);
        }
        else if (type == EnumPlayerPacket.FollowerExtend) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc == null || npc.advanced.role != 2) {
                return;
            }
            NoppesUtilPlayer.extendFollower(player, npc);
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.roleInterface.writeToNBT(new NBTTagCompound()));
        }
        else if (type == EnumPlayerPacket.FollowerState) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc == null || npc.advanced.role != 2) {
                return;
            }
            NoppesUtilPlayer.changeFollowerState(player, npc);
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.roleInterface.writeToNBT(new NBTTagCompound()));
        }
        else if (type == EnumPlayerPacket.RoleGet) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc == null || npc.advanced.role == 0) {
                return;
            }
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.roleInterface.writeToNBT(new NBTTagCompound()));
        }
        else if (type == EnumPlayerPacket.Transport) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc == null || npc.advanced.role != 4) {
                return;
            }
            ((RoleTransporter)npc.roleInterface).transport(player, Server.readString(buffer));
        }
        else if (type == EnumPlayerPacket.BankUpgrade) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc == null || npc.advanced.role != 3) {
                return;
            }
            NoppesUtilPlayer.bankUpgrade(player, npc);
        }
        else if (type == EnumPlayerPacket.BankUnlock) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc == null || npc.advanced.role != 3) {
                return;
            }
            NoppesUtilPlayer.bankUnlock(player, npc);
        }
        else if (type == EnumPlayerPacket.BankSlotOpen) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc == null || npc.advanced.role != 3) {
                return;
            }
            final int slot = buffer.readInt();
            final int bankId = buffer.readInt();
            final BankData data = PlayerDataController.instance.getBankData((EntityPlayer)player, bankId).getBankOrDefault(bankId);
            data.openBankGui((EntityPlayer)player, npc, bankId, slot);
        }
        else if (type == EnumPlayerPacket.Dialog) {
            final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            LogWriter.debug("Dialog npc: " + npc);
            if (npc == null) {
                return;
            }
            NoppesUtilPlayer.dialogSelected(buffer.readInt(), buffer.readInt(), player, npc);
        }
        else if (type == EnumPlayerPacket.CheckQuestCompletion) {
            final PlayerQuestData playerdata = PlayerData.get((EntityPlayer)player).questData;
            playerdata.checkQuestCompletion((EntityPlayer)player, -1);
        }
        else if (type == EnumPlayerPacket.QuestCompletion) {
            NoppesUtilPlayer.questCompletion(player, buffer.readInt());
        }
        else if (type == EnumPlayerPacket.FactionsGet) {
            final PlayerFactionData data2 = PlayerData.get((EntityPlayer)player).factionData;
            Server.sendData(player, EnumPacketClient.GUI_DATA, data2.getPlayerGuiData());
        }
        else if (type == EnumPlayerPacket.MailGet) {
            final PlayerMailData data3 = PlayerData.get((EntityPlayer)player).mailData;
            Server.sendData(player, EnumPacketClient.GUI_DATA, data3.saveNBTData(new NBTTagCompound()));
        }
        else if (type == EnumPlayerPacket.MailDelete) {
            final long time = buffer.readLong();
            final String username = Server.readString(buffer);
            final PlayerMailData data4 = PlayerData.get((EntityPlayer)player).mailData;
            final Iterator<PlayerMail> it = data4.playermail.iterator();
            while (it.hasNext()) {
                final PlayerMail mail = it.next();
                if (mail.time == time && mail.sender.equals(username)) {
                    it.remove();
                }
            }
            Server.sendData(player, EnumPacketClient.GUI_DATA, data4.saveNBTData(new NBTTagCompound()));
        }
        else if (type == EnumPlayerPacket.MailSend) {
            final String username2 = PlayerDataController.instance.hasPlayer(Server.readString(buffer));
            if (username2.isEmpty()) {
                NoppesUtilServer.sendGuiError((EntityPlayer)player, 0);
                return;
            }
            final PlayerMail mail2 = new PlayerMail();
            String s = player.getDisplayNameString();
            if (!s.equals(player.func_70005_c_())) {
                s = s + "(" + player.func_70005_c_() + ")";
            }
            mail2.readNBT(Server.readNBT(buffer));
            mail2.sender = s;
            mail2.items = ((ContainerMail)player.field_71070_bA).mail.items;
            if (mail2.subject.isEmpty()) {
                NoppesUtilServer.sendGuiError((EntityPlayer)player, 1);
                return;
            }
            final NBTTagCompound comp = new NBTTagCompound();
            comp.func_74778_a("username", username2);
            NoppesUtilServer.sendGuiClose(player, 1, comp);
            final EntityNPCInterface npc2 = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
            if (npc2 != null && EventHooks.onNPCRole(npc2, new RoleEvent.MailmanEvent((EntityPlayer)player, npc2.wrappedNPC, mail2))) {
                return;
            }
            PlayerDataController.instance.addPlayerMessage(player.func_184102_h(), username2, mail2);
        }
        else if (type == EnumPlayerPacket.MailboxOpenMail) {
            final long time = buffer.readLong();
            final String username = Server.readString(buffer);
            player.func_71128_l();
            final PlayerMailData data4 = PlayerData.get((EntityPlayer)player).mailData;
            for (final PlayerMail mail : data4.playermail) {
                if (mail.time == time && mail.sender.equals(username)) {
                    ContainerMail.staticmail = mail;
                    player.openGui((Object)CustomNpcs.instance, EnumGuiType.PlayerMailman.ordinal(), player.field_70170_p, 0, 0, 0);
                    break;
                }
            }
        }
        else if (type == EnumPlayerPacket.MailRead) {
            final long time = buffer.readLong();
            final String username = Server.readString(buffer);
            final PlayerMailData data4 = PlayerData.get((EntityPlayer)player).mailData;
            for (final PlayerMail mail : data4.playermail) {
                if (!mail.beenRead && mail.time == time && mail.sender.equals(username)) {
                    if (mail.hasQuest()) {
                        PlayerQuestController.addActiveQuest(mail.getQuest(), (EntityPlayer)player);
                    }
                    mail.beenRead = true;
                }
            }
        }
    }
}
