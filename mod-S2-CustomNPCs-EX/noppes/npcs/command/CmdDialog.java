// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.command;

import net.minecraft.entity.player.EntityPlayerMP;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.client.EntityUtil;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.data.DialogOption;
import noppes.npcs.entity.EntityDialogNpc;
import noppes.npcs.controllers.data.Dialog;
import net.minecraft.command.CommandBase;
import noppes.npcs.controllers.SyncController;
import noppes.npcs.controllers.DialogController;
import java.util.Iterator;
import java.util.List;
import noppes.npcs.controllers.data.PlayerData;
import noppes.npcs.controllers.PlayerDataController;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import noppes.npcs.api.CommandNoppesBase;

public class CmdDialog extends CommandNoppesBase
{
    public String func_71517_b() {
        return "dialog";
    }
    
    @Override
    public String getDescription() {
        return "Dialog operations";
    }
    
    @SubCommand(desc = "force read", usage = "<player> <dialog>", permission = 2)
    public void read(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final String playername = args[0];
        int diagid;
        try {
            diagid = Integer.parseInt(args[1]);
        }
        catch (final NumberFormatException ex) {
            throw new CommandException("DialogID must be an integer", new Object[0]);
        }
        final List<PlayerData> data = PlayerDataController.instance.getPlayersData(sender, playername);
        if (data.isEmpty()) {
            throw new CommandException("Unknow player '%s'", new Object[] { playername });
        }
        for (final PlayerData playerdata : data) {
            playerdata.dialogData.dialogsRead.add(diagid);
            playerdata.save(true);
        }
    }
    
    @SubCommand(desc = "force unread dialog", usage = "<player> <dialog>", permission = 2)
    public void unread(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final String playername = args[0];
        int diagid;
        try {
            diagid = Integer.parseInt(args[1]);
        }
        catch (final NumberFormatException ex) {
            throw new CommandException("DialogID must be an integer", new Object[0]);
        }
        final List<PlayerData> data = PlayerDataController.instance.getPlayersData(sender, playername);
        if (data.isEmpty()) {
            throw new CommandException("Unknow player '%s'", new Object[] { playername });
        }
        for (final PlayerData playerdata : data) {
            playerdata.dialogData.dialogsRead.remove(diagid);
            playerdata.save(true);
        }
    }
    
    @SubCommand(desc = "reload dialogs from disk", permission = 4)
    public void reload(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        new DialogController().load();
        SyncController.syncAllDialogs(server);
    }
    
    @SubCommand(desc = "show dialog", usage = "<player> <dialog> <name>", permission = 2)
    public void show(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final List<EntityPlayerMP> players = CommandBase.func_193513_a(server, sender, args[0]);
        if (players == null) {
            throw new CommandException("Unknow player '%s'", new Object[] { args[0] });
        }
        int diagid;
        try {
            diagid = Integer.parseInt(args[1]);
        }
        catch (final NumberFormatException ex) {
            throw new CommandException("DialogID must be an integer: " + args[1], new Object[0]);
        }
        final Dialog dialog = DialogController.instance.dialogs.get(diagid);
        if (dialog == null) {
            throw new CommandException("Unknown dialog id: " + args[1], new Object[0]);
        }
        final EntityDialogNpc npc = new EntityDialogNpc(sender.func_130014_f_());
        final DialogOption option = new DialogOption();
        option.dialogId = diagid;
        option.title = dialog.title;
        npc.dialogs.put(0, option);
        npc.display.setName(args[2]);
        for (final EntityPlayer player : players) {
            EntityUtil.Copy((EntityLivingBase)player, (EntityLivingBase)npc);
            NoppesUtilServer.openDialog(player, npc, dialog);
        }
    }
}
