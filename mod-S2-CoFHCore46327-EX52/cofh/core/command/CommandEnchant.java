// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.util.EnumHand;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandBase;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import cofh.CoFHCore;

public class CommandEnchant implements ISubCommand
{
    public static final CommandEnchant INSTANCE;
    public static int permissionLevel;
    
    public static void config() {
        final String category = "Command." + CommandEnchant.INSTANCE.getCommandName();
        final String comment = "Adjust this value to change the default permission level for the " + CommandEnchant.INSTANCE.getCommandName() + " command.";
        CommandEnchant.permissionLevel = CoFHCore.CONFIG_CORE.getConfiguration().getInt("PermissionLevel", category, CommandEnchant.permissionLevel, -1, 4, comment);
    }
    
    @Override
    public String getCommandName() {
        return "enchant";
    }
    
    @Override
    public int getPermissionLevel() {
        return CommandEnchant.permissionLevel;
    }
    
    @Override
    public void handleCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final int l = args.length;
        int i = 1;
        EntityPlayerMP player = null;
        switch (l) {
            case 0:
            case 1: {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
                throw new WrongUsageException("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]);
            }
            default: {
                try {
                    player = CommandBase.func_184888_a(server, sender, args[i++]);
                }
                catch (final CommandException t) {
                    if (l != 3) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]));
                        throw t;
                    }
                    --i;
                }
            }
            case 2: {
                if (player == null) {
                    player = CommandBase.func_71521_c(sender);
                }
                final String loc = args[i++];
                int level = 1;
                ItemStack stack = player.func_184586_b(EnumHand.MAIN_HAND);
                if (stack.func_190926_b()) {
                    stack = player.func_184586_b(EnumHand.OFF_HAND);
                }
                if (stack.func_190926_b()) {
                    throw new CommandException("commands.enchant.noItem", new Object[0]);
                }
                Enchantment enchantment;
                try {
                    enchantment = Enchantment.func_185262_c(CommandBase.func_175764_a(loc, 0, Enchantment.field_185264_b.func_148742_b().size() - 1));
                }
                catch (final NumberInvalidException e) {
                    enchantment = Enchantment.func_180305_b(loc);
                }
                if (enchantment == null) {
                    throw new NumberInvalidException("commands.enchant.notFound", new Object[] { Enchantment.func_185258_b(enchantment) });
                }
                if (i < l) {
                    level = CommandBase.func_175755_a(args[i++]);
                }
                stack.func_77966_a(enchantment, level);
                CommandHandler.logAdminCommand(sender, this, "commands.enchant.success", new Object[0]);
            }
        }
    }
    
    @Override
    public List<String> addTabCompletionOptions(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 2) {
            return CommandBase.func_71530_a(args, server.func_71213_z());
        }
        return null;
    }
    
    static {
        INSTANCE = new CommandEnchant();
        CommandEnchant.permissionLevel = 2;
    }
}
