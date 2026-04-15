// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import net.minecraft.command.CommandException;
import net.minecraft.command.EntitySelector;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.ICommandSender;
import noppes.npcs.controllers.data.PlayerMail;
import net.minecraft.server.MinecraftServer;
import java.util.Iterator;
import noppes.npcs.controllers.data.Bank;
import noppes.npcs.controllers.data.PlayerData;
import noppes.npcs.controllers.data.PlayerBankData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import java.io.File;
import noppes.npcs.LogWriter;
import noppes.npcs.util.NBTJsonUtil;
import java.util.HashMap;
import noppes.npcs.CustomNpcs;
import java.util.Map;

public class PlayerDataController
{
    public static PlayerDataController instance;
    public Map<String, String> nameUUIDs;
    
    public PlayerDataController() {
        PlayerDataController.instance = this;
        final File dir = CustomNpcs.getWorldSaveDirectory("playerdata");
        final Map<String, String> map = new HashMap<String, String>();
        for (final File file : dir.listFiles()) {
            if (!file.isDirectory()) {
                if (file.getName().endsWith(".json")) {
                    try {
                        final NBTTagCompound compound = NBTJsonUtil.LoadFile(file);
                        if (compound.func_74764_b("PlayerName")) {
                            map.put(compound.func_74779_i("PlayerName"), file.getName().substring(0, file.getName().length() - 5));
                        }
                    }
                    catch (final Exception e) {
                        LogWriter.error("Error loading: " + file.getAbsolutePath(), e);
                    }
                }
            }
        }
        this.nameUUIDs = map;
    }
    
    public PlayerBankData getBankData(final EntityPlayer player, final int bankId) {
        final Bank bank = BankController.getInstance().getBank(bankId);
        final PlayerBankData data = PlayerData.get(player).bankData;
        if (!data.hasBank(bank.id)) {
            data.loadNew(bank.id);
        }
        return data;
    }
    
    public String hasPlayer(final String username) {
        for (final String name : this.nameUUIDs.keySet()) {
            if (name.equalsIgnoreCase(username)) {
                return name;
            }
        }
        return "";
    }
    
    public PlayerData getDataFromUsername(final MinecraftServer server, final String username) {
        final EntityPlayer player = (EntityPlayer)server.func_184103_al().func_152612_a(username);
        PlayerData data = null;
        if (player == null) {
            for (final String name : this.nameUUIDs.keySet()) {
                if (name.equalsIgnoreCase(username)) {
                    data = new PlayerData();
                    data.setNBT(PlayerData.loadPlayerData(this.nameUUIDs.get(name)));
                    break;
                }
            }
        }
        else {
            data = PlayerData.get(player);
        }
        return data;
    }
    
    public void addPlayerMessage(final MinecraftServer server, final String username, final PlayerMail mail) {
        mail.time = System.currentTimeMillis();
        final PlayerData data = this.getDataFromUsername(server, username);
        data.mailData.playermail.add(mail.copy());
        data.save(false);
    }
    
    public List<PlayerData> getPlayersData(final ICommandSender sender, final String username) throws CommandException {
        final ArrayList<PlayerData> list = new ArrayList<PlayerData>();
        final List<EntityPlayerMP> players = EntitySelector.func_179656_b(sender, username, (Class)EntityPlayerMP.class);
        if (players.isEmpty()) {
            final PlayerData data = this.getDataFromUsername(sender.func_184102_h(), username);
            if (data != null) {
                list.add(data);
            }
        }
        else {
            for (final EntityPlayer player : players) {
                list.add(PlayerData.get(player));
            }
        }
        return list;
    }
}
