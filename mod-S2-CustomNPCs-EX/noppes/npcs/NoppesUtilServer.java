// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.DamageSource;
import java.util.List;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.EntityList;
import net.minecraft.nbt.NBTBase;
import java.text.DecimalFormat;
import noppes.npcs.containers.ContainerManageBanks;
import noppes.npcs.containers.ContainerManageRecipes;
import net.minecraft.tileentity.TileEntity;
import noppes.npcs.controllers.data.DialogOption;
import noppes.npcs.controllers.data.TransportCategory;
import noppes.npcs.controllers.data.RecipeCarpentry;
import noppes.npcs.controllers.RecipeController;
import noppes.npcs.controllers.SyncController;
import java.io.File;
import io.netty.buffer.ByteBuf;
import noppes.npcs.controllers.data.PlayerFactionData;
import noppes.npcs.controllers.data.PlayerBankData;
import noppes.npcs.controllers.data.PlayerQuestData;
import noppes.npcs.controllers.QuestController;
import noppes.npcs.controllers.DialogController;
import noppes.npcs.constants.EnumPlayerData;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.util.WeightedSpawnerEntity;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.init.Blocks;
import net.minecraft.util.text.TextComponentTranslation;
import noppes.npcs.controllers.ServerCloneController;
import noppes.npcs.controllers.data.PlayerTransportData;
import noppes.npcs.controllers.TransportController;
import noppes.npcs.controllers.data.TransportLocation;
import noppes.npcs.roles.RoleTransporter;
import java.util.ArrayList;
import noppes.npcs.util.CustomNPCsScheduler;
import noppes.npcs.constants.EnumGuiType;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.command.ICommandManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.network.rcon.RConConsoleSource;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import noppes.npcs.controllers.data.PlayerDialogData;
import noppes.npcs.controllers.PlayerDataController;
import net.minecraft.command.ICommandSender;
import noppes.npcs.controllers.PlayerQuestController;
import noppes.npcs.entity.EntityDialogNpc;
import noppes.npcs.controllers.data.Dialog;
import noppes.npcs.controllers.data.Bank;
import noppes.npcs.controllers.BankController;
import java.util.Iterator;
import java.util.Map;
import noppes.npcs.controllers.data.Faction;
import noppes.npcs.controllers.FactionController;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;
import noppes.npcs.controllers.data.PlayerData;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.data.Quest;
import java.util.UUID;
import java.util.HashMap;

public class NoppesUtilServer
{
    private static HashMap<UUID, Quest> editingQuests;
    private static HashMap<UUID, Quest> editingQuestsClient;
    
    public static void setEditingNpc(final EntityPlayer player, final EntityNPCInterface npc) {
        final PlayerData data = PlayerData.get(player);
        data.editingNpc = npc;
        if (npc != null) {
            Server.sendDataChecked((EntityPlayerMP)player, EnumPacketClient.EDIT_NPC, npc.func_145782_y());
        }
    }
    
    public static EntityNPCInterface getEditingNpc(final EntityPlayer player) {
        final PlayerData data = PlayerData.get(player);
        return data.editingNpc;
    }
    
    public static void setEditingQuest(final EntityPlayer player, final Quest quest) {
        if (player.field_70170_p.field_72995_K) {
            NoppesUtilServer.editingQuestsClient.put(player.func_110124_au(), quest);
        }
        else {
            NoppesUtilServer.editingQuests.put(player.func_110124_au(), quest);
        }
    }
    
    public static Quest getEditingQuest(final EntityPlayer player) {
        return player.field_70170_p.field_72995_K ? NoppesUtilServer.editingQuestsClient.get(player.func_110124_au()) : NoppesUtilServer.editingQuests.get(player.func_110124_au());
    }
    
    public static void sendRoleData(final EntityPlayer player, final EntityNPCInterface npc) {
        if (npc.advanced.role != 0) {
            final NBTTagCompound comp = new NBTTagCompound();
            npc.roleInterface.writeToNBT(comp);
            comp.func_74768_a("EntityId", npc.func_145782_y());
            comp.func_74768_a("Role", npc.advanced.role);
            Server.sendData((EntityPlayerMP)player, EnumPacketClient.ROLE, comp);
        }
    }
    
    public static void sendFactionDataAll(final EntityPlayerMP player) {
        final Map<String, Integer> map = new HashMap<String, Integer>();
        for (final Faction faction : FactionController.instance.factions.values()) {
            map.put(faction.name, faction.id);
        }
        sendScrollData(player, map);
    }
    
    public static void sendBankDataAll(final EntityPlayerMP player) {
        final Map<String, Integer> map = new HashMap<String, Integer>();
        for (final Bank bank : BankController.getInstance().banks.values()) {
            map.put(bank.name, bank.id);
        }
        sendScrollData(player, map);
    }
    
    public static void openDialog(final EntityPlayer player, final EntityNPCInterface npc, final Dialog dia) {
        final Dialog dialog = dia.copy(player);
        final PlayerData playerdata = PlayerData.get(player);
        if (EventHooks.onNPCDialog(npc, player, dialog)) {
            playerdata.dialogId = -1;
        }
        else {
            playerdata.dialogId = dialog.id;
            if (!(npc instanceof EntityDialogNpc) && dia.id >= 0) {
                Server.sendData((EntityPlayerMP)player, EnumPacketClient.DIALOG, npc.func_145782_y(), dialog.id);
            }
            else {
                dialog.hideNPC = true;
                Server.sendData((EntityPlayerMP)player, EnumPacketClient.DIALOG_DUMMY, npc.func_70005_c_(), dialog.writeToNBT(new NBTTagCompound()));
            }
            dia.factionOptions.addPoints(player);
            if (dialog.hasQuest()) {
                PlayerQuestController.addActiveQuest(dialog.getQuest(), player);
            }
            if (!dialog.command.isEmpty()) {
                runCommand((ICommandSender)npc, npc.func_70005_c_(), dialog.command, player);
            }
            if (dialog.mail.isValid()) {
                PlayerDataController.instance.addPlayerMessage(player.func_184102_h(), player.func_70005_c_(), dialog.mail);
            }
            final PlayerDialogData data = playerdata.dialogData;
            if (!data.dialogsRead.contains(dialog.id) && dialog.id >= 0) {
                data.dialogsRead.add(dialog.id);
                playerdata.updateClient = true;
            }
            setEditingNpc(player, npc);
        }
    }
    
    public static String runCommand(final ICommandSender executer, final String name, final String command, final EntityPlayer player) {
        return runCommand(executer.func_130014_f_(), executer.func_180425_c(), name, command, player, executer);
    }
    
    public static String runCommand(final World world, final BlockPos pos, final String name, String command, final EntityPlayer player, final ICommandSender executer) {
        if (!world.func_73046_m().func_82356_Z()) {
            LogWriter.warn("Cant run commands if CommandBlocks are disabled");
            return "Cant run commands if CommandBlocks are disabled";
        }
        if (player != null) {
            command = command.replace("@dp", player.func_70005_c_());
        }
        command = command.replace("@npc", name);
        final TextComponentString output = new TextComponentString("");
        final ICommandSender icommandsender = (ICommandSender)new RConConsoleSource(world.func_73046_m()) {
            public String func_70005_c_() {
                return "@CustomNPCs-" + name;
            }
            
            public ITextComponent func_145748_c_() {
                return (ITextComponent)new TextComponentString(this.func_70005_c_());
            }
            
            public void func_145747_a(final ITextComponent component) {
                output.func_150257_a(component);
            }
            
            public boolean func_70003_b(final int permLevel, final String commandName) {
                return CustomNpcs.NpcUseOpCommands || permLevel <= 2;
            }
            
            public BlockPos func_180425_c() {
                return pos;
            }
            
            public Vec3d func_174791_d() {
                return new Vec3d(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
            }
            
            public World func_130014_f_() {
                return world;
            }
            
            public Entity func_174793_f() {
                return (executer == null) ? null : executer.func_174793_f();
            }
            
            public boolean func_174792_t_() {
                return this.func_184102_h().field_71305_c[0].func_82736_K().func_82766_b("commandBlockOutput");
            }
        };
        final ICommandManager icommandmanager = world.func_73046_m().func_71187_D();
        icommandmanager.func_71556_a(icommandsender, command);
        return output.func_150260_c().isEmpty() ? null : output.func_150260_c();
    }
    
    public static void consumeItemStack(final int i, final EntityPlayer player) {
        final ItemStack item = player.field_71071_by.func_70448_g();
        if (!player.field_71075_bZ.field_75098_d && item != null && !item.func_190926_b()) {
            item.func_190918_g(1);
            if (item.func_190916_E() <= 0) {
                player.func_184611_a(EnumHand.MAIN_HAND, (ItemStack)null);
            }
        }
    }
    
    public static DataOutputStream getDataOutputStream(final ByteArrayOutputStream stream) throws IOException {
        return new DataOutputStream(new GZIPOutputStream(stream));
    }
    
    public static void sendOpenGui(final EntityPlayer player, final EnumGuiType gui, final EntityNPCInterface npc) {
        sendOpenGui(player, gui, npc, 0, 0, 0);
    }
    
    public static void sendOpenGui(final EntityPlayer player, final EnumGuiType gui, final EntityNPCInterface npc, final int i, final int j, final int k) {
        if (player instanceof EntityPlayerMP) {
            setEditingNpc(player, npc);
            sendExtraData(player, npc, gui, i, j, k);
            CustomNPCsScheduler.runTack(() -> {
                if (CustomNpcs.proxy.getServerGuiElement(gui.ordinal(), player, player.field_70170_p, i, j, k) != null) {
                    player.openGui((Object)CustomNpcs.instance, gui.ordinal(), player.field_70170_p, i, j, k);
                }
                else {
                    Server.sendDataChecked((EntityPlayerMP)player, EnumPacketClient.GUI, gui.ordinal(), i, j, k);
                    final ArrayList<String> list = getScrollData(player, gui, npc);
                    if (list != null && !list.isEmpty()) {
                        Server.sendData((EntityPlayerMP)player, EnumPacketClient.SCROLL_LIST, list);
                    }
                }
            }, 200);
        }
    }
    
    private static void sendExtraData(final EntityPlayer player, final EntityNPCInterface npc, final EnumGuiType gui, final int i, final int j, final int k) {
        if (gui == EnumGuiType.PlayerFollower || gui == EnumGuiType.PlayerFollowerHire || gui == EnumGuiType.PlayerTrader || gui == EnumGuiType.PlayerTransporter || gui == EnumGuiType.PlayerMoneyTrader || gui == EnumGuiType.PlayerBarterTrader) {
            sendRoleData(player, npc);
        }
    }
    
    private static ArrayList<String> getScrollData(final EntityPlayer player, final EnumGuiType gui, final EntityNPCInterface npc) {
        if (gui == EnumGuiType.PlayerTransporter) {
            final RoleTransporter role = (RoleTransporter)npc.roleInterface;
            final ArrayList<String> list = new ArrayList<String>();
            final TransportLocation location = role.getLocation();
            final String name = role.getLocation().name;
            for (final TransportLocation loc : location.category.getDefaultLocations()) {
                if (!list.contains(loc.name)) {
                    list.add(loc.name);
                }
            }
            final PlayerTransportData playerdata = PlayerData.get(player).transportData;
            for (final int i : playerdata.transports) {
                final TransportLocation loc2 = TransportController.getInstance().getTransport(i);
                if (loc2 != null && location.category.locations.containsKey(loc2.id) && !list.contains(loc2.name)) {
                    list.add(loc2.name);
                }
            }
            list.remove(name);
            return list;
        }
        return null;
    }
    
    public static void spawnParticle(final Entity entity, final String particle, final int dimension) {
        Server.sendAssociatedData(entity, EnumPacketClient.PARTICLE, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70131_O, entity.field_70130_N, particle);
    }
    
    public static void deleteNpc(final EntityNPCInterface npc, final EntityPlayer player) {
        Server.sendAssociatedData((Entity)npc, EnumPacketClient.DELETE_NPC, npc.func_145782_y());
    }
    
    public static void createMobSpawner(final BlockPos pos, final NBTTagCompound comp, final EntityPlayer player) {
        ServerCloneController.Instance.cleanTags(comp);
        if (comp.func_74779_i("id").equalsIgnoreCase("entityhorse")) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("Currently you cant create horse spawner, its a minecraft bug", new Object[0]));
        }
        else {
            player.field_70170_p.func_175656_a(pos, Blocks.field_150474_ac.func_176223_P());
            final TileEntityMobSpawner tile = (TileEntityMobSpawner)player.field_70170_p.func_175625_s(pos);
            final MobSpawnerBaseLogic logic = tile.func_145881_a();
            if (!comp.func_150297_b("id", 8)) {
                comp.func_74778_a("id", "Pig");
            }
            comp.func_74783_a("StartPosNew", new int[] { pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p() });
            logic.func_184993_a(new WeightedSpawnerEntity(1, comp));
        }
    }
    
    public static void sendPlayerData(final EnumPlayerData type, final EntityPlayerMP player, final String name) {
        final Map<String, Integer> map = new HashMap<String, Integer>();
        if (type == EnumPlayerData.Players) {
            for (final String username : PlayerDataController.instance.nameUUIDs.keySet()) {
                map.put(username, 0);
            }
            for (final String username2 : player.func_184102_h().func_184103_al().func_72369_d()) {
                map.put(username2, 0);
            }
        }
        else {
            final PlayerData playerdata = PlayerDataController.instance.getDataFromUsername(player.func_184102_h(), name);
            if (type == EnumPlayerData.Dialog) {
                final PlayerDialogData data = playerdata.dialogData;
                for (final int factionId : data.dialogsRead) {
                    final Dialog dialog = DialogController.instance.dialogs.get(factionId);
                    if (dialog != null) {
                        map.put(dialog.category.title + ": " + dialog.title, factionId);
                    }
                }
            }
            else if (type == EnumPlayerData.Quest) {
                final PlayerQuestData data2 = playerdata.questData;
                for (final int factionId : data2.activeQuests.keySet()) {
                    final Quest quest = QuestController.instance.quests.get(factionId);
                    if (quest != null) {
                        map.put(quest.category.title + ": " + quest.title + "(Active quest)", factionId);
                    }
                }
                for (final int factionId : data2.finishedQuests.keySet()) {
                    final Quest quest = QuestController.instance.quests.get(factionId);
                    if (quest != null) {
                        map.put(quest.category.title + ": " + quest.title + "(Finished quest)", factionId);
                    }
                }
            }
            else if (type == EnumPlayerData.Transport) {
                final PlayerTransportData data3 = playerdata.transportData;
                for (final int factionId : data3.transports) {
                    final TransportLocation location = TransportController.getInstance().getTransport(factionId);
                    if (location != null) {
                        map.put(location.category.title + ": " + location.name, factionId);
                    }
                }
            }
            else if (type == EnumPlayerData.Bank) {
                final PlayerBankData data4 = playerdata.bankData;
                for (final int factionId : data4.banks.keySet()) {
                    final Bank bank = BankController.getInstance().banks.get(factionId);
                    if (bank != null) {
                        map.put(bank.name, factionId);
                    }
                }
            }
            else if (type == EnumPlayerData.Factions) {
                final PlayerFactionData data5 = playerdata.factionData;
                for (final int factionId : data5.factionData.keySet()) {
                    final Faction faction = FactionController.instance.factions.get(factionId);
                    if (faction != null) {
                        map.put(faction.name + "(" + data5.getFactionPoints((EntityPlayer)player, factionId) + ")", factionId);
                    }
                }
            }
        }
        sendScrollData(player, map);
    }
    
    public static void removePlayerData(final ByteBuf buffer, final EntityPlayerMP player) throws IOException {
        final int id = buffer.readInt();
        if (EnumPlayerData.values().length > id) {
            final String name = Server.readString(buffer);
            if (name != null && !name.isEmpty()) {
                final EnumPlayerData type = EnumPlayerData.values()[id];
                final EntityPlayer pl = (EntityPlayer)player.func_184102_h().func_184103_al().func_152612_a(name);
                PlayerData playerdata = null;
                if (pl == null) {
                    playerdata = PlayerDataController.instance.getDataFromUsername(player.func_184102_h(), name);
                }
                else {
                    playerdata = PlayerData.get(pl);
                }
                if (type == EnumPlayerData.Players) {
                    final File file = new File(CustomNpcs.getWorldSaveDirectory("playerdata"), playerdata.uuid + ".json");
                    if (file.exists()) {
                        file.delete();
                    }
                    if (pl != null) {
                        playerdata.setNBT(new NBTTagCompound());
                        sendPlayerData(type, player, name);
                        playerdata.save(true);
                        return;
                    }
                    PlayerDataController.instance.nameUUIDs.remove(name);
                }
                if (type == EnumPlayerData.Quest) {
                    final PlayerQuestData data = playerdata.questData;
                    final int questId = buffer.readInt();
                    data.activeQuests.remove(questId);
                    data.finishedQuests.remove(questId);
                    playerdata.save(true);
                }
                if (type == EnumPlayerData.Dialog) {
                    final PlayerDialogData data2 = playerdata.dialogData;
                    data2.dialogsRead.remove(buffer.readInt());
                    playerdata.save(true);
                }
                if (type == EnumPlayerData.Transport) {
                    final PlayerTransportData data3 = playerdata.transportData;
                    data3.transports.remove(buffer.readInt());
                    playerdata.save(true);
                }
                if (type == EnumPlayerData.Bank) {
                    final PlayerBankData data4 = playerdata.bankData;
                    data4.banks.remove(buffer.readInt());
                    playerdata.save(true);
                }
                if (type == EnumPlayerData.Factions) {
                    final PlayerFactionData data5 = playerdata.factionData;
                    data5.factionData.remove(buffer.readInt());
                    playerdata.save(true);
                }
                if (pl != null) {
                    SyncController.syncPlayer((EntityPlayerMP)pl);
                }
                sendPlayerData(type, player, name);
            }
        }
    }
    
    public static void sendRecipeData(final EntityPlayerMP player, final int size) {
        final HashMap<String, Integer> map = new HashMap<String, Integer>();
        if (size == 3) {
            for (final RecipeCarpentry recipe : RecipeController.instance.globalRecipes.values()) {
                map.put(recipe.name, recipe.id);
            }
        }
        else {
            for (final RecipeCarpentry recipe : RecipeController.instance.anvilRecipes.values()) {
                map.put(recipe.name, recipe.id);
            }
        }
        sendScrollData(player, map);
    }
    
    public static void sendScrollData(final EntityPlayerMP player, final Map<String, Integer> map) {
        Map<String, Integer> send = new HashMap<String, Integer>();
        for (final String key : map.keySet()) {
            send.put(key, map.get(key));
            if (send.size() == 100) {
                Server.sendData(player, EnumPacketClient.SCROLL_DATA_PART, send);
                send = new HashMap<String, Integer>();
            }
        }
        Server.sendData(player, EnumPacketClient.SCROLL_DATA, send);
    }
    
    public static void sendTransportCategoryData(final EntityPlayerMP player) {
        final HashMap<String, Integer> map = new HashMap<String, Integer>();
        for (final TransportCategory category : TransportController.getInstance().categories.values()) {
            map.put(category.title, category.id);
        }
        sendScrollData(player, map);
    }
    
    public static void sendTransportData(final EntityPlayerMP player, final int categoryid) {
        final TransportCategory category = TransportController.getInstance().categories.get(categoryid);
        if (category != null) {
            final HashMap<String, Integer> map = new HashMap<String, Integer>();
            for (final TransportLocation transport : category.locations.values()) {
                map.put(transport.name, transport.id);
            }
            sendScrollData(player, map);
        }
    }
    
    public static void sendNpcDialogs(final EntityPlayer player) {
        final EntityNPCInterface npc = getEditingNpc(player);
        if (npc != null) {
            for (final int pos : npc.dialogs.keySet()) {
                final DialogOption option = npc.dialogs.get(pos);
                if (option != null && option.hasDialog()) {
                    final NBTTagCompound compound = option.writeNBT();
                    compound.func_74768_a("Position", pos);
                    Server.sendData((EntityPlayerMP)player, EnumPacketClient.GUI_DATA, compound);
                }
            }
        }
    }
    
    public static DialogOption setNpcDialog(final int slot, final int dialogId, final EntityPlayer player) {
        final EntityNPCInterface npc = getEditingNpc(player);
        if (npc == null) {
            return null;
        }
        if (!npc.dialogs.containsKey(slot)) {
            npc.dialogs.put(slot, new DialogOption());
        }
        final DialogOption option = npc.dialogs.get(slot);
        option.dialogId = dialogId;
        option.optionType = 1;
        if (option.hasDialog()) {
            option.title = option.getDialog().title;
        }
        return option;
    }
    
    public static TileEntity saveTileEntity(final EntityPlayerMP player, final NBTTagCompound compound) {
        final int x = compound.func_74762_e("x");
        final int y = compound.func_74762_e("y");
        final int z = compound.func_74762_e("z");
        final TileEntity tile = player.field_70170_p.func_175625_s(new BlockPos(x, y, z));
        if (tile != null) {
            tile.func_145839_a(compound);
        }
        return tile;
    }
    
    public static void setRecipeGui(final EntityPlayerMP player, final RecipeCarpentry recipe) {
        if (recipe != null && player.field_71070_bA instanceof ContainerManageRecipes) {
            final ContainerManageRecipes container = (ContainerManageRecipes)player.field_71070_bA;
            container.setRecipe(recipe);
            Server.sendData(player, EnumPacketClient.GUI_DATA, recipe.writeNBT());
        }
    }
    
    public static void sendBank(final EntityPlayerMP player, final Bank bank) {
        final NBTTagCompound compound = new NBTTagCompound();
        bank.writeEntityToNBT(compound);
        Server.sendData(player, EnumPacketClient.GUI_DATA, compound);
        if (player.field_71070_bA instanceof ContainerManageBanks) {
            ((ContainerManageBanks)player.field_71070_bA).setBank(bank);
        }
        player.func_71110_a(player.field_71070_bA, player.field_71070_bA.func_75138_a());
    }
    
    public static void sendNearbyNpcs(final EntityPlayerMP player) {
        final HashMap<String, Integer> map = new HashMap<String, Integer>();
        for (final Entity entity : player.field_70170_p.field_72996_f) {
            if (entity instanceof EntityNPCInterface) {
                final EntityNPCInterface npc = (EntityNPCInterface)entity;
                if (npc.field_70128_L) {
                    continue;
                }
                final float distance = player.func_70032_d((Entity)npc);
                final DecimalFormat df = new DecimalFormat("#.#");
                String s = df.format(distance);
                if (distance < 10.0f) {
                    s = "0" + s;
                }
                map.put(s + " : " + npc.display.getName(), npc.func_145782_y());
            }
        }
        sendScrollData(player, map);
    }
    
    public static void sendGuiError(final EntityPlayer player, final int i) {
        Server.sendData((EntityPlayerMP)player, EnumPacketClient.GUI_ERROR, i, new NBTTagCompound());
    }
    
    public static void sendGuiClose(final EntityPlayerMP player, final int i, final NBTTagCompound comp) {
        Server.sendData(player, EnumPacketClient.GUI_CLOSE, i, comp);
    }
    
    public static Entity spawnClone(final NBTTagCompound compound, final double x, final double y, final double z, final World world) {
        ServerCloneController.Instance.cleanTags(compound);
        compound.func_74782_a("Pos", (NBTBase)NBTTags.nbtDoubleList(x, y, z));
        final Entity entity = EntityList.func_75615_a(compound, world);
        if (entity == null) {
            return null;
        }
        if (entity instanceof EntityNPCInterface) {
            final EntityNPCInterface npc = (EntityNPCInterface)entity;
            npc.ais.setStartPos(new BlockPos((Entity)npc));
        }
        world.func_72838_d(entity);
        return entity;
    }
    
    public static boolean isOp(final EntityPlayer player) {
        return player.func_184102_h().func_184103_al().func_152596_g(player.func_146103_bH());
    }
    
    public static void GivePlayerItem(final Entity entity, final EntityPlayer player, ItemStack item) {
        if (!entity.field_70170_p.field_72995_K && item != null && !item.func_190926_b()) {
            item = item.func_77946_l();
            final float f = 0.7f;
            final double d = entity.field_70170_p.field_73012_v.nextFloat() * f + (double)(1.0f - f);
            final double d2 = entity.field_70170_p.field_73012_v.nextFloat() * f + (double)(1.0f - f);
            final double d3 = entity.field_70170_p.field_73012_v.nextFloat() * f + (double)(1.0f - f);
            final EntityItem entityitem = new EntityItem(entity.field_70170_p, entity.field_70165_t + d, entity.field_70163_u + d2, entity.field_70161_v + d3, item);
            entityitem.func_174867_a(2);
            entity.field_70170_p.func_72838_d((Entity)entityitem);
            final int i = item.func_190916_E();
            if (player.field_71071_by.func_70441_a(item)) {
                entity.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, ((player.func_70681_au().nextFloat() - player.func_70681_au().nextFloat()) * 0.7f + 1.0f) * 2.0f);
                player.func_71001_a((Entity)entityitem, i);
                final PlayerQuestData playerdata = PlayerData.get(player).questData;
                playerdata.checkQuestCompletion(player, 0);
                if (item.func_190916_E() <= 0) {
                    entityitem.func_70106_y();
                }
            }
        }
    }
    
    public static BlockPos GetClosePos(final BlockPos origin, final World world) {
        for (int x = -1; x < 2; ++x) {
            for (int z = -1; z < 2; ++z) {
                for (int y = 2; y >= -2; --y) {
                    final BlockPos pos = origin.func_177982_a(x, y, z);
                    if (world.isSideSolid(pos, EnumFacing.UP) && world.func_175623_d(pos.func_177984_a()) && world.func_175623_d(pos.func_177981_b(2))) {
                        return pos.func_177984_a();
                    }
                }
            }
        }
        return world.func_175672_r(origin);
    }
    
    public static void NotifyOPs(final String message, final Object... obs) {
        final TextComponentTranslation chatcomponenttranslation = new TextComponentTranslation(message, obs);
        chatcomponenttranslation.func_150256_b().func_150238_a(TextFormatting.GRAY);
        chatcomponenttranslation.func_150256_b().func_150217_b(Boolean.valueOf(true));
        for (final EntityPlayer entityplayer : CustomNpcs.Server.func_184103_al().func_181057_v()) {
            if (entityplayer.func_174792_t_() && isOp(entityplayer)) {
                entityplayer.func_145747_a((ITextComponent)chatcomponenttranslation);
            }
        }
        if (CustomNpcs.Server.field_71305_c[0].func_82736_K().func_82766_b("logAdminCommands")) {
            LogWriter.info(chatcomponenttranslation.func_150260_c());
        }
    }
    
    public static void playSound(final EntityLivingBase entity, final SoundEvent sound, final float volume, final float pitch) {
        entity.field_70170_p.func_184148_a((EntityPlayer)null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, sound, SoundCategory.NEUTRAL, volume, pitch);
    }
    
    public static void playSound(final World world, final BlockPos pos, final SoundEvent sound, final SoundCategory cat, final float volume, final float pitch) {
        world.func_184133_a((EntityPlayer)null, pos, sound, cat, volume, pitch);
    }
    
    public static EntityPlayer getPlayer(final MinecraftServer minecraftserver, final UUID id) {
        final List<EntityPlayerMP> list = minecraftserver.func_184103_al().func_181057_v();
        for (final EntityPlayer player : list) {
            if (id.equals(player.func_110124_au())) {
                return player;
            }
        }
        return null;
    }
    
    public static Entity GetDamageSourcee(final DamageSource damagesource) {
        Entity entity = damagesource.func_76346_g();
        if (entity == null) {
            entity = damagesource.func_76364_f();
        }
        if (entity instanceof EntityArrow && ((EntityArrow)entity).field_70250_c instanceof EntityLivingBase) {
            entity = ((EntityArrow)entity).field_70250_c;
        }
        else if (entity instanceof EntityThrowable) {
            entity = (Entity)((EntityThrowable)entity).func_85052_h();
        }
        return entity;
    }
    
    public static boolean IsItemStackNull(final ItemStack is) {
        return is == null || is.func_190926_b() || is == ItemStack.field_190927_a || is.func_77973_b() == null;
    }
    
    public static ItemStack ChangeItemStack(final ItemStack is, final Item item) {
        final NBTTagCompound comp = is.func_77955_b(new NBTTagCompound());
        final ResourceLocation resourcelocation = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)item);
        comp.func_74778_a("id", (resourcelocation == null) ? "minecraft:air" : resourcelocation.toString());
        return new ItemStack(comp);
    }
    
    static {
        NoppesUtilServer.editingQuests = new HashMap<UUID, Quest>();
        NoppesUtilServer.editingQuestsClient = new HashMap<UUID, Quest>();
    }
}
