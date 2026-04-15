// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client;

import noppes.npcs.api.handler.data.IQuest;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.ModelData;
import noppes.npcs.ServerEventsHandler;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.network.PacketBuffer;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.IGuiClose;
import noppes.npcs.client.gui.util.IGuiError;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface;
import noppes.npcs.client.gui.util.GuiNPCInterface;
import noppes.npcs.client.gui.GuiNpcMobSpawnerAdd;
import noppes.npcs.client.gui.util.IScrollData;
import noppes.npcs.CustomNpcs;
import noppes.npcs.constants.EnumGuiType;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import noppes.npcs.client.controllers.MusicController;
import noppes.npcs.NoppesUtilPlayer;
import noppes.npcs.constants.EnumPlayerPacket;
import noppes.npcs.client.gui.player.GuiQuestCompletion;
import noppes.npcs.controllers.QuestController;
import noppes.npcs.controllers.data.DialogCategory;
import noppes.npcs.entity.EntityDialogNpc;
import noppes.npcs.controllers.DialogController;
import noppes.npcs.controllers.data.Dialog;
import noppes.npcs.controllers.data.MarkData;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.client.gui.player.GuiCustomChest;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.item.Item;
import noppes.npcs.CustomItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Map;
import noppes.npcs.items.ItemScripted;
import noppes.npcs.NBTTags;
import noppes.npcs.controllers.SyncController;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.wrapper.ItemStackWrapper;
import net.minecraft.client.gui.toasts.IToast;
import noppes.npcs.client.gui.GuiAchievement;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import noppes.npcs.NoppesStringUtils;
import noppes.npcs.Server;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.LogWriter;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import noppes.npcs.PacketHandlerServer;

public class PacketHandlerClient extends PacketHandlerServer
{
    @SubscribeEvent
    public void onPacketData(final FMLNetworkEvent.ClientCustomPacketEvent event) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return;
        }
        final ByteBuf buffer = event.getPacket().payload();
        Minecraft.func_71410_x().func_152344_a(() -> {
            EnumPacketClient type = null;
            try {
                type = EnumPacketClient.values()[buffer.readInt()];
                LogWriter.debug("Received: " + type);
                this.client(buffer, player, type);
            }
            catch (final Exception e) {
                LogWriter.error("Error with EnumPacketClient." + type, e);
            }
            finally {
                buffer.release();
            }
        });
    }
    
    private void client(final ByteBuf buffer, final EntityPlayer player, final EnumPacketClient type) throws Exception {
        if (type == EnumPacketClient.CHATBUBBLE) {
            final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(buffer.readInt());
            if (entity == null || !(entity instanceof EntityNPCInterface)) {
                return;
            }
            final EntityNPCInterface npc = (EntityNPCInterface)entity;
            if (npc.messages == null) {
                npc.messages = new RenderChatMessages();
            }
            final String text = NoppesStringUtils.formatText(Server.readString(buffer), player, npc);
            npc.messages.addMessage(text, npc);
            if (buffer.readBoolean()) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation(npc.func_70005_c_() + ": " + text, new Object[0]));
            }
        }
        else if (type == EnumPacketClient.CHAT) {
            String message = "";
            String str;
            while ((str = Server.readString(buffer)) != null && !str.isEmpty()) {
                message += I18n.func_74838_a(str);
            }
            player.func_145747_a((ITextComponent)new TextComponentTranslation(message, new Object[0]));
        }
        else if (type == EnumPacketClient.EYE_BLINK) {
            final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(buffer.readInt());
            if (entity == null || !(entity instanceof EntityNPCInterface)) {
                return;
            }
            final ModelData data = ((EntityCustomNpc)entity).modelData;
            data.eyes.blinkStart = System.currentTimeMillis();
        }
        else if (type == EnumPacketClient.MESSAGE) {
            final TextComponentTranslation title = new TextComponentTranslation(Server.readString(buffer), new Object[0]);
            final TextComponentTranslation message2 = new TextComponentTranslation(Server.readString(buffer), new Object[0]);
            final int btype = buffer.readInt();
            Minecraft.func_71410_x().func_193033_an().func_192988_a((IToast)new GuiAchievement((ITextComponent)title, (ITextComponent)message2, btype));
        }
        else if (type == EnumPacketClient.UPDATE_ITEM) {
            final int id = buffer.readInt();
            final NBTTagCompound compound = Server.readNBT(buffer);
            final ItemStack stack = player.field_71071_by.func_70301_a(id);
            if (!stack.func_190926_b()) {
                ((ItemStackWrapper)NpcAPI.Instance().getIItemStack(stack)).setMCNbt(compound);
            }
        }
        else if (type == EnumPacketClient.SYNC_ADD || type == EnumPacketClient.SYNC_END) {
            final int synctype = buffer.readInt();
            final NBTTagCompound compound = Server.readNBT(buffer);
            SyncController.clientSync(synctype, compound, type == EnumPacketClient.SYNC_END);
            if (synctype == 8) {
                ClientProxy.playerData.setNBT(compound);
            }
            else if (synctype == 9) {
                if (player.func_184102_h() == null) {
                    ItemScripted.Resources = NBTTags.getIntegerStringMap(compound.func_150295_c("List", 10));
                }
                for (final Map.Entry<Integer, String> entry : ItemScripted.Resources.entrySet()) {
                    final ModelResourceLocation mrl = new ModelResourceLocation((String)entry.getValue(), "inventory");
                    Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178086_a((Item)CustomItems.scripted_item, (int)entry.getKey(), mrl);
                    ModelLoader.setCustomModelResourceLocation((Item)CustomItems.scripted_item, (int)entry.getKey(), mrl);
                }
            }
        }
        else if (type == EnumPacketClient.SYNC_UPDATE) {
            final int synctype = buffer.readInt();
            final NBTTagCompound compound = Server.readNBT(buffer);
            SyncController.clientSyncUpdate(synctype, compound, buffer);
        }
        else if (type == EnumPacketClient.CHEST_NAME) {
            final GuiScreen screen = Minecraft.func_71410_x().field_71462_r;
            if (screen instanceof GuiCustomChest) {
                ((GuiCustomChest)screen).title = I18n.func_74838_a(Server.readString(buffer));
            }
        }
        else if (type == EnumPacketClient.SYNC_REMOVE) {
            final int synctype = buffer.readInt();
            final int id2 = buffer.readInt();
            SyncController.clientSyncRemove(synctype, id2);
        }
        else if (type == EnumPacketClient.MARK_DATA) {
            final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(buffer.readInt());
            if (entity == null || !(entity instanceof EntityLivingBase)) {
                return;
            }
            final MarkData data2 = MarkData.get((EntityLivingBase)entity);
            data2.setNBT(Server.readNBT(buffer));
        }
        else if (type == EnumPacketClient.DIALOG) {
            final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(buffer.readInt());
            if (entity == null || !(entity instanceof EntityNPCInterface)) {
                return;
            }
            final Dialog dialog = DialogController.instance.dialogs.get(buffer.readInt());
            NoppesUtil.openDialog(dialog, (EntityNPCInterface)entity, player);
        }
        else if (type == EnumPacketClient.DIALOG_DUMMY) {
            final EntityDialogNpc npc2 = new EntityDialogNpc(player.field_70170_p);
            npc2.display.setName(Server.readString(buffer));
            EntityUtil.Copy((EntityLivingBase)player, (EntityLivingBase)npc2);
            final Dialog dialog = new Dialog(null);
            dialog.readNBT(Server.readNBT(buffer));
            NoppesUtil.openDialog(dialog, npc2, player);
        }
        else if (type == EnumPacketClient.QUEST_COMPLETION) {
            final int id = buffer.readInt();
            final IQuest quest = QuestController.instance.get(id);
            if (!quest.getCompleteText().isEmpty()) {
                NoppesUtil.openGUI(player, new GuiQuestCompletion(quest));
            }
            else {
                NoppesUtilPlayer.sendData(EnumPlayerPacket.QuestCompletion, id);
            }
        }
        else if (type == EnumPacketClient.EDIT_NPC) {
            final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(buffer.readInt());
            if (entity == null || !(entity instanceof EntityNPCInterface)) {
                NoppesUtil.setLastNpc(null);
            }
            else {
                NoppesUtil.setLastNpc((EntityNPCInterface)entity);
            }
        }
        else if (type == EnumPacketClient.PLAY_MUSIC) {
            MusicController.Instance.playMusic(Server.readString(buffer), (Entity)player);
        }
        else if (type == EnumPacketClient.PLAY_SOUND) {
            MusicController.Instance.playSound(SoundCategory.VOICE, Server.readString(buffer), buffer.readInt(), buffer.readInt(), buffer.readInt(), buffer.readFloat(), buffer.readFloat());
        }
        else if (type == EnumPacketClient.UPDATE_NPC) {
            final NBTTagCompound compound2 = Server.readNBT(buffer);
            final Entity entity2 = Minecraft.func_71410_x().field_71441_e.func_73045_a(compound2.func_74762_e("EntityId"));
            if (entity2 == null || !(entity2 instanceof EntityNPCInterface)) {
                return;
            }
            ((EntityNPCInterface)entity2).readSpawnData(compound2);
        }
        else if (type == EnumPacketClient.ROLE) {
            final NBTTagCompound compound2 = Server.readNBT(buffer);
            final Entity entity2 = Minecraft.func_71410_x().field_71441_e.func_73045_a(compound2.func_74762_e("EntityId"));
            if (entity2 == null || !(entity2 instanceof EntityNPCInterface)) {
                return;
            }
            ((EntityNPCInterface)entity2).advanced.setRole(compound2.func_74762_e("Role"));
            ((EntityNPCInterface)entity2).roleInterface.readFromNBT(compound2);
            NoppesUtil.setLastNpc((EntityNPCInterface)entity2);
        }
        else if (type == EnumPacketClient.GUI) {
            final EnumGuiType gui = EnumGuiType.values()[buffer.readInt()];
            CustomNpcs.proxy.openGui(NoppesUtil.getLastNpc(), gui, buffer.readInt(), buffer.readInt(), buffer.readInt());
        }
        else if (type == EnumPacketClient.PARTICLE) {
            NoppesUtil.spawnParticle(buffer);
        }
        else if (type == EnumPacketClient.DELETE_NPC) {
            final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a(buffer.readInt());
            if (entity == null || !(entity instanceof EntityNPCInterface)) {
                return;
            }
            ((EntityNPCInterface)entity).delete();
        }
        else if (type == EnumPacketClient.SCROLL_LIST) {
            NoppesUtil.setScrollList(buffer);
        }
        else if (type == EnumPacketClient.SCROLL_DATA) {
            NoppesUtil.setScrollData(buffer);
        }
        else if (type == EnumPacketClient.SCROLL_DATA_PART) {
            NoppesUtil.addScrollData(buffer);
        }
        else if (type == EnumPacketClient.SCROLL_SELECTED) {
            final GuiScreen gui2 = Minecraft.func_71410_x().field_71462_r;
            if (gui2 == null || !(gui2 instanceof IScrollData)) {
                return;
            }
            final String selected = Server.readString(buffer);
            ((IScrollData)gui2).setSelected(selected);
        }
        else if (type == EnumPacketClient.CLONE) {
            final NBTTagCompound compound2 = Server.readNBT(buffer);
            NoppesUtil.openGUI(player, new GuiNpcMobSpawnerAdd(compound2));
        }
        else if (type == EnumPacketClient.GUI_DATA) {
            GuiScreen gui2 = Minecraft.func_71410_x().field_71462_r;
            if (gui2 == null) {
                return;
            }
            if (gui2 instanceof GuiNPCInterface && ((GuiNPCInterface)gui2).hasSubGui()) {
                gui2 = ((GuiNPCInterface)gui2).getSubGui();
            }
            else if (gui2 instanceof GuiContainerNPCInterface && ((GuiContainerNPCInterface)gui2).hasSubGui()) {
                gui2 = ((GuiContainerNPCInterface)gui2).getSubGui();
            }
            if (gui2 instanceof IGuiData) {
                ((IGuiData)gui2).setGuiData(Server.readNBT(buffer));
            }
        }
        else if (type == EnumPacketClient.GUI_UPDATE) {
            final GuiScreen gui2 = Minecraft.func_71410_x().field_71462_r;
            if (gui2 == null) {
                return;
            }
            gui2.func_73866_w_();
        }
        else if (type == EnumPacketClient.GUI_ERROR) {
            final GuiScreen gui2 = Minecraft.func_71410_x().field_71462_r;
            if (gui2 == null || !(gui2 instanceof IGuiError)) {
                return;
            }
            final int i = buffer.readInt();
            final NBTTagCompound compound3 = Server.readNBT(buffer);
            ((IGuiError)gui2).setError(i, compound3);
        }
        else if (type == EnumPacketClient.GUI_CLOSE) {
            final GuiScreen gui2 = Minecraft.func_71410_x().field_71462_r;
            if (gui2 == null) {
                return;
            }
            if (gui2 instanceof IGuiClose) {
                final int i = buffer.readInt();
                final NBTTagCompound compound3 = Server.readNBT(buffer);
                ((IGuiClose)gui2).setClose(i, compound3);
            }
            final Minecraft mc = Minecraft.func_71410_x();
            mc.func_147108_a((GuiScreen)null);
            mc.func_71381_h();
        }
        else if (type == EnumPacketClient.VILLAGER_LIST) {
            final MerchantRecipeList merchantrecipelist = MerchantRecipeList.func_151390_b(new PacketBuffer(buffer));
            ServerEventsHandler.Merchant.func_70930_a(merchantrecipelist);
        }
        else if (type == EnumPacketClient.CONFIG) {
            final int config = buffer.readInt();
            if (config == 0) {
                final String font = Server.readString(buffer);
                final int size = buffer.readInt();
                final Runnable run = () -> {
                    if (!font.isEmpty()) {
                        CustomNpcs.FontType = font;
                        CustomNpcs.FontSize = size;
                        ClientProxy.Font.clear();
                        ClientProxy.Font = new ClientProxy.FontContainer(CustomNpcs.FontType, CustomNpcs.FontSize);
                        CustomNpcs.Config.updateConfig();
                        new TextComponentTranslation("Font set to %s", new Object[] { ClientProxy.Font.getName() });
                        final TextComponentTranslation textComponentTranslation;
                        player.func_145747_a((ITextComponent)textComponentTranslation);
                    }
                    else {
                        new TextComponentTranslation("Current font is %s", new Object[] { ClientProxy.Font.getName() });
                        final TextComponentTranslation textComponentTranslation2;
                        player.func_145747_a((ITextComponent)textComponentTranslation2);
                    }
                    return;
                };
                Minecraft.func_71410_x().func_152344_a(run);
            }
        }
    }
}
