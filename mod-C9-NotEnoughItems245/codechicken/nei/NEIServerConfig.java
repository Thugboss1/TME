// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import codechicken.lib.packet.PacketCustom;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import java.io.PrintWriter;
import codechicken.lib.inventory.InventoryUtils;
import net.minecraft.nbt.JsonToNBT;
import java.io.Reader;
import org.apache.commons.io.IOUtils;
import java.io.FileReader;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;
import codechicken.nei.network.NEIServerPacketHandler;
import codechicken.nei.widget.action.NEIActions;
import codechicken.nei.util.NEIServerUtils;
import codechicken.lib.util.CommonUtils;
import net.minecraftforge.common.DimensionManager;
import codechicken.nei.util.LogHelper;
import codechicken.lib.util.ServerUtils;
import net.minecraft.world.World;
import java.util.Set;
import codechicken.nei.util.ItemStackMap;
import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Map;
import codechicken.lib.config.ConfigFile;
import java.io.File;
import net.minecraft.server.MinecraftServer;

public class NEIServerConfig
{
    private static MinecraftServer server;
    public static File saveDir;
    public static ConfigFile serverConfig;
    public static Map<Integer, NBTTagCompound> dimTags;
    public static HashMap<String, PlayerSave> playerSaves;
    public static ItemStackMap<Set<String>> bannedItems;
    
    public static void load(final World world) {
        if (ServerUtils.mc() != NEIServerConfig.server) {
            LogHelper.debug((Object)"Loading NEI Server");
            NEIServerConfig.server = ServerUtils.mc();
            NEIServerConfig.saveDir = new File(DimensionManager.getCurrentSaveRootDirectory(), "NEI");
            NEIServerConfig.dimTags.clear();
            loadConfig();
            loadBannedItems();
        }
        loadWorld(world);
    }
    
    public static File getSaveDir(final World world) {
        return new File(CommonUtils.getSaveLocation(world), "NEI");
    }
    
    private static void loadWorld(final World world) {
        try {
            final File file = new File(getSaveDir(world), "world.dat");
            NBTTagCompound tag = NEIServerUtils.readNBT(file);
            if (tag == null) {
                tag = new NBTTagCompound();
            }
            NEIServerConfig.dimTags.put(world.field_73011_w.getDimension(), tag);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    private static void loadConfig() {
        final File file = new File(NEIServerConfig.saveDir, "server.cfg");
        (NEIServerConfig.serverConfig = new ConfigFile(file)).setNewLineMode(1);
        NEIServerConfig.serverConfig.getTag("permissions").useBraces();
        NEIServerConfig.serverConfig.getTag("permissions").setComment("List of players who can use these features.\nEg. time=CodeChicken, Friend1");
        setDefaultFeature("time", new String[0]);
        setDefaultFeature("rain", new String[0]);
        setDefaultFeature("heal", new String[0]);
        setDefaultFeature("magnet", new String[0]);
        setDefaultFeature("creative", new String[0]);
        setDefaultFeature("creative+", new String[0]);
        setDefaultFeature("adventure", new String[0]);
        setDefaultFeature("enchant", new String[0]);
        setDefaultFeature("potion", new String[0]);
        setDefaultFeature("save-state", new String[0]);
        setDefaultFeature("item", new String[0]);
        setDefaultFeature("delete", new String[0]);
        setDefaultFeature("notify-item", "CONSOLE, OP");
    }
    
    private static void setDefaultFeature(final String featurename, String... names) {
        if (names.length == 0) {
            names = new String[] { "OP" };
        }
        String list = "";
        for (int i = 0; i < names.length; ++i) {
            if (i >= 1) {
                list += ", ";
            }
            list += names[i];
        }
        NEIServerConfig.serverConfig.getTag("permissions." + featurename).setDefaultValue(list);
    }
    
    private static void saveWorld(final int dim) {
        try {
            final File file = new File(getSaveDir((World)DimensionManager.getWorld(dim)), "world.dat");
            NEIServerUtils.writeNBT(NEIServerConfig.dimTags.get(dim), file);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static boolean canPlayerPerformAction(final String playerName, final String name) {
        return isPlayerInList(playerName, getPlayerList("permissions." + NEIActions.base(name)), true);
    }
    
    public static boolean isPlayerInList(String playerName, final Set<String> list, final boolean allowCards) {
        if (playerName.equals("CONSOLE")) {
            return list.contains(playerName);
        }
        playerName = playerName.toLowerCase();
        if (allowCards) {
            if (list.contains("ALL")) {
                return true;
            }
            if ((ServerUtils.isPlayerOP(playerName) || ServerUtils.isPlayerOwner(playerName)) && list.contains("OP")) {
                return true;
            }
        }
        return list.contains(playerName);
    }
    
    public static boolean isActionDisabled(final int dim, final String name) {
        return NEIServerConfig.dimTags.get(dim).func_74767_n("disabled" + name);
    }
    
    public static void setDisableActionState(final int dim, final String name, final boolean disable) {
        NEIServerConfig.dimTags.get(dim).func_74757_a("disabled" + name, disable);
        NEIServerPacketHandler.sendActionDisabledState(dim, name, disable);
        saveWorld(dim);
    }
    
    public static HashSet<String> getPlayerList(final String tag) {
        final String[] list = NEIServerConfig.serverConfig.getTag(tag).getValue("").replace(" ", "").split(",");
        return new HashSet<String>(Arrays.asList(list));
    }
    
    public static void addPlayerToList(String playername, final String tag) {
        final HashSet<String> list = getPlayerList(tag);
        if (!playername.equals("CONSOLE") && !playername.equals("ALL") && !playername.equals("OP")) {
            playername = playername.toLowerCase();
        }
        list.add(playername);
        savePlayerList(tag, list);
    }
    
    public static void remPlayerFromList(String playername, final String tag) {
        final HashSet<String> list = getPlayerList(tag);
        if (!playername.equals("CONSOLE") && !playername.equals("ALL") && !playername.equals("OP")) {
            playername = playername.toLowerCase();
        }
        list.remove(playername);
        savePlayerList(tag, list);
    }
    
    private static void savePlayerList(final String tag, final Collection<String> list) {
        final StringBuilder sb = new StringBuilder();
        int i = 0;
        final Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(iterator.next());
            ++i;
        }
        NEIServerConfig.serverConfig.getTag(tag).setValue(sb.toString());
    }
    
    private static void loadBannedItems() {
        NEIServerConfig.bannedItems.clear();
        final File file = new File(NEIServerConfig.saveDir, "banneditems.cfg");
        if (!file.exists()) {
            NEIServerConfig.bannedItems.put(new ItemStack(Blocks.field_150483_bI), new HashSet<String>(Arrays.asList("NONE")));
            saveBannedItems();
            return;
        }
        try {
            final FileReader r = new FileReader(file);
            final int line = 0;
            for (final String s : IOUtils.readLines((Reader)r)) {
                if (s.charAt(0) != '#') {
                    if (s.trim().length() == 0) {
                        continue;
                    }
                    final int delim = s.lastIndexOf(61);
                    if (delim < 0) {
                        LogHelper.error("line %s: Missing =", line);
                    }
                    else {
                        try {
                            final NBTTagCompound key = JsonToNBT.func_180713_a(s.substring(0, delim));
                            final Set<String> values = new HashSet<String>();
                            for (final String s2 : s.substring(delim + 1).split(",")) {
                                values.add(s2.trim());
                            }
                            NEIServerConfig.bannedItems.put(InventoryUtils.loadPersistant(key), values);
                        }
                        catch (final Exception e) {
                            LogHelper.error("line %s: %s", line, e.getMessage());
                        }
                    }
                }
            }
            r.close();
        }
        catch (final Exception e2) {
            throw new RuntimeException(e2);
        }
    }
    
    public static void saveBannedItems() {
        final File file = new File(NEIServerConfig.saveDir, "banneditems.cfg");
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            final PrintWriter p = new PrintWriter(file);
            p.println("#Saved in this format for external editing. The format isn't that hard to figure out. If you think you're up to it, modify it here!");
            for (final ItemStackMap.Entry<Set<String>> entry : NEIServerConfig.bannedItems.entries()) {
                final NBTTagCompound key = InventoryUtils.savePersistant(entry.key, new NBTTagCompound());
                key.func_82580_o("Count");
                if (key.func_74771_c("Damage") == 0) {
                    key.func_82580_o("Damage");
                }
                p.print(key.toString());
                p.print("=[");
                int i = 0;
                for (final String s : entry.value) {
                    if (i++ != 0) {
                        p.print(", ");
                    }
                    p.print(s);
                }
                p.println("]");
            }
            p.close();
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public static PlayerSave getSaveForPlayer(final String username) {
        return NEIServerConfig.playerSaves.get(username);
    }
    
    public static void loadPlayer(final EntityPlayer player) {
        LogHelper.debug((Object)("Loading Player: " + player.func_146103_bH().getName()));
        NEIServerConfig.playerSaves.put(player.func_70005_c_(), new PlayerSave((EntityPlayerMP)player, new File(NEIServerConfig.saveDir, "players")));
    }
    
    public static void unloadPlayer(final EntityPlayer player) {
        LogHelper.debug((Object)("Unloading Player: " + player.func_70005_c_()));
        final PlayerSave playerSave = NEIServerConfig.playerSaves.remove(player.func_70005_c_());
        if (playerSave != null) {
            playerSave.save();
        }
    }
    
    public static boolean authenticatePacket(final EntityPlayerMP sender, final PacketCustom packet) {
        switch (packet.getType()) {
            case 1: {
                return canPlayerPerformAction(sender.func_70005_c_(), "item");
            }
            case 4: {
                return canPlayerPerformAction(sender.func_70005_c_(), "delete");
            }
            case 6: {
                return canPlayerPerformAction(sender.func_70005_c_(), "magnet");
            }
            case 7: {
                return canPlayerPerformAction(sender.func_70005_c_(), "time");
            }
            case 8: {
                return canPlayerPerformAction(sender.func_70005_c_(), "heal");
            }
            case 9: {
                return canPlayerPerformAction(sender.func_70005_c_(), "rain");
            }
            case 14:
            case 23: {
                return canPlayerPerformAction(sender.func_70005_c_(), "creative+");
            }
            case 21:
            case 22: {
                return canPlayerPerformAction(sender.func_70005_c_(), "enchant");
            }
            case 24: {
                return canPlayerPerformAction(sender.func_70005_c_(), "potion");
            }
            default: {
                return true;
            }
        }
    }
    
    static {
        NEIServerConfig.dimTags = new HashMap<Integer, NBTTagCompound>();
        NEIServerConfig.playerSaves = new HashMap<String, PlayerSave>();
        NEIServerConfig.bannedItems = new ItemStackMap<Set<String>>(null);
    }
}
