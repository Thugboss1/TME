// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import noppes.npcs.schematics.SchematicWrapper;
import noppes.npcs.controllers.data.ForgeScriptData;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldProvider;
import java.util.Iterator;
import java.util.Set;
import noppes.npcs.controllers.data.TransportLocation;
import noppes.npcs.controllers.data.DialogOption;
import org.rhino.economy.mod.common.account.Account;
import noppes.npcs.trade.TradeOffer;
import noppes.npcs.controllers.CustomGuiController;
import noppes.npcs.api.gui.ICustomGui;
import noppes.npcs.containers.ContainerCustomGui;
import noppes.npcs.api.wrapper.gui.CustomGuiWrapper;
import net.minecraft.entity.Entity;
import noppes.npcs.api.wrapper.PlayerWrapper;
import noppes.npcs.blocks.tiles.TileCopy;
import noppes.npcs.controllers.SchematicController;
import noppes.npcs.blocks.tiles.TileBuilder;
import noppes.npcs.blocks.tiles.TileScriptedDoor;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.wrapper.ItemScriptedWrapper;
import noppes.npcs.blocks.tiles.TileScripted;
import java.util.Map;
import net.minecraftforge.common.DimensionManager;
import java.util.HashMap;
import noppes.npcs.controllers.ScriptController;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.EntityList;
import noppes.npcs.roles.RoleMarket;
import noppes.npcs.containers.ContainerMail;
import noppes.npcs.controllers.data.PlayerMail;
import noppes.npcs.entity.EntityCustomNpc;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.network.PacketBuffer;
import net.minecraft.entity.passive.EntityVillager;
import noppes.npcs.constants.EnumCompanionStage;
import noppes.npcs.roles.RoleCompanion;
import noppes.npcs.controllers.ServerCloneController;
import noppes.npcs.roles.JobSpawner;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.controllers.data.MarkData;
import noppes.npcs.constants.EnumPlayerData;
import noppes.npcs.controllers.FactionController;
import noppes.npcs.controllers.data.Faction;
import noppes.npcs.roles.RoleTransporter;
import noppes.npcs.controllers.TransportController;
import noppes.npcs.controllers.QuestController;
import noppes.npcs.controllers.data.Quest;
import noppes.npcs.controllers.data.QuestCategory;
import noppes.npcs.controllers.data.Dialog;
import noppes.npcs.controllers.DialogController;
import noppes.npcs.controllers.data.DialogCategory;
import noppes.npcs.controllers.data.SpawnData;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.controllers.SpawnController;
import noppes.npcs.controllers.data.RecipeCarpentry;
import noppes.npcs.controllers.RecipeController;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.controllers.data.Bank;
import noppes.npcs.controllers.BankController;
import noppes.npcs.constants.EnumPacketClient;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import noppes.npcs.controllers.LinkedNpcController;
import net.minecraft.command.ICommandSender;
import noppes.npcs.entity.data.DataScenes;
import noppes.npcs.trade.TradeOfferBarter;
import noppes.npcs.containers.ContainerNPCBarterTraderSetup;
import noppes.npcs.roles.RoleBarterTrader;
import org.apache.logging.log4j.Level;
import noppes.npcs.util.EconomyHelper;
import noppes.npcs.trade.TradeOfferFinance;
import noppes.npcs.roles.RoleMoneyTrader;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import noppes.npcs.util.IPermission;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.item.ItemStack;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;

public class PacketHandlerServer
{
    @SubscribeEvent
    public void onServerPacket(final FMLNetworkEvent.ServerCustomPacketEvent event) {
        final EntityPlayerMP player = ((NetHandlerPlayServer)event.getHandler()).field_147369_b;
        if (CustomNpcs.OpsOnly && !NoppesUtilServer.isOp((EntityPlayer)player)) {
            this.warn((EntityPlayer)player, "tried to use custom npcs without being an op");
        }
        else {
            final ByteBuf buffer = event.getPacket().payload();
            player.func_184102_h().func_152344_a(() -> {
                EnumPacketServer type = null;
                try {
                    type = EnumPacketServer.values()[buffer.readInt()];
                    LogWriter.debug("Received: " + type);
                    final ItemStack item = player.field_71071_by.func_70448_g();
                    final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc((EntityPlayer)player);
                    if ((!type.needsNpc || npc != null) && (!type.hasPermission() || CustomNpcsPermissions.hasPermission((EntityPlayer)player, type.permission))) {
                        if (!type.isExempt() && !this.allowItem(item, type)) {
                            this.warn((EntityPlayer)player, "tried to use custom npcs without a tool in hand, possibly a hacker");
                        }
                        else {
                            this.handlePacket(type, buffer, player, npc);
                        }
                    }
                }
                catch (final Exception var9) {
                    LogWriter.error("Error with EnumPacketServer." + type, var9);
                }
                finally {
                    buffer.release();
                }
            });
        }
    }
    
    private boolean allowItem(final ItemStack stack, final EnumPacketServer type) {
        if (stack != null && stack.func_77973_b() != null) {
            final Item item = stack.func_77973_b();
            IPermission permission = null;
            if (item instanceof IPermission) {
                permission = (IPermission)item;
            }
            else if (item instanceof ItemBlock && ((ItemBlock)item).func_179223_d() instanceof IPermission) {
                permission = (IPermission)((ItemBlock)item).func_179223_d();
            }
            return permission != null && permission.isAllowed(type);
        }
        return false;
    }
    
    private void updateInventory(final EntityPlayer player) {
        ((EntityPlayerMP)player).func_71120_a(player.field_71069_bz);
    }
    
    private void handlePacket(final EnumPacketServer type, final ByteBuf buffer, final EntityPlayerMP player, EntityNPCInterface npc) throws Exception {
        if (type == EnumPacketServer.MoneyMarketConfirm) {
            if (npc.roleInterface instanceof RoleMoneyTrader) {
                final RoleMoneyTrader role = (RoleMoneyTrader)npc.roleInterface;
                final TradeOfferFinance.Type offerType = TradeOfferFinance.Type.values()[buffer.readInt()];
                final int offerIndex = buffer.readInt();
                final TradeOfferFinance offer = role.getOffer(offerIndex, offerType);
                final TradeOffer.Result result = offerType.prepare((EntityPlayer)player, offer);
                if (result.isSuccess()) {
                    result.apply();
                }
                else {
                    final Account account = EconomyHelper.getAccount((EntityPlayer)player);
                    account.setBalance(account.getBalance());
                    this.updateInventory((EntityPlayer)player);
                }
                if (CustomNpcs.EnableLog) {
                    final ItemStack icon = offer.getMaterial().getIcon();
                    EconomyHelper.getLogger().log(result.isSuccess() ? Level.INFO : Level.WARN, "Player='" + player.func_70005_c_() + "' " + ((offerType == TradeOfferFinance.Type.SELL) ? (result.isSuccess() ? "sold" : "tried to sell") : (result.isSuccess() ? "purchased" : "tried to buy")) + " " + "[id=" + icon.func_77973_b().delegate.name() + ", meta=" + icon.func_77952_i() + ", count=" + icon.func_190916_E() + "]" + " for " + offer.getCost() + " coin");
                }
            }
        }
        else if (type == EnumPacketServer.BarterMarketConfirm) {
            if (npc.roleInterface instanceof RoleBarterTrader) {
                final RoleBarterTrader role2 = (RoleBarterTrader)npc.roleInterface;
                final TradeOfferBarter offer2 = role2.getOffer(buffer.readInt());
                final TradeOffer.Result result2 = offer2.prepare((EntityPlayer)player);
                if (result2.isSuccess()) {
                    result2.apply();
                }
                else {
                    final Account account2 = EconomyHelper.getAccount((EntityPlayer)player);
                    account2.setBalance(account2.getBalance());
                    this.updateInventory((EntityPlayer)player);
                }
            }
        }
        else if (type == EnumPacketServer.BarterMarketCleanMaterials) {
            if (player.field_71070_bA instanceof ContainerNPCBarterTraderSetup) {
                final ContainerNPCBarterTraderSetup container = (ContainerNPCBarterTraderSetup)player.field_71070_bA;
                container.cleanMaterial(buffer.readInt());
            }
        }
        else if (type == EnumPacketServer.BarterMarketSetMaterials) {
            if (player.field_71070_bA instanceof ContainerNPCBarterTraderSetup) {
                final ContainerNPCBarterTraderSetup container = (ContainerNPCBarterTraderSetup)player.field_71070_bA;
                final NBTTagCompound tagCompound = Server.readNBT(buffer);
                container.setMaterials(TradeOfferBarter.readFromNBT(tagCompound));
            }
        }
        else if (type == EnumPacketServer.Delete) {
            npc.delete();
            NoppesUtilServer.deleteNpc(npc, (EntityPlayer)player);
        }
        else if (type == EnumPacketServer.SceneStart) {
            if (CustomNpcs.SceneButtonsEnabled) {
                DataScenes.Toggle((ICommandSender)player, buffer.readInt() + "btn");
            }
        }
        else if (type == EnumPacketServer.SceneReset) {
            if (CustomNpcs.SceneButtonsEnabled) {
                DataScenes.Reset((ICommandSender)player, null);
            }
        }
        else if (type == EnumPacketServer.LinkedAdd) {
            LinkedNpcController.Instance.addData(Server.readString(buffer));
            final SpawnData data;
            final List<String> list = LinkedNpcController.Instance.list.stream().map(data -> data.name).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            Server.sendData(player, EnumPacketClient.SCROLL_LIST, list);
        }
        else if (type == EnumPacketServer.LinkedRemove) {
            LinkedNpcController.Instance.removeData(Server.readString(buffer));
            final SpawnData data;
            final List<String> list = LinkedNpcController.Instance.list.stream().map(data -> data.name).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            Server.sendData(player, EnumPacketClient.SCROLL_LIST, list);
        }
        else if (type == EnumPacketServer.LinkedGetAll) {
            final SpawnData data;
            final List<String> list = LinkedNpcController.Instance.list.stream().map(data -> data.name).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            Server.sendData(player, EnumPacketClient.SCROLL_LIST, list);
            if (npc != null) {
                Server.sendData(player, EnumPacketClient.SCROLL_SELECTED, npc.linkedName);
            }
        }
        else if (type == EnumPacketServer.LinkedSet) {
            npc.linkedName = Server.readString(buffer);
            LinkedNpcController.Instance.loadNpcData(npc);
        }
        else if (type == EnumPacketServer.NpcMenuClose) {
            npc.reset();
            if (npc.linkedData != null) {
                LinkedNpcController.Instance.saveNpcData(npc);
            }
            NoppesUtilServer.setEditingNpc((EntityPlayer)player, null);
        }
        else if (type == EnumPacketServer.BanksGet) {
            NoppesUtilServer.sendBankDataAll(player);
        }
        else if (type == EnumPacketServer.BankGet) {
            final Bank bank = BankController.getInstance().getBank(buffer.readInt());
            NoppesUtilServer.sendBank(player, bank);
        }
        else if (type == EnumPacketServer.BankSave) {
            final Bank bank = new Bank();
            bank.readEntityFromNBT(Server.readNBT(buffer));
            BankController.getInstance().saveBank(bank);
            NoppesUtilServer.sendBankDataAll(player);
            NoppesUtilServer.sendBank(player, bank);
        }
        else if (type == EnumPacketServer.BankRemove) {
            BankController.getInstance().removeBank(buffer.readInt());
            NoppesUtilServer.sendBankDataAll(player);
            NoppesUtilServer.sendBank(player, new Bank());
        }
        else if (type == EnumPacketServer.RemoteMainMenu) {
            final Entity entity = player.field_70170_p.func_73045_a(buffer.readInt());
            if (entity == null || !(entity instanceof EntityNPCInterface)) {
                return;
            }
            NoppesUtilServer.sendOpenGui((EntityPlayer)player, EnumGuiType.MainMenuDisplay, (EntityNPCInterface)entity);
        }
        else if (type == EnumPacketServer.RemoteDelete) {
            final Entity entity = player.field_70170_p.func_73045_a(buffer.readInt());
            if (entity == null || !(entity instanceof EntityNPCInterface)) {
                return;
            }
            npc = (EntityNPCInterface)entity;
            npc.delete();
            NoppesUtilServer.deleteNpc(npc, (EntityPlayer)player);
            NoppesUtilServer.sendNearbyNpcs(player);
        }
        else if (type == EnumPacketServer.RemoteNpcsGet) {
            NoppesUtilServer.sendNearbyNpcs(player);
            Server.sendData(player, EnumPacketClient.SCROLL_SELECTED, CustomNpcs.FreezeNPCs ? "Unfreeze Npcs" : "Freeze Npcs");
        }
        else if (type == EnumPacketServer.RemoteFreeze) {
            CustomNpcs.FreezeNPCs = !CustomNpcs.FreezeNPCs;
            Server.sendData(player, EnumPacketClient.SCROLL_SELECTED, CustomNpcs.FreezeNPCs ? "Unfreeze Npcs" : "Freeze Npcs");
        }
        else if (type == EnumPacketServer.RemoteReset) {
            final Entity entity = player.field_70170_p.func_73045_a(buffer.readInt());
            if (entity == null || !(entity instanceof EntityNPCInterface)) {
                return;
            }
            npc = (EntityNPCInterface)entity;
            npc.reset();
        }
        else if (type == EnumPacketServer.RemoteTpToNpc) {
            final Entity entity = player.field_70170_p.func_73045_a(buffer.readInt());
            if (entity == null || !(entity instanceof EntityNPCInterface)) {
                return;
            }
            npc = (EntityNPCInterface)entity;
            player.field_71135_a.func_147364_a(npc.field_70165_t, npc.field_70163_u, npc.field_70161_v, 0.0f, 0.0f);
        }
        else if (type == EnumPacketServer.Gui) {
            final EnumGuiType gui = EnumGuiType.values()[buffer.readInt()];
            final int t = buffer.readInt();
            final int y = buffer.readInt();
            final int z = buffer.readInt();
            NoppesUtilServer.sendOpenGui((EntityPlayer)player, gui, npc, t, y, z);
        }
        else if (type == EnumPacketServer.RecipesGet) {
            NoppesUtilServer.sendRecipeData(player, buffer.readInt());
        }
        else if (type == EnumPacketServer.RecipeGet) {
            final RecipeCarpentry recipe = RecipeController.instance.getRecipe(buffer.readInt());
            NoppesUtilServer.setRecipeGui(player, recipe);
        }
        else if (type == EnumPacketServer.RecipeRemove) {
            final RecipeCarpentry recipe = RecipeController.instance.delete(buffer.readInt());
            NoppesUtilServer.sendRecipeData(player, recipe.isGlobal ? 3 : 4);
            NoppesUtilServer.setRecipeGui(player, new RecipeCarpentry(""));
        }
        else if (type == EnumPacketServer.RecipeSave) {
            final RecipeCarpentry recipe = RecipeCarpentry.read(Server.readNBT(buffer));
            RecipeController.instance.saveRecipe(recipe);
            NoppesUtilServer.sendRecipeData(player, recipe.isGlobal ? 3 : 4);
            NoppesUtilServer.setRecipeGui(player, recipe);
        }
        else if (type == EnumPacketServer.NaturalSpawnGetAll) {
            NoppesUtilServer.sendScrollData(player, SpawnController.instance.getScroll());
        }
        else if (type == EnumPacketServer.NaturalSpawnGet) {
            final SpawnData data = SpawnController.instance.getSpawnData(buffer.readInt());
            if (data != null) {
                Server.sendData(player, EnumPacketClient.GUI_DATA, data.writeNBT(new NBTTagCompound()));
            }
        }
        else if (type == EnumPacketServer.NaturalSpawnSave) {
            final SpawnData data = new SpawnData();
            data.readNBT(Server.readNBT(buffer));
            SpawnController.instance.saveSpawnData(data);
            NoppesUtilServer.sendScrollData(player, SpawnController.instance.getScroll());
        }
        else if (type == EnumPacketServer.NaturalSpawnRemove) {
            SpawnController.instance.removeSpawnData(buffer.readInt());
            NoppesUtilServer.sendScrollData(player, SpawnController.instance.getScroll());
        }
        else if (type == EnumPacketServer.DialogCategorySave) {
            final DialogCategory category = new DialogCategory();
            category.readNBT(Server.readNBT(buffer));
            DialogController.instance.saveCategory(category);
            Server.sendData(player, EnumPacketClient.GUI_UPDATE, new Object[0]);
        }
        else if (type == EnumPacketServer.DialogCategoryRemove) {
            DialogController.instance.removeCategory(buffer.readInt());
            Server.sendData(player, EnumPacketClient.GUI_UPDATE, new Object[0]);
        }
        else if (type == EnumPacketServer.DialogSave) {
            final DialogCategory category = DialogController.instance.categories.get(buffer.readInt());
            if (category == null) {
                return;
            }
            final Dialog quest2 = new Dialog(category);
            quest2.readNBT(Server.readNBT(buffer));
            DialogController.instance.saveDialog(category, quest2);
            Server.sendData(player, EnumPacketClient.GUI_UPDATE, new Object[0]);
        }
        else if (type == EnumPacketServer.DialogRemove) {
            final Dialog quest3 = DialogController.instance.dialogs.get(buffer.readInt());
            if (quest3 != null && quest3.category != null) {
                DialogController.instance.removeDialog(quest3);
                Server.sendData(player, EnumPacketClient.GUI_UPDATE, new Object[0]);
            }
        }
        else if (type == EnumPacketServer.QuestOpenGui) {
            final Quest quest4 = new Quest(null);
            final int t = buffer.readInt();
            quest4.readNBT(Server.readNBT(buffer));
            NoppesUtilServer.setEditingQuest((EntityPlayer)player, quest4);
            player.openGui((Object)CustomNpcs.instance, t, player.field_70170_p, 0, 0, 0);
        }
        else if (type == EnumPacketServer.DialogNpcGet) {
            NoppesUtilServer.sendNpcDialogs((EntityPlayer)player);
        }
        else if (type == EnumPacketServer.DialogNpcSet) {
            final int entityId = buffer.readInt();
            final int t = buffer.readInt();
            final DialogOption option = NoppesUtilServer.setNpcDialog(entityId, t, (EntityPlayer)player);
            if (option != null && option.hasDialog()) {
                final NBTTagCompound compound = option.writeNBT();
                compound.func_74768_a("Position", entityId);
                Server.sendData(player, EnumPacketClient.GUI_DATA, compound);
            }
        }
        else if (type == EnumPacketServer.DialogNpcRemove) {
            npc.dialogs.remove(buffer.readInt());
        }
        else if (type == EnumPacketServer.QuestCategorySave) {
            final QuestCategory category2 = new QuestCategory();
            category2.readNBT(Server.readNBT(buffer));
            QuestController.instance.saveCategory(category2);
            Server.sendData(player, EnumPacketClient.GUI_UPDATE, new Object[0]);
        }
        else if (type == EnumPacketServer.QuestCategoryRemove) {
            QuestController.instance.removeCategory(buffer.readInt());
            Server.sendData(player, EnumPacketClient.GUI_UPDATE, new Object[0]);
        }
        else if (type == EnumPacketServer.QuestSave) {
            final QuestCategory category2 = QuestController.instance.categories.get(buffer.readInt());
            if (category2 == null) {
                return;
            }
            final Quest quest5 = new Quest(category2);
            quest5.readNBT(Server.readNBT(buffer));
            QuestController.instance.saveQuest(category2, quest5);
            Server.sendData(player, EnumPacketClient.GUI_UPDATE, new Object[0]);
        }
        else if (type == EnumPacketServer.QuestDialogGetTitle) {
            final Dialog quest3 = DialogController.instance.dialogs.get(buffer.readInt());
            final Dialog quest2 = DialogController.instance.dialogs.get(buffer.readInt());
            final Dialog quest6 = DialogController.instance.dialogs.get(buffer.readInt());
            final NBTTagCompound compound2 = new NBTTagCompound();
            if (quest3 != null) {
                compound2.func_74778_a("1", quest3.title);
            }
            if (quest2 != null) {
                compound2.func_74778_a("2", quest2.title);
            }
            if (quest6 != null) {
                compound2.func_74778_a("3", quest6.title);
            }
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound2);
        }
        else if (type == EnumPacketServer.QuestRemove) {
            final Quest quest4 = QuestController.instance.quests.get(buffer.readInt());
            if (quest4 != null) {
                QuestController.instance.removeQuest(quest4);
                Server.sendData(player, EnumPacketClient.GUI_UPDATE, new Object[0]);
            }
        }
        else if (type == EnumPacketServer.TransportCategoriesGet) {
            NoppesUtilServer.sendTransportCategoryData(player);
        }
        else if (type == EnumPacketServer.TransportCategorySave) {
            TransportController.getInstance().saveCategory(Server.readString(buffer), buffer.readInt());
        }
        else if (type == EnumPacketServer.TransportCategoryRemove) {
            TransportController.getInstance().removeCategory(buffer.readInt());
            NoppesUtilServer.sendTransportCategoryData(player);
        }
        else if (type == EnumPacketServer.TransportRemove) {
            final int entityId2 = buffer.readInt();
            final TransportLocation location = TransportController.getInstance().removeLocation(entityId2);
            if (location != null) {
                NoppesUtilServer.sendTransportData(player, location.category.id);
            }
        }
        else if (type == EnumPacketServer.TransportsGet) {
            NoppesUtilServer.sendTransportData(player, buffer.readInt());
        }
        else if (type == EnumPacketServer.TransportSave) {
            final int entityId2 = buffer.readInt();
            final TransportLocation location = TransportController.getInstance().saveLocation(entityId2, Server.readNBT(buffer), player, npc);
            if (location != null) {
                if (npc.advanced.role != 4) {
                    return;
                }
                final RoleTransporter role3 = (RoleTransporter)npc.roleInterface;
                role3.setTransport(location);
            }
        }
        else if (type == EnumPacketServer.TransportGetLocation) {
            if (npc.advanced.role != 4) {
                return;
            }
            final RoleTransporter role4 = (RoleTransporter)npc.roleInterface;
            if (role4.hasTransport()) {
                Server.sendData(player, EnumPacketClient.GUI_DATA, role4.getLocation().writeNBT());
                Server.sendData(player, EnumPacketClient.SCROLL_SELECTED, role4.getLocation().category.title);
            }
        }
        else if (type == EnumPacketServer.FactionSet) {
            npc.setFaction(buffer.readInt());
        }
        else if (type == EnumPacketServer.FactionSave) {
            final Faction faction = new Faction();
            faction.readNBT(Server.readNBT(buffer));
            FactionController.instance.saveFaction(faction);
            NoppesUtilServer.sendFactionDataAll(player);
            final NBTTagCompound compound = new NBTTagCompound();
            faction.writeNBT(compound);
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound);
        }
        else if (type == EnumPacketServer.FactionRemove) {
            FactionController.instance.delete(buffer.readInt());
            NoppesUtilServer.sendFactionDataAll(player);
            final NBTTagCompound compound3 = new NBTTagCompound();
            new Faction().writeNBT(compound3);
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound3);
        }
        else if (type == EnumPacketServer.PlayerDataGet) {
            final int entityId2 = buffer.readInt();
            if (EnumPlayerData.values().length <= entityId2) {
                return;
            }
            String name = null;
            final EnumPlayerData datatype = EnumPlayerData.values()[entityId2];
            if (datatype != EnumPlayerData.Players) {
                name = Server.readString(buffer);
            }
            NoppesUtilServer.sendPlayerData(datatype, player, name);
        }
        else if (type == EnumPacketServer.PlayerDataRemove) {
            NoppesUtilServer.removePlayerData(buffer, player);
        }
        else if (type == EnumPacketServer.MainmenuDisplayGet) {
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.display.writeToNBT(new NBTTagCompound()));
        }
        else if (type == EnumPacketServer.MainmenuDisplaySave) {
            npc.display.readToNBT(Server.readNBT(buffer));
            npc.updateClient = true;
        }
        else if (type == EnumPacketServer.MainmenuStatsGet) {
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.stats.writeToNBT(new NBTTagCompound()));
        }
        else if (type == EnumPacketServer.MainmenuStatsSave) {
            npc.stats.readToNBT(Server.readNBT(buffer));
            npc.updateClient = true;
        }
        else if (type == EnumPacketServer.MainmenuInvGet) {
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.inventory.writeEntityToNBT(new NBTTagCompound()));
        }
        else if (type == EnumPacketServer.MainmenuInvSave) {
            npc.inventory.readEntityFromNBT(Server.readNBT(buffer));
            npc.updateAI = true;
            npc.updateClient = true;
        }
        else if (type == EnumPacketServer.MainmenuAIGet) {
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.ais.writeToNBT(new NBTTagCompound()));
        }
        else if (type == EnumPacketServer.MainmenuAISave) {
            npc.ais.readToNBT(Server.readNBT(buffer));
            npc.func_70606_j(npc.func_110138_aP());
            npc.updateAI = true;
            npc.updateClient = true;
        }
        else if (type == EnumPacketServer.MainmenuAdvancedGet) {
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.advanced.writeToNBT(new NBTTagCompound()));
        }
        else if (type == EnumPacketServer.MainmenuAdvancedSave) {
            npc.advanced.readToNBT(Server.readNBT(buffer));
            npc.updateAI = true;
            npc.updateClient = true;
        }
        else if (type == EnumPacketServer.MainmenuAdvancedMarkData) {
            final MarkData data2 = MarkData.get((EntityLivingBase)npc);
            data2.setNBT(Server.readNBT(buffer));
            data2.syncClients();
        }
        else if (type == EnumPacketServer.JobSave) {
            NBTTagCompound compound3 = npc.jobInterface.writeToNBT(new NBTTagCompound());
            compound3 = Server.readNBT(buffer);
            final Set<String> names = compound3.func_150296_c();
            for (final String name2 : names) {
                compound3.func_74782_a(name2, compound3.func_74781_a(name2));
            }
            npc.jobInterface.readFromNBT(compound3);
            npc.updateClient = true;
        }
        else if (type == EnumPacketServer.JobGet) {
            if (npc.jobInterface == null) {
                return;
            }
            final NBTTagCompound compound3 = new NBTTagCompound();
            compound3.func_74757_a("JobData", true);
            npc.jobInterface.writeToNBT(compound3);
            if (npc.advanced.job == 6) {
                ((JobSpawner)npc.jobInterface).cleanCompound(compound3);
            }
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound3);
            if (npc.advanced.job == 6) {
                Server.sendData(player, EnumPacketClient.GUI_DATA, ((JobSpawner)npc.jobInterface).getTitles());
            }
        }
        else if (type == EnumPacketServer.JobSpawnerAdd) {
            if (npc.advanced.job != 6) {
                return;
            }
            final JobSpawner job = (JobSpawner)npc.jobInterface;
            if (buffer.readBoolean()) {
                final NBTTagCompound compound = ServerCloneController.Instance.getCloneData(null, Server.readString(buffer), buffer.readInt());
                job.setJobCompound(buffer.readInt(), compound);
            }
            else {
                job.setJobCompound(buffer.readInt(), Server.readNBT(buffer));
            }
            Server.sendData(player, EnumPacketClient.GUI_DATA, job.getTitles());
        }
        else if (type == EnumPacketServer.RoleCompanionUpdate) {
            if (npc.advanced.role != 6) {
                return;
            }
            ((RoleCompanion)npc.roleInterface).matureTo(EnumCompanionStage.values()[buffer.readInt()]);
            npc.updateClient = true;
        }
        else if (type == EnumPacketServer.JobSpawnerRemove) {
            if (npc.advanced.job != 6) {
                return;
            }
        }
        else if (type == EnumPacketServer.RoleSave) {
            npc.roleInterface.readFromNBT(Server.readNBT(buffer));
            npc.updateClient = true;
        }
        else if (type == EnumPacketServer.RoleGet) {
            if (npc.roleInterface == null) {
                return;
            }
            final NBTTagCompound compound3 = new NBTTagCompound();
            compound3.func_74757_a("RoleData", true);
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.roleInterface.writeToNBT(compound3));
        }
        else if (type == EnumPacketServer.MerchantUpdate) {
            final Entity entity2 = player.field_70170_p.func_73045_a(buffer.readInt());
            if (entity2 == null || !(entity2 instanceof EntityVillager)) {
                return;
            }
            final MerchantRecipeList list2 = MerchantRecipeList.func_151390_b(new PacketBuffer(buffer));
            ((EntityVillager)entity2).func_70930_a(list2);
        }
        else if (type == EnumPacketServer.ModelDataSave) {
            if (npc instanceof EntityCustomNpc) {
                ((EntityCustomNpc)npc).modelData.readFromNBT(Server.readNBT(buffer));
            }
        }
        else if (type == EnumPacketServer.MailOpenSetup) {
            final PlayerMail mail = new PlayerMail();
            mail.readNBT(Server.readNBT(buffer));
            ContainerMail.staticmail = mail;
            player.openGui((Object)CustomNpcs.instance, EnumGuiType.PlayerMailman.ordinal(), player.field_70170_p, 1, 0, 0);
        }
        else if (type == EnumPacketServer.TransformSave) {
            final boolean bo = npc.transform.isValid();
            npc.transform.readOptions(Server.readNBT(buffer));
            if (bo != npc.transform.isValid()) {
                npc.updateAI = true;
            }
        }
        else if (type == EnumPacketServer.TransformGet) {
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.transform.writeOptions(new NBTTagCompound()));
        }
        else if (type == EnumPacketServer.TransformLoad) {
            if (npc.transform.isValid()) {
                npc.transform.transform(buffer.readBoolean());
            }
        }
        else if (type == EnumPacketServer.TraderMarketSave) {
            final String name3 = Server.readString(buffer);
            final boolean bo2 = buffer.readBoolean();
            if (npc.roleInterface instanceof RoleMarket) {
                if (bo2) {
                    RoleMarket.setMarket(npc, name3);
                }
                else {
                    RoleMarket.save((RoleMarket)npc.roleInterface, name3);
                }
            }
        }
        else if (type == EnumPacketServer.MoneyMarketOffer) {
            if (npc.roleInterface instanceof RoleMoneyTrader) {
                final int index = buffer.readInt();
                final TradeOfferFinance.Type offerType2 = TradeOfferFinance.Type.values()[buffer.readInt()];
                final TradeOfferFinance offer3 = buffer.readBoolean() ? TradeOfferFinance.readFromNBT(Server.readNBT(buffer)) : null;
                ((RoleMoneyTrader)npc.roleInterface).setOffer(offer3, index, offerType2);
            }
        }
        else if (type == EnumPacketServer.MovingPathGet) {
            Server.sendData(player, EnumPacketClient.GUI_DATA, npc.ais.writeToNBT(new NBTTagCompound()));
        }
        else if (type == EnumPacketServer.MovingPathSave) {
            npc.ais.setMovingPath(NBTTags.getIntegerArraySet(Server.readNBT(buffer).func_150295_c("MovingPathNew", 10)));
        }
        else if (type == EnumPacketServer.SpawnRider) {
            final Entity entity2 = EntityList.func_75615_a(Server.readNBT(buffer), player.field_70170_p);
            player.field_70170_p.func_72838_d(entity2);
            entity2.func_184205_a(ServerEventsHandler.mounted, true);
        }
        else if (type == EnumPacketServer.PlayerRider) {
            player.func_184205_a(ServerEventsHandler.mounted, true);
        }
        else if (type == EnumPacketServer.SpawnMob) {
            final boolean bo = buffer.readBoolean();
            final int t = buffer.readInt();
            final int y = buffer.readInt();
            final int z = buffer.readInt();
            final NBTTagCompound compound = bo ? ServerCloneController.Instance.getCloneData((ICommandSender)player, Server.readString(buffer), buffer.readInt()) : Server.readNBT(buffer);
            if (compound == null) {
                return;
            }
            final Entity entity3 = NoppesUtilServer.spawnClone(compound, t + 0.5, y + 1, z + 0.5, player.field_70170_p);
            if (entity3 == null) {
                player.func_145747_a((ITextComponent)new TextComponentString("Failed to create an entity out of your clone"));
            }
        }
        else if (type == EnumPacketServer.MobSpawner) {
            final boolean bo = buffer.readBoolean();
            final BlockPos pos = new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt());
            final NBTTagCompound compound2 = bo ? ServerCloneController.Instance.getCloneData((ICommandSender)player, Server.readString(buffer), buffer.readInt()) : Server.readNBT(buffer);
            if (compound2 != null) {
                NoppesUtilServer.createMobSpawner(pos, compound2, (EntityPlayer)player);
            }
        }
        else if (type == EnumPacketServer.ClonePreSave) {
            final boolean bo = ServerCloneController.Instance.getCloneData(null, Server.readString(buffer), buffer.readInt()) != null;
            final NBTTagCompound compound = new NBTTagCompound();
            compound.func_74757_a("NameExists", bo);
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound);
        }
        else if (type == EnumPacketServer.CloneSave) {
            final PlayerData data3 = PlayerData.get((EntityPlayer)player);
            if (data3.cloned == null) {
                return;
            }
            ServerCloneController.Instance.addClone(data3.cloned, Server.readString(buffer), buffer.readInt());
        }
        else if (type == EnumPacketServer.CloneRemove) {
            final int entityId2 = buffer.readInt();
            ServerCloneController.Instance.removeClone(Server.readString(buffer), entityId2);
            final NBTTagList list3 = new NBTTagList();
            for (final String name2 : ServerCloneController.Instance.getClones(entityId2)) {
                list3.func_74742_a((NBTBase)new NBTTagString(name2));
            }
            final NBTTagCompound compound4 = new NBTTagCompound();
            compound4.func_74782_a("List", (NBTBase)list3);
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound4);
        }
        else if (type == EnumPacketServer.CloneList) {
            final NBTTagList list4 = new NBTTagList();
            final List<String> list;
            final String name;
            ServerCloneController.Instance.getClones(buffer.readInt()).forEach(name -> list.func_74742_a((NBTBase)new NBTTagString(name)));
            final NBTTagCompound compound = new NBTTagCompound();
            compound.func_74782_a("List", (NBTBase)list4);
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound);
        }
        else if (type == EnumPacketServer.ScriptDataSave) {
            npc.script.readFromNBT(Server.readNBT(buffer));
            npc.updateAI = true;
            npc.script.lastInited = -1L;
        }
        else if (type == EnumPacketServer.ScriptDataGet) {
            final NBTTagCompound compound3 = npc.script.writeToNBT(new NBTTagCompound());
            compound3.func_74782_a("Languages", (NBTBase)ScriptController.Instance.nbtLanguages());
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound3);
        }
        else if (type == EnumPacketServer.DimensionsGet) {
            final HashMap<String, Integer> map = new HashMap<String, Integer>();
            for (final int id : DimensionManager.getStaticDimensionIDs()) {
                final WorldProvider provider = DimensionManager.createProviderFor(id);
                map.put(provider.func_186058_p().func_186065_b(), id);
            }
            NoppesUtilServer.sendScrollData(player, map);
        }
        else if (type == EnumPacketServer.DimensionTeleport) {
            final int entityId2 = buffer.readInt();
            final WorldServer world = player.func_184102_h().func_71218_a(entityId2);
            BlockPos coords = world.func_180504_m();
            if (coords == null) {
                coords = world.func_175694_M();
                if (!world.func_175623_d(coords)) {
                    coords = world.func_175672_r(coords);
                }
                else {
                    while (world.func_175623_d(coords) && coords.func_177956_o() > 0) {
                        coords = coords.func_177977_b();
                    }
                    if (coords.func_177956_o() == 0) {
                        coords = world.func_175672_r(coords);
                    }
                }
            }
            NoppesUtilPlayer.teleportPlayer(player, coords.func_177958_n(), coords.func_177956_o(), coords.func_177952_p(), entityId2);
        }
        else if (type == EnumPacketServer.ScriptBlockDataGet) {
            final TileEntity tile = player.field_70170_p.func_175625_s(new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt()));
            if (!(tile instanceof TileScripted)) {
                return;
            }
            final NBTTagCompound compound = ((TileScripted)tile).getNBT(new NBTTagCompound());
            compound.func_74782_a("Languages", (NBTBase)ScriptController.Instance.nbtLanguages());
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound);
        }
        else if (type == EnumPacketServer.ScriptItemDataGet) {
            final ItemScriptedWrapper iw = (ItemScriptedWrapper)NpcAPI.Instance().getIItemStack(player.func_184614_ca());
            final NBTTagCompound compound = iw.getMCNbt();
            compound.func_74782_a("Languages", (NBTBase)ScriptController.Instance.nbtLanguages());
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound);
        }
        else if (type == EnumPacketServer.ScriptItemDataSave) {
            if (!player.func_184812_l_()) {
                return;
            }
            final NBTTagCompound compound3 = Server.readNBT(buffer);
            final ItemStack item = player.func_184614_ca();
            final ItemScriptedWrapper wrapper = (ItemScriptedWrapper)NpcAPI.Instance().getIItemStack(player.func_184614_ca());
            wrapper.setMCNbt(compound3);
            wrapper.lastInited = -1L;
            wrapper.saveScriptData();
            wrapper.updateClient = true;
            player.func_71120_a(player.field_71069_bz);
        }
        else if (type == EnumPacketServer.ScriptForgeGet) {
            final ForgeScriptData data4 = ScriptController.Instance.forgeScripts;
            final NBTTagCompound compound = data4.writeToNBT(new NBTTagCompound());
            compound.func_74782_a("Languages", (NBTBase)ScriptController.Instance.nbtLanguages());
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound);
        }
        else if (type == EnumPacketServer.ScriptForgeSave) {
            ScriptController.Instance.setForgeScripts(Server.readNBT(buffer));
        }
        else if (type == EnumPacketServer.ScriptPlayerGet) {
            final NBTTagCompound compound3 = ScriptController.Instance.playerScripts.writeToNBT(new NBTTagCompound());
            compound3.func_74782_a("Languages", (NBTBase)ScriptController.Instance.nbtLanguages());
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound3);
        }
        else if (type == EnumPacketServer.ScriptPlayerSave) {
            ScriptController.Instance.setPlayerScripts(Server.readNBT(buffer));
        }
        else if (type == EnumPacketServer.FactionsGet) {
            NoppesUtilServer.sendFactionDataAll(player);
        }
        else if (type == EnumPacketServer.FactionGet) {
            final NBTTagCompound compound3 = new NBTTagCompound();
            final Faction faction2 = FactionController.instance.getFaction(buffer.readInt());
            faction2.writeNBT(compound3);
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound3);
        }
        else if (type == EnumPacketServer.SaveTileEntity) {
            NoppesUtilServer.saveTileEntity(player, Server.readNBT(buffer));
        }
        else if (type == EnumPacketServer.GetTileEntity) {
            final BlockPos pos2 = new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt());
            final TileEntity tile2 = player.field_70170_p.func_175625_s(pos2);
            final NBTTagCompound compound2 = new NBTTagCompound();
            tile2.func_189515_b(compound2);
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound2);
        }
        else if (type == EnumPacketServer.ScriptBlockDataSave) {
            final TileEntity tile = player.field_70170_p.func_175625_s(new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt()));
            if (!(tile instanceof TileScripted)) {
                return;
            }
            final TileScripted script = (TileScripted)tile;
            script.setNBT(Server.readNBT(buffer));
            script.lastInited = -1L;
        }
        else if (type == EnumPacketServer.ScriptDoorDataSave) {
            final TileEntity tile = player.field_70170_p.func_175625_s(new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt()));
            if (!(tile instanceof TileScriptedDoor)) {
                return;
            }
            final TileScriptedDoor script2 = (TileScriptedDoor)tile;
            script2.setNBT(Server.readNBT(buffer));
            script2.lastInited = -1L;
        }
        else if (type == EnumPacketServer.ScriptDoorDataGet) {
            final TileEntity tile = player.field_70170_p.func_175625_s(new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt()));
            if (!(tile instanceof TileScriptedDoor)) {
                return;
            }
            final NBTTagCompound compound = ((TileScriptedDoor)tile).getNBT(new NBTTagCompound());
            compound.func_74782_a("Languages", (NBTBase)ScriptController.Instance.nbtLanguages());
            Server.sendData(player, EnumPacketClient.GUI_DATA, compound);
        }
        else if (type == EnumPacketServer.SchematicsTile) {
            final BlockPos pos2 = new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt());
            final TileBuilder tile3 = (TileBuilder)player.field_70170_p.func_175625_s(pos2);
            if (tile3 == null) {
                return;
            }
            Server.sendData(player, EnumPacketClient.GUI_DATA, tile3.writePartNBT(new NBTTagCompound()));
            Server.sendData(player, EnumPacketClient.SCROLL_LIST, SchematicController.Instance.list());
            if (tile3.hasSchematic()) {
                Server.sendData(player, EnumPacketClient.GUI_DATA, tile3.getSchematic().getNBTSmall());
            }
        }
        else if (type == EnumPacketServer.SchematicsSet) {
            final BlockPos pos2 = new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt());
            final TileBuilder tile3 = (TileBuilder)player.field_70170_p.func_175625_s(pos2);
            final String name4 = Server.readString(buffer);
            tile3.setSchematic(SchematicController.Instance.load(name4));
            if (tile3.hasSchematic()) {
                Server.sendData(player, EnumPacketClient.GUI_DATA, tile3.getSchematic().getNBTSmall());
            }
        }
        else if (type == EnumPacketServer.SchematicsBuild) {
            final BlockPos pos2 = new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt());
            final TileBuilder tile3 = (TileBuilder)player.field_70170_p.func_175625_s(pos2);
            final SchematicWrapper schem = tile3.getSchematic();
            schem.init(pos2.func_177982_a(1, tile3.yOffest, 1), player.field_70170_p, tile3.rotation * 90);
            SchematicController.Instance.build(tile3.getSchematic(), (ICommandSender)player);
            player.field_70170_p.func_175698_g(pos2);
        }
        else if (type == EnumPacketServer.SchematicsTileSave) {
            final BlockPos pos2 = new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt());
            final TileBuilder tile3 = (TileBuilder)player.field_70170_p.func_175625_s(pos2);
            if (tile3 != null) {
                tile3.readPartNBT(Server.readNBT(buffer));
            }
        }
        else if (type == EnumPacketServer.SchematicStore) {
            final String name3 = Server.readString(buffer);
            final int t = buffer.readInt();
            final TileCopy tile4 = (TileCopy)NoppesUtilServer.saveTileEntity(player, Server.readNBT(buffer));
            if (tile4 == null || name3.isEmpty()) {
                return;
            }
            SchematicController.Instance.save((ICommandSender)player, name3, t, tile4.func_174877_v(), tile4.height, tile4.width, tile4.length);
        }
        else if (type == EnumPacketServer.NbtBookSaveBlock) {
            final BlockPos pos2 = new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt());
            final NBTTagCompound compound = Server.readNBT(buffer);
            final TileEntity tile5 = player.field_70170_p.func_175625_s(pos2);
            if (tile5 != null) {
                tile5.func_145839_a(compound);
                tile5.func_70296_d();
            }
        }
        else if (type == EnumPacketServer.NbtBookSaveEntity) {
            final int entityId2 = buffer.readInt();
            final NBTTagCompound compound = Server.readNBT(buffer);
            final Entity entity3 = player.field_70170_p.func_73045_a(entityId2);
            if (entity3 != null) {
                entity3.func_70020_e(compound);
            }
        }
        else if (type == EnumPacketServer.CustomGuiClose) {
            EventHooks.onCustomGuiClose((PlayerWrapper)NpcAPI.Instance().getIEntity((Entity)player), new CustomGuiWrapper().fromNBT(Server.readNBT(buffer)));
        }
        else if (type == EnumPacketServer.CustomGuiButton) {
            if (player.field_71070_bA instanceof ContainerCustomGui) {
                ((ContainerCustomGui)player.field_71070_bA).customGui.fromNBT(Server.readNBT(buffer));
                EventHooks.onCustomGuiButton((PlayerWrapper)NpcAPI.Instance().getIEntity((Entity)player), ((ContainerCustomGui)player.field_71070_bA).customGui, buffer.readInt());
            }
        }
        else if (type == EnumPacketServer.CustomGuiSlotChange) {
            if (player.field_71070_bA instanceof ContainerCustomGui) {
                ((ContainerCustomGui)player.field_71070_bA).customGui.fromNBT(Server.readNBT(buffer));
                EventHooks.onCustomGuiSlot((PlayerWrapper)NpcAPI.Instance().getIEntity((Entity)player), ((ContainerCustomGui)player.field_71070_bA).customGui, buffer.readInt());
            }
        }
        else if (type == EnumPacketServer.CustomGuiScrollClick && player.field_71070_bA instanceof ContainerCustomGui) {
            ((ContainerCustomGui)player.field_71070_bA).customGui.fromNBT(Server.readNBT(buffer));
            EventHooks.onCustomGuiScrollClick((PlayerWrapper)NpcAPI.Instance().getIEntity((Entity)player), ((ContainerCustomGui)player.field_71070_bA).customGui, buffer.readInt(), buffer.readInt(), CustomGuiController.readScrollSelection(buffer), buffer.readBoolean());
        }
    }
    
    private void warn(final EntityPlayer player, final String warning) {
        player.func_184102_h().func_71236_h(player.func_70005_c_() + ": " + warning);
    }
}
