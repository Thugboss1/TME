// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.command.CommandException;
import cofh.core.util.helpers.EntityHelper;
import java.util.function.Consumer;
import net.minecraft.entity.Entity;
import net.minecraft.command.CommandBase;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import cofh.CoFHCore;

public class CommandTPX implements ISubCommand
{
    public static final CommandTPX INSTANCE;
    public static int permissionLevel;
    
    public static void config() {
        final String category = "Command." + CommandTPX.INSTANCE.getCommandName();
        final String comment = "Adjust this value to change the default permission level for the " + CommandTPX.INSTANCE.getCommandName() + " command.";
        CommandTPX.permissionLevel = CoFHCore.CONFIG_CORE.getConfiguration().getInt("PermissionLevel", category, CommandTPX.permissionLevel, -1, 4, comment);
    }
    
    @Override
    public String getCommandName() {
        return "tpx";
    }
    
    @Override
    public int getPermissionLevel() {
        return CommandTPX.permissionLevel;
    }
    
    @Override
    public void handleCommand(final MinecraftServer server, final ICommandSender sender, final String[] arguments) throws CommandException {
        switch (arguments.length) {
            case 0:
            case 1: {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
                throw new WrongUsageException("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]);
            }
            case 2: {
                final EntityPlayerMP playerSender = CommandBase.func_71521_c(sender);
                try {
                    final EntityPlayerMP player = CommandBase.func_184888_a(server, sender, arguments[1]);
                    if (!player.equals((Object)playerSender)) {
                        player.func_184188_bt().forEach(Entity::func_184210_p);
                        player.func_184210_p();
                        if (playerSender.field_71093_bK == player.field_71093_bK) {
                            player.func_70634_a(playerSender.field_70165_t, playerSender.field_70163_u, playerSender.field_70161_v);
                            CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.tpx.otherToSelf", player.func_70005_c_(), player.field_70165_t, player.field_70163_u, player.field_70161_v);
                        }
                        else {
                            EntityHelper.transferPlayerToDimension(player, playerSender.field_71093_bK, playerSender.field_71133_b.func_184103_al());
                            player.func_70634_a(playerSender.field_70165_t, playerSender.field_70163_u, playerSender.field_70161_v);
                            CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.tpx.dimensionOtherToSelf", player.func_70005_c_(), player.field_70170_p.field_73011_w.func_186058_p().func_186065_b(), player.field_70165_t, player.field_70163_u, player.field_70161_v);
                        }
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.tpx.snark.0", new Object[0]));
                    }
                }
                catch (final PlayerNotFoundException t) {
                    int dimension;
                    try {
                        dimension = CommandBase.func_175755_a(arguments[1]);
                    }
                    catch (final CommandException p) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]));
                        throw t;
                    }
                    if (!DimensionManager.isDimensionRegistered(dimension)) {
                        throw new CommandException("chat.cofh.command.world.notFound", new Object[0]);
                    }
                    playerSender.func_184188_bt().forEach(Entity::func_184210_p);
                    playerSender.func_184210_p();
                    if (playerSender.field_71093_bK != dimension) {
                        EntityHelper.transferPlayerToDimension(playerSender, dimension, playerSender.field_71133_b.func_184103_al());
                    }
                    playerSender.func_70634_a(playerSender.field_70165_t, playerSender.field_70163_u, playerSender.field_70161_v);
                    CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.tpx.dimensionSelf", playerSender.field_70170_p.field_73011_w.func_186058_p().func_186065_b(), playerSender.field_70165_t, playerSender.field_70163_u, playerSender.field_70161_v);
                }
                break;
            }
            case 3: {
                final EntityPlayerMP player = CommandBase.func_184888_a(server, sender, arguments[1]);
                try {
                    final EntityPlayerMP otherPlayer = CommandBase.func_184888_a(server, sender, arguments[2]);
                    if (!player.equals((Object)otherPlayer)) {
                        player.func_184188_bt().forEach(Entity::func_184210_p);
                        player.func_184210_p();
                        if (otherPlayer.field_71093_bK == player.field_71093_bK) {
                            player.func_70634_a(otherPlayer.field_70165_t, otherPlayer.field_70163_u, otherPlayer.field_70161_v);
                            CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.tpx.otherTo", player.func_70005_c_(), otherPlayer.func_70005_c_(), player.field_70165_t, player.field_70163_u, player.field_70161_v);
                        }
                        else {
                            EntityHelper.transferPlayerToDimension(player, otherPlayer.field_71093_bK, otherPlayer.field_71133_b.func_184103_al());
                            player.func_70634_a(otherPlayer.field_70165_t, otherPlayer.field_70163_u, otherPlayer.field_70161_v);
                            CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.tpx.dimensionOtherTo", player.func_70005_c_(), otherPlayer.func_70005_c_(), player.field_70170_p.field_73011_w.func_186058_p().func_186065_b(), player.field_70165_t, player.field_70163_u, player.field_70161_v);
                        }
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.tpx.snark.1", new Object[] { arguments[1] }));
                    }
                }
                catch (final PlayerNotFoundException t2) {
                    int dimension2 = 0;
                    try {
                        dimension2 = CommandBase.func_175755_a(arguments[2]);
                    }
                    catch (final CommandException p2) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]));
                        throw t2;
                    }
                    if (!DimensionManager.isDimensionRegistered(dimension2)) {
                        throw new CommandException("chat.cofh.command.world.notFound", new Object[0]);
                    }
                    player.func_184188_bt().forEach(Entity::func_184210_p);
                    player.func_184210_p();
                    if (player.field_71093_bK != dimension2) {
                        EntityHelper.transferPlayerToDimension(player, dimension2, player.field_71133_b.func_184103_al());
                    }
                    player.func_70634_a(player.field_70165_t, player.field_70163_u, player.field_70161_v);
                    CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.tpx.dimensionOther", player.func_70005_c_(), player.field_70170_p.field_73011_w.func_186058_p().func_186065_b(), player.field_70165_t, player.field_70163_u, player.field_70161_v);
                }
                break;
            }
            case 4: {
                final EntityPlayerMP playerSender = CommandBase.func_71521_c(sender);
                playerSender.func_70634_a(CommandBase.func_175761_b(playerSender.field_70165_t, arguments[1], true), CommandBase.func_175761_b(playerSender.field_70163_u, arguments[2], true), CommandBase.func_175761_b(playerSender.field_70161_v, arguments[3], true));
                CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.tpx.self", playerSender.field_70165_t, playerSender.field_70163_u, playerSender.field_70161_v);
                break;
            }
            case 5: {
                try {
                    final EntityPlayerMP player = CommandBase.func_184888_a(server, sender, arguments[1]);
                    player.func_184188_bt().forEach(Entity::func_184210_p);
                    player.func_184210_p();
                    player.func_70634_a(CommandBase.func_175761_b(player.field_70165_t, arguments[2], true), CommandBase.func_175761_b(player.field_70163_u, arguments[3], true), CommandBase.func_175761_b(player.field_70161_v, arguments[4], true));
                    CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.tpx.other", player.func_70005_c_(), player.field_70165_t, player.field_70163_u, player.field_70161_v);
                }
                catch (final PlayerNotFoundException t2) {
                    int dimension2;
                    try {
                        dimension2 = CommandBase.func_175755_a(arguments[4]);
                    }
                    catch (final CommandException p2) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]));
                        throw t2;
                    }
                    final EntityPlayerMP playerSender = CommandBase.func_71521_c(sender);
                    if (!DimensionManager.isDimensionRegistered(dimension2)) {
                        throw new CommandException("chat.cofh.command.world.notFound", new Object[0]);
                    }
                    playerSender.func_184188_bt().forEach(Entity::func_184210_p);
                    playerSender.func_184210_p();
                    if (playerSender.field_71093_bK != dimension2) {
                        EntityHelper.transferPlayerToDimension(playerSender, dimension2, playerSender.field_71133_b.func_184103_al());
                    }
                    playerSender.func_70634_a(playerSender.field_70165_t, playerSender.field_70163_u, playerSender.field_70161_v);
                    CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.tpx.dimensionSelf", playerSender.field_70170_p.field_73011_w.func_186058_p().func_186065_b(), playerSender.field_70165_t, playerSender.field_70163_u, playerSender.field_70161_v);
                }
                break;
            }
            default: {
                final EntityPlayerMP player = CommandBase.func_184888_a(server, sender, arguments[1]);
                final int dimension = CommandBase.func_175755_a(arguments[5]);
                if (!DimensionManager.isDimensionRegistered(dimension)) {
                    throw new CommandException("chat.cofh.command.world.notFound", new Object[0]);
                }
                player.func_184188_bt().forEach(Entity::func_184210_p);
                player.func_184210_p();
                if (player.field_71093_bK != dimension) {
                    EntityHelper.transferPlayerToDimension(player, dimension, player.field_71133_b.func_184103_al());
                }
                player.func_70634_a(CommandBase.func_175761_b(player.field_70165_t, arguments[2], true), CommandBase.func_175761_b(player.field_70163_u, arguments[3], true), CommandBase.func_175761_b(player.field_70161_v, arguments[4], true));
                CommandHandler.logAdminCommand(sender, this, "chat.cofh.command.tpx.dimensionOther", player.func_70005_c_(), player.field_70170_p.field_73011_w.func_186058_p().func_186065_b(), player.field_70165_t, player.field_70163_u, player.field_70161_v);
                break;
            }
        }
    }
    
    @Override
    public List<String> addTabCompletionOptions(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 2 || args.length == 3) {
            return CommandBase.func_71530_a(args, server.func_71213_z());
        }
        if (args.length >= 6) {
            final Integer[] ids = DimensionManager.getIDs();
            final String[] strings = new String[ids.length];
            for (int i = 0; i < ids.length; ++i) {
                strings[i] = ids[i].toString();
            }
            return CommandBase.func_71530_a(args, strings);
        }
        return null;
    }
    
    static {
        INSTANCE = new CommandTPX();
        CommandTPX.permissionLevel = 2;
    }
}
